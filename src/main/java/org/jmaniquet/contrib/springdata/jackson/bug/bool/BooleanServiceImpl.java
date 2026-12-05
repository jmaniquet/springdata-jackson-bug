package org.jmaniquet.contrib.springdata.jackson.bug.bool;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
class BooleanServiceImpl implements BooleanService {

    private static final Logger logger = LoggerFactory.getLogger(BooleanServiceImpl.class);

    @Override
    public void doNothing(BooleanDto dto) {
        logger.info("Do nothing with BooleanDto");
    }
}
