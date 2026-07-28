

/**
 * Controller de test place directement dans le package "src".
 * @Controller     : detecte au scan par le FrontServlet.
 * @UrlAnnotation  : associe une URL a la methode.
 * (Controller et UrlAnnotation sont dans le meme package "src" -> pas d'import.)
 */
@Controller("")
public class EmployeController {

    @UrlAnnotation("/employe/list")
    public String list() {
        return "Liste des employes";
    }

    @UrlAnnotation("/employe/insert")
    public String insert() {
        return "Formulaire d'insertion d'un employe";
    }
}
