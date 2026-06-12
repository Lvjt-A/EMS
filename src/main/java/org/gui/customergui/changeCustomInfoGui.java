package org.gui.customergui;

import org.controller.Customer.changeCustomInfo;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.*;
import java.sql.Blob;
import java.sql.Connection;
import java.sql.SQLException;

public class changeCustomInfoGui {
    private static JFrame frame=new JFrame("修改个人信息");
    private JPanel panelNorth = new JPanel();
    private JPanel panelCenter = new JPanel();
    private JLabel newnamel=new JLabel("新的名字:");
    private JLabel newphonel=new JLabel("新的电话号码:");
    private JLabel newpwd=new JLabel("新的密码:");
    private JLabel newackpwd=new JLabel("确认新的密码:");
    private JTextField newname=new JTextField(8);
    private JTextField newphone=new JTextField(11);
    private JPasswordField newpedtext=new JPasswordField(11);
    private JPasswordField newackpwdtext=new JPasswordField(11);
    private Font fontMid = new Font("华文楷体",Font.PLAIN,24);
    private JButton button=new JButton("确认修改");
    private JButton button1=new JButton("取消");
    private JButton button2=new JButton("浏览文件夹");
    private JLabel newicon=new JLabel();
    private ImageIcon icon;
    private Blob blob=null;

    public changeCustomInfoGui(String id){
        frame.setSize(400,500);
        frame.setLayout(new BorderLayout());
        panelCenter.setLayout(new GridLayout(9,2));

        newnamel.setFont(fontMid);
        newphonel.setFont(fontMid);
        newpwd.setFont(fontMid);
        newackpwd.setFont(fontMid);
        newpedtext.setFont(fontMid);
        newackpwdtext.setFont(fontMid);
        frame.add(panelNorth,BorderLayout.NORTH);
        frame.add(panelCenter,BorderLayout.CENTER);
        panelCenter.add(newnamel);
        panelCenter.add(newname);
        panelCenter.add(newphonel);
        panelCenter.add(newphone);
        panelCenter.add(newpwd);
        panelCenter.add(newpedtext);
        panelCenter.add(newackpwd);
        panelCenter.add(newackpwdtext);
        //panelCenter.add(newiconl);
        //panelCenter.add(button2);
        button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser fileChooser=new JFileChooser();
                FileNameExtensionFilter filter = new FileNameExtensionFilter(
                        "图片文件", "jpg", "jpeg", "png", "gif", "bmp");
                fileChooser.setFileFilter(filter);
                fileChooser.setCurrentDirectory(new File(System.getProperty("user.home")));
                int result = fileChooser.showOpenDialog(null);

                if (result == JFileChooser.APPROVE_OPTION) {
                    File selectedFile = fileChooser.getSelectedFile();
                    try {
                        // 读取图片文件
                        BufferedImage originalImage = ImageIO.read(selectedFile);
                        System.out.println(originalImage.getHeight()+" "+originalImage.getWidth());
                        // 缩放图片以适应显示区域
                        Image scaledImage = scaleImage(originalImage, 600, 400);

                        BufferedImage scaledBufferedImage = new BufferedImage(
                                scaledImage.getWidth(null),
                                scaledImage.getHeight(null),
                                BufferedImage.TYPE_INT_RGB
                        );
                        Graphics2D g2d = scaledBufferedImage.createGraphics();
                        g2d.drawImage(scaledImage, 0, 0, null);
                        g2d.dispose();

                        // 将 BufferedImage 写入字节数组（格式设为 PNG，可改为 JPEG 等）
                        ByteArrayOutputStream baos = new ByteArrayOutputStream();
                        boolean success = ImageIO.write(scaledBufferedImage, "PNG", baos);
                        if (!success) {
                            throw new IOException("不支持的图片格式");
                        }
                        byte[] imageData = baos.toByteArray();

                        // 转换为 Blob 类型（需处理 SQLException）
                        Blob imageBlob = new javax.sql.rowset.serial.SerialBlob(imageData);
                        blob=imageBlob;

                        icon=new ImageIcon(scaledImage);
                        // 更新界面
                        newicon.setIcon(icon);

                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(null,
                                "无法读取文件: " + ex.getMessage(),
                                "错误",
                                JOptionPane.ERROR_MESSAGE);
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(null,
                                "无效的图片文件",
                                "错误",
                                JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });

        panelCenter.add(button);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = newname.getText().trim();
                String phone = newphone.getText().trim();
                String pwd=String.valueOf(newpedtext.getPassword());
                String ackpwd=String.valueOf(newackpwdtext.getPassword());
                System.out.println(pwd+" "+ackpwd);
                if(!pwd.isEmpty()&&!ackpwd.isEmpty()){
                    if(!pwd.equals(ackpwd)) {
                        JOptionPane.showMessageDialog(frame, "两次密码输入不一致，请重新输入");
                        return;
                    }
                }
                else if (name.isEmpty() && phone.isEmpty() && pwd.isEmpty()&&ackpwd.isEmpty()) {
                    JOptionPane.showMessageDialog(frame,
                            "请至少修改一个字段（姓名/电话/密码）",
                            "提示",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                try {
                    // 传递非空参数至控制器（注意：null 表示不修改该字段）
                    new changeCustomInfo(
                            id,
                            name.isEmpty() ? null : name, // 空字符串转为 null
                            phone.isEmpty() ? null : phone, // 空字符串转为 null
                            ackpwd.isEmpty()?null:ackpwd
                    );
                    JOptionPane.showMessageDialog(frame, "修改成功！", "成功", JOptionPane.INFORMATION_MESSAGE);
                    frame.dispose();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame,
                            "数据库操作失败: " + ex.getMessage(),
                            "错误",
                            JOptionPane.ERROR_MESSAGE);
                    ex.printStackTrace();
                }
            }
        });
        panelCenter.add(button1);
        button1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
            }
        });

        frame.setVisible(true);
    }
    private Image scaleImage(BufferedImage originalImage, int maxWidth, int maxHeight) {
        // 计算缩放比例
        double widthRatio = (double) maxWidth / originalImage.getWidth();
        double heightRatio = (double) maxHeight / originalImage.getHeight();
        double ratio = Math.min(widthRatio, heightRatio);

        int newWidth = (int)(originalImage.getWidth() * ratio);
        int newHeight = (int)(originalImage.getHeight() * ratio);

        return originalImage.getScaledInstance(
                newWidth,
                newHeight,
                Image.SCALE_SMOOTH);
    }

}
