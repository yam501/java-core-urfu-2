package ru.arkhipov.MyRestService.service;

import org.springframework.stereotype.Component;
import ru.arkhipov.MyRestService.model.Codes;
import ru.arkhipov.MyRestService.model.ErrorCodes;
import ru.arkhipov.MyRestService.model.ErrorMessages;
import ru.arkhipov.MyRestService.model.Request;
import ru.arkhipov.MyRestService.model.Response;
import ru.arkhipov.MyRestService.util.DateTimeUtil;

import java.util.Date;

@Component
public class ResponseFactory {

    public Response success(Request request) {
        return base(request)
                .code(Codes.SUCCESS)
                .errorCode(ErrorCodes.EMPTY)
                .errorMessage(ErrorMessages.EMPTY)
                .build();
    }

    public Response failure(Request request, ErrorCodes errorCode, ErrorMessages errorMessage) {
        return base(request)
                .code(Codes.FAILED)
                .errorCode(errorCode)
                .errorMessage(errorMessage)
                .build();
    }

    private Response.ResponseBuilder base(Request request) {
        return Response.builder()
                .uid(request == null ? null : request.getUid())
                .operationUid(request == null ? null : request.getOperationUid())
                .systemTime(DateTimeUtil.getCustomFormat().format(new Date()));
    }
}
