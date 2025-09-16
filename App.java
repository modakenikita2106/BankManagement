import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
   
        String url = "jdbc:mysql://localhost:3306/bankdb";
        String username = "root";        
        String password = "root";  

         Scanner sc=new Scanner(System.in);
        try {
            Class.forName("com.myql.cj.jdbc.Driver");
            Connection con=DriverManager.getConnection(url, username, password);

            while (true) {
                System.out.println("\n====== Bank Management System ======");
                System.out.println("1. Insert Details");
                System.out.println("2. View All Accounts");
                System.out.println("3. Update Account");
                System.out.println("4. Delete Account");
                System.out.println("5. Exit");
                System.out.print("Choose an option: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        addAccount(con);
                        break;
                    case 2:
                        viewAccountsDetails(con);
                        break;
                    case 3:
                        updateAccount(con);
                        break;
                    case 4:
                        deleteAccount(con);
                        break;
                    case 5:
                        System.out.println(" Exiting...");
                        con.close();
                        return;
                    default:
                        System.out.println(" Invalid choice.");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
         public static void addAccount(Connection con) throws SQLException {
            Scanner sc=new Scanner(System.in);
          try{

            System.out.println("Enter how many accounts holder details want to insert");
            int n=sc.nextInt();
            for(int i=1;i<=n;i++)
            {
              System.out.println("\n Enter bank account holder name");
               String name=sc.next();
               System.out.println("\n Enter bank account holder city");
               String city=sc.next();
               System.out.println("\n Enter bank account holder email");
               String email=sc.next();
               System.out.println("\n Enter bank account holder balance");
               double balance=sc.nextDouble();
             
             String query="INSERT INTO bankaccount(name,city,email,balance) VALUES(?,?,?,?)";

             PreparedStatement psmt=con.prepareStatement(query);
                 psmt.setString(1, name);
                 psmt.setString(2, city);
                 psmt.setString(3, email);
                 psmt.setDouble(4, balance);
                 
                 int rows=psmt.executeUpdate();
                  if(rows>0)
                  {
                     System.out.println("Inserted Successfully");
                  }
                  else{
                    System.out.println("Failed");
                   }
                }
            }
                catch(Exception e)
                {
                    e.printStackTrace();
                }                        
    }
      private static void viewAccountsDetails(Connection con) throws SQLException {
        String sql = "SELECT * FROM bankaccount";
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        while (rs.next()) {
            int id = rs.getInt("id");
            String name = rs.getString("name");
            String city=rs.getString("city");
            String email=rs.getString("email");
            double balance = rs.getDouble("balance");
            System.out.println(id + " | " + name +" | "+city +" | "+ email+" | ₹" + balance);
        }
    }
     private static void updateAccount(Connection conn) throws SQLException {
    
          Scanner sc=new Scanner(System.in);
        System.out.print("Enter New Holder Name: ");
        String newName = sc.next();
        System.out.println("Enter new email");
        String email = sc.next();

        String sql = "UPDATE accounts SET name = ? WHERE email = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, newName);
        stmt.setString(2, email);

        int rows = stmt.executeUpdate();
        if (rows > 0) {
            System.out.println(" Account updated successfully.");
        } else {
            System.out.println("Account not found.");
        }
    }
     private static void deleteAccount(Connection conn) throws SQLException {
       
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Account Number to Delete: ");
        int id = sc.nextInt();

        String sql = "DELETE FROM bankaccount WHERE id = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, id);

        int rows = stmt.executeUpdate();
        if (rows > 0) {
            System.out.println(" Account deleted successfully.");
        } else {
            System.out.println("Account not found.");
        }
    }
}
