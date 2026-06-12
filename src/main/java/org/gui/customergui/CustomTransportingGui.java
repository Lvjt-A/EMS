package org.gui.customergui;

import org.controller.Customer.CustomQueryOrder;
import org.gui.BackgroungPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;

public class CustomTransportingGui extends JPanel {
    URL imageUrl = getClass().getResource("/image/customer/运输中.png");
    BackgroungPanel backgroundPanel = new BackgroungPanel(imageUrl);
    private JTable table;
    private DefaultTableModel tableModel;
    public CustomTransportingGui(JFrame main,JPanel jp,String id,String phone,String cname){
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

        JTextField queryorder=new JTextField();
        queryorder.setBounds(200,95,400,42);
        queryorder.setFont(new Font("华文楷体",Font.PLAIN,23));
        queryorder.setOpaque(false);
        queryorder.setBorder(BorderFactory.createEmptyBorder()); // 或直接设置为 null
        queryorder.getCaret().setVisible(true);
        queryorder.setForeground(Color.WHITE);
        backgroundPanel.add(queryorder);


        tableModel = new DefaultTableModel();
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(28, 215, 680, 350);  // 根据实际界面调整坐标
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(null);                       // 主边框
        scrollPane.setViewportBorder(null);               // 视口装饰边框
        scrollPane.getViewport().setBorder(null);

        CustomQueryOrder cus=new CustomQueryOrder();
        ResultSet rs1=cus.gettransporting(phone);
        if(rs1==null){
            JLabel mention=new JLabel("您没有正在运输的快递");
            mention.setFont(new Font("华文楷体",Font.PLAIN,23));
            mention.setBounds(25,215,680,50);
            mention.setForeground(Color.WHITE);
            backgroundPanel.add(mention);
        }else{
            loaddata(rs1);
        }

        JButton commitbutton=new JButton();
        commitbutton.setBounds(650,90,45,45);
        commitbutton.setOpaque(false);          // 禁用背景填充
        commitbutton.setContentAreaFilled(false);// 禁用内容区域绘制
        commitbutton.setBorderPainted(false);
        commitbutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("查询");
                if("".equals(queryorder.getText()))
                    JOptionPane.showMessageDialog(main,"订单号不能为空，请重新输入");
                else {
                    ResultSet rs = cus.getstransporting1(queryorder.getText(), phone);
                    if (rs == null) {
                        JOptionPane.showMessageDialog(main, "未找到订单");
                    } else {
                        loaddata(rs);
                    }
                }
            }
        });

        backgroundPanel.add(scrollPane);
        backgroundPanel.add(commitbutton);
        // 在数据加载后刷新界面
        tableModel.fireTableDataChanged();
        table.revalidate();
        table.repaint();

        backgroundPanel.setLayout(new BorderLayout());
        main.setContentPane(backgroundPanel);
    }

    private void loaddata(ResultSet rs){
        try {
            tableModel.setRowCount(0);
            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();
            if (tableModel.getColumnCount() == 0) {
                String[] columnNames = new String[columnCount];
                for (int i = 1; i <= columnCount; i++) {
                    columnNames[i - 1] = metaData.getColumnName(i);
                }
                tableModel.setColumnIdentifiers(columnNames);
            }
            // 填充数据

            while (rs.next()) {
                Object[] rowData = new Object[columnCount];
                for (int i = 1; i <= columnCount; i++) {
                    rowData[i - 1] = rs.getObject(i);
                }
                tableModel.addRow(rowData);
            }
            // 自动调整列宽
            for (int i = 0; i < table.getColumnModel().getColumnCount(); i++) {
                table.getColumnModel().getColumn(i).setPreferredWidth(150);
            }
            rs.close();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}
