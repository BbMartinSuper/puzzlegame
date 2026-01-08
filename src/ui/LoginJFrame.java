package ui;

import javax.swing.*;
import java.awt.*;

public class LoginJFrame extends JFrame {
    public LoginJFrame() {
        this.setSize(488,430);
        // 设置界面的标题
        this.setTitle("拼图 登录");
        // 设置页面置顶
        this.setAlwaysOnTop(true);
        // 设置页面居中
        this.setLocationRelativeTo(null);
        // 设置页面关闭模式
        this.setDefaultCloseOperation(3);
        this.setVisible(true);

    }
}
