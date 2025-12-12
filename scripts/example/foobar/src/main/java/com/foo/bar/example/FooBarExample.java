package com.foo.bar.example;

import com.foo.bar.BlahLib;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


/**
 * Example usage of BlahLib
 */
public class FooBarExample {
    
    private static final Logger logger = LoggerFactory.getLogger(FooBarExample.class);
    
    public static void main(String[] args) {
        BlahLib blahLib = new BlahLib();
        try {
            logger.info("Using BlahLib");
        } finally {
            blahLib.close();
        }
        logger.info("Finished using BlahLib");
    }
}
