if (e.getSource() == btnGuardar) {
    if (miCoordinador.validarDatos(txtNombre.getText(), txtEdad.getText(), txtPeso.getText(), txtEstatura.getText())) {

        PersonaDTO p = new PersonaDTO();
        p.setNombre(txtNombre.getText());
        p.setEdad(Integer.parseInt(txtEdad.getText()));
        p.setPeso(Double.parseDouble(txtPeso.getText()));
        p.setEstatura(Double.parseDouble(txtEstatura.getText()));

        miCoordinador.registrarPersona(p);
        
        JOptionPane.showMessageDialog(null, "Registro exitoso");
        miCoordinador.cerrarVentanaRegistro();
    }
}