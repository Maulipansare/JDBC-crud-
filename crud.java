import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class crud {
    private static final String url ="jdbc:mysql://localhost:3306/mydb";
    private static final String user= "root";
    private static final String password ="Maulipansare@3998";

    public static void main(String[] args) {
        try {
            // 1. Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Establish Connection
            Connection conn = DriverManager.getConnection(url, user, password);
            Scanner sc = new Scanner(System.in);

            while (true) { 
                System.out.println("welcome in crud ");
                System.out.println("1. insert student");
                System.out.println("2. read student");
                System.out.println("3. update student");
                System.out.println("4. insert student");
                System.out.println("5  exits");
                System.out.println("Select your choice");
                

                int choice =sc.nextInt();

                switch(choice){
                    case 1://CREATE
                    String insertquery ="INSERT INTO student(id,name,age)values(?,?,?)";
                    PreparedStatement pstmt = conn.prepareStatement(insertquery);
                    System.out.println("enter id");
                    pstmt.setInt(1, sc.nextInt());
                    System.out.println("enter name");
                    pstmt.setString(2, sc.next());
                    System.out.println("enter age");
                    pstmt.setInt(3, sc.nextInt());
                    
                    //execute
                    int inserted = pstmt.executeUpdate();
                    System.out.println(inserted+"✅ data succ inserted");
                    break;

                    case 2: //read
                    String read ="SELECT * FROM student";
                    PreparedStatement readdata = conn.prepareStatement(read);
                    ResultSet rs =readdata.executeQuery();
                    System.out.println("/n ---- student record---");
                    while(rs.next()){
                        System.out.println("Id is -"+rs.getInt("id")+"|"+
                                        "name is -"+ rs.getString("name")+"|"+
                                        "age is -" +rs.getInt("age"));

                    }
                    break;
                    case 3://update
                    String update ="UPDATE student set name = ? ,age = ? where id 3= ? ";
                    PreparedStatement updatedata =conn.prepareStatement(update);
                    System.out.println("enter id to update :");
                    updatedata.setInt(3, sc.nextInt());
                    System.out.println("enter name :");
                    updatedata.setString(1, sc.next());
                    System.out.println("Enter age :");
                    updatedata.setInt(2,sc.nextInt());

                    int updated =updatedata.executeUpdate();
                    System.out.println(updated+"✅ data updated ");
                    break;

                    case 4://delete

                    String delete ="delete from student where id =?";
                    PreparedStatement deletdata =conn.prepareStatement(delete);
                    System.out.println("delete data");
                    deletdata.setInt(1,sc.nextInt());

                    int deleted = deletdata.executeUpdate();
                    System.out.println(deleted+ "delete data successfully");
                    
                    case 5: //return
                    System.out.println("Existing the program");
                    sc.close();
                    conn.close();
                    return;

                    default:
                    System.out.println("Enter Invalid number");
                }

            }

            }catch(SQLException e){
                System.out.println("problenm "+e.getMessage());
        } catch (ClassNotFoundException e) {
            e.printStackTrace();  // Print actual error
            System.out.println("exception "+e.getMessage());
        }
    }
    
}

