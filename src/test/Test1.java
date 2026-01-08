package test;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Test1 {
    static void main() {
        JFrame frame = new JFrame();
        frame.setSize(603, 680);
        // 设置界面的标题
        frame.setTitle("事件演示");
        // 设置页面置顶
        frame.setAlwaysOnTop(true);
        // 设置页面居中
        frame.setLocationRelativeTo(null);
        // 设置页面关闭模式
        frame.setDefaultCloseOperation(3);
        // 取消默认的居中放置设置，改为绝对布局
        frame.setLayout(null);
        frame.setVisible(true);
        // 创建按钮
        JButton jtb = new JButton("点击");
        jtb.setBounds(0, 0, 100, 50);
        jtb.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("点点点");
            }
        });
        frame.getContentPane().add(jtb);
    }
}
