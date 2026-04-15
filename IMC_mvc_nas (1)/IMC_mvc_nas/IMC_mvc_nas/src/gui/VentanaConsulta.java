public void actualizarDatos() {
    PersonaDTO p = miCoordinador.getPersona();
    if (p != null) {
        lblNom.setText("Nombre: " + p.getNombre());
        lblIMC.setText("IMC: " + String.format("%.2f", p.getImc()));
        lblEst.setText("Estado: " + p.getClasificacion());
    } else {
        JOptionPane.showMessageDialog(null, "No hay datos registrados.");
    }
}