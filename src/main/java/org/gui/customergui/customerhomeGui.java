package org.gui.customergui;


import org.controller.Customer.getCustomInfo;
import org.gui.BackgroungPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.net.URL;

public class customerhomeGui extends JPanel {

    private JFrame frame = new JFrame("用户信息");
    private JPanel panelNorth = new JPanel();
    private JPanel panelCenter = new JPanel();
    private JLabel label;
    private JPanel panelSelDoc = new JPanel();
    private JPanel panelYesDoc = new JPanel();


    public customerhomeGui(JFrame m,String phone,String id){
        JFrame main=m;
        customerhomeGui nowpanel=this;
        getCustomInfo getcustom=new getCustomInfo(id);
        URL imageUrl = getClass().getResource("/image/用户主界面.png");
        BackgroungPanel backgroundPanel = new BackgroungPanel(imageUrl);
        main.setLayout(null);


        String cname=getcustom.getCname();
        JButton lblHello = new JButton(cname);
        System.out.println(getcustom.getCname());
        lblHello.setForeground(Color.WHITE);
        lblHello.setFont(new Font("华文楷体",Font.PLAIN,15));
        lblHello.setBounds(640, 12, 100, 15);
        lblHello.setOpaque(false);
        lblHello.setContentAreaFilled(false);// 禁用内容区域绘制
        lblHello.setBorderPainted(false);
        lblHello.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("修改个人信息");
                main.remove(nowpanel);
                new changeCustomInfoGui(id);
                main.invalidate();
                main.repaint();
                main.setVisible(true);
            }
        });
        backgroundPanel.add(lblHello);

        JButton backbutton=new JButton();
        backbutton.setBounds(13,0,75,50);
        backbutton.setOpaque(false);          // 禁用背景填充
        backbutton.setContentAreaFilled(false);// 禁用内容区域绘制
        backbutton.setBorderPainted(false);
        backbutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
                main.dispose();
            }
        });
        backgroundPanel.add(backbutton);


        JButton querybutton=new JButton();
        querybutton.setBounds(100,140,125,105);
        querybutton.setOpaque(false);          // 禁用背景填充
        querybutton.setContentAreaFilled(false);// 禁用内容区域绘制
        querybutton.setBorderPainted(false);
        querybutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("查询订单");
                main.remove(nowpanel);
                CustomQueryOrderGui cusquery=new CustomQueryOrderGui(main,backgroundPanel,id,cname);
                //main.getContentPane().add(cusquery);
                main.invalidate();
                main.repaint();
                main.setVisible(true);
            }
        });
        backgroundPanel.add(querybutton);

        JButton postbutton=new JButton();
        postbutton.setBounds(365,160,125,110);
        postbutton.setOpaque(false);          // 禁用背景填充
        postbutton.setContentAreaFilled(false);// 禁用内容区域绘制
        postbutton.setBorderPainted(false);
        postbutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("寄快递");
                main.remove(nowpanel);
                CustomForwordGui cusforword=new CustomForwordGui(main,backgroundPanel,id,cname);
                main.invalidate();
                main.repaint();
                main.setVisible(true);
            }
        });
        backgroundPanel.add(postbutton);

        JButton getbutton=new JButton();
        getbutton.setBounds(100,355,125,110);
        getbutton.setOpaque(false);          // 禁用背景填充
        getbutton.setContentAreaFilled(false);// 禁用内容区域绘制
        getbutton.setBorderPainted(false);
        getbutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("取快递");
                main.remove(nowpanel);
                new CustomReciveGui(main,backgroundPanel,id,phone,cname);
                main.invalidate();
                main.repaint();
                main.setVisible(true);

            }
        });
        backgroundPanel.add(getbutton);

        JButton conditionbutton=new JButton();
        conditionbutton.setBounds(360,355,125,110);
        conditionbutton.setOpaque(false);          // 禁用背景填充
        conditionbutton.setContentAreaFilled(false);// 禁用内容区域绘制
        conditionbutton.setBorderPainted(false);
        conditionbutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("快递状态");
                main.remove(nowpanel);
                new CustomConditionGui(main,backgroundPanel,id,phone,cname);
                main.invalidate();
                main.repaint();
                main.setVisible(true);
            }
        });
        backgroundPanel.add(conditionbutton);


        // 设置背景面板层级
        backgroundPanel.setLayout(new BorderLayout());

        main.setContentPane(backgroundPanel);

    }
    private Image scaleImage(ImageIcon originalImage, int maxWidth, int maxHeight) {
        // 计算缩放比例
        if (originalImage == null) {
            throw new IllegalArgumentException("原始图片不能为null");
        }
        if (maxWidth <= 0 || maxHeight <= 0) {
            throw new IllegalArgumentException("最大宽高必须大于0");
        }

        // 获取原始图像的真实尺寸
        Image srcImage = originalImage.getImage();
        int origWidth = srcImage.getWidth(null);
        int origHeight = srcImage.getHeight(null);

        // 验证原始图片尺寸有效性
        if (origWidth <= 0 || origHeight <= 0) {
            throw new IllegalArgumentException("原始图片尺寸无效");
        }

        // 计算缩放比例（保持宽高比）
        double widthRatio = (double) maxWidth / origWidth;
        double heightRatio = (double) maxHeight / origHeight;
        double ratio = Math.min(Math.min(widthRatio, heightRatio), 1.0); // 限制最大缩放比例为1

        // 如果不需要缩放（比例>=1），直接返回原图副本
        if (ratio >= 1.0) {
            return srcImage;
        }

        // 计算新尺寸（使用Math.round保证精度）
        int newWidth = (int) Math.round(origWidth * ratio);
        int newHeight = (int) Math.round(origHeight * ratio);

        // 创建目标图像（使用ARGB格式支持透明度）
        BufferedImage scaledImage = new BufferedImage(
                newWidth,
                newHeight,
                BufferedImage.TYPE_INT_ARGB
        );

        // 高质量缩放处理
        Graphics2D g2d = scaledImage.createGraphics();
        //configureRenderingHints(g2d); // 配置渲染参数

        // 执行缩放绘制
        g2d.drawImage(srcImage, 0, 0, newWidth, newHeight, null);
        g2d.dispose();

        return scaledImage;
    }

}
