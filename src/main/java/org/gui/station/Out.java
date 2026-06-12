package org.gui.station;

import org.database.DatabaseExecute;
import org.entity.Station;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JToolBar;
import javax.swing.SwingConstants;

public class Out extends JPanel{
    protected void paintComponent(Graphics g) {
        ImageIcon image = new ImageIcon(getClass().getResource("/image/Warehouse_out_checkRemindui.png"));
        g.drawImage(image.getImage(), 0, 0, getSize().width,getSize().height,this);
    }
    public Out(JFrame m, JPanel jp, Station station) {
        JFrame main = m;
        JPanel lastui = jp;
        Out nowPanel = this;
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
        scrollPane.setBounds(95, 150, 565, 299);
        scrollPane.setOpaque(false);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setOpaque(false);
        add(scrollPane);

        JTextArea textArea = new JTextArea();
        textArea.setOpaque(false);
        textArea.setBorder(null);
        textArea.setForeground(new Color(255, 255, 255,200));

        try{
            DatabaseExecute db = new DatabaseExecute();

            /*
            //删除该快递站已取快递信息
            String sql_de ="DELETE FROM goods_info_finish where ToStationId=?";
            Object[] params={station.getpId()};
            int deletecount = db.executeUpdate(sql_de, params);
            //插入已取快递信息
            LocalDateTime now = LocalDateTime.now();
            Timestamp timestamp = Timestamp.valueOf(now);
            Object[] params2 = {"2025031002132228","辽宁省丹东市","吉林省长春市","000104","13941525700",
                    "00058",timestamp};
            String sql_insert = "INSERT INTO goods_info_finish (id,FromAdd,ToAdd,ToStationId,ToPhone,UserId,Time) VALUES(?,?,?,?,?,?,?)";
            int inrow1 = db.executeUpdate(sql_insert, params2);
            System.out.println("插入："+inrow1);
             */

            //查询已取快递信息
            String sql="select ID,ToPhone,Time from goods_info_finish where ToStationId=?";
            Object[] p={station.getpId()};
            ResultSet rs=db.executeQuery(sql,p);
            String  remind_message = "";
            while (rs.next()) {
                remind_message+="单号为"+rs.getString(1)+"的快递在"
                            + rs.getString(3)+"已被用户"+rs.getString(2)+"取出。\n";
                textArea.setText("\n"+remind_message);
                textArea.setFont(new Font("微软雅黑", Font.PLAIN, 15));
            }
        }catch (SQLException e){
            e.printStackTrace();
        }

        scrollPane.setViewportView(textArea);

        JLabel label_3 = new JLabel("待处理的消息");
        label_3.setForeground(new Color(88, 93, 103));
        label_3.setHorizontalAlignment(SwingConstants.CENTER);
        label_3.setFont(new Font("微软雅黑", Font.PLAIN, 16));
        scrollPane.setColumnHeaderView(label_3);

        JToolBar toolBar = new JToolBar();
        toolBar.setEnabled(false);
        toolBar.setBounds(8, 520, 750, 35);
        toolBar.setOpaque(false);
        toolBar.setBorder(null);
        add(toolBar);

        JLabel label_4 = new JLabel("状态栏");
        label_4.setForeground(Color.WHITE);
        toolBar.add(label_4);
    }
}
