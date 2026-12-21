package ru.arkhipov.MyRestService.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.arkhipov.MyRestService.model.Request;
import ru.arkhipov.MyRestService.model.Systems;

@Slf4j
@Service
public class ModifySystemNameRequestService implements ModifyRequestService {

    @Override
    public void modify(Request request) {
        log.info("Request before systemName modification: {}", request);
        request.setSystemName(Systems.ERP);
        log.info("Request after systemName modification: {}", request);
    }
}
