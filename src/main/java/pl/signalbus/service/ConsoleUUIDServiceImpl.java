package pl.signalbus.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class ConsoleUUIDServiceImpl implements ConsoleUUIDService {
    private static final Logger log = LoggerFactory.getLogger(ConsoleUUIDServiceImpl.class);

    @Override
    public String generateUUID() {
        log.info("↑ generateUUID()");

        var r = java.util.UUID.randomUUID().toString();

        log.info("↓ generateUUID(): {}", r);
        return r;
    }

}
