package model;

public class Persona {

    private String nombre;
    private String carrera;
    private String universidad;
    private String githubUrl;

    public Persona(String nombre, String carrera, String universidad, String githubUrl) {
        this.nombre = nombre;
        this.carrera = carrera;
        this.universidad = universidad;
        this.githubUrl = githubUrl;
    }

    public String generarPresentacion() {
        return "Hola,\n\n" +
                "Mi nombre es " + nombre + ".\n" +
                "Soy estudiante de " + carrera + " en la universidad " + universidad + ".\n\n" +
                "Repositorio del proyecto:\n" +
                githubUrl + "\n\n" +
                "Saludos.";
    }
}
