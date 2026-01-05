package staticFactoryMethods;

import staticFactoryMethods.providers.EmailLoggerProvider;
import staticFactoryMethods.providers.SlackLoggerProvider;

public class Playground {
    public static void main(String[] args) {
        // 1. NOMES DESCRITIVOS
        System.out.println("1. Nomes descritivos:");
        Logger console = LoggerFactory.forConsole();
        Logger file = LoggerFactory.forFile("app.log");
        Logger db = LoggerFactory.forDatabase();

        console.log("Console message");
        file.log("File message");
        db.log("Database message");
        System.out.println();

        // 2. REUTILIZAÇÃO
        System.out.println("2. Reutilização:");
        Logger shared1 = LoggerFactory.getShared("file");
        Logger shared2 = LoggerFactory.getShared("file");
        Logger shared3 = LoggerFactory.getShared("console");
        System.out.println("shared1 == shared2: " + (shared1 == shared2));
        System.out.println("shared1 == shared3: " + (shared1 == shared3));
        System.out.println();

        // 3. DIFERENTES SUBTIPOS
        System.out.println("3. Diferentes subtipos:");
        Logger consoleType = LoggerFactory.create("console");
        Logger fileType = LoggerFactory.create("file");
        Logger dbType = LoggerFactory.create("database");

        System.out.println("Console: " + consoleType.getClass().getSimpleName());
        System.out.println("File: " + fileType.getClass().getSimpleName());
        System.out.println("Database: " + dbType.getClass().getSimpleName());
        System.out.println();

        // 4. VARIA POR PARÂMETROS
        System.out.println("4. Varia por parâmetros:");
        Logger small = LoggerFactory.createOptimal(10, false);
        Logger large = LoggerFactory.createOptimal(5000, false);
        Logger persistent = LoggerFactory.createOptimal(100, true);

        small.log("Small app message");
        large.log("Large app message");
        persistent.log("Persistent message");
        System.out.println();

        // 5. PROVEDORES DINÂMICOS
        System.out.println("5. Provedores dinâmicos:");
        LoggerFactory.register("slack", SlackLoggerProvider.newInstance());
        LoggerFactory.register("email", EmailLoggerProvider.newInstance());

        Logger slack = LoggerFactory.fromProvider("slack");
        Logger email = LoggerFactory.fromProvider("email");

        slack.log("Slack notification");
        email.log("Email notification");
    }
}
