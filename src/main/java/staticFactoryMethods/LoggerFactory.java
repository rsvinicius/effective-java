package staticFactoryMethods;

import staticFactoryMethods.impl.ConsoleLogger;
import staticFactoryMethods.impl.DatabaseLogger;
import staticFactoryMethods.impl.FileLogger;
import staticFactoryMethods.providers.LoggerProvider;

import java.util.HashMap;
import java.util.Map;

public class LoggerFactory {
    private LoggerFactory() {
    }

    // Cache para reutilização (Vantagem 2)
    private static final Map<String, Logger> instances = new HashMap<>();

    // Registry para provedores (Vantagem 5)
    private static final Map<String, LoggerProvider> providers = new HashMap<>();

    // VANTAGEM 1: Nomes descritivos
    public static Logger forConsole() {
        return ConsoleLogger.create();
    }

    public static Logger forFile(String filename) {
        return FileLogger.create(filename);
    }

    public static Logger forDatabase() {
        return DatabaseLogger.create();
    }

    // VANTAGEM 2: Reutilização de instâncias
    public static Logger getShared(String type) {
        return instances.computeIfAbsent(type, logger -> create(type));
    }

    // VANTAGEM 3: Retorna diferentes subtipos
    public static Logger create(String type) {
        return switch (type) {
            case "file" -> FileLogger.create("app.log");
            case "database" -> DatabaseLogger.create();
            default -> ConsoleLogger.create();
        };
    }

    // VANTAGEM 4: Varia por parâmetros
    public static Logger createOptimal(int messageCount, boolean persistent) {
        if (persistent) {
            return DatabaseLogger.create();
        } else if (messageCount > 1000) {
            return FileLogger.create("large.log");
        } else {
            return ConsoleLogger.create();
        }
    }

    // VANTAGEM 5: Provedores dinâmicos
    public static void register(String name, LoggerProvider provider) {
        providers.put(name, provider);
        System.out.println("✅ Provider registered: " + name);
    }

    public static Logger fromProvider(String name) {
        LoggerProvider provider = providers.get(name);
        if (provider == null) {
            throw new IllegalArgumentException("Unknown provider: " + name);
        }
        return provider.create();
    }
}
