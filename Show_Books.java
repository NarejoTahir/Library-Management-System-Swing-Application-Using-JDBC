import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.io.*;
import java.sql.*;

public class Show_Books extends JFrame{

    JTable table;
	DefaultTableModel model;
	Object [] row;


      JPanel panel;

    Show_Books(){
        super("Library Management System");
        setLayout(null);



        Border txtborder=BorderFactory.createLineBorder(new Color(255,128,0));


        panel=new JPanel();
        panel.setLayout(null);
        panel.setBounds(500,80,650,530);
        panel.setBorder(txtborder);
		panel.setBackground(new Color(0,0,0,50));
        add(panel);


        table=new JTable();
        row=new Object[4];
        String columns[]={"Book ID","Issue Date","Return Date","Student"};

        model=new DefaultTableModel();
		model.setColumnIdentifiers(columns);
		table.setModel(model);

        JScrollPane pane=new JScrollPane(table);
		pane.setBounds(30,50,580,300);
        panel.add(pane);
        
        try{

            Class.forName("com.mysql.jdbc.Driver");
            Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/test","root","");
            String sql="Select * From issue_book";
           
            Statement st=conn.createStatement();
            ResultSet rs=st.executeQuery(sql);
           
           
           
            while(rs.next()){
                    row[0]=rs.getInt(1);
                    row[1]=rs.getString(2);
                    row[2]=rs.getString(3);
                    row[3]=rs.getString(4);
                    row[4]=rs.getString(5);
                    row[5]=rs.getString(6);
                    row[6]=rs.getString(7);

                    model.addRow(row);
            }
        }
        catch(Exception e){
            JOptionPane.showMessageDialog(null,"Something Went Wrong"+e);
        }

        ImageIcon originalIcon = new ImageIcon("loginpage.jpg");
        Image image = originalIcon.getImage();
        Image scaledImage = image.getScaledInstance(1600, 1080, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImage);

        JLabel imageLabel = new JLabel(scaledIcon);
        imageLabel.setBounds(0, 0, 1600, 1080);

        add(imageLabel);


        setSize(1650,1080);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String arg[]){
        new Show_Books();
    }
}