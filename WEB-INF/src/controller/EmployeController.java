package controller;

import src.UrlAnnotation;

/**
 * Controller d'exemple : chaque methode est associee a une URL
 * grace a l'annotation src.UrlAnnotation (fournie par monprojet.jar).
 */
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
