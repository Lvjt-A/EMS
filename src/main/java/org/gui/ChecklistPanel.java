/*package org.gui;

import VO.OrderVO;
import businesslogic.checklistbl.ChecklistController;
import businesslogic.listinbl.Receiverinbl;
import presentation.Business_hall_salesmanui.ChecklistImfo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

@SuppressWarnings("serial")
public class ChecklistPanel extends JPanel implements Runnable {
	private JTextField textField;
	private ChecklistController checklistController;
	private Receiverinbl receiverinbl;
	private boolean isValid = false;
	private OrderVO vo = null;

	@SuppressWarnings("static-access")
	public ChecklistPanel(JFrame m, JPanel bf) {
		JFrame main = m;
		JPanel lastui = bf;
		ChecklistPanel nowPanel = this;
		setSize(750, 600);
		setLayout(null);

		JButton button = new JButton("");
		button.setBounds(13, -9, 63, 63);
		button.setContentAreaFilled(false);
		button.setBorderPainted(false);
		ImageIcon image1 = new ImageIcon(getClass().getResource("/image/transparent_circle.png"));
		button.setIcon(image1);
		button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				main.remove(nowPanel);
				main.getContentPane().add(lastui);
				main.invalidate();
				main.repaint();
			}
		});
		button.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				button.setIcon(new ImageIcon(getClass().getResource("/image/mask_cirlce.png")));
			}
		});
		add(button);

		JButton button2 = new JButton("");
		button2.setBounds(528, 254, 84, 84);
		button2.setContentAreaFilled(false);
		button2.setBorderPainted(false);
		ImageIcon image2 = new ImageIcon(getClass().getResource("/image/transparent_circle.png"));
		Image temp = image2.getImage().getScaledInstance(button2.getWidth(),
				button2.getHeight(), image2.getImage().SCALE_DEFAULT);
		image2 = new ImageIcon(temp);
		button2.setIcon(image2);
		button2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String id = textField.getText();
				if (id.length() != 0) {
					receiverinbl = new Receiverinbl();
					isValid = receiverinbl.searchOrder(id);
				}
				if (isValid) {
					checklistController = new ChecklistController();
					vo = checklistController.getOrder(id);
					ChecklistImfo imfo = new ChecklistImfo(main, nowPanel);
					imfo.show(vo);
					main.remove(nowPanel);
					main.getContentPane().add(imfo);
					main.invalidate();
					main.repaint();

				} else {
					textField.setText("订单不存在");
					textField.setFont(new Font("微软雅黑", Font.PLAIN, 20));
					textField.setForeground(new Color(248, 179, 28, 200));
					Thread t = new Thread(nowPanel);
					t.start();
				}
			}
		});
		button2.setFont(new Font("微软雅黑", Font.PLAIN, 20));
		add(button2);

		textField = new JTextField("请输入订单号");
		textField.setFont(new Font("微软雅黑", Font.PLAIN, 20));
		textField.setForeground(new Color(255, 255, 255, 100));
		textField.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				textField.setText("");
				textField.setFont(new Font("微软雅黑", Font.PLAIN, 25));
				textField.setForeground(new Color(255, 255, 255, 200));
			}
		});
		textField.setOpaque(false);
		textField.setBorder(null);
		textField.setBounds(154, 267, 327, 55);
		textField.setCaretColor(new Color(248, 179, 28, 230));
		textField.addKeyListener(new KeyListener() {

			@Override
			public void keyTyped(KeyEvent e) {
				if (e.getKeyCode() == KeyEvent.VK_ENTER) {
					String id = textField.getText();
					if (id.length() != 0) {
						receiverinbl = new Receiverinbl();
						isValid = receiverinbl.searchOrder(id);
					}
					if (isValid) {
						checklistController = new ChecklistController();
						vo = checklistController.getOrder(id);
						ChecklistImfo imfo = new ChecklistImfo(main, nowPanel);
						imfo.show(vo);
						main.remove(nowPanel);
						main.getContentPane().add(imfo);
						main.invalidate();
						main.repaint();

					} else {
						textField.setText("订单不存在");
						textField.setFont(new Font("微软雅黑", Font.PLAIN, 20));
						textField.setForeground(new Color(248, 179, 28, 200));
						Thread t = new Thread(nowPanel);
						t.start();
					}
				}
			}

			@Override
			public void keyReleased(KeyEvent e) {
				// TODO Auto-generated method stub

			}

			@Override
			public void keyPressed(KeyEvent e) {
				// TODO Auto-generated method stub

			}
		});
		textField.setColumns(10);
		this.add(textField);

	}

	@Override
	public void run() {
		try {
			Thread.sleep(1150);
			textField.setText("");
			textField.setForeground(new Color(255, 255, 255, 220));
			textField.setFont(new Font("微软雅黑", Font.PLAIN, 28));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	protected void paintComponent(Graphics g) {
		ImageIcon icon = new ImageIcon(getClass().getResource("/image/searchOrderMain.png"));
		g.drawImage(icon.getImage(), 0, 0, getSize().width, getSize().height,
				this);
	}
}
*/

