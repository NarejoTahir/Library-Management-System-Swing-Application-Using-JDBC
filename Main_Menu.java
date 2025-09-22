import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.io.*;
import java.sql.*;
public class Main_Menu extends JFrame{

    JButton addstd,addbook,viewstd,viewbook,issuebook,retrunbook,viewissue;
    JTable table;
	DefaultTableModel model;
	Object [] row;

    Main_Menu(){
        super("Library Management System");
        setLayout(null);


        Border txtborder=BorderFactory.createLineBorder(new Color(255,128,0));


        JPanel panel=new JPanel();
        panel.setLayout(null);
        panel.setBounds(30,80,400,530);
        panel.setBorder(txtborder);
		panel.setBackground(new Color(0,0,0,50));
        add(panel);


        addstd=new JButton("Add Student");
        addstd.setBounds(70,30,250,50);
        addstd.setFocusable(false);
        addstd.setBorder(txtborder);

        panel.add(addstd);


        addstd.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                setVisible(false);
                new Add_Students();
            }
        });


        addbook=new JButton("Add Book");
        addbook.setBounds(70,100,250,50);
        addbook.setOpaque(true);
        addbook.setFocusable(false);
        addbook.setBorder(txtborder);

        panel.add(addbook);


        addbook.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                setVisible(false);
                new Add_Books();
            }
        });

        viewstd=new JButton("View Student");
        viewstd.setBounds(70,170,250,50);
        viewstd.setOpaque(true);
        viewstd.setFocusable(false);
        viewstd.setBorder(txtborder);

        panel.add(viewstd);
    
        viewstd.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                JPanel panel1=new JPanel();
                panel1.setLayout(null);
                panel1.setBounds(500,80,650,530);
                panel1.setBorder(txtborder);
                panel1.setBackground(new Color(0,0,0,50));
                add(panel1);


                table=new JTable();
                row=new Object[6];
                String columns[]={"User ID","Name","Email","Phone No","Address","Roll No"};

                model=new DefaultTableModel();
                model.setColumnIdentifiers(columns);
                table.setModel(model);

                JScrollPane pane=new JScrollPane(table);
                pane.setBounds(30,50,580,300);
                panel1.add(pane);
                
                try{

                    Class.forName("com.mysql.jdbc.Driver");
                    Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/test","root","");
                    String sql="Select * From students";
                
                    Statement st=conn.createStatement();
                    ResultSet rs=st.executeQuery(sql);
                
                
                
                    while(rs.next()){
                            row[0]=rs.getInt(1);
                            row[1]=rs.getString(2);
                            row[2]=rs.getString(3);
                            row[3]=rs.getString(4);
                            row[4]=rs.getString(5);
                            row[5]=rs.getString(6);

                            model.addRow(row);
                    }
                }
                catch(Exception e){
                    JOptionPane.showMessageDialog(null,"Something Went Wrong"+e);
                    // System.out.print("Something Went Wrong" +e);
                }
        
        
        }

    });


        viewbook=new JButton("View Book");
        viewbook.setBounds(70,240,250,50);
        viewbook.setOpaque(true);
        viewbook.setFocusable(false);
        viewbook.setBorder(txtborder);

        panel.add(viewbook);

        viewbook.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                JPanel panel1=new JPanel();
                panel1.setLayout(null);
                panel1.setBounds(500,80,650,530);
                panel1.setBorder(txtborder);
                panel1.setBackground(new Color(0,0,0,50));
                add(panel1);


                table=new JTable();
                row=new Object[7];
                String columns[]={"Book ID","Book_Name","Author_Name","Edition","Price","Isbn No","Quantity"};

                model=new DefaultTableModel();
                model.setColumnIdentifiers(columns);
                table.setModel(model);

                JScrollPane pane=new JScrollPane(table);
                pane.setBounds(30,50,580,300);
                panel1.add(pane);
                
                try{

                    Class.forName("com.mysql.jdbc.Driver");
                    Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/test","root","");
                    String sql="Select * From books";
                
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

            }

        });

        issuebook=new JButton("Issue Book");
        issuebook.setBounds(70,310,250,50);
        issuebook.setOpaque(true);
        issuebook.setFocusable(false);
        issuebook.setBorder(txtborder);

        panel.add(issuebook);


        issuebook.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                setVisible(false);
                new Issue_Book();
            }
        });

        retrunbook=new JButton("Return Book");
        retrunbook.setBounds(70,380,250,50);
        retrunbook.setOpaque(true);
        retrunbook.setFocusable(false);
        retrunbook.setBorder(txtborder);

        panel.add(retrunbook);


        retrunbook.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
               
                setVisible(false);
                new Return_Book();
            }
        });


        viewissue=new JButton("View ISSUE");
        viewissue.setBounds(70,450,250,50);
        viewissue.setOpaque(true);
        viewissue.setFocusable(false);
        viewissue.setBorder(txtborder);

        panel.add(viewissue);

        viewissue.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                Border txtborder=BorderFactory.createLineBorder(new Color(255,128,0));


        JPanel panel=new JPanel();
        panel.setLayout(null);
        panel.setBounds(500,80,650,530);
        panel.setBorder(txtborder);
		panel.setBackground(new Color(0,0,0,50));
        add(panel);


        panel.setVisible(true);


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
                    row[0]=rs.getInt(2);
                    row[1]=rs.getString(4);
                    row[2]=rs.getString(5);
                    row[3]=rs.getString(3);
                   

                    model.addRow(row);
            }
        }
        catch(Exception e){
            JOptionPane.showMessageDialog(null,"Something Went Wrong"+e);
        }
            }
        });




            ImageIcon originalIcon = new ImageIcon("loginpage.jpg");
            Image image = originalIcon.getImage();
            Image scaledImage = image.getScaledInstance(1600, 1080, Image.SCALE_SMOOTH);
            ImageIcon scaledIcon = new ImageIcon(scaledImage);

            JLabel imageLabel = new JLabel(scaledIcon);
            imageLabel.setBounds(0, 0, 1600, 1080);

            add(imageLabel);

        setSize(1650,1080);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);


    }

    public static void main(String [] arg){
        new Main_Menu();
    }


}