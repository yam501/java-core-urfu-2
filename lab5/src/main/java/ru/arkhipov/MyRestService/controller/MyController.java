package ru.arkhipov.MyRestService.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import ru.arkhipov.MyRestService.exception.UnsupportedCodeException;
import ru.arkhipov.MyRestService.exception.ValidationFailedException;
import ru.arkhipov.MyRestService.model.ErrorCodes;
import ru.arkhipov.MyRestService.model.ErrorMessages;
import ru.arkhipov.MyRestService.model.Request;
import ru.arkhipov.MyRestService.model.Response;
import ru.arkhipov.MyRestService.service.AnnualBonusService;
import ru.arkhipov.MyRestService.service.ModifyResponseService;
import ru.arkhipov.MyRestService.service.RequestService;
import ru.arkhipov.MyRestService.service.ResponseFactory;
import ru.arkhipov.MyRestService.util.ValidationUtil;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
public class MyController {

    private final RequestService requestService;
    private final AnnualBonusService annualBonusService;
    private final ResponseFactory responseFactory;
    private final List<ModifyResponseService> modifyResponseServices;

    @PostMapping("/process")
    public ResponseEntity<Response> process(@Valid @RequestBody Request request, BindingResult bindingResult) {
        log.info("Received request: {}", request);

        try {
            if (bindingResult.hasErrors()) {
                throw new ValidationFailedException(ValidationUtil.describeErrors(bindingResult));
            }

            Response response = requestService.process(request);
            response.setAnnualBonus(annualBonusService.calculate(
                    request.getPosition(), request.getSalary(), request.getBonus(), request.getWorkDays()));
            modifyResponseServices.forEach(service -> service.modify(response));

            log.info("Final response: {}", response);
            return ResponseEntity.ok(response);
        } catch (ValidationFailedException e) {
            return failure(request, e, ErrorCodes.VALIDATION_EXCEPTION, ErrorMessages.VALIDATION, HttpStatus.BAD_REQUEST);
        } catch (UnsupportedCodeException e) {
            return failure(request, e, ErrorCodes.UNSUPPORTED_EXCEPTION, ErrorMessages.UNSUPPORTED, HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            return failure(request, e, ErrorCodes.UNKNOWN_EXCEPTION, ErrorMessages.UNKNOWN, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Response> handleUnreadableBody(HttpMessageNotReadableException e) {
        return failure(null, e, ErrorCodes.VALIDATION_EXCEPTION, ErrorMessages.VALIDATION, HttpStatus.BAD_REQUEST);
    }

    private ResponseEntity<Response> failure(Request request, Exception e, ErrorCodes errorCode,
                                             ErrorMessages errorMessage, HttpStatus status) {
        log.error("{}: {}", e.getClass().getSimpleName(), e.getMessage());
        Response response = responseFactory.failure(request, errorCode, errorMessage);
        log.info("Failure response: {}", response);
        return ResponseEntity.status(status).body(response);
    }
}
