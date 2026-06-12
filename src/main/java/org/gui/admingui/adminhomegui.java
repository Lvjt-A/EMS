package org.gui.admingui;

import org.controller.Customer.getCustomInfo;
import org.gui.BackgroungPanel;
import org.gui.customergui.CustomQueryOrderGui;
import org.gui.customergui.customerhomeGui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.lang.module.FindException;
import java.net.URL;

public class adminhomegui extends JPanel {
    public adminhomegui(JFrame m,String id){
        JFrame main=m;
        JPanel nowpanel=this;

        URL imageUrl = getClass().getResource("/image/admin/管理员主界面.png");
        BackgroungPanel backgroundPanel = new BackgroungPanel(imageUrl);
        main.setLayout(null);

        JButton backbutton=new JButton();
        backbutton.setBounds(13,0,75,50);
        backbutton.setOpaque(false);          // 禁用背景填充
        backbutton.setContentAreaFilled(false);// 禁用内容区域绘制
        backbutton.setBorderPainted(false);
        backbutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
                main.dispose();
            }
        });
        backgroundPanel.add(backbutton);

        JButton createbutton=new JButton();
        createbutton.setBounds(170,220,160,120);
        createbutton.setOpaque(false);
        createbutton.setContentAreaFilled(false);// 禁用内容区域绘制
        createbutton.setBorderPainted(false);
        createbutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("新建用户");
                main.remove(nowpanel);
                new CreateNewCustomGui(main,backgroundPanel,id);
                main.invalidate();
                main.repaint();
                main.setVisible(true);
            }
        });
        backgroundPanel.add(createbutton);

        JButton managebutton=new JButton();
        managebutton.setBounds(420,220,160,120);
        managebutton.setOpaque(false);
        managebutton.setContentAreaFilled(false);// 禁用内容区域绘制
        managebutton.setBorderPainted(false);
        managebutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("管理用户");
                main.remove(nowpanel);
                new ManageCustomerGui(main,backgroundPanel,id);
                main.invalidate();
                main.repaint();
                main.setVisible(true);
            }
        });
        backgroundPanel.add(managebutton);




        backgroundPanel.setLayout(new BorderLayout());
        main.setContentPane(backgroundPanel);
    }
}
