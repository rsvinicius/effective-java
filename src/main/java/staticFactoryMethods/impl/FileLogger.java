package staticFactoryMethods.impl;

import staticFactoryMethods.Logger;

public class FileLogger implements Logger {
    public FileLogger(String filename) {
        this.filename = filename;
    }

    private final String filename;

    @Override
    public void log(String message) {
        System.out.println("[FILE:" + filename + "] " + message);
    }

    public static Logger create(String filename) {
        return new FileLogger(filename);
    }
}
