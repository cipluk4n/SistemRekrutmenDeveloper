package model;

public class Developer extends Kandidat implements Seleksi{
    private String tipePath;
    public Developer(String nama, double writing, double coding, double interview, String tipePath){
        super(nama, writing, coding ,interview);
        this.tipePath = tipePath;
    }
    @Override
    public double hitungScore(){
        return (getNilaiWriting() + getNilaiCoding() + getNilaiInterview()) / 3.0;
    }
    public String tentukanStatus(){
        if(hitungScore() >= 85.0){
            return "DITERIMA";
        }else{
            return "TIDAK DITERIMA";
        }
    }
    public String getTipePath(){
        return tipePath;
    }
}
    
