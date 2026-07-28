import java.lang.reflect.Method;

import src.UrlAnnotation;
import controller.EmployeController;

/**
 * Point d'entree de test : scanne un controller par reflexion,
 * lit l'annotation src.UrlAnnotation sur chaque methode et affiche l'URL.
 */
public class Main {

    public static void main(String[] args) throws Exception {
        Class<?> clazz = EmployeController.class;

        System.out.println("Controller scanne : " + clazz.getName());
        System.out.println("-------------------------------------------");

        for (Method method : clazz.getDeclaredMethods()) {
            if (method.isAnnotationPresent(UrlAnnotation.class)) {
                UrlAnnotation url = method.getAnnotation(UrlAnnotation.class);
                System.out.println("URL = " + url.value()
                        + "   ->   methode : " + method.getName() + "()");
            }
        }
    }
}
