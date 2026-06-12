package org.gui;

import javax.swing.*;

@SuppressWarnings("serial")
public class LoginFrame extends JFrame {

	/**
	 * Create the panel.
	 */
	public LoginFrame() {



		ChoosePanel choose = new ChoosePanel(this);
		this.add(choose);

		// frame
		this.setTitle("快递管理系统客户端");
		this.setSize(750, 600);
		this.setLocation(400, 100);
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		this.setVisible(true);
		this.setResizable(false);
	}
}
