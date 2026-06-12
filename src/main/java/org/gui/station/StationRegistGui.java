package org.gui.station;

import org.controller.StationRegist;
import org.entity.Station;
import org.gui.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class StationRegistGui {
    private JFrame frame = new JFrame("快递站注册");
    private JPanel panelNorth = new JPanel();
    private JPanel panelCenter = new JPanel();

    private JLabel label = new JLabel("快递站注册");
    //输入患者信息
    private JLabel pNameLabel = new JLabel("快递站名字：");
    private JTextField pName = new JTextField(8);
    private JLabel pPhoneLabel = new JLabel("联系电话：");
    private JTextField pPhone = new JTextField(11);
    private JLabel paddresslable = new JLabel("快递站地址：");
    private JTextField paddress = new JTextField(50);
    private JLabel pPwdLabel = new JLabel("密码：");
    private JPasswordField pPwd = new JPasswordField(12);
    private JLabel pYesPwdLabel = new JLabel("确认密码：");
    private JPasswordField pYesPwd = new JPasswordField(12);

    private JButton yesBtn = new JButton("确定注册");
    //字体定义
    private Font fontMid = new Font("华文楷体",Font.PLAIN,24);

    public StationRegistGui(){
        frame.setLayout(new BorderLayout());
        panelCenter.setLayout(new GridLayout(9,2));
        //设置字体、颜色
        label.setFont(new Font("华文琥珀",Font.PLAIN,36));
        label.setForeground(new Color(220, 118, 51));
        yesBtn.setFont(fontMid);
        pNameLabel.setFont(fontMid);
        pName.setFont(fontMid);
        pPhoneLabel.setFont(fontMid);
        pPhone.setFont(fontMid);
        pPwdLabel.setFont(fontMid);
        pPwd.setFont(fontMid);
        pYesPwdLabel.setFont(fontMid);
        pYesPwd.setFont(fontMid);
        paddresslable.setFont(fontMid);
        paddress.setFont(fontMid);
        //添加模块
        frame.add(panelNorth,BorderLayout.NORTH);
        frame.add(panelCenter,BorderLayout.CENTER);
        frame.add(yesBtn,BorderLayout.SOUTH);
        panelNorth.add(label);
        panelCenter.add(pNameLabel);
        panelCenter.add(pName);
        panelCenter.add(pPhoneLabel);
        panelCenter.add(pPhone);
        panelCenter.add(paddresslable);
        panelCenter.add(paddress);
        panelCenter.add(pPwdLabel);
        panelCenter.add(pPwd);
        panelCenter.add(pYesPwdLabel);
        panelCenter.add(pYesPwd);

        //确定注册按钮监听器
        class YesBtn implements ActionListener {
            public void actionPerformed(ActionEvent e) {
                Station station=new Station();
                station.setpName(pName.getText());
                station.setpPhone(pPhone.getText());
                station.setPaddress(paddress.getText());
                String stationpwd = String.valueOf(pPwd.getPassword());
                String yesPwd = String.valueOf(pYesPwd.getPassword());
                if(station != null && stationpwd.length() != 0 && yesPwd.length() != 0) {
                    if(stationpwd.equals(yesPwd)) {
                        station.setpPwd(yesPwd);
                        StationRegist sr=new StationRegist();
                        System.out.println("ergtjfvdwd:"+station.getpPhone());
                        String selPno = sr.selStation(station.getpPhone());
                        System.out.println(selPno);
                        if(selPno==null) {
                            if(sr.addStation(station)) {
                                JOptionPane.showMessageDialog(frame,station.getpName() + "，欢迎您！\n您已注册成功！您的快递站编号为：" + sr.selStation(station.getpPhone()) + "！\n请登录 ","注册成功提示",JOptionPane.PLAIN_MESSAGE);
                                loginGui.frame.setVisible(true);
                                frame.setVisible(false);
                            }else {
                                JOptionPane.showMessageDialog(frame, "注册失败！信息可能有误！请重试！","注册失败提示",JOptionPane.ERROR_MESSAGE);
                            }
                        }else {
                            JOptionPane.showMessageDialog(frame, "您的手机号已注册！\n您的手机号为：" + station.getpPhone() ,"已注册提示",JOptionPane.ERROR_MESSAGE);
                        }
                    }else {
                        JOptionPane.showMessageDialog(frame, "您两次输入的密码不一致！请重新输入！","密码不一致提示",JOptionPane.ERROR_MESSAGE);
                        pPwd.setText(null);
                        pYesPwd.setText(null);
                    }
                }else {
                    JOptionPane.showMessageDialog(frame, "请输入您的注册信息！","输入错误提示",JOptionPane.ERROR_MESSAGE);
                }
            }
        }

        YesBtn yes = new YesBtn();
        yesBtn.addActionListener(yes);

        frame.setSize(400, 500);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
    }

}
