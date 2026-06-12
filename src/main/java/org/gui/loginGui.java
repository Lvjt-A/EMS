package org.gui;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;

import org.controller.login;
import org.entity.Station;
import org.gui.admingui.adminhomegui;
import org.gui.customergui.CutomerRegistGui;
import org.gui.customergui.customerhomeGui;
import org.gui.station.StationRegistGui;
import org.gui.station.stationhomeGui;
//登录界面

public class loginGui extends JPanel {
    public static JFrame frame=new JFrame();

    private JPanel panelSouth = new JPanel();
    private JLabel label;
    private JLabel noLabel;
    private JTextField no = new JTextField(8);
    private JLabel pwdLabel = new JLabel("密码：");
    private JPasswordField pwd = new JPasswordField(12);
    private JButton login = new JButton("登录");
    private JButton regist = new JButton("注册");
    //private JButton regist1=new JButton("注册");
    private Font fontMid = new Font("华文楷体",Font.PLAIN,24);
    login loginMsg = new login();
    private JPanel Login=this;


    public loginGui(JFrame main,JPanel jp,int Type) {
        JPanel nowpanel=this;
        JPanel lastui=jp;
        label = new JLabel("登录");
        URL imageUrl = getClass().getResource("/image/快递管理系统-null.png");
        BackgroungPanel backgroundPanel = new BackgroungPanel(imageUrl);
        backgroundPanel.setLayout(null); // 使用绝对布局

        String accounttitle=null;

        if(Type==3) {
            //noLabel = new JLabel("用户账号(手机号)：");
            accounttitle="用户账号(手机号):";
        }else if(Type==2) {
            //noLabel = new JLabel("快递站账号(手机号)：");
            accounttitle="快递站(手机号):";
        }else if(Type==1) {
            //noLabel = new JLabel("管理员账号(手机号)：");
            accounttitle="管理员(手机号):";
        }
        if(Type==3||Type==2) {
            panelSouth.add(regist);
        }


        JLabel titleLabel = new JLabel("快递管理系统");
        titleLabel.setFont(new Font("华文楷体", Font.BOLD, 28));
        titleLabel.setForeground(Color.BLACK);
        titleLabel.setBounds(275, 40, 200, 60);
        backgroundPanel.add(titleLabel);

        JLabel userLabel = new JLabel(accounttitle);
        userLabel.setForeground(Color.BLACK);
        userLabel.setBounds(150, 180, 250, 50);
        userLabel.setFont(new Font("华文楷体",Font.PLAIN,23));
        backgroundPanel.add(userLabel);

        //JTextField userField = new JTextField();
        no.setBounds(350, 180, 300, 50);
        no.setFont(new Font("华文楷体",Font.PLAIN,23));
        //no.setBackground(new Color(255, 255, 255, 150)); // RGBA格式，最后参数为透明度(0-255)
        //no.setCaretColor(new Color(255,255,255,150));
        //no.setOpaque(false); // 使组件背景透明
       // no.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // 设置透明边框
        backgroundPanel.add(no);

        JLabel passLabel = new JLabel("密码：");
        passLabel.setForeground(Color.BLACK);
        passLabel.setBounds(150, 260, 250, 50);
        passLabel.setFont(new Font("华文楷体",Font.PLAIN,23));
        backgroundPanel.add(passLabel);

        //JPasswordField passField = new JPasswordField();
        pwd.setBounds(350, 260, 300, 50);
        pwd.setFont(new Font("华文楷体",Font.PLAIN,23));
        backgroundPanel.add(pwd);

        //JButton loginBtn = new JButton("登录");
        login.setBounds(250, 360, 150, 50);
        login.setFont(new Font("华文楷体", Font.BOLD, 20));
        login.setBackground(new Color(220, 90, 51)); // 调整按钮颜色
        login.setForeground(Color.WHITE);
        backgroundPanel.add(login);


        //JButton registerBtn = new JButton("注册");
        regist.setBounds(400, 360, 150, 50);
        regist.setFont(new Font("华文楷体", Font.BOLD, 20));
        regist.setBackground(new Color(220, 90, 51)); // 调整按钮颜色
        regist.setForeground(Color.WHITE);
        if(Type==2||Type==3)
            backgroundPanel.add(regist);



        frame.setContentPane(backgroundPanel);
        main.setContentPane(backgroundPanel);

        class LoginButton implements ActionListener {
            public void actionPerformed(ActionEvent e) {
                //获取用户编号、密码
                String userNo = no.getText();
                String userPwd = String.valueOf(pwd.getPassword());

                if(userNo.equals("") || userNo.length()==0 || userNo.indexOf(" ")!=-1) {
                    loginMsg.setPhone("error");
                } else {
                    loginMsg.setPhone(userNo);
                }

                if(userPwd.equals("") || userPwd.length()==0 || userPwd.indexOf(" ")!=-1) {
                    loginMsg.setUserPwd("error");
                } else {
                    loginMsg.setUserPwd(userPwd);
                }
                //判断是否登录成功
                if(Type==3) {
                    try {
                        loginMsg.setType(3);
                        if (loginMsg.selectPatient()) {
                            JOptionPane.showMessageDialog(main, "登录成功！", "登陆提示", JOptionPane.PLAIN_MESSAGE);
                            //new PatientSelDoctorGui(loginMsg.getUserName(), loginMsg.getUserNo());
                            //new customerhomeGui(userNo);
                            main.remove(Login);
                            customerhomeGui cuhomegui=new customerhomeGui(main,userNo,loginMsg.getUserId());
                            //main.getContentPane().add(cuhomegui);
                            main.invalidate();
                            main.repaint();
                            main.setVisible(true);
                            //frame.setVisible(false);
                        } else {
                            JOptionPane.showMessageDialog(main, "登录失败！请重试！", "登陆提示", JOptionPane.ERROR_MESSAGE);
                        }
                    }catch (SQLException se){
                        se.printStackTrace();
                    }
                }else if(Type==2) {
                    loginMsg.setType(2);
                    if(loginMsg.selectStation()) {
                        JOptionPane.showMessageDialog(main, "登录成功！","登陆提示",JOptionPane.PLAIN_MESSAGE);
                        /*if(loginMsg.selectStation().equals("1")) {
                            new DoctorClinicalGui(loginMsg.getUserName(),loginMsg.getUserNo());
                        }else {
                            new DoctorAuxiliaryGui(loginMsg.getUserName(),loginMsg.getUserNo());
                        }*/

                        //frame.setVisible(false);
                        Station station=new Station();
                        station.setPaddress(loginMsg.getAddress());
                        station.setpName(loginMsg.getName());
                        station.setpPhone(loginMsg.getphone());
                        station.setpPwd(loginMsg.getUserPwd());
                        station.setpId(loginMsg.getpId());
                        stationhomeGui stahome=new stationhomeGui(station);
                    }else {
                        JOptionPane.showMessageDialog(main, "登录失败！请重试！","登陆提示",JOptionPane.ERROR_MESSAGE);
                    }
                }else if(Type==1) {
                    loginMsg.setType(1);
                    if(loginMsg.selectAdmin()) {
                        JOptionPane.showMessageDialog(main, "登录成功！", "登陆提示", JOptionPane.PLAIN_MESSAGE);
                        main.remove(Login);
                        new adminhomegui(main,userNo);
                        main.invalidate();
                        main.repaint();
                        main.setVisible(true);
                    }else {
                        JOptionPane.showMessageDialog(frame, "登录失败！请重试！","登陆提示",JOptionPane.ERROR_MESSAGE);
                    }
                }
            }

        }

        //注册按钮监听器
        class RegistButton1 implements ActionListener {
            public void actionPerformed(ActionEvent e) {
                if(Type==3)
                    new CutomerRegistGui();
                else if(Type==2)
                    new StationRegistGui();
            }
        }

        LoginButton loginButton = new LoginButton();
        login.addActionListener(loginButton);

        RegistButton1 registButton1 = new RegistButton1();
        regist.addActionListener(registButton1);

        JButton backbutton=new JButton("返回");
        backbutton.setBounds(10, 10, 80, 50);
        backbutton.setFont(new Font("华文楷体", Font.BOLD, 15));
        backbutton.setBackground(new Color(220, 90, 51)); // 调整按钮颜色
        backbutton.setForeground(Color.WHITE);
        backbutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("返回");
                main.getContentPane().removeAll();  // 清空所有组件
                main.remove(nowpanel);
                main.getContentPane().add(lastui);
                main.invalidate();
                main.repaint();
                main.setVisible(true);


            }
        });
        backgroundPanel.add(backbutton);

    }


}

