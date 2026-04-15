package gui;

import javax.swing.*;
import controller.Coordinador;

public class AcercaDe extends JDialog {
	private Coordinador miCoordinador;

	public AcercaDe() {
		setSize(300, 200);
		setTitle("Acerca De");
		setLayout(null);
		setModal(true);
		setLocationRelativeTo(null);
		JLabel lbl = new JLabel("Desarrollado por: Nasly Parra, Aprendiz ADSO", SwingConstants.CENTER);
		lbl.setBounds(20, 50, 250, 30);
		add(lbl);
		JButton btn = new JButton("OK");
		btn.setBounds(100, 110, 80, 30);
		btn.addActionListener(e -> dispose());
		add(btn);
	}

	
	public void setCoordinador(Coordinador miCoordinador) {
		this.miCoordinador = miCoordinador;
	}
}