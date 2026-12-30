package com.cms.config;

/** Shared API settings for the sample CMS automation project. */
public final class ApiConfig {
    private ApiConfig() { }

    // Change this when you connect the tests to your own CMS backend.
    public static final String BASE_URL = System.getProperty("base.url", "http://localhost:8080");
}
