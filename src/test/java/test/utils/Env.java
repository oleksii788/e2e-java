package test.utils;



public class Env {
    public static final Boolean ENV_TYPE = System.getProperty("env") != null && System.getProperty("env").equals("win");

    public static final String DEFAULT_REST_API_ENV = System.getProperty("defaultRestApiEnv", "http://localhost:8080");

}
