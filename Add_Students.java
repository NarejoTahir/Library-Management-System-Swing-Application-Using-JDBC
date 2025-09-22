import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.io.*;
import java.sql.*;

public class Add_Students extends JFrame{

    JLabel lblname,lblemail,lblphone,lbladd,lblroll;
    JTextField txtname,txtemail,txtphone,txtadd,txtroll;
    JButton btnadd,btnupdate,btnclear;

    JTable table;
	DefaultTableModel model;
	Object [] row;

    JPanel panel,panel1,panel2;
    

    Add_Students(){
        super("Library Management System");
        setLayout(null);

        Border txtborder=BorderFactory.createLineBorder(new Color(255,128,0));


        panel=new JPanel();
        panel.setLayout(null);
        panel.setBounds(30,80,400,530);
        panel.setBorder(txtborder);
		panel.setBackground(new Color(0,0,0,50));
        add(panel);

        JLabel back=new JLabel("Back");
        back.setBounds(30,05,80,20);
        back.setFont(new Font("Times Roman",Font.BOLD,15));
        back.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panel.add(back);


        back.addMouseListener(new MouseAdapter(){
            public void mouseClicked(MouseEvent me){
                setVisible(false);
                new Main_Menu();
            }
        });
        
        lblname=new JLabel("Name");
        lblname.setBounds(30,50,50,20);
        lblname.setFont(new Font("Times Roman",Font.BOLD,16));
        lblname.setForeground(Color.YELLOW);
        panel.add(lblname);

        txtname=new JTextField();
        txtname.setBounds(125,47,210,30);
        txtname.setFont(new Font("Times Roman",Font.PLAIN,16));;
        panel.add(txtname);


        lblemail=new JLabel("Email");
        lblemail.setBounds(30,120,50,20);
        lblemail.setFont(new Font("Times Roman",Font.BOLD,16));
        lblemail.setForeground(Color.YELLOW);
        panel.add(lblemail);

        txtemail=new JTextField();
        txtemail.setBounds(125,120,210,30);
        txtemail.setFont(new Font("Times Roman",Font.PLAIN,16));;
        panel.add(txtemail);



        lblphone=new JLabel("Phone");
        lblphone.setBounds(30,190,50,20);
        lblphone.setFont(new Font("Times Roman",Font.BOLD,16));
        lblphone.setForeground(Color.YELLOW);
        panel.add(lblphone);


        txtphone=new JTextField();
        txtphone.setBounds(125,190,210,30);
        txtphone.setFont(new Font("Times Roman",Font.PLAIN,16));;
        panel.add(txtphone);





        lbladd=new JLabel("Address");
        lbladd.setBounds(30,260,70,20);
        lbladd.setFont(new Font("Times Roman",Font.BOLD,16));
        lbladd.setForeground(Color.YELLOW);
        panel.add(lbladd);


        txtadd=new JTextField();
        txtadd.setBounds(125,260,210,30);
        txtadd.setFont(new Font("Times Roman",Font.PLAIN,16));;
        panel.add(txtadd);




        lblroll=new JLabel("Roll No");
        lblroll.setBounds(30,330,70,20);
        lblroll.setFont(new Font("Times Roman",Font.BOLD,16));
        lblroll.setForeground(Color.YELLOW);
        panel.add(lblroll);


        txtroll=new JTextField();
        txtroll.setBounds(125,330,210,30);
        txtroll.setFont(new Font("Times Roman",Font.PLAIN,16));;
        panel.add(txtroll);


        btnadd=new JButton("Add");
        btnadd.setBounds(125,400,100,30);
        btnadd.setFocusable(false);
        panel.add(btnadd);

        btnclear=new JButton("Clear");
        btnclear.setBounds(230,400,100,30);
        btnclear.setFocusable(false);
        panel.add(btnclear);


        panel1=new JPanel();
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

        ImageIcon originalIcon = new ImageIcon("loginpage.jpg");
        Image image = originalIcon.getImage();
        Image scaledImage = image.getScaledInstance(1600, 1080, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImage);

        JLabel imageLabel = new JLabel(scaledIcon);
        imageLabel.setBounds(0, 0, 1600, 1080);

        add(imageLabel);

        btnadd.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                View();
                
            }
       });


       table.addMouseListener(new MouseAdapter(){
            public void mouseClicked(MouseEvent me){
                int i=table.getSelectedRow();

                int id=Integer.parseInt(model.getValueAt(i,0).toString());
                String name=model.getValueAt(i,1).toString();
                String email=model.getValueAt(i,2).toString();
                String phone=model.getValueAt(i,3).toString();
                String add=model.getValueAt(i,4).toString();
                String roll=model.getValueAt(i,5).toString();

                panel.setVisible(false);
                Update_Student(id,name,email,phone,add,roll);

                
            }
       });

        setSize(1650,1080);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void View(){
        String name=txtname.getText();
        String email=txtemail.getText();
        String phone=txtphone.getText();
        String add=txtadd.getText();
        String roll=txtroll.getText();

        try{
        
        Class.forName("com.mysql.jdbc.Driver");
        Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/test","root","");

        Statement st=con.createStatement();

        String query="insert into students (name,email,phone_no,address,roll_no,status) value ('"+name +"','"+email+"','"+phone+"','"+add+"','"+roll+"','active')";
        st.executeUpdate(query);
            JOptionPane.showMessageDialog(null,"Record Added SuccessFully");
        }

        catch(Exception e){
            System.out.println(e);
            JOptionPane.showMessageDialog(null,"Something Went Wrong"+e);
        }
    }


    public void Update_Student(int id,String name,String email,String phone,String add,String roll){
        
        
        Border txtborder=BorderFactory.createLineBorder(new Color(255,128,0));
        
        panel2=new JPanel();
        panel2.setLayout(null);

        panel2.setBounds(30,80,400,530);
        panel2.setBorder(txtborder);
		panel2.setBackground(new Color(0,0,0,50));
        add(panel2);



        
        lblname=new JLabel("Name");
        lblname.setBounds(30,50,50,20);
        lblname.setFont(new Font("Times Roman",Font.BOLD,16));
        lblname.setForeground(Color.YELLOW);
        panel2.add(lblname);

        txtname=new JTextField();
        txtname.setBounds(125,47,210,30);
        txtname.setFont(new Font("Times Roman",Font.PLAIN,16));
        txtname.setText(name);
        panel2.add(txtname);


        lblemail=new JLabel("Email");
        lblemail.setBounds(30,120,50,20);
        lblemail.setFont(new Font("Times Roman",Font.BOLD,16));
        lblemail.setForeground(Color.YELLOW);
        panel2.add(lblemail);

        txtemail=new JTextField();
        txtemail.setBounds(125,120,210,30);
        txtemail.setFont(new Font("Times Roman",Font.PLAIN,16));
        txtemail.setText(email);
        panel2.add(txtemail);



        lblphone=new JLabel("Phone");
        lblphone.setBounds(30,190,50,20);
        lblphone.setFont(new Font("Times Roman",Font.BOLD,16));
        lblphone.setForeground(Color.YELLOW);
        panel2.add(lblphone);


        txtphone=new JTextField();
        txtphone.setBounds(125,190,210,30);
        txtphone.setFont(new Font("Times Roman",Font.PLAIN,16));
        txtphone.setText(phone);
        panel2.add(txtphone);





        lbladd=new JLabel("Address");
        lbladd.setBounds(30,260,70,20);
        lbladd.setFont(new Font("Times Roman",Font.BOLD,16));
        lbladd.setForeground(Color.YELLOW);
        panel2.add(lbladd);


        txtadd=new JTextField();
        txtadd.setBounds(125,260,210,30);
        txtadd.setFont(new Font("Times Roman",Font.PLAIN,16));
        txtadd.setText(add);
        panel2.add(txtadd);




        lblroll=new JLabel("Roll No");
        lblroll.setBounds(30,330,70,20);
        lblroll.setFont(new Font("Times Roman",Font.BOLD,16));
        lblroll.setForeground(Color.YELLOW);
        panel2.add(lblroll);


        txtroll=new JTextField();
        txtroll.setBounds(125,330,210,30);
        txtroll.setFont(new Font("Times Roman",Font.PLAIN,16));
        txtroll.setText(roll);
        panel2.add(txtroll);


        btnupdate=new JButton("Update");
        btnupdate.setBounds(125,400,100,30);
        btnupdate.setFocusable(false);
        panel2.add(btnupdate);

        btnclear=new JButton("Clear");
        btnclear.setBounds(230,400,100,30);
        btnclear.setFocusable(false);
        panel2.add(btnclear);


        btnupdate.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                String name=txtname.getText();
                String email=txtemail.getText();
                String phone=txtphone.getText();
                String add=txtadd.getText();
                String roll=txtroll.getText();

                try{
                
                Class.forName("com.mysql.jdbc.Driver");
                Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/test","root","");

                Statement st=con.createStatement();

                String query="update students set name='"+name+"', email='"+email+"',phone_no='"+phone+"',address='"+add+"',roll_no='"+roll+"' where std_id='"+id+"'";
       
                st.executeUpdate(query);
                    JOptionPane.showMessageDialog(null,"Record Updated SuccessFully");
                    setVisible(false);
                    new Main_Menu();
                }

                catch(Exception e){
                    System.out.println(e);
                    JOptionPane.showMessageDialog(null,"Something Went Wrong"+e);
                }
            }
        });


        add(panel2);

    }
    public static void main(String arg []){
        new Add_Students();
    }
}