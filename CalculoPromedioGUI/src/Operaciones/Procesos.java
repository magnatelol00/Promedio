package Operaciones;

import java.util.HashMap;

public class Procesos {

    HashMap<String, Persona> mapaPersonas;

    public Procesos() {
        mapaPersonas = new HashMap<String, Persona>();
    }

    public double calcularPromedio(Persona est) {
        double prom = (est.getNota1() + est.getNota2() + est.getNota3()) / 3;
        return prom;
    }

    public String calcularDefinitiva(double promedio) {
        if (promedio >= 3.5) {
            return "GANA";
        } else {
            return "PIERDE";
        }
    }

    public boolean validar(double n1, double n2, double n3) {
        return (n1 >= 0 && n1 <= 5 && n2 >= 0 && n2 <= 5 && n3 >= 0 && n3 <= 5);
    }

    public String registrarPersona(Persona persona) {
        if (!mapaPersonas.containsKey(persona.getDocumento())) {
            mapaPersonas.put(persona.getDocumento(), persona);
            return "ok";
        } else {
            return "Persona ya registrada";
        }
    }

    public Persona consultarPersona(String documento) {
        if (mapaPersonas.containsKey(documento)) {
            return mapaPersonas.get(documento);
        }
        return null;
    }

    public String eliminarPersona(String documento) {
        if (mapaPersonas.containsKey(documento)) {
            mapaPersonas.remove(documento);
            return "ok";
        }
        return "Persona no encontrada";
    }

    public String actualizarPersona(Persona persona) {
        if (mapaPersonas.containsKey(persona.getDocumento())) {
            mapaPersonas.put(persona.getDocumento(), persona);
            return "ok";
        }
        return "Persona no encontrada";
    }

    public String imprimirLista() {
        String msj = "DATOS PERSONAS\n";
        for (Persona persona : mapaPersonas.values()) {
            msj += "Nombre: " + persona.getNombre() + ", Documento: " + persona.getDocumento() + "\n";
            msj += "Nota1: " + persona.getNota1() + ", Nota2: " + persona.getNota2() + ", ";
            msj += "Nota3: " + persona.getNota3() + ", Promedio: " + persona.getPromedio() + "\n\n";
        }
        System.out.println(msj);
        return msj;
    }
   
  }