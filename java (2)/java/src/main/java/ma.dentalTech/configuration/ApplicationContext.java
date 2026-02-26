package ma.dentalTech.configuration;

import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class ApplicationContext {

    private static final Map<String, Object> beans = new HashMap<>();

    static {
        try {
            InputStream is = Thread.currentThread()
                    .getContextClassLoader()
                    .getResourceAsStream("config/beans.properties");

            if (is == null) {
                throw new RuntimeException("beans.properties introuvable");
            }

            Properties props = new Properties();
            props.load(is);

            // 1️⃣ Instancier les classes sans dépendances
            for (String beanName : props.stringPropertyNames()) {
                if (!beanName.endsWith(".class")) continue;

                String className = props.getProperty(beanName);
                Class<?> clazz = Class.forName(className);

                beans.put(beanName.replace(".class", ""), clazz);
            }

            // 2️⃣ Injection des dépendances
            for (Map.Entry<String, Object> entry : beans.entrySet()) {

                if (!(entry.getValue() instanceof Class<?>)) continue;

                String beanName = entry.getKey();
                Class<?> clazz = (Class<?>) entry.getValue();

                String depsKey = beanName + ".deps";
                if (!props.containsKey(depsKey)) {
                    beans.put(beanName, clazz.getDeclaredConstructor().newInstance());
                    continue;
                }

                String[] depsNames = props.getProperty(depsKey).split(",");
                Object[] deps = new Object[depsNames.length];
                Class<?>[] depTypes = new Class<?>[depsNames.length];

                for (int i = 0; i < depsNames.length; i++) {
                    deps[i] = beans.get(depsNames[i].trim());
                    depTypes[i] = deps[i].getClass().getInterfaces()[0];
                }

                Constructor<?> constructor = clazz.getConstructor(depTypes);
                Object instance = constructor.newInstance(deps);
                beans.put(beanName, instance);
            }

        } catch (Exception e) {
            throw new RuntimeException("Erreur ApplicationContext", e);
        }
    }

    // 🔹 Get Bean par nom
    public static Object getBean(String name) {
        return beans.get(name);
    }

    // 🔹 Get Bean par type
    public static <T> T getBean(Class<T> clazz) {
        return beans.values().stream()
                .filter(b -> clazz.isAssignableFrom(b.getClass()))
                .map(clazz::cast)
                .findFirst()
                .orElse(null);
    }
}
