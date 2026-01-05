package staticFactoryMethods.impl;

import staticFactoryMethods.Logger;

public class DatabaseLogger implements Logger {
    private DatabaseLogger() {
    }

    @Override
    public void log(String message) {
        System.out.println("[DATABASE] " + message);
    }

    public static Logger create() {
        return new DatabaseLogger();
    }
}
