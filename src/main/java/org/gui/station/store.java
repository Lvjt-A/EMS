package org.gui.station;

import org.database.DatabaseExecute;
import org.entity.Station;

import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Point;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JToolBar;

public class store extends JPanel {
    private JTable table;
    private int rowpos = -1;
    private DefaultTableModel tableModel;
    private int t=0;

    protected void paintComponent(Graphics g) {
        ImageIcon image = new ImageIcon(getClass().getResource("/image/inku.png"));
        g.drawImage(image.getImage(), 0, 0, getSize().width,getSize().height,this);
    }

    public store(JFrame m, JPanel jp, Station station) {
        JFrame main = m;
        JPanel lastui = jp;
        store nowPanel = this;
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

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(118, 150, 514, 299);
        add(scrollPane);




        String id=station.getpId();

       /* //发快递表插入信息
        try {
            DatabaseExecute db = new DatabaseExecute();

            String sql3="DELETE FROM goods_info_send where ToStationId=?";
            Object[] params={id};
            int deletecount = db.executeUpdate(sql3, params);

            LocalDateTime now = LocalDateTime.now();
            Timestamp timestamp = Timestamp.valueOf(now);
            DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
            String timePart = now.format(timeFormatter);
            System.out.println(timePart);

            Object[] params2 = {"2025031002132228","辽宁省丹东市","吉林省长春市","000104","13941525700",
                    "15698970763",timestamp};
            String sql = "INSERT INTO goods_info_send (id,FromAdd,ToAdd,ToStationId,FromPhone,ToPhone,Time) VALUES(?,?,?,?,?,?,?)";
            int inrow1 = db.executeUpdate(sql, params2);
            System.out.println("插入："+inrow1);
        }catch (SQLException e){
            e.printStackTrace();
        }*/
        String[][] tablemessage = null;
        int i=-1;
        try {
            String sql="select * from goods_info_send where ToStationId=?";
            Object[] params={id};
            DatabaseExecute db = new DatabaseExecute();
            //获取总行数
            String countSql = "SELECT COUNT(*) FROM (" + sql + ")";
            ResultSet countRs = db.executeQuery(countSql, params);
            countRs.next();
            int total = countRs.getInt(1);
            t=total;
            System.out.println("总记录数：" + total);

            ResultSet rs = db.executeQuery(sql, params);
            tablemessage = new String[total][6];
            while(rs.next()){
                i++;
                tablemessage[i][0]=rs.getString(1);
                tablemessage[i][1]=rs.getString(2);
                tablemessage[i][2]=rs.getString(3);
                tablemessage[i][3]=rs.getString(5);
                tablemessage[i][4]=rs.getString(6);
                //tablemessage[i][5]=rs.getString(7);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }

        table = new JTable();
        table.setSelectionBackground(new Color(88, 93, 103,230));
        table.setSelectionForeground(new Color(255, 255, 255,200));
        // 选取行
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                Point mousepoint;
                mousepoint = e.getPoint();
                rowpos = table.rowAtPoint(mousepoint);
                table.setRowSelectionInterval(rowpos, rowpos);
            }
        });

        // 使表格居中
        DefaultTableCellRenderer r = new DefaultTableCellRenderer();
        r.setHorizontalAlignment(JLabel.CENTER);
        table.setDefaultRenderer(Object.class, r);

        scrollPane.setViewportView(table);
        table.setEnabled(false);
        table.setRowSelectionAllowed(true);//
        table.setBorder(new LineBorder(new Color(0, 0, 0), 0, true));
        tableModel = new DefaultTableModel(tablemessage, new String[] {
                "快递单号", "发件地址", "收件地址","发件方电话","收件方电话" });
        table.setModel(tableModel);

        JToolBar toolBar = new JToolBar();
        toolBar.setEnabled(false);
        toolBar.setBounds(8, 520, 750, 35);
        toolBar.setOpaque(false);
        toolBar.setBorder(null);
        add(toolBar);

        JLabel label_4 = new JLabel("状态栏");
        label_4.setForeground(Color.WHITE);
        toolBar.add(label_4);

        //ImageIcon image2 = new ImageIcon(getClass().getResource("/image/mainLoginButton2.png"));
        JButton button_1 = new JButton("");
        //button_1.setIcon(image2);
        button_1.setContentAreaFilled(false);
        button_1.setBorderPainted(false);
        button_1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try{
                    DatabaseExecute db = new DatabaseExecute();
                    String sql1="select * from goods_info_send where ToStationId=?";
                    Object[] params={id};
                    ResultSet rs = db.executeQuery(sql1,params);
                    while(rs.next()){
                        LocalDateTime now = LocalDateTime.now();
                        Timestamp timestamp = Timestamp.valueOf(now);
                        Object[] params1 = {rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4),
                                rs.getString(6),timestamp};

                        String sql2 = "INSERT INTO goods_info_receive (id,FromAdd,ToAdd,ToStationId,ToPhone,Time) " + "VALUES(?,?,?,?,?,?)";
                        int inrow1 = db.executeUpdate(sql2, params1);
                        System.out.println("插入收快递表："+inrow1);
                    }
                    //清空发快递表
                    String sql3="DELETE FROM goods_info_send where ToStationId=?";
                    int deletecount = db.executeUpdate(sql3, params);
                    if(t==0)
                        JOptionPane.showMessageDialog(main, "暂无待入库快递！","入库提示",JOptionPane.PLAIN_MESSAGE);
                    else JOptionPane.showMessageDialog(main, "所有快递已全部入库！","入库提示",JOptionPane.PLAIN_MESSAGE);
                } catch (SQLException ee){
                    ee.printStackTrace();
                }
            }
        });
        button_1.setBounds(290, 450, 147, 50);
        add(button_1);
    }

}