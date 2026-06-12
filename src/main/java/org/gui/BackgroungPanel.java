package org.gui;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.net.URL;

public class BackgroungPanel extends JPanel{
        private Image backgroundImage;

        public BackgroungPanel(URL imageUrl) {
            try {
                // 加载背景图片（请替换为实际图片路径）

                backgroundImage = ImageIO.read(imageUrl);
                setOpaque(false); // 设置面板透明
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                // 绘制缩放后的背景图片
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        }

}
