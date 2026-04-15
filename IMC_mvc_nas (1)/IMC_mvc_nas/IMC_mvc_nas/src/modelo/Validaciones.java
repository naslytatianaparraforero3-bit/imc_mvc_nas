package modelo;

import javax.swing.JOptionPane;

public class Validaciones {
    public boolean validarDatos(String nombre, String edad, String peso, String estatura) {
        if (nombre.trim().isEmpty() || edad.trim().isEmpty() || peso.trim().isEmpty() || estatura.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Error: Todos los campos son obligatorios");
            return false;
        }
        try {
            int edadNum = Integer.parseInt(edad);
            double pesoNum = Double.parseDouble(peso);
            double estaturaNum = Double.parseDouble(estatura);
            if (edadNum <= 0 || edadNum > 120 || pesoNum <= 0 || estaturaNum <= 0) {
                JOptionPane.showMessageDialog(null, "Error: Ingrese valores coherentes");
                return false;
            }
            return true;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: Los campos numéricos deben contener solo números");
            return false;
        }
    }
}