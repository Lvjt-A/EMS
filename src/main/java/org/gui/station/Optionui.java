package org.gui.station;

import org.entity.Station;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JToolBar;

public class Optionui extends JPanel {
    JRadioButton[] radioButton=new JRadioButton[3];

    protected void paintComponent(Graphics g) {
        ImageIcon image = new ImageIcon(getClass().getResource("/image/pandian.png"));
        g.drawImage(image.getImage(), 0, 0, getSize().width,getSize().height,this);
    }

    public Optionui(JFrame m, JPanel jp, Station station) {
        JFrame main=m;
        JPanel lastui=jp;
        Optionui nowPanel=this;
        ImageIcon image1 = new ImageIcon(getClass().getResource("/image/transparent_circle.png"));
        setLayout(null);

        JButton button = new JButton("");
        button.setBounds(13, -9, 63, 63);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setIcon(image1);
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                button.setIcon(new ImageIcon(getClass().getResource("/image/mask_circle.png")));
            }
        });
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                main.remove(nowPanel);
                main.getContentPane().add(lastui);
                main.invalidate();
                main.repaint();
                main.setVisible(true);
            }
        });
        add(button);

        JLabel lblHello = new JLabel(station.getpName());
        lblHello.setForeground(Color.WHITE);
        lblHello.setBounds(645, 12, 100, 15);
        add(lblHello);

        JToolBar toolBar = new JToolBar();
        toolBar.setEnabled(false);
        toolBar.setBounds(8, 520, 750, 35);
        toolBar.setOpaque(false);
        toolBar.setBorder(null);
        add(toolBar);

        JLabel lblNewLabel_6 = new JLabel("状态栏");
        lblNewLabel_6.setForeground(Color.WHITE);
        toolBar.add(lblNewLabel_6);

        radioButton[0] = new JRadioButton("快递单号");
        radioButton[0].setForeground(Color.DARK_GRAY);
        radioButton[0].setBounds(355, 221, 80, 23);
        add(radioButton[0]);

        radioButton[1] = new JRadioButton("起始日期");
        radioButton[1].setBounds(456, 221, 79, 23);
        radioButton[1].setForeground(Color.DARK_GRAY);
        add(radioButton[1]);

        radioButton[2] = new JRadioButton("收件人电话");
        radioButton[2].setBounds(355, 268, 121, 23);
        radioButton[2].setForeground(Color.DARK_GRAY);
        add(radioButton[2]);

        ButtonGroup bg1=new ButtonGroup();
        for (int i = 0; i < 3; i++) {
            add(radioButton[i]);
            bg1.add(radioButton[i]);
        }

        JRadioButton radioButton_3 = new JRadioButton("页面显示");
        radioButton_3.setForeground(Color.DARK_GRAY);
        radioButton_3.setBounds(355, 339, 88, 23);
        add(radioButton_3);

        JRadioButton radioButton_4 = new JRadioButton("输出Excel表");
        radioButton_4.setForeground(Color.DARK_GRAY);
        radioButton_4.setBounds(456, 339, 121, 23);
        add(radioButton_4);

        ButtonGroup bg2=new ButtonGroup();
        bg2.add(radioButton_3);
        bg2.add(radioButton_4);


        JButton btnNewButton_1 = new JButton("");
        btnNewButton_1.setBounds(268, 435, 52, 52);
        btnNewButton_1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if(radioButton_3.isSelected()&& isSelected_first()){
                    if(getnum()==1){
                        Take_Stock_show_num tss=new Take_Stock_show_num(main,nowPanel,station);
                        main.remove(nowPanel);
                        main.getContentPane().add(tss);
                    }
                    else if(getnum()==2){
                        Start_End_date sed=new Start_End_date(main,nowPanel,station);
                        main.remove(nowPanel);
                        main.getContentPane().add(sed);
                    }else if(getnum()==3){
                        receiver_phone_search rps=new receiver_phone_search(main,nowPanel,station);
                        main.remove(nowPanel);
                        main.getContentPane().add(rps);
                    }
                    main.invalidate();
                    main.repaint();
                    main.setVisible(true);
                }else if(radioButton_4.isSelected()&& isSelected_first()){
                    if(getnum()==1){
                        Take_Stock_show_num_excel tss=new Take_Stock_show_num_excel(main,nowPanel,station);
                        main.remove(nowPanel);
                        main.getContentPane().add(tss);
                    }
                    else if(getnum()==2){
                        Start_End_date_excel sed=new Start_End_date_excel(main,nowPanel,station);
                        main.remove(nowPanel);
                        main.getContentPane().add(sed);
                    }else if(getnum()==3){
                        receiver_phone_search_excel rps=new receiver_phone_search_excel(main,nowPanel,station);
                        main.remove(nowPanel);
                        main.getContentPane().add(rps);
                    }
                    main.invalidate();
                    main.repaint();
                    main.setVisible(true);

                }else{
                    lblNewLabel_6.setText("请选择盘点和查看方式");
                }
            }
        });
        Image temp1 = image1.getImage().getScaledInstance(
                btnNewButton_1.getWidth(), btnNewButton_1.getHeight(),
                image1.getImage().SCALE_DEFAULT);
        image1 = new ImageIcon(temp1);
        btnNewButton_1.setIcon(image1);
        btnNewButton_1.setContentAreaFilled(false);
        btnNewButton_1.setBorderPainted(false);
        add(btnNewButton_1);

        JButton btnNewButton_2 = new JButton("");
        btnNewButton_2.setBounds(412, 435, 52, 52);
        btnNewButton_2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Optionui ts=new Optionui(main,lastui,station);
                main.remove(nowPanel);
                main.getContentPane().add(ts);
                main.invalidate();
                main.repaint();
                main.setVisible(true);
            }
        });
        btnNewButton_2.setIcon(image1);
        btnNewButton_2.setContentAreaFilled(false);
        btnNewButton_2.setBorderPainted(false);
        add(btnNewButton_2);
    }

    private boolean isSelected_first(){
        if(radioButton[0].isSelected()||radioButton[1].isSelected()||radioButton[2].isSelected())
            return true;
        return false;
    }

    private int getnum(){
        for (int i = 0; i < 3; i++) {
            if(radioButton[i].isSelected())
                return i+1;
        }
        return 0;
    }
}