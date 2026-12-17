package util;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.HashMap;
import java.util.Map;

public class DBUtil {
    private static final EntityManagerFactory emf = createFactory();

    private static EntityManagerFactory createFactory() {
        Map<String, Object> properties = new HashMap<>();
        addEnvironmentProperty(properties, "DB_URL", "jakarta.persistence.jdbc.url");
        addEnvironmentProperty(properties, "DB_USER", "jakarta.persistence.jdbc.user");
        addEnvironmentProperty(properties, "DB_PASSWORD", "jakarta.persistence.jdbc.password");
        return Persistence.createEntityManagerFactory("emailListPU", properties);
    }

    private static void addEnvironmentProperty(Map<String, Object> properties,
                                               String variable, String property) {
        String value = System.getenv(variable);
        if (value != null) {
            properties.put(property, value);
        }
    }

    public static EntityManagerFactory getEmFactory(){
        return emf;
    }
}
