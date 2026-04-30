/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exament1;

/**
 *
 * @author UCC20335
 */
public class Trabajador {
    private int id;
    private String nombre;
    private String tipoDocumento;
    private String numeroDocumento;
    private String regimen; 
    private String pension;
    private double sueldo;
    private boolean tieneHijos;
    private boolean trabajaNoche;

    public Trabajador(int id, String nombre, String tipoDocumento, String numeroDocumento,
                      String regimen, String pension, double sueldo,
                      boolean tieneHijos, boolean trabajaNoche) {

        this.id = id;
        this.nombre = nombre;
        this.tipoDocumento = tipoDocumento;
        this.numeroDocumento = numeroDocumento;
        this.regimen = regimen;
        this.pension = pension;
        this.sueldo = sueldo;
        this.tieneHijos = tieneHijos;
        this.trabajaNoche = trabajaNoche;

        validarDocumento();
    }

    private void validarDocumento() {
        if (tipoDocumento.equalsIgnoreCase("DNI") && numeroDocumento.length() != 8) {
            throw new IllegalArgumentException("DNI debe tener 8 dígitos");
        }
        if (tipoDocumento.equalsIgnoreCase("CE") && numeroDocumento.length() != 11) {
            throw new IllegalArgumentException("CE debe tener 11 dígitos");
        }
    }

    public double calcularPension() {
        switch (pension.toUpperCase()) {
            case "INTEGRA": return sueldo * 0.121;
            case "PRIMA": return sueldo * 0.125;
            case "HABITAT": return sueldo * 0.127;
            case "ONP": return sueldo * 0.13;
            default: throw new IllegalArgumentException("Tipo de pensión inválido");
        }
    }

    // 🎁 Bonos con lógica correcta
    public double calcularBonos() {
        double bono = 0;

        // SOLO régimen 728 recibe beneficios
        if (regimen.equalsIgnoreCase("728")) {
            if (tieneHijos) bono += 100;      // asignación familiar
            if (trabajaNoche) bono += 150;    // bono nocturno
        }

        return bono;
    }

    // 🧮 Sueldo final inteligente
    public double calcularSueldoFinal() {
        return sueldo - calcularPension() + calcularBonos();
    }

    @Override
    public String toString() {
        return "ID: " + id +
               " | Nombre: " + nombre +
               " | Documento: " + numeroDocumento +
               " | Regimen: " + regimen +
               " | Pension: " + pension +
               " | Sueldo Final: " + calcularSueldoFinal();
    }
}
    