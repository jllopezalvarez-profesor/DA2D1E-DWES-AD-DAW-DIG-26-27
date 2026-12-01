package es.dwes.jllopezalvarez.school.common.services;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class TestServiceImpl implements TestService {

    //private static final Logger log = LoggerFactory.getLogger(TestServiceImpl.class);

    @Override
    public void doConsoleOut() {
        System.out.println("Estoy en un método del servicio TestService");
        log.trace("Estoy en un método del servicio TestService");
        log.debug("Estoy en un método del servicio TestService");
        log.info("Estoy en un método del servicio TestService");
        log.warn("Estoy en un método del servicio TestService");
        log.error("Estoy en un método del servicio TestService");
    }
}
