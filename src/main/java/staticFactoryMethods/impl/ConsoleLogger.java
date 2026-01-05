package staticFactoryMethods.impl;

import staticFactoryMethods.Logger;

public class ConsoleLogger implements Logger {
    private ConsoleLogger() {
    }

    @Override
    public void log(String message) {
        System.out.println("[CONSOLE]: " + message);
    }

    public static Logger create() {
        return new ConsoleLogger();
    }
}
