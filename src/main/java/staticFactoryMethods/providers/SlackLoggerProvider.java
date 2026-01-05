package staticFactoryMethods.providers;

import staticFactoryMethods.Logger;

public class SlackLoggerProvider implements LoggerProvider {
    private SlackLoggerProvider() {
    }

    public static SlackLoggerProvider newInstance() {
        return new SlackLoggerProvider();
    }

    @Override
    public Logger create() {


        return new Logger() {
            @Override
            public void log(String message) {
                System.out.println("[SLACK] " + message);
            }
        };
    }
}
