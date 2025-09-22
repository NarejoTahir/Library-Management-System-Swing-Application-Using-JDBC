import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.io.*;
import java.sql.*;

public class Add_Books extends JFrame{

    JLabel lblname,lblauthor,lbledition,lblprice,lblisbn;
    JTextField txtname,txtauthor,txtedition,txtprice,txtisbn;
    JButton btnadd,btnupdate,btnclear;

    JTable table;
	DefaultTableModel model;
	Object [] row;

    JPanel panel,panel1,panel2;


    Add_Books(){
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


        lblauthor=new JLabel("Author");
        lblauthor.setBounds(30,120,55,20);
        lblauthor.setFont(new Font("Times Roman",Font.BOLD,16));
        lblauthor.setForeground(Color.YELLOW);
        panel.add(lblauthor);

        txtauthor=new JTextField();
        txtauthor.setBounds(125,120,210,30);
        txtauthor.setFont(new Font("Times Roman",Font.PLAIN,16));;
        panel.add(txtauthor);



        lbledition=new JLabel("Edition");
        lbledition.setBounds(30,190,55,20);
        lbledition.setFont(new Font("Times Roman",Font.BOLD,16));
        lbledition.setForeground(Color.YELLOW);
        panel.add(lbledition);


        txtedition=new JTextField();
        txtedition.setBounds(125,190,210,30);
        txtedition.setFont(new Font("Times Roman",Font.PLAIN,16));;
        panel.add(txtedition);





        lblprice=new JLabel("Price");
        lblprice.setBounds(30,260,70,20);
        lblprice.setFont(new Font("Times Roman",Font.BOLD,16));
        lblprice.setForeground(Color.YELLOW);
        panel.add(lblprice);


        txtprice=new JTextField();
        txtprice.setBounds(125,260,210,30);
        txtprice.setFont(new Font("Times Roman",Font.PLAIN,16));;
        panel.add(txtprice);




        lblisbn=new JLabel("ISBN No");
        lblisbn.setBounds(30,330,70,20);
        lblisbn.setFont(new Font("Times Roman",Font.BOLD,16));
        lblisbn.setForeground(Color.YELLOW);
        panel.add(lblisbn);


        txtisbn=new JTextField();
        txtisbn.setBounds(125,330,210,30);
        txtisbn.setFont(new Font("Times Roman",Font.PLAIN,16));;
        panel.add(txtisbn);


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




        setSize(1650,1080);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void View(){
        String name=txtname.getText();
        String author=txtauthor.getText();
        String edition=txtedition.getText();
        String price=txtprice.getText();
        String isbn=txtisbn.getText();

        try{
        
        Class.forName("com.mysql.jdbc.Driver");
        Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/test","root","");

        Statement st=con.createStatement();

        String query="insert into books (name,author_name,edition,price,isbn,quantity) value ('"+name +"','"+author+"','"+edition+"','"+price+"','"+isbn+"','3')";
        st.executeUpdate(query);
            JOptionPane.showMessageDialog(null,"Record Added SuccessFully");
        }

        catch(Exception e){
            System.out.println(e);
            JOptionPane.showMessageDialog(null,"Something Went Wrong"+e);
        }
    }
    public static void main(String [] arg){
        new Add_Books();
    }

}