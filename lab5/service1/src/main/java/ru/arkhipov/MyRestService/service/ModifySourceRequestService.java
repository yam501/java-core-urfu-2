package ru.arkhipov.MyRestService.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.arkhipov.MyRestService.model.Request;

@Slf4j
@Service
public class ModifySourceRequestService implements ModifyRequestService {

    @Override
    public void modify(Request request) {
        log.info("Request before source modification: {}", request);
        request.setSource("Service 1");
        log.info("Request after source modification: {}", request);
    }
}
