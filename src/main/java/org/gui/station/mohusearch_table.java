package org.gui.station;

import org.database.DatabaseExecute;
import org.entity.Station;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class mohusearch_table extends JPanel{
    private JTable table;
    private int rowpos = -1;
    private DefaultTableModel tableModel;

    protected void paintComponent(Graphics g) {
        ImageIcon image = new ImageIcon(getClass().getResource("/image/option_base_plain.png"));
        g.drawImage(image.getImage(), 0, 0, getSize().width,getSize().height,this);
    }

    public mohusearch_table(JFrame m, JPanel jp, String[][] tablemessage,String id) {
        JFrame main = m;
        JPanel lastui = jp;
        mohusearch_table nowPanel = this;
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

        JLabel lblHello = new JLabel(id);
        lblHello.setForeground(Color.WHITE);
        lblHello.setBounds(645, 12, 100, 15);
        add(lblHello);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(15, 60, 700, 450);
        scrollPane.setBackground(Color.gray);
        add(scrollPane);

        int i=-1;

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
                "快递单号", "发件地址", "收件地址","收件人电话","到站时间" });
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

    }
}
