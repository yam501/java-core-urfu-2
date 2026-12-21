package ru.arkhipov.MyRestService.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.arkhipov.MyRestService.exception.UnsupportedCodeException;
import ru.arkhipov.MyRestService.model.Request;
import ru.arkhipov.MyRestService.model.Response;

@Slf4j
@Service
@RequiredArgsConstructor
public class RequestServiceImpl implements RequestService {

    private final ResponseFactory responseFactory;

    @Override
    public Response process(Request request) {
        log.info("Processing request in service: {}", request);

        if ("123".equals(request.getUid())) {
            log.error("Unsupported uid: {}", request.getUid());
            throw new UnsupportedCodeException("Код uid=" + request.getUid() + " не поддерживается");
        }

        Response response = responseFactory.success(request);
        log.info("Response built in service: {}", response);
        return response;
    }
}
