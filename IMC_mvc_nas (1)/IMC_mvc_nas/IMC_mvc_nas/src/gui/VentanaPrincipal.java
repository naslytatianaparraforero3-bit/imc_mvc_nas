package gui;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import controller.Coordinador;

public class VentanaPrincipal extends JFrame implements ActionListener {
	private Coordinador miCoordinador;
	private JButton btnReg, btnCon, btnAce;

	public VentanaPrincipal() {
		setSize(400, 350);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLayout(null);
		setLocationRelativeTo(null);
		setResizable(false);

		JLabel lblT = new JLabel("MENÚ PRINCIPAL", SwingConstants.CENTER);
		lblT.setFont(new Font("Arial", Font.BOLD, 20));
		lblT.setBounds(50, 30, 300, 40);
		add(lblT);

		btnReg = new JButton("Registrar Persona"); btnReg.setBounds(100, 100, 200, 40); btnReg.addActionListener(this); add(btnReg);
		btnCon = new JButton("Consultar Resultados"); btnCon.setBounds(100, 160, 200, 40); btnCon.addActionListener(this); add(btnCon);
		btnAce = new JButton("Acerca De"); btnAce.setBounds(100, 220, 200, 40); btnAce.addActionListener(this); add(btnAce);
	}

	public void setCoordinador(Coordinador miCoordinador) { this.miCoordinador = miCoordinador; }

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnReg) miCoordinador.mostrarVentanaRegistro();
		if (e.getSource() == btnCon) miCoordinador.mostrarVentanaConsulta();
		if (e.getSource() == btnAce) miCoordinador.mostrarAcercaDe();
	}
}