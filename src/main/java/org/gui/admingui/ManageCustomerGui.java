package org.gui.admingui;

import org.controller.Customer.CustomQueryOrder;
import org.controller.admin.deleterole;
import org.controller.getInfo;
import org.gui.BackgroungPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class ManageCustomerGui extends JPanel {
    URL imageUrl = getClass().getResource("/image/admin/管理用户.png");
    BackgroungPanel backgroundPanel = new BackgroungPanel(imageUrl);
    private  DefaultTableModel model;
    private  List<Integer> selectedRows = new ArrayList<>();
    private  JTable table;
    private JCheckBox cbx = new JCheckBox();

    public ManageCustomerGui(JFrame main,JPanel jp,String id){
        JPanel nowpanel=this;
        JPanel lastui=jp;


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

        JTextField querycommit=new JTextField();
        querycommit.setBounds(180,87,400,43);
        querycommit.setFont(new Font("华文楷体",Font.PLAIN,23));
        querycommit.setOpaque(false);
        querycommit.setBorder(BorderFactory.createEmptyBorder()); // 或直接设置为 null
        querycommit.getCaret().setVisible(true);
        querycommit.setForeground(Color.WHITE);
        backgroundPanel.add(querycommit);

        String[] columns={"选中","编号","名称","类型"};
        getInfo getinfo=new getInfo();
        List<String[]> list1 = getinfo.getCustomer();
        List<String[]> list2 = getinfo.getStation();
        List<String[]> mergedList = new ArrayList<>();
        if (list1 != null) mergedList.addAll(list1);
        if (list2 != null) mergedList.addAll(list2);
        //String[][] data=mergedList.toArray(new String[0][]);

        Object[][] data = new Object[mergedList.size()][];
        for (int i = 0; i < mergedList.size(); i++) {
            String[] original = mergedList.get(i);
            data[i] = new Object[original.length + 1];
            data[i][0] = false;  // 复选框初始状态
            System.arraycopy(original, 0, data[i], 1, original.length);
        }

        // 初始化表格模型

        model = new DefaultTableModel(data, columns) {
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                return columnIndex == 0 ? Boolean.class : String.class;
            }

            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 0; // 只有复选框列可编辑
            }
        };

        // 创建表格并配置
        table = new JTable(model);
        table.getColumnModel().getColumn(0).setMaxWidth(50); // 设置复选框列宽度

        // 配置复选框渲染器和编辑器
        table.getColumnModel().getColumn(0).setCellRenderer(table.getDefaultRenderer(Boolean.class));
        table.getColumnModel().getColumn(0).setCellEditor(table.getDefaultEditor(Boolean.class));


        JButton commitbutton=new JButton();
        commitbutton.setBounds(650,87,45,45);
        commitbutton.setOpaque(false);          // 禁用背景填充
        commitbutton.setContentAreaFilled(false);// 禁用内容区域绘制
        commitbutton.setBorderPainted(false);
        commitbutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("提交");
                if(querycommit.getText().equals(""))
                    JOptionPane.showMessageDialog(main,"输入不能为空");
                else {
                    CustomQueryOrder sqo = new CustomQueryOrder();
                    List<String[]> data1 = sqo.getId(querycommit.getText());
                    if(data1==null)
                        JOptionPane.showMessageDialog(main,"未找到订单");
                    else {
                        Object[][] data = new Object[data1.size()][];
                        for (int i = 0; i < data1.size(); i++) {
                            String[] original = data1.get(i);
                            data[i] = new Object[original.length + 1];
                            data[i][0] = false;  // 复选框初始状态
                            System.arraycopy(original, 0, data[i], 1, original.length);
                        }

                        // 初始化表格模型
                        model.setRowCount(0);

                        // 创建表格并配置
                        for (String[] rowData : data1) {
                            Object[] tableRow = new Object[rowData.length + 1];
                            tableRow[0] = false; // 复选框状态
                            System.arraycopy(rowData, 0, tableRow, 1, rowData.length);
                            model.addRow(tableRow);
                        }

                        // 自动调整列宽
                        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

                        model.fireTableDataChanged();
                        table.repaint();
                        // 滚动到第一行
                        if (table.getRowCount() > 0) {
                            table.scrollRectToVisible(table.getCellRect(0, 0, true));
                        }
                    }
                }
            }
        });
        backgroundPanel.add(commitbutton);



        // 添加表格到滚动面板



        JButton deletebutton=new JButton();
        deletebutton.setBounds(420,490,140,50);
        deletebutton.setOpaque(false);          // 禁用背景填充
        deletebutton.setContentAreaFilled(false);// 禁用内容区域绘制
        deletebutton.setBorderPainted(false);
        deletebutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("删除");
                List<String>idlist=new ArrayList<>();
                List<String>idlistcus=new ArrayList<>();
                List<String>idliststa=new ArrayList<>();
                for (int i = table.getRowCount() - 1; i >= 0; i--) {
                    Object idValue = table.getValueAt(i, 1);

                    Object typeValue=table.getValueAt(i,3);
                    Boolean checked = (Boolean) table.getValueAt(i, 0);
                    if (checked != null && checked) {
                        System.out.println(idValue);
                        idlist.add(idValue.toString());
                        if(typeValue.equals("客户"))
                            idlistcus.add(idValue.toString());
                        else
                            idliststa.add(idValue.toString());
                    }
                }
                deleterole deleter=new deleterole();
                if(deleter.delete(idlist,idlistcus,idliststa))
                    JOptionPane.showMessageDialog(main,"已经成功删除选中数据");
                else
                    JOptionPane.showMessageDialog(main,"删除失败，请重试");
            }
        });
        backgroundPanel.add(deletebutton);

        JButton refreshbutton=new JButton();
        refreshbutton.setBounds(140,490,140,50);
        refreshbutton.setOpaque(false);          // 禁用背景填充
        refreshbutton.setContentAreaFilled(false);// 禁用内容区域绘制
        refreshbutton.setBorderPainted(false);
        refreshbutton.addActionListener(e->refreshData(columns));
        backgroundPanel.add(refreshbutton);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(26, 164, 690, 310); // 根据需要调整位置和大小
        backgroundPanel.add(scrollPane);

        backgroundPanel.setLayout(new BorderLayout());
        main.setContentPane(backgroundPanel);
    }



private void refreshData(String[] columns) {
    // 从数据库获取最新数据
    getInfo getinfo = new getInfo();
    List<String[]> list1 = getinfo.getCustomer();
    List<String[]> list2 = getinfo.getStation();
    List<String[]> mergedList = new ArrayList<>();
    if (list1 != null) mergedList.addAll(list1);
    if (list2 != null) mergedList.addAll(list2);

    // 清空现有数据
    model.setRowCount(0);

    // 填充新数据
    for (String[] row : mergedList) {
        Object[] newRow = new Object[row.length + 1];
        newRow[0] = false;  // 复选框状态
        System.arraycopy(row, 0, newRow, 1, row.length);
        model.addRow(newRow);
    }

    // 触发界面更新
    model.fireTableDataChanged();
    table.repaint();

    // 可选：滚动到顶部
    if(table.getRowCount() > 0) {
        table.scrollRectToVisible(table.getCellRect(0, 0, true));
    }
}
}
