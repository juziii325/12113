package com.example;

import javax.swing.*;
import java.awt.*;

/**
 * 我的第一个图形界面页面（Java Swing）
 * 在 IDEA 里打开本文件，点击 main 方法左边的绿色 ▶ 即可运行。
 */
public class MyPage {
    public static void main(String[] args) {
        // 1. 创建窗口
        JFrame frame = new JFrame("我的第一个页面");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // 点关闭按钮就退出程序
        frame.setSize(500, 300);                              // 窗口大小：宽 500，高 300
        frame.setLocationRelativeTo(null);                     // 让窗口在屏幕居中

        // 2. 中间的大标题文字
        JLabel label = new JLabel("你好，我是初学者！", SwingConstants.CENTER);
        label.setFont(new Font("Microsoft YaHei", Font.BOLD, 24));

        // 3. 下面的按钮
        JButton button = new JButton("点我");
        button.setFont(new Font("Microsoft YaHei", Font.PLAIN, 16));
        // 4. 给按钮绑定“点击后做什么”
        button.addActionListener(e -> label.setText("你点了我，真棒！继续加油 🎉"));

        // 5. 把文字和按钮放进窗口
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        buttonPanel.add(button);

        frame.setLayout(new BorderLayout());
        frame.add(label, BorderLayout.CENTER);   // 标题放中间
        frame.add(buttonPanel, BorderLayout.SOUTH); // 按钮放下面

        // 6. 显示窗口
        frame.setVisible(true);
    }
}
