package Classes;

import java.awt.Color;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

public class Telas extends JFrame {
JMenuBar J1 = new JMenuBar();
JMenu j2 = new JMenu("Opções");
JMenuItem j5 = new JMenuItem("Teste3");
	
	
public Telas() {
	setVisible(true);
	setSize(500, 250);
	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	getContentPane().setBackground(new Color(45, 55, 72));
	add(J1);
    setJMenuBar(J1);
    
	J1.add(j2);
	j2.add(j5);
	
	 
}
	
	


}
