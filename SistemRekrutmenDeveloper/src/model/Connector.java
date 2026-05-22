package model;
import java.sql.*;
import javax.swing.JOptionPane;

public class Connector {
    static final String DB_URL = "jdbc:mysql://localhost/recruit_db";
    static final String USER = "root";
    static final String PASS = "";
    Connection conn;
    
    public Connector(){
        try{
            conn = DriverManager.getConnection(DB_URL, USER, PASS);
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, "Koneksi database gagal: "+e.getMessage());
        }
    }
    
    public void insertData(Developer dev) throws SQLException{
        String query = "INSERT INTO recruit (nama, path, writing, coding, interview, score, status) VALUES"
                + "(?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement pst = conn.prepareStatement(query);
        pst.setString(1, dev.getNama());
        pst.setString(2, dev.getTipePath());
        pst.setDouble(3, dev.getNilaiWriting());
        pst.setDouble(4, dev.getNilaiCoding());
        pst.setDouble(5, dev.getNilaiInterview());
        pst.setDouble(6, dev.hitungScore());
        pst.setString(7, dev.tentukanStatus());
        pst.executeUpdate();
    }
    
    public ResultSet getAllData(){
        try{
            Statement st = conn.createStatement();
            return st.executeQuery("SELECT * FROM recruit");
        }catch(SQLException e){
            e.printStackTrace();
            return null;
        }
    }
    public void updateData(Developer dev, String namaLama)throws SQLException{
        String query = "UPDATE recruit SET nama=?, path=?, writing=?, coding=?, interview=?, score=?, status=? WHERE nama=?";
        PreparedStatement pst = conn.prepareStatement(query);
        pst.setString(1, dev.getNama()); // isi name=? (yg diubah/baru)
        pst.setString(2, dev.getTipePath()); 
        pst.setDouble(3, dev.getNilaiWriting());
        pst.setDouble(4, dev.getNilaiCoding());
        pst.setDouble(5, dev.getNilaiInterview());
        pst.setDouble(6, dev.hitungScore());
        pst.setString(7, dev.tentukanStatus());
        pst.setString(8, namaLama); // (yg dicari) WHERE name=?
        pst.executeUpdate();
        pst.executeUpdate();
    }
    public void deleteData(String nama) throws SQLException{
        String query = "DELETE FROM recruit WHERE nama=?";
        PreparedStatement pst = conn.prepareStatement(query);
        pst.setString(1, nama);
        pst.executeUpdate();
    }

    private PreparedStatement prepareStatement(String query) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private Statement createStatement() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private PreparedStatement preparestatement(String query) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
