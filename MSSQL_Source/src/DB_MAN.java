import java.sql.*;
import java.io.*;

public class DB_MAN {
    String strDriver = "com.microsoft.sqlserver.jdbc.SQLServerDriver";              // MS-SQL JDBC Driver
    //String strURL = "jdbc:sqlserver://localhost:1433;DatabaseName=Automobile;";     // MS-SQL JDBC URL
    String strURL = "jdbc:sqlserver://10.70.41.80:1433;DatabaseName=Automobile;";   // MS-SQL JDBC URL
    String strEncrypt = "encrypt=true;trustServerCertificate=true;";
    String strUser = "sa";      // Usr ID
    String strPWD = "inha1958"; // Password
    
    Connection DB_con;              // DB Connection
    Statement DB_stmt;              // To store astatement for DB Connection
    ResultSet DB_rs;                // To store result of SQL Execution
    
    public void dbOpen( )  throws IOException {
        try {
            Class.forName(strDriver);                       // Load JDBC-ODBC driver
            strURL += strEncrypt;
            DB_con = DriverManager.getConnection(strURL, strUser, strPWD);  // Setting DSN Properties in ~~~~   
            DB_stmt = DB_con.createStatement();
        } catch (Exception e) {
            System.out.println("SQLException : " + e.getMessage());
        }
    }
    
    public void dbClose( )  throws IOException {
        try {
            DB_stmt.close();            // Exit Statement Connection
            DB_con.close();             // Exit DB Connection
        } catch (SQLException e) {
            System.out.println("SQLException : " + e.getMessage());
        }
    }
    
    public void HG_ErrorMessage()  throws UnsupportedEncodingException {
        try {
            //Korean language support for error message
            System.setOut(new java.io.PrintStream(System.out, true, "UTF-8"));
        } catch (java.io.UnsupportedEncodingException ex) {
            ex.printStackTrace();
        }
    }
}
