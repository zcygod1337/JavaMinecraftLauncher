import Logger.Logger;
import Download.download;
import java.awt.*;
import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class UI{
    public UI(String VersionNow[],String Downloadlists[]){
        /**
        * @author zcygod
        * UI类
        * */
        JFrame UI=new JFrame("JavaMinecraftLauncher");
        new Logger("UI","UI模块成功加载");

        Container container=UI.getContentPane();
        UI.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

//        UI.setBounds(600,500,500,200);
//        UI.setBounds(600,500,500,200);
        UI.setLocationRelativeTo(null);

        UI.setSize(800,500);
        //-----------------------------------------------
        JPanel westPanel = new JPanel(new java.awt.FlowLayout(FlowLayout.LEFT));
        //自动修复搞得，我也不知大为啥上面这行代码这么诡异
        westPanel.add(new JLabel("名字"));
        JTextField nameGet = new JTextField(10);
        westPanel.add(nameGet);
        westPanel.add(new JLabel("下载版本："));

        JComboBox<String> DownloadList= new JComboBox<>();
        for(int i=0;i<Downloadlists.length;i++){
            DownloadList.addItem(Downloadlists[i]);
        }
        westPanel.add(DownloadList);



        UI.add(westPanel, BorderLayout.WEST);


        //以上为西布局
        //----------------------------------------------
        JPanel Panelbzd = new JPanel(new java.awt.FlowLayout(FlowLayout.LEFT));
        JComboBox<String> VersionList= new JComboBox<>();

        //----------------
        Panelbzd.add(new JLabel("已有版本选择"));
        for(int i=0;i<VersionNow.length;i++){
            VersionList.addItem(VersionNow[i]);
        }
        Panelbzd.add(VersionList);

//        UI.add(new JLabel("名字"),BorderLayout.WEST);
//        JTextField nameGet = new JTextField();
//        UI.add(nameGet,BorderLayout.WEST);
        //?????

//        Panelbzd.add (new JLabel("下载版本："))
//        JPanel ffff = new JPanel(new java.awt.FlowLayout(FlowLayout.CENTER));
//        ffff.add(new JLabel("下载版本"));

        UI.add(Panelbzd, BorderLayout.EAST);
//       UI.add(ffff, BorderLayout.);
        //以上为东布局
        //重新弄个西中间
        //----------------------------------------------

        JButton Launch = new JButton("启动");
        UI.add(Launch ,BorderLayout.SOUTH);
        Launch.addActionListener(
                new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if(nameGet.getText().equals("")) new Logger("UI","null");
                        new Logger("UI","获取到名字"+nameGet.getText());
//                        JOptionPane.showMessageDialog(UI, "测试");

                    }

                }
        );
        JButton DLD = new JButton("下载");
//        JButton
        UI.add(DLD,BorderLayout.CENTER);
        DLD.addActionListener(
                new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if(DownloadList.getSelectedItem().equals("")) new Logger("UI","no version");
                        new Logger("UI","获取到版本"+DownloadList.getSelectedItem());
//                        JOptionPane.showMessageDialog(UI, "测试");

                    }

                }
        );
        UI.setVisible(true);
        UI.setLocationRelativeTo(null);
        //以上为南布局
        //----------------------------------------------
    }

}
class test{
    public test(){

    }
    //文件操作，等等
}
public class Main {
    public static void main(String[] args) {
//        new Logger("test","测试");
        String[] VersionNow={"以后在写获取目前已有版本，存在version.json里"};
        download download = new download();
        String[] Downloadlistss = download.getVersion();
//        for(int i=0 不啦不啦) 从json文件里获取版本内容 ,addItem
         new UI(VersionNow,Downloadlistss);
//        new UI(VersionNow);
}
}
