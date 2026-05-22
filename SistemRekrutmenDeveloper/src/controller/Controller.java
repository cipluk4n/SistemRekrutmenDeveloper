package controller;
import model.*;
import view.MainView;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.sql.ResultSet;

public class Controller {
    private MainView view;
    private Connector db;
    private String namaLama = "";
    
    public Controller(MainView view){
        this.view = view;
        this.db = new Connector();
        tampilData();
        this.view.btnAdd.addActionListener(e -> tambahData());
        this.view.btnUpdate.addActionListener(e -> updateData());
        this.view.btnDelete.addActionListener(e -> deleteData());
        this.view.btnClear.addActionListener(e -> clearForm());
        
        this.view.tableData.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt){
                pilihDataTabel();
            }
        });
    }
    
    private void tampilData(){
        try{
            DefaultTableModel model = (DefaultTableModel) view.tableData.getModel();
            model.setRowCount(0);
            
            ResultSet rs = db.getAllData();
            while(rs.next()){
                Object[] row = {
                    rs.getString("nama"),
                    rs.getString("path"),
                    rs.getDouble("writing"),
                    rs.getDouble("coding"),
                    rs.getDouble("interview"),
                    rs.getDouble("score"),
                    rs.getString("status")
                };
                model.addRow(row);
            }
        }catch (Exception e){
            JOptionPane.showMessageDialog(view, "Gagal memuat data: "+e.getMessage());
        }
    }
    private void tambahData(){
        try{
            String nama = view.tfName.getText();
            String path = view.cmbPath.getSelectedItem().toString();
            double writing = Double.parseDouble(view.tfWriting.getText());
            double coding = Double.parseDouble(view.tfCoding.getText());
            double interview = Double.parseDouble(view. tfInterview.getText());
            
            if (writing<0 || writing>100 || coding<0 || coding>100 || interview<0 || interview>100){
                throw new Exception("Nilai harus antara 0-100");
            }
            Developer dev = new Developer(nama, writing, coding, interview, path);
            db.insertData(dev);
            
            JOptionPane.showMessageDialog(view, "Berhasil ditambahkan! Status: "+dev.tentukanStatus());
            clearForm();
            tampilData();
        }catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(view, "Input Nilai harus berupa angka 0-100!");
        }catch(Exception ex){
            JOptionPane.showMessageDialog(view, ex.getMessage());
        }
    }
    private void updateData(){
        try{
            if (namaLama.isEmpty()){
                throw new Exception("Pilih data di tabel dulu sebelum di update!");
            }
            String namaBaru = view.tfName.getText();
            String path = view.cmbPath.getSelectedItem().toString();
            double writing = Double.parseDouble(view.tfWriting.getText());
            double coding = Double.parseDouble(view.tfCoding.getText());
            double interview = Double.parseDouble(view.tfInterview.getText());
                
            Developer dev = new Developer(namaBaru, writing, coding, interview, path);
                
            db.updateData(dev, namaLama);
                
            JOptionPane.showMessageDialog(view, "Data berhasil di update");
            clearForm();
            tampilData();
        }catch(Exception ex){
            JOptionPane.showMessageDialog(view, "Gagal update: "+ex.getMessage());
        }
    }
    private void deleteData(){
        try{
            String nama = view.tfName.getText();
            if (nama.isEmpty()){
            throw new Exception("Pilih data di tabel dulu sebelum menghapus!");
            }
            int confirm = JOptionPane.showConfirmDialog(view, "Yakin ingin menghapus data "+ nama + "?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION){
                db.deleteData(nama);
                JOptionPane.showMessageDialog(view, "Data berhasil dihapus!");
                clearForm();
                tampilData();
            }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(view, ex.getMessage());
        }
    }
    private void clearForm(){
        view.tfName.setText("");
        view.tfWriting.setText("");
        view.tfCoding.setText("");
        view.tfInterview.setText("");
        view.cmbPath.setSelectedIndex(0);
        view.tfName.setEditable(true);
        view.tableData.clearSelection();
        namaLama = "";
    }
    private void pilihDataTabel(){
        int baris = view.tableData.getSelectedRow();
        if (baris != -1){
            namaLama = view.tableData.getValueAt(baris, 0).toString();
            view.tfName.setText(view.tableData.getValueAt(baris, 0).toString());
            view.cmbPath.setSelectedItem(view.tableData.getValueAt(baris,1).toString());
            view.tfWriting.setText(view.tableData.getValueAt (baris, 2).toString());
            view.tfCoding.setText(view.tableData.getValueAt (baris, 3).toString());
            view.tfInterview.setText(view.tableData.getValueAt (baris, 4).toString());
            view.tfName.setEditable(true);
        }
    }
}
