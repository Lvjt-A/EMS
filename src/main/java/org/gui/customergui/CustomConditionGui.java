package org.gui.customergui;

import org.controller.Customer.CustomQueryOrder;
import org.controller.Customer.getCustomInfo;
import org.gui.BackgroungPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.URL;

public class CustomConditionGui extends JPanel {
    URL imageUrl = getClass().getResource("/image/customer/快递状态.png");
    BackgroungPanel backgroundPanel = new BackgroungPanel(imageUrl);
    public CustomConditionGui(JFrame m,JPanel jp,String id,String phone,String cname){
        //JPanel nowpanel=this;
        JFrame main=m;
        CustomConditionGui nowpanel=this;
        JPanel lastui=jp;
        JLabel lblHello = new JLabel(cname);
        lblHello.setForeground(Color.WHITE);
        lblHello.setFont(new Font("华文楷体",Font.PLAIN,15));
        lblHello.setBounds(652, 12, 100, 15);
        backgroundPanel.add(lblHello);

        JButton button = new JButton("");
        button.setBounds(13, -9, 63, 63);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setOpaque(false);
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                /*main.remove(nowpanel);
                main.getContentPane().add(lastui);
                main.revalidate();
                main.repaint();
                main.setVisible(true);*/
                main.getContentPane().removeAll();  // 清空所有组件
                main.remove(nowpanel);
                main.getContentPane().add(lastui);
                main.invalidate();
                main.repaint();
                main.setVisible(true);
            }
        });
        backgroundPanel.add(button);

        getCustomInfo getcusinfo=new getCustomInfo(id);
        int toget=getcusinfo.getToget();
        int transpoting=getcusinfo.getTransporting();
        int finished=getcusinfo.getFinished();

        JLabel togetlabel=new JLabel(String.valueOf(toget));
        togetlabel.setFont(new Font("华文楷体",Font.PLAIN,35));
        togetlabel.setBounds(100,300,40,40);
        backgroundPanel.add(togetlabel);
        JLabel transportinglabel=new JLabel(String.valueOf(transpoting));
        transportinglabel.setFont(new Font("华文楷体",Font.PLAIN,35));
        transportinglabel.setBounds(350,300,40,40);
        backgroundPanel.add(transportinglabel);
        JLabel finishedlabel=new JLabel(String.valueOf(finished));
        finishedlabel.setFont(new Font("华文楷体",Font.PLAIN,35));
        finishedlabel.setBounds(600,300,40,40);
        backgroundPanel.add(finishedlabel);

        JButton togetbutton=new JButton();
        togetbutton.setBounds(80,160,125,125);
        togetbutton.setOpaque(false);          // 禁用背景填充
        togetbutton.setContentAreaFilled(false);// 禁用内容区域绘制
        togetbutton.setBorderPainted(false);
        togetbutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("待取件");
                main.remove(nowpanel);
                new CustomReciveGui(main,backgroundPanel,id,phone,cname);
                main.invalidate();
                main.repaint();
                main.setVisible(true);
            }
        });
        backgroundPanel.add(togetbutton);

        JButton transportingbutton=new JButton();
        transportingbutton.setBounds(300,160,125,125);
        transportingbutton.setOpaque(false);          // 禁用背景填充
        transportingbutton.setContentAreaFilled(false);// 禁用内容区域绘制
        transportingbutton.setBorderPainted(false);
        transportingbutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("运输中");
                main.remove(nowpanel);
                new CustomTransportingGui(main,backgroundPanel,id,phone,cname);
                main.invalidate();
                main.repaint();
                main.setVisible(true);
            }
        });
        backgroundPanel.add(transportingbutton);

        JButton finishedbutton=new JButton();
        finishedbutton.setBounds(550,160,125,125);
        finishedbutton.setOpaque(false);          // 禁用背景填充
        finishedbutton.setContentAreaFilled(false);// 禁用内容区域绘制
        finishedbutton.setBorderPainted(false);
        finishedbutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("已完成");
                main.remove(nowpanel);
                new CustomFinishedGui(main,backgroundPanel,id,phone,cname);
                main.invalidate();
                main.repaint();
                main.setVisible(true);
            }
        });
        backgroundPanel.add(finishedbutton);



        backgroundPanel.setLayout(new BorderLayout());
        main.setContentPane(backgroundPanel);
    }
}
