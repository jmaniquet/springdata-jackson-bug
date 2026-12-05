package org.jmaniquet.contrib.springdata.jackson.bug.integer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
class IntegerServiceImpl implements IntegerService {

    private static final Logger logger = LoggerFactory.getLogger(IntegerServiceImpl.class);

    @Override
    public void doNothing(IntegerDto dto) {
        logger.info("Do nothing with IntegerDto");
    }
}
