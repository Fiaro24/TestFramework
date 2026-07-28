import java.io.File;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import src.ClassAnnotation;
import src.UrlAnnotation;

/**
 * Scanner du framework.
 * 1. On donne un package a scanner (argument, sinon "controller" par defaut).
 * 2. On affiche les classes annotees par src.ClassAnnotation.
 * 3. Pour chacune, on affiche les methodes annotees par src.UrlAnnotation (avec l'URL).
 */
public class Main {

    public static void main(String[] args) throws Exception {
        // package a scanner
        String packageName = (args.length > 0) ? args[0] : "controller";

        System.out.println("Scan du package : " + packageName);
        System.out.println("===========================================");

        for (Class<?> clazz : getClasses(packageName)) {
            // on ne garde que les classes annotees par ClassAnnotation
            if (clazz.isAnnotationPresent(ClassAnnotation.class)) {
                System.out.println("Classe annotee : " + clazz.getName());

                // ses methodes annotees par UrlAnnotation
                for (Method method : clazz.getDeclaredMethods()) {
                    if (method.isAnnotationPresent(UrlAnnotation.class)) {
                        UrlAnnotation url = method.getAnnotation(UrlAnnotation.class);
                        System.out.println("    URL = " + url.value()
                                + "   ->   " + method.getName() + "()");
                    }
                }
                System.out.println();
            }
        }
    }

    /**
     * Liste toutes les classes d'un package a partir du dossier present
     * sur le classpath (ici WEB-INF/classes).
     */
    private static List<Class<?>> getClasses(String packageName) throws Exception {
        List<Class<?>> classes = new ArrayList<>();
        String path = packageName.replace('.', '/');

        URL resource = Thread.currentThread().getContextClassLoader().getResource(path);
        if (resource == null) {
            System.out.println("Package introuvable sur le classpath : " + packageName);
            return classes;
        }

        File directory = new File(resource.toURI());
        File[] files = directory.listFiles((dir, name) -> name.endsWith(".class"));
        if (files == null) {
            return classes;
        }

        for (File file : files) {
            String simpleName = file.getName().substring(0, file.getName().length() - ".class".length());
            classes.add(Class.forName(packageName + "." + simpleName));
        }
        return classes;
    }
}
