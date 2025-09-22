import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.io.*;
import java.sql.*;


public class Return_Book extends JFrame{

    JLabel lblname,lblId,lblissuedate,lblroll,lblretrun,lblret,lblfine;
    JTextField txtname,txtid,txtIssue,txtroll,txtreturn,txtret,txtfine;
    JButton btnadd,btnsearch,btnclear;

    JTable table;
	DefaultTableModel model;
	Object [] row;

    JPanel panel,panel1;




    Return_Book(){
        super("Library Management System");
        setLayout(null);

        Border txtborder=BorderFactory.createLineBorder(new Color(255,128,0));

        
        panel=new JPanel();
        panel.setLayout(null);
        panel.setBounds(30,80,400,530);
        panel.setBorder(txtborder);
		panel.setBackground(new Color(0,0,0,50));
       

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
        

        lblId=new JLabel("Book ID");
        lblId.setBounds(30,50,85,20);
        lblId.setFont(new Font("Times Roman",Font.BOLD,16));
        lblId.setForeground(Color.YELLOW);
        panel.add(lblId);

        txtid=new JTextField();
        txtid.setBounds(125,47,110,30);
        txtid.setFont(new Font("Times Roman",Font.PLAIN,16));;
        panel.add(txtid);

        btnsearch=new JButton("Search");
        btnsearch.setBounds(242,47,90,30);
        btnsearch.setFocusable(false);
        panel.add(btnsearch);

       

        lblname=new JLabel("Book Name");
        lblname.setBounds(30,120,70,20);
        lblname.setFont(new Font("Times Roman",Font.BOLD,15));
        lblname.setForeground(Color.YELLOW);
        panel.add(lblname);

        txtname=new JTextField();
        txtname.setBounds(125,120,210,30);
        txtname.setFont(new Font("Times Roman",Font.PLAIN,16));;
        panel.add(txtname);



        
    
        lblroll=new JLabel("Roll No");
        lblroll.setBounds(30,260,70,20);
        lblroll.setFont(new Font("Times Roman",Font.BOLD,16));
        lblroll.setForeground(Color.YELLOW);
        panel.add(lblroll);


        txtroll=new JTextField();
        txtroll.setBounds(125,260,210,30);
        txtroll.setFont(new Font("Times Roman",Font.PLAIN,16));;
        panel.add(txtroll);


        lblissuedate=new JLabel("Issue Date");
        lblissuedate.setBounds(30,190,80,20);
        lblissuedate.setFont(new Font("Times Roman",Font.BOLD,16));
        lblissuedate.setForeground(Color.YELLOW);
        panel.add(lblissuedate);


        txtIssue=new JTextField();
        txtIssue.setBounds(125,190,210,30);
        txtIssue.setFont(new Font("Times Roman",Font.PLAIN,16));;
        panel.add(txtIssue);


        lblretrun=new JLabel("Retrun Date");
        lblretrun.setBounds(30,330,87,20);
        lblretrun.setFont(new Font("Times Roman",Font.BOLD,15));
        lblretrun.setForeground(Color.YELLOW);
        panel.add(lblretrun);


        txtreturn=new JTextField();
        txtreturn.setBounds(125,330,210,30);
        txtreturn.setFont(new Font("Times Roman",Font.PLAIN,16));;
        panel.add(txtreturn);

        lblret=new JLabel("Returned At");
        lblret.setBounds(30,400,87,20);
        lblret.setFont(new Font("Times Roman",Font.BOLD,15));
        lblret.setForeground(Color.YELLOW);
        panel.add(lblret);


        txtret=new JTextField();
        txtret.setBounds(125,400,210,30);
        txtret.setFont(new Font("Times Roman",Font.PLAIN,16));;
        panel.add(txtret);

        lblfine=new JLabel("Fine");
        lblfine.setBounds(30,470,87,20);
        lblfine.setFont(new Font("Times Roman",Font.BOLD,15));
        lblfine.setForeground(Color.YELLOW);
        panel.add(lblfine);


        txtfine=new JTextField();
        txtfine.setBounds(125,470,210,30);
        txtfine.setFont(new Font("Times Roman",Font.PLAIN,16));;
        panel.add(txtfine);





        add(panel);

        panel1=new JPanel();
        panel1.setLayout(null);
        panel1.setBounds(500,80,650,530);
        panel1.setBorder(txtborder);
		panel1.setBackground(new Color(0,0,0,50));
        add(panel1);


        btnadd=new JButton("Return Book");
        btnadd.setBounds(200,400,120,30);
        btnadd.setFocusable(false);
        panel1.add(btnadd);

        btnclear=new JButton("Clear");
        btnclear.setBounds(350,400,120,30);
        btnclear.setFocusable(false);
        panel1.add(btnclear);



        table=new JTable();
        row=new Object[7];
        String columns[]={"Book ID","Book_Name","Author_Name","Edition","Price","Isbn No","Quantity"};

        model=new DefaultTableModel();
		model.setColumnIdentifiers(columns);
		table.setModel(model);

        JScrollPane pane=new JScrollPane(table);
		pane.setBounds(30,50,580,300);
        panel1.add(pane);
        

         btnsearch.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                int book_id=Integer.parseInt(txtid.getText());

        try{

            Class.forName("com.mysql.jdbc.Driver");
            Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/test","root","");
            String sql="Select * From books where book_id='"+book_id+"'";
           
            Statement st=conn.createStatement();
            ResultSet rs=st.executeQuery(sql);
           
           
           
            if(rs.next()){
                    row[0]=rs.getInt(1);
                    row[1]=rs.getString(2);
                    row[2]=rs.getString(3);
                    row[3]=rs.getString(4);
                    row[4]=rs.getString(5);
                    row[5]=rs.getString(6);
                    row[6]=rs.getString(7);

                    txtname.setText(rs.getString(2));

                    model.addRow(row);
            }

            String query="Select * From issue_book where book_id='"+book_id+"'";
            ResultSet r=st.executeQuery(query);
            if(r.next()){
                txtIssue.setText(r.getString(4));
                txtreturn.setText(r.getString(5));
                txtroll.setText(r.getString(4));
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

    public void issue(int book_id){
        Border txtborder=BorderFactory.createLineBorder(new Color(255,128,0));


    }

    public void View(){
        String name=txtname.getText();
        int book_id=Integer.parseInt(txtid.getText());
        String issue=txtIssue.getText();
        String return_date=txtreturn.getText();
        String roll=txtroll.getText();
        String returned=txtret.getText();
        String fine=txtfine.getText();

        try{
        
        Class.forName("com.mysql.jdbc.Driver");
        Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/test","root","");

        Statement st=con.createStatement();

        String query="insert into return_book (book_id,std_roll_no,issue_date,return_date,returned_at,fine) value ('"+book_id+"','"+roll+"','"+issue+"','"+return_date+"','"+returned+"','"+fine+"')";
        st.executeUpdate(query);
            JOptionPane.showMessageDialog(null,"Record Added SuccessFully");
        }

        catch(Exception e){
            System.out.println(e);
            JOptionPane.showMessageDialog(null,"Something Went Wrong"+e);
        }
    }
    public static void main(String [] arg){
        new Return_Book();
    }

}