package com.quickorder;

class AppConfig {
    private static AppConfig instance;
    private String currency = "LKR";

    private AppConfig() {}

    public static AppConfig getInstance() {
        if (instance == null) {
            instance = new AppConfig();
        }
        return instance;
    }
    public String getCurrency() { return currency; }
}

public class SingletonDemo {
    public static void main(String[] args) {
        AppConfig c1 = AppConfig.getInstance();
        AppConfig c2 = AppConfig.getInstance();
        System.out.println("[Singleton] Both references identical: " + (c1 == c2));
    }
}
