package com.foo.bar;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.Random;
import java.util.concurrent.*;


public class BlahLib implements AutoCloseable {
    private final Random random;
    private Logger logger = LoggerFactory.getLogger(BlahLib.class);

    public BlahLib() {
        this.random = new Random();
        logger.info("BlahLib initialized");
    }

    @Override
    public void close() {
        logger.info("BlahLib closing");
    }
}
