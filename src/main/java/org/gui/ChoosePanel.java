package org.gui;

import org.gui.customergui.CustomQueryOrderGui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

@SuppressWarnings("serial")
public class ChoosePanel extends JPanel {
	private JRadioButton userRadioButton;
	private JRadioButton courierStationRadioButton;
	private JRadioButton adminRadioButton;
	private ButtonGroup roleGroup;
	private JButton submitButton;
	int Type=0;
	/**
	 * Create the panel.
	 */
	public ChoosePanel(JFrame main) {
		this.setLayout(null);
		this.setSize(750, 600);
		JPanel choose = this;

		JButton button = new JButton("查询订单");
		button.setFont(new Font("华文楷体",Font.PLAIN,30));
		button.setPreferredSize(new Dimension(120, 40));
		button.setBounds(250, 200, 200, 60);
		button.setContentAreaFilled(false);
		button.setBorderPainted(false);

		button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				main.remove(choose);
				new QueryOrderGui(main,choose);
				//CustomQueryOrderGui cusquery=new CustomQueryOrderGui(main,choose,"","");
				//main.getContentPane().add(cusquery);
				main.invalidate();
				main.repaint();
				main.setVisible(true);
			}
		});
		add(button);

		JButton button_1 = new JButton("登   录");
		button_1.setFont(new Font("华文楷体",Font.PLAIN,30));
		button_1.setPreferredSize(new Dimension(120, 40));
		button_1.setBounds(250, 300, 200, 60);
		button_1.setContentAreaFilled(false);
		button_1.setBorderPainted(false);


		JPanel rolePanel = new JPanel() {
			@Override
			protected void paintComponent(Graphics g) {
				super.paintComponent(g);
				g.setColor(new Color(255, 255, 255, 150)); // 半透明白色蒙层
				g.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
			}
		};
		rolePanel.setOpaque(false);
		rolePanel.setLayout(new BoxLayout(rolePanel, BoxLayout.Y_AXIS));
		rolePanel.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));
		rolePanel.setBounds(150, 350, 400, 180);

		// 标题标签
		JLabel titleLabel = new JLabel("请选择您的角色：");
		titleLabel.setFont(new Font("华文楷体", Font.BOLD, 22));
		titleLabel.setForeground(new Color(0x333333)); // 深灰色文字
		titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

		// 水平排列的单选按钮面板
		JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 10));
		radioPanel.setOpaque(false);

		// 单选按钮样式统一设置
		Font radioFont = new Font("华文楷体", Font.PLAIN, 18);
		userRadioButton = new JRadioButton("用户");
		userRadioButton.setFont(radioFont);
		courierStationRadioButton = new JRadioButton("快递站");
		courierStationRadioButton.setFont(radioFont);
		adminRadioButton = new JRadioButton("管理员");
		adminRadioButton.setFont(radioFont);
		submitButton = new JButton("提交");
		submitButton.setFont(radioFont);

		ButtonGroup roleGroup = new ButtonGroup();  // 新增按钮组
		roleGroup.add(userRadioButton);             // 将单选按钮加入组
		roleGroup.add(courierStationRadioButton);
		roleGroup.add(adminRadioButton);

		// 添加单选按钮到水平面板
		radioPanel.add(userRadioButton);
		radioPanel.add(courierStationRadioButton);
		radioPanel.add(adminRadioButton);
		radioPanel.add(submitButton);
		//radioPanel.add(roleGroup);

		// 组装角色选择面板
		rolePanel.add(titleLabel);
		rolePanel.add(Box.createVerticalStrut(15));
		rolePanel.add(radioPanel);
		rolePanel.add(Box.createVerticalStrut(10));

		//final int Type=0;
		// 添加事件监听器
		submitButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if (userRadioButton.isSelected()) {
					Type=3;
				} else if (courierStationRadioButton.isSelected()) {
					Type=2;
				} else if (adminRadioButton.isSelected()) {
					Type=1;
				}
				//JOptionPane.showMessageDialog(null, "您选择的是：" + selectedRole);
			}
		});

		add(rolePanel);


		button_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				main.remove(choose);
				loginGui login = new loginGui(main,choose,Type);
				main.getContentPane().add(login);
				main.invalidate();
				main.repaint();
				main.setVisible(true);
			}
		});
		add(button_1);
	}

	public void paintComponent(Graphics g) {
		int x = 0, y = 0;
		ImageIcon icon = new ImageIcon(getClass().getResource("/image/快递管理系统.png"));
		g.drawImage(icon.getImage(), x, y, getSize().width, getSize().height, this);
	}

}
