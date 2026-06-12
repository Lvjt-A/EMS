package org.gui.admingui;

import org.controller.CustomerRegist;
import org.controller.StationRegist;
import org.entity.Customer;
import org.entity.Station;
import org.gui.BackgroungPanel;
import org.gui.customergui.CustomReciveGui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import java.sql.Statement;
import java.util.List;

public class CreateNewCustomGui extends JPanel {
    private int Type=0;
    URL imageUrl = getClass().getResource("/image/admin/创建用户.png");
    BackgroungPanel backgroundPanel = new BackgroungPanel(imageUrl);
    public CreateNewCustomGui(JFrame m,JPanel jp,String id){
        JFrame main=m;
        JPanel lastui=jp;
        JPanel nowpanel=this;

        JButton button = new JButton("");
        button.setBounds(13, -9, 63, 63);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setOpaque(false);
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                main.getContentPane().removeAll();  // 清空所有组件
                main.remove(nowpanel);
                main.getContentPane().add(lastui);
                main.invalidate();
                main.repaint();
                main.setVisible(true);
            }
        });
        backgroundPanel.add(button);

        JTextField nametxt=new JTextField();
        nametxt.setFont(new Font("华文楷体",Font.PLAIN,20));
        nametxt.setBounds(250,150,200,40);
        nametxt.setOpaque(false);
        nametxt.setBorder(BorderFactory.createEmptyBorder()); // 或直接设置为 null
        nametxt.getCaret().setVisible(true);
        nametxt.setForeground(Color.BLACK);
        //String name=nametxt.getText();
        backgroundPanel.add(nametxt);

        JTextField phonetxt=new JTextField();
        phonetxt.setFont(new Font("华文楷体",Font.PLAIN,20));
        phonetxt.setBounds(250,220,200,40);
        phonetxt.setOpaque(false);
        phonetxt.setBorder(BorderFactory.createEmptyBorder()); // 或直接设置为 null
        phonetxt.getCaret().setVisible(true);
        phonetxt.setForeground(Color.BLACK);
        //String phone=phonetxt.getText();
        backgroundPanel.add(phonetxt);

        JTextField pwdtxt=new JTextField();
        pwdtxt.setFont(new Font("华文楷体",Font.PLAIN,20));
        pwdtxt.setBounds(250,300,200,40);
        pwdtxt.setOpaque(false);
        pwdtxt.setBorder(BorderFactory.createEmptyBorder()); // 或直接设置为 null
        pwdtxt.getCaret().setVisible(true);
        pwdtxt.setForeground(Color.BLACK);
        //String pwd=pwdtxt.getText();
        backgroundPanel.add(pwdtxt);

        String[] namelist={"客户","快递站"};
        JComboBox<String> comboBox = new JComboBox<>(namelist);
        comboBox.setFont(new Font("华文楷体",Font.PLAIN,20));
        comboBox.setBounds(250,370,200,43);
        backgroundPanel.add(comboBox);
        //comboBox.addItemListener(e -> checkAndHandleConflict());
        String role=(String)comboBox.getSelectedItem();

        if(role.equals("客户"))
            Type=3;
        else
            Type=2;
        System.out.println(Type);
        JButton commitbutton=new JButton();
        commitbutton.setBounds(505,423,64,64);
        commitbutton.setContentAreaFilled(false);
        commitbutton.setBorderPainted(false);
        commitbutton.setOpaque(false);
        commitbutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("提交");
                String name=nametxt.getText();
                String phone=phonetxt.getText();
                String pwd=pwdtxt.getText();
                if(name.equals("")||phone.equals("")||pwd.equals("")) {
                    System.out.println(name+" 0"+phone+" 0"+pwd);
                    JOptionPane.showMessageDialog(main, "不能为空，请重新输入");
                } else{
                    if(Type==3){
                        Customer customr=new Customer();
                        customr.setpName(name);
                        customr.setpPhone(phone);
                        customr.setpPwd(pwd);
                        CustomerRegist customerRegist=new CustomerRegist();
                        if(customerRegist.addCustomer(customr)){
                            JOptionPane.showMessageDialog(main,"注册成功");
                        }else {
                            JOptionPane.showMessageDialog(main, "注册不成功，请检查输入");
                        }
                    }else{
                        Station station=new Station();
                        station.setpName(name);
                        station.setpPhone(phone);
                        station.setpPwd(pwd);
                        StationRegist stationRegist=new StationRegist();
                        if(stationRegist.addStation(station)){
                            JOptionPane.showMessageDialog(main,"注册成功");
                        }else{
                            JOptionPane.showMessageDialog(main,"注册不成功，请检查输入");
                        }
                    }
                }
            }
        });
        backgroundPanel.add(commitbutton);


        backgroundPanel.setLayout(new BorderLayout());
        main.setContentPane(backgroundPanel);

    }

}
