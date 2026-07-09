package com.log4j.simplilearn;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class testdemo {
	
	
	private static final Logger logger = LogManager.getLogger(testdemo.class);
	
         public static void main(String[]args) {
        	 
        	 System.out.println("Hello World");
        	 
        	 logger.trace("This is a trace level Log");
        	 logger.debug("This is a debug level Log");
        	 logger.info("This is an info level Log");
        	 logger.warn("This is a warn level Log");
        	 logger.error("This is an error level Log");
        	 logger.fatal("This is a fatal level Log");
        	 
         }
	
}
