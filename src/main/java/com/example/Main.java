package com.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Vulnerable Demo Application
 * This application intentionally uses vulnerable dependencies for testing purposes.
 */
public class Main {
    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("Vulnerable Demo App started");
        System.out.println("This application contains intentional vulnerabilities:");
        System.out.println("- Log4j 2.14.1 (CVE-2021-44228)");
        System.out.println("- Commons Collections 3.2.1 (CVE-2015-6420)");
        System.out.println("- PostgreSQL JDBC 42.2.24 (CVE-2022-21724)");
        System.out.println("- Netty 4.1.60.Final (CVE-2021-21235)");
        logger.info("Demonstrating vulnerable library usage for security testing");
    }
}
