package app;

import model.Persona;
import service.CorreoService;

public class Main {

    public static void main(String[] args) {

        Persona persona = new Persona(
                "Juan Oicata ",
                "Ingeniería de Sistemas",
                "Universidad Central",
                "https://github.com/JuanOicata/Correo-presentaci-n.git"
        );

        CorreoService correoService = new CorreoService();

        correoService.enviarCorreo(
                "jeotoicata@gmail.com",
                "Presentación personal – Proyecto Java",
                persona.generarPresentacion()
        );
    }
}
