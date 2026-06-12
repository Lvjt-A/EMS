package org.gui.station;

import org.ExcelWriter.ExcelWriter;
import org.database.DatabaseExecute;
import org.entity.Station;

import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.*;

import java.awt.Color;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class receiver_phone_search_excel extends JPanel implements Runnable{
    private JTextField textField;
    private boolean isValid = false;
    private String[][] tablemessage = null;

    @SuppressWarnings("static-access")
    public receiver_phone_search_excel(JFrame m, JPanel bf, Station station) {
        JFrame main = m;
        JPanel lastui = bf;
        receiver_phone_search_excel nowPanel = this;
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
                main.setVisible(true);
            }
        });
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                button.setIcon(new ImageIcon(getClass().getResource("/image/mask_circle.png")));
            }
        });
        add(button);

        JButton button2 = new JButton("");
        button2.setBounds(515, 235, 84, 84);
        button2.setContentAreaFilled(false);
        button2.setBorderPainted(false);
        ImageIcon image2 = new ImageIcon(getClass().getResource("/image/transparent_circle.png"));
        Image temp = image2.getImage().getScaledInstance(button2.getWidth(),
                button2.getHeight(), image2.getImage().SCALE_DEFAULT);
        image2 = new ImageIcon(temp);
        button2.setIcon(image2);
        button2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String phonenumber = textField.getText();
                String search="%"+phonenumber;
                if (phonenumber.length() != 0) {
                    try{
                        DatabaseExecute db = new DatabaseExecute();
                        String sql1="select * from goods_info_receive where ToStationId=? and ToPhone like ?";
                        Object[] params={station.getpId(), search};

                        String countSql = "SELECT COUNT(*) FROM (" + sql1 + ")";
                        ResultSet countRs = db.executeQuery(countSql, params);
                        countRs.next();
                        int total = countRs.getInt(1);
                        System.out.println("总记录数：" + total);

                        ResultSet rs1 = db.executeQuery(sql1, params);
                        tablemessage = new String[total][5];
                        int i=-1;
                        while(rs1.next()){
                            i++;
                            tablemessage[i][0]=rs1.getString(1);//ID
                            tablemessage[i][1]=rs1.getString(2);//FromAdd
                            tablemessage[i][2]=rs1.getString(3);//ToAdd
                            //tablemessage[i][3]=rs1.getString(4);//ToStationId
                            tablemessage[i][3]=rs1.getString(5);//ToPhone
                            //tablemessage[i][4]=rs1.getString(6);//No
                            tablemessage[i][4]=rs1.getString(7);//Time
                        }
                        if(total==0) isValid = false;
                        else isValid=true;
                    } catch (SQLException ee){
                        ee.printStackTrace();
                    }
                }
                if (isValid) {
                    ArrayList<String> orderlist=new ArrayList<>();
                    String header="快递单号,发件地址,收件地址,收件人电话,到站时间";
                    orderlist.add(header);
                    for (int i = 0; i < tablemessage.length; i++) {
                        String s=tablemessage[i][0]+","+tablemessage[i][1]+","+tablemessage[i][2]+","
                                +tablemessage[i][3]+","+tablemessage[i][4];
                        //System.out.println(tablemessage[i][5]);
                        orderlist.add(s);
                    }
                    ExcelWriter.Writer("InventoryMessage.txt", orderlist);
                    JOptionPane.showMessageDialog(m, "库存信息已保存至本地！","保存提示",JOptionPane.PLAIN_MESSAGE);

                } else {
                    textField.setText("快递不存在");
                    textField.setFont(new Font("微软雅黑", Font.PLAIN, 20));
                    textField.setForeground(new Color(248, 179, 28, 200));
                    Thread t = new Thread(nowPanel);
                    t.start();
                }
            }
        });
        button2.setFont(new Font("微软雅黑", Font.PLAIN, 20));
        add(button2);

        textField = new JTextField("请输入收件人电话号或手机尾号");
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
        textField.setBounds(154, 255, 327, 55);
        textField.setCaretColor(new Color(248, 179, 28, 230));
        textField.addKeyListener(new KeyListener() {

            @Override
            public void keyTyped(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    String phonenumber = textField.getText();
                    String search="%"+phonenumber;
                    if (phonenumber.length() != 0) {
                        try{
                            DatabaseExecute db = new DatabaseExecute();
                            String sql1="select * from goods_info_receive where ToStationId=? and ToPhone like ?";
                            Object[] params={station.getpId(), search};

                            String countSql = "SELECT COUNT(*) FROM (" + sql1 + ")";
                            ResultSet countRs = db.executeQuery(countSql, params);
                            countRs.next();
                            int total = countRs.getInt(1);
                            System.out.println("总记录数：" + total);

                            ResultSet rs1 = db.executeQuery(sql1, params);
                            tablemessage = new String[total][5];
                            int i=-1;
                            while(rs1.next()){
                                i++;
                                tablemessage[i][0]=rs1.getString(1);//ID
                                tablemessage[i][1]=rs1.getString(2);//FromAdd
                                tablemessage[i][2]=rs1.getString(3);//ToAdd
                                //tablemessage[i][3]=rs1.getString(4);//ToStationId
                                tablemessage[i][3]=rs1.getString(5);//ToPhone
                                //tablemessage[i][4]=rs1.getString(6);//No
                                tablemessage[i][4]=rs1.getString(7);//Time
                            }
                            if(total==0) isValid = false;
                            else isValid=true;
                        } catch (SQLException ee){
                            ee.printStackTrace();
                        }
                    }
                    if (isValid) {
                        ArrayList<String> orderlist=new ArrayList<>();
                        String header="快递单号,发件地址,收件地址,收件人电话,到站时间";
                        orderlist.add(header);
                        for (int i = 0; i < tablemessage.length; i++) {
                            String s=tablemessage[i][0]+","+tablemessage[i][1]+","+tablemessage[i][2]+","
                                    +tablemessage[i][3]+","+tablemessage[i][4];
                            //System.out.println(tablemessage[i][5]);
                            orderlist.add(s);
                        }
                        ExcelWriter.Writer("InventoryMessage.txt", orderlist);
                        JOptionPane.showMessageDialog(m, "库存信息已保存至本地！","保存提示",JOptionPane.PLAIN_MESSAGE);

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
