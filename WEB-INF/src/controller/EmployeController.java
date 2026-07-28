package controller;

import src.ClassAnnotation;
import src.UrlAnnotation;

/**
 * Controller d'exemple.
 * @ClassAnnotation => marque la classe pour qu'elle soit detectee au scan.
 * @UrlAnnotation   => associe une URL a chaque methode.
 */
@ClassAnnotation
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
