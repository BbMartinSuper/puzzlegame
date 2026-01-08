package ui;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.border.Border;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Objects;
import java.util.Random;

public class GameJFrame extends JFrame implements KeyListener, ActionListener {

    /**
     * 游戏主界面
     */
    // 图片路径
    String path = "image/animal/animal3/";
    // 创建二维数组，保存图片的索引
    int[][] data = new int[4][4];
    // 创建一个二维数组，记录游戏胜利索引的排序
    int[][] win = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 0}
    };
    // 记录空白方块在二维数组中的位置
    int x = 0;
    int y = 0;
    // 统计步数
    int step = 0;
    // 创建菜单项
    JMenuItem changeItem = new JMenuItem("更换图片");
    JMenuItem replayItem = new JMenuItem("重新游戏");
    JMenuItem reLoginItem = new JMenuItem("重新登录");
    JMenuItem closeItem = new JMenuItem("关闭游戏");

    JMenuItem aboutItem = new JMenuItem("二维码");
    public GameJFrame() {
        initJFrame();
        initMenu();
        // 初始化数据
        initData();
        // 初始化图片
        initImages();
        this.setVisible(true);
    }

    // 初始化数据(随机打乱图片索引)
    private void initData() {
        // 1.创建一个数组
        int[] tempArr = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15};
        // 2.随机获取一个索引
        Random r = new Random();

        for (int i = 0; i < tempArr.length; i++) {
            int index = r.nextInt(tempArr.length);
            int temp = tempArr[i];
            tempArr[i] = tempArr[index];
            tempArr[index] = temp;
        }
        // 3.创建一个二维数组，将打乱后的序号保存到二维数组中
        for (int i = 0; i < tempArr.length; i++) {
            if(tempArr[i] == 0){
                x = i / 4;
                y = i % 4;
            }
            data[i / 4][i % 4] = tempArr[i];

        }

    }

    // 初始化图片
    private void initImages() {
        //清空当前界面的所有图片
        this.getContentPane().removeAll();
        if (victory()) {
            JLabel victory = new JLabel(new ImageIcon("image/win.png"));
            victory.setBounds(203, 283, 197, 73);
            this.getContentPane().add(victory);
        }

        JLabel stepLabel = new JLabel("步数：" + step);
        stepLabel.setBounds(50, 30, 100, 20);
        this.getContentPane().add(stepLabel);
        //先加载的图片在上方，后加载的图片在下方
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                int num = data[i][j];
                // 创建一个图片ImageIcon的对象
                ImageIcon icon = new ImageIcon(path + num + ".jpg");
                // 创建一个JLable的对象（管理容器）
                JLabel jLabel = new JLabel(icon);
                // 设置图片位置
                jLabel.setBounds(105 * j+83, 105 * i+134, 105, 105);
                jLabel.setBorder(new BevelBorder(BevelBorder.LOWERED));
                // 将图片添加到JLable中
                this.getContentPane().add(jLabel);
            }
        }
        // 添加背景图片
        JLabel background = new JLabel(new ImageIcon("image/background.png"));
        background.setBounds(40, 40, 508, 560);
        this.getContentPane().add(background);
        //刷新界面
        this.getContentPane().repaint();
    }


    private void initMenu() {
        // 创建菜单栏
        JMenuBar menuBar = new JMenuBar();
        // 创建菜单
        JMenu functionMenu = new JMenu("功能");
        JMenu aboutMenu = new JMenu("关于我们");
        // 将菜单添加到菜单栏中
        menuBar.add(functionMenu);
        menuBar.add(aboutMenu);
        // 将菜单项添加到菜单中
        functionMenu.add(changeItem);
        functionMenu.add(replayItem);
        functionMenu.add(reLoginItem);
        functionMenu.add(closeItem);
        aboutMenu.add(aboutItem);

        // 给菜单项添加监听
        replayItem.addActionListener(this);
        reLoginItem.addActionListener(this);
        closeItem.addActionListener(this);
        aboutItem.addActionListener(this);
        // 设置菜单栏
        this.setJMenuBar(menuBar);
    }

    private void initJFrame() {
        this.setSize(603, 680);
        // 设置界面的标题
        this.setTitle("拼图游戏v1.0");
        // 设置页面置顶
        this.setAlwaysOnTop(true);
        // 设置页面居中
        this.setLocationRelativeTo(null);
        // 设置页面关闭模式
        this.setDefaultCloseOperation(3);
        // 取消默认的居中放置设置，改为绝对布局
        this.setLayout(null);
        // 给整个界面添加键盘监听
        this.addKeyListener(this);
    }
    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if(key == 65){
            this.getContentPane().removeAll();
            JLabel all = new JLabel(new ImageIcon(path + "all.jpg"));
            all.setBounds(83, 134, 420, 420);
            this.getContentPane().add(all);
            // 添加背景图片
            JLabel background = new JLabel(new ImageIcon("image/background.png"));
            background.setBounds(40, 40, 508, 560);
            this.getContentPane().add(background);
            //刷新界面
            this.getContentPane().repaint();
        }
    }
    @Override
    public void keyReleased(KeyEvent e) {
        if (victory()) {
            return;
        }
        int key = e.getKeyCode();
        if(key == 37){ // 左箭头
            System.out.println("按下了左");
            // 检查是否可以向左移动（空白块右边有方块）
            if(y < 3){
                data[x][y] = data[x][y+1];
                data[x][y+1] = 0;
                y++;
                step++;
                initImages();
            }
        }else if (key == 38) { // 上箭头
            System.out.println("按下了上");
            // 检查是否可以向上移动（空白块下边有方块）
            if(x < 3){
                data[x][y] = data[x+1][y];
                data[x+1][y] = 0;
                x++;
                step++;
                initImages();
            }
        }else if (key == 39) { // 右箭头
            System.out.println("按下了右");
            // 检查是否可以向右移动（空白块左边有方块）
            if(y > 0){
                data[x][y] = data[x][y-1];
                data[x][y-1] = 0;
                y--;
                step++;
                initImages();
            }
        }else if (key == 40) { // 下箭头
            System.out.println("按下了下");
            // 检查是否可以向下移动（空白块上边有方块）
            if(x > 0){
                data[x][y] = data[x-1][y];
                data[x-1][y] = 0;
                x--;
                step++;
                initImages();
            }
        }else if (key == 65) {
            initImages();
        }else if (key == 87) {
            data = new int[][]{
                    {1,2,3,4},
                    {5,6,7,8},
                    {9,10,11,12},
                    {13,14,15,0}
            };
            initImages();
        }
    }
    @Override
    public void keyTyped(KeyEvent e) {

    }
    public boolean victory(){
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if(data[i][j] != win[i][j]){
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object o = e.getSource();
        if(o == changeItem){
            System.out.println("更换图片");
        } else if (o == replayItem) {
            System.out.println("重新游戏");
            step=0;
            initData();
            initImages();
        }else if (o == reLoginItem) {
            System.out.println("重新登录");
            this.setVisible(false);
            new LoginJFrame();

        }else if (o == closeItem) {
            System.out.println("关闭游戏");
            System.exit(0);
        }else if (o == aboutItem) {
            System.out.println("关于我们");
            JDialog jDialog = new JDialog();
            JLabel jlabel = new JLabel(new ImageIcon("image/about.png"));
            jlabel.setBounds(0,0,258,258);
            jDialog.getContentPane().add(jlabel);
            jDialog.setSize(344,344);
            jDialog.setAlwaysOnTop(true);// 置顶
            jDialog.setLocationRelativeTo(null);// 居中
            // 设置模态窗口
            jDialog.setModal(true);
            // 显示窗口
            jDialog.setVisible(true);
        }

    }
}
