package model;

public class Kandidat {
    private String nama;
    private double nilaiWriting;
    private double nilaiCoding;
    private double nilaiInterview;

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public double getNilaiWriting() {
        return nilaiWriting;
    }

    public void setNilaiWriting(double nilaiWriting) {
        this.nilaiWriting = nilaiWriting;
    }

    public double getNilaiCoding() {
        return nilaiCoding;
    }

    public void setNilaiCoding(double nilaiCoding) {
        this.nilaiCoding = nilaiCoding;
    }

    public double getNilaiInterview() {
        return nilaiInterview;
    }

    public void setNilaiInterview(double nilaiInterview) {
        this.nilaiInterview = nilaiInterview;
    }
    
    public Kandidat (String nama, double nilaiWriting, double nilaiCoding, double nilaiInterview){
        this.nama = nama;
        this.nilaiWriting = nilaiWriting;
        this.nilaiCoding = nilaiCoding;
        this.nilaiInterview = nilaiInterview;
    }
}
