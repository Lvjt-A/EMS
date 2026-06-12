package org.gui.station;

import org.ExcelWriter.ExcelWriter;
import org.database.DatabaseExecute;
import org.entity.Station;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.swing.*;


public class Start_End_date_excel extends JPanel {
    private String[][] tablemessage = null;
    private boolean isValid = false;
    private int t=0;

    protected void paintComponent(Graphics g) {
        ImageIcon image = new ImageIcon(getClass().getResource("/image/CheckInventory.png"));
        g.drawImage(image.getImage(), 0, 0, getSize().width,getSize().height,this);
    }

    public Start_End_date_excel(JFrame m, JPanel jp, Station station) {
        JFrame main=m;
        JPanel lastui=jp;
        Start_End_date_excel nowPanel=this;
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

        DateChooser dateChooser1 = DateChooser.getInstance("yyyyMMdd");
        JLabel lblNewLabel_8 = new JLabel("单击选择日期");
        dateChooser1.register(lblNewLabel_8);
        lblNewLabel_8.setBounds(362, 229, 96, 15);
        add(lblNewLabel_8);

        DateChooser dateChooser2 = DateChooser.getInstance("yyyyMMdd");
        JLabel lblNewLabel_9 = new JLabel("单击选择日期");
        dateChooser2.register(lblNewLabel_9);
        lblNewLabel_9.setBounds(362, 343, 96, 15);
        add(lblNewLabel_9);

        JToolBar toolBar = new JToolBar();
        toolBar.setEnabled(false);
        toolBar.setBounds(8, 520, 750, 35);
        toolBar.setOpaque(false);
        toolBar.setBorder(null);
        add(toolBar);

        JLabel lblNewLabel_6 = new JLabel("状态栏");
        lblNewLabel_6.setForeground(Color.WHITE);
        toolBar.add(lblNewLabel_6);

        JButton btnNewButton_1 = new JButton("");
        btnNewButton_1.setBounds(265, 450, 52, 52);
        btnNewButton_1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String startData=lblNewLabel_8.getText();
                String overData=lblNewLabel_9.getText();
                System.out.println(startData);
                System.out.println(overData);

                if(startData.equals("单击选择日期")||overData.equals("单击选择日期")){
                    lblNewLabel_6.setText("请选择日期！");
                }else{
                    try{
                        DatabaseExecute db=new DatabaseExecute();
                        String sql="select * from goods_info_receive where ToStationId=? " +
                                "AND ID >= ? AND ID <= ?";
                        Object[] params={station.getpId(),startData,overData};
                        ResultSet rs1 = db.executeQuery(sql, params);

                        String countSql = "SELECT COUNT(*) FROM (" + sql + ")";
                        ResultSet countRs = db.executeQuery(countSql, params);
                        countRs.next();
                        int total = countRs.getInt(1);
                        t=total;
                        System.out.println("总记录数：" + total);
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
                    }catch (SQLException ee){
                        ee.printStackTrace();;
                    }
                    if (isValid) {
                        ArrayList<String> orderlist=new ArrayList<>();
                        String header="快递单号,发件地址,收件地址,收件人电话,到站时间";
                        orderlist.add(header);
                        for (int i = 0; i < t; i++) {
                            String s=tablemessage[i][0]+","+tablemessage[i][1]+","+tablemessage[i][2]+","
                                    +tablemessage[i][3]+","+tablemessage[i][4];

                            orderlist.add(s);
                        }
                        ExcelWriter.Writer("InventoryMessage.txt", orderlist);
                        JOptionPane.showMessageDialog(m, "库存信息已保存至本地！","保存提示",JOptionPane.PLAIN_MESSAGE);

                    } else {
                        lblNewLabel_6.setText("订单不存在");
                        JOptionPane.showMessageDialog(main, "订单不存在！", "查询结果", JOptionPane.PLAIN_MESSAGE);
                    }
                }}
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
        btnNewButton_2.setBounds(412, 450, 52, 52);
        btnNewButton_2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Start_End_date ci=new Start_End_date(main,lastui,station);
                main.remove(nowPanel);
                main.getContentPane().add(ci);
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
}