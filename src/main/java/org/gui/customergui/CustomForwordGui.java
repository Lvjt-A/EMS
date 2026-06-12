package org.gui.customergui;

import org.controller.Customer.CustomForward;
import org.controller.CustomerRegist;
import org.controller.getStationName;
import org.gui.BackgroungPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import java.util.List;

public class CustomForwordGui extends JPanel {
    private JComboBox<String> comboBox;
    private JComboBox<String> comboBox1;
    URL imageUrl = getClass().getResource("/image/customer/寄快递.png");
    BackgroungPanel backgroundPanel = new BackgroungPanel(imageUrl);
    private String sendname=null;
    private String recivename=null;
    private String sendphone=null;
    private String recivephone=null;
    private String sendaddress=null;
    private String reciveaddress=null;
    private String sendstation=null;
    private String recivestation=null;


    public CustomForwordGui(JFrame main,JPanel jp,String id,String cname){
        JPanel nowpanel=this;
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
                main.getContentPane().removeAll();  // 清空所有组件
                main.remove(nowpanel);
                main.getContentPane().add(lastui);
                main.invalidate();
                main.repaint();
                main.setVisible(true);
            }
        });
        backgroundPanel.add(button);

        JTextField jiname=new JTextField();
        jiname.setBounds(155,143,200,55);
        jiname.setFont(new Font("华文楷体",Font.PLAIN,20));
        jiname.setOpaque(false);
        jiname.setBorder(BorderFactory.createEmptyBorder()); // 或直接设置为 null
        jiname.getCaret().setVisible(true);
        jiname.setForeground(Color.BLACK);
        //sendname=jiname.getText();
        backgroundPanel.add(jiname);

        JTextField shouname=new JTextField();
        shouname.setBounds(490,143,200,55);
        shouname.setFont(new Font("华文楷体",Font.PLAIN,20));
        shouname.setOpaque(false);
        shouname.setBorder(BorderFactory.createEmptyBorder()); // 或直接设置为 null
        shouname.getCaret().setVisible(true);
        shouname.setForeground(Color.BLACK);
        //recivename=shouname.getText();
        backgroundPanel.add(shouname);

        JTextField jiphone=new JTextField();
        jiphone.setBounds(155,205,200,55);
        jiphone.setFont(new Font("华文楷体",Font.PLAIN,20));
        jiphone.setOpaque(false);
        jiphone.setBorder(BorderFactory.createEmptyBorder()); // 或直接设置为 null
        jiphone.getCaret().setVisible(true);
        jiphone.setForeground(Color.BLACK);
        //sendphone=jiphone.getText();
        backgroundPanel.add(jiphone);

        JTextField shouphone=new JTextField();
        shouphone.setBounds(490,205,200,55);
        shouphone.setFont(new Font("华文楷体",Font.PLAIN,20));
        shouphone.setOpaque(false);
        shouphone.setBorder(BorderFactory.createEmptyBorder()); // 或直接设置为 null
        shouphone.getCaret().setVisible(true);
        shouphone.setForeground(Color.BLACK);
        //recivephone=shouphone.getText();
        backgroundPanel.add(shouphone);

        JTextArea textArea1 = new JTextArea();
        textArea1.setLineWrap(true);
        textArea1.setWrapStyleWord(true);
        textArea1.setFont(new Font("华文楷体",Font.PLAIN,20));
        textArea1.setBounds(155,272,200,100);
        textArea1.setOpaque(false);
        textArea1.setBorder(BorderFactory.createEmptyBorder()); // 或直接设置为 null
        textArea1.getCaret().setVisible(true);
        //sendaddress=textArea1.getText();
        backgroundPanel.add(textArea1);

        JTextArea textArea2 = new JTextArea();
        textArea2.setLineWrap(true);
        textArea2.setWrapStyleWord(true);
        textArea2.setFont(new Font("华文楷体",Font.PLAIN,20));
        textArea2.setBounds(490,272,200,100);
        textArea2.setOpaque(false);
        textArea2.setBorder(BorderFactory.createEmptyBorder()); // 或直接设置为 null
        textArea2.getCaret().setVisible(true);
        //reciveaddress=textArea2.getText();
        backgroundPanel.add(textArea2);

        getStationName getstationname=new getStationName();
        List<String> namelist=getstationname.getName();

        if(namelist==null){
            JOptionPane.showMessageDialog(main,"数据未加载成功");
        }else {
            comboBox = new JComboBox<>(namelist.toArray(new String[0]));
            comboBox.setFont(new Font("华文楷体",Font.PLAIN,20));
            comboBox.setBounds(220,390,210,48);
            backgroundPanel.add(comboBox);
            comboBox1 = new JComboBox<>(namelist.toArray(new String[0]));
            comboBox1.setFont(new Font("华文楷体",Font.PLAIN,20));
            comboBox1.setBounds(220,450,210,48);
            backgroundPanel.add(comboBox1);
            comboBox.addItemListener(e -> checkAndHandleConflict());
            comboBox1.addItemListener(e -> checkAndHandleConflict());
            //sendstation = (String) comboBox.getSelectedItem();
            //recivestation = (String) comboBox1.getSelectedItem();
        }

        JButton ackbutton= new JButton();
        ackbutton.setBounds(490,400,50,50);
        ackbutton.setOpaque(false);          // 禁用背景填充
        ackbutton.setContentAreaFilled(false);// 禁用内容区域绘制
        ackbutton.setBorderPainted(false);
        ackbutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("提交");
                sendname=jiname.getText();
                recivename=shouname.getText();
                sendphone=jiphone.getText();
                recivephone=shouphone.getText();
                sendaddress=textArea1.getText();
                reciveaddress=textArea2.getText();
                sendstation = (String) comboBox.getSelectedItem();
                recivestation = (String) comboBox1.getSelectedItem();
                if(sendname.equals("")||sendphone.equals("")||recivename.equals("")||recivephone.equals("")||sendaddress.equals("")||reciveaddress.equals("")){
                    JOptionPane.showMessageDialog(main,"不能为空，请重新输入");
                }
                else{
                    Object[] params={sendphone,sendaddress,recivephone,reciveaddress};
                    CustomForward cusfor=new CustomForward();
                    boolean flag=cusfor.customsend(sendname,recivename,sendaddress,reciveaddress,sendphone,recivephone,recivestation);
                    if(flag==true)
                        JOptionPane.showMessageDialog(main,"您已成功寄出快递");
                    else
                        JOptionPane.showMessageDialog(main,"快递寄出不成功，请检查您填写的信息是否正确");
                }
            }
        });
        backgroundPanel.add(ackbutton);


        backgroundPanel.setLayout(new BorderLayout());
        main.setContentPane(backgroundPanel);
    }
    private void checkAndHandleConflict() {
        String value1 = (String) comboBox.getSelectedItem();
        String value2 = (String) comboBox1.getSelectedItem();

        if (value1 != null && value1.equals(value2)) {
            JOptionPane.showMessageDialog(backgroundPanel,
                    "选项不能相同，请重新选择！",
                    "错误",
                    JOptionPane.ERROR_MESSAGE);
            comboBox1.setSelectedIndex(0); // 重置第二个下拉框
            //comboBox.setSelectedIndex(0);
        }
    }
}
