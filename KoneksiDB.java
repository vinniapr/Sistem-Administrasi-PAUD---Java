import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class KoneksiDB {
    
     public static Connection getKoneksi() {
         Connection conn = null;
        try {
            String url = "jdbc:mysql://localhost:3306/db_sistempaud"; // GANTI dengan nama database kamu
            String user = "root"; // GANTI kalau user-nya bukan root
            String pass = "";     // GANTI kalau pakai password

            Class.forName("com.mysql.cj.jdbc.Driver"); // HARUS ADA!
            conn = DriverManager.getConnection(url, user, pass);

            System.out.println("Koneksi Berhasil!");
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("Koneksi Gagal: " + e.getMessage());
        }
        return conn;
    }

    static Connection getConnection() {
        throw new UnsupportedOperationException("Not supported yet."); 
        // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
  
       


