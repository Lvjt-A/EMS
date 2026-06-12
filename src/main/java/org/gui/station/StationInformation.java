package org.gui.station;

import org.entity.Station;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JButton;

import java.awt.event.ActionListener;
import java.awt.Color;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;

public class StationInformation extends JFrame{
    private boolean state = true;

    public StationInformation(Station station, JFrame main) {
        getContentPane().setLayout(null);
        getContentPane().setBackground(new Color(88, 93, 103));

        JLabel label = new JLabel("名称：");
        label.setForeground(Color.WHITE);
        label.setBounds(28, 12, 67, 15);
        getContentPane().add(label);

        JLabel label_1 = new JLabel("ID:");
        label_1.setForeground(Color.WHITE);
        label_1.setBounds(28, 39, 67, 15);
        getContentPane().add(label_1);

        JLabel label_3 = new JLabel("地址：");
        label_3.setForeground(Color.WHITE);
        label_3.setBounds(28, 66, 67, 15);
        getContentPane().add(label_3);

        JLabel lblName = new JLabel(station.getpName());
        lblName.setForeground(Color.WHITE);
        lblName.setBounds(96, 12, 120, 15);
        getContentPane().add(lblName);

        JLabel lblPosition = new JLabel(station.getpId());
        lblPosition.setForeground(Color.WHITE);
        lblPosition.setBounds(96, 39, 120, 15);
        getContentPane().add(lblPosition);

        JLabel lblUser = new JLabel(station.getaddress());
        lblUser.setForeground(Color.WHITE);
        lblUser.setBounds(96, 66, 120, 15);
        getContentPane().add(lblUser);

        JButton button = new JButton("\u4FEE\u6539\u5BC6\u7801");
        button.addActionListener(new ActionListener() {
            @SuppressWarnings("unused")
            public void actionPerformed(ActionEvent arg0) {
                dispose();
                UpdatePasswordFrame upframe = new UpdatePasswordFrame(station,main);
            }
        });
        button.setBounds(8, 93, 87, 23);
        getContentPane().add(button);

        JButton button_1 = new JButton("\u8FD4\u56DE");
        button_1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {
                dispose();
                setMouseState(true);
            }
        });
        button_1.setBounds(96, 93, 87, 23);
        getContentPane().add(button_1);

        // frame
        this.setUndecorated(true);
//		this.setSize(200, 130);
        this.setBounds(new Rectangle(main.getX()+550, main.getY()+60,200, 130));
        this.setVisible(true);
        this.setResizable(false);
    }

    public void setMouseState(boolean b) {
        this.state = b;
    }

    public boolean getMouseState() {
        return this.state;
    }
}
