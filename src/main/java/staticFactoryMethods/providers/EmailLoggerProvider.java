package staticFactoryMethods.providers;

import staticFactoryMethods.Logger;

public class EmailLoggerProvider implements LoggerProvider {
    private EmailLoggerProvider() {
    }

    public static EmailLoggerProvider newInstance() {
        return new EmailLoggerProvider();
    }

    @Override
    public Logger create() {
        return new Logger() {
            @Override
            public void log(String message) {
                System.out.println("[EMAIL] " + message);
            }
        };
    }
}
