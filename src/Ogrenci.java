public class Ogrenci {
    private String ad;
    private String soyad;
    private String numara;
    private double[] notlar;
    
    public Ogrenci(String ad, String soyad, String numara, double[] notlar){
        this.ad = ad;
        this.soyad = soyad;
        this.numara = numara;
        this.notlar = notlar;
    }

    public double ortalamaHesapla(){
        double toplam = 0;
        for(double not : notlar){
            toplam += not;
        }
        return toplam / notlar.length;
    }

    public String durumGetir(){
        if(ortalamaHesapla() >= 50){
            return "Gecti";
        } else {
            return "Kaldi";
        }
    }

    public String getNumara(){
        return numara;
    }

    public String getAdSoyad(){
        return ad + " " + soyad;
    }

    public void setNotlar(double[] yeniNotlar){
        this.notlar = yeniNotlar;
    }

    public void bilgileriYazdir(){
        System.out.printf("No: %s, | Ad Soyad: %s, %s, | Notlar: %.1f, %.1f, %.1f, | Ortalama: %.2f | Durum: %s%n",
            numara, ad, soyad, notlar[0], notlar[1], notlar[2], ortalamaHesapla(), durumGetir());
    }

}