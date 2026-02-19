import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;


public class week7 {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(MyFrame::new);
    }
}
  class MyFrame extends JFrame 
  {
        JPanel p;

        MyFrame()
        {
             JButton b = new JButton("Click me plzzz");
             JButton b2 = new JButton("Click me plzzz");

            p = new JPanel();
            p.setPreferredSize(new Dimension(500,500));

            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            b.addActionListener(new ButtonHandler());
            b2.addActionListener((ActionEvent e) -> {
                System.out.println("HAHAHAHAHAHAHA");
             });

            Font fnt = new Font("Arial", Font.BOLD, 16);

            b.setFont(fnt);
            b2.setFont(fnt);

            p.add(b);
            p.setBackground(Color.BLACK);
            b.setBackground(Color.YELLOW);
            b2.setBackground(Color.YELLOW);
            b.setForeground(Color.BLACK);
            b2.setForeground(Color.BLACK);
            p.add(b2);
            showMenu();
            add(p);
            pack();

            setLocationRelativeTo(null);
            setVisible(true);
        }
       private class ButtonHandler implements ActionListener
       {
        @Override
        public void actionPerformed(ActionEvent e) {
            System.out.println("HAHAHAHAHAHAH");
        }
       }
       
       private void showMenu()
       {
        JMenuBar mb = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenu editMenu = new JMenu("Edit");
        JMenu toolsMenu = new JMenu("Tools");

        mb.setBackground(Color.YELLOW);
        fileMenu.setForeground(Color.BLACK);
        editMenu.setForeground(Color.BLACK);
        toolsMenu.setForeground(Color.BLACK);
        
        JMenuItem loadItem = new JMenuItem("Load");
        JMenuItem saveItem = new JMenuItem("Save");
        JMenuItem exitItem = new JMenuItem("Exit");

        loadItem.addActionListener((ActionEvent e) -> {
            System.out.println("Loading something......");
        });

        saveItem.addActionListener((ActionEvent e) -> {
            System.out.println("saving something......");
        });

        exitItem.addActionListener((ActionEvent e) -> {
            System.exit(0);
        });

        fileMenu.add(loadItem);
        fileMenu.add(saveItem);
        fileMenu.addSeparator();                                                     
        fileMenu.add(exitItem); 

        mb.add(fileMenu);
        mb.add(editMenu);
        mb.add(toolsMenu);

        this.setJMenuBar(mb);
       }

       private void showExitDialog()
       {
        int confirmed = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to exit?", "Exit Confirmation",
            JOptionPane.YES_NO_OPTION); 
            
            if (confirmed == JOptionPane.YES_NO_OPTION)
            {
                System.exit(0);
            }
    }
}

