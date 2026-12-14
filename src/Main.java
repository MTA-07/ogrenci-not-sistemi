import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static ArrayList<Ogrenci> ogrenciler = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean calisiyor = true;

        while (calisiyor) {
            System.out.println("\n=== OGRENCI NOT YONETIM SISTEMI ===");
            System.out.println("1. Ogrenci Ekle");
            System.out.println("2. Ogrencileri Listele");
            System.out.println("3. En Yuksek Ortalamali Ogrenciyi Bul");
            System.out.println("4. Numara ile Ogrenci Ara");
            System.out.println("5. Ogrenci Notlarini Guncelle");
            System.out.println("0. Cikis");
            System.out.print("Seciminiz: ");

            int secim = scanner.nextInt();
            scanner.nextLine();

            switch (secim) {
                case 1:
                    ogrenciEkle();
                    break;
                case 2:
                    ogrencileriListele();
                    break;
                case 3:
                    enYuksekOrtalamaBul();
                    break;
                case 4:
                    numaraIleAra();
                    break;
                case 5:
                    notGuncelle();
                    break;
                case 0:
                    calisiyor = false;
                    System.out.println("Programdan cikiliyor...");
                    break;
                default:
                    System.out.println("Gecersiz secim! Lutfen tekrar deneyin.");
            }
        }
        scanner.close();
    }

    private static void ogrenciEkle() {
        System.out.print("Ogrenci Adi: ");
        String ad = scanner.nextLine();

        System.out.print("Ogrenci Soyadi: ");
        String soyad = scanner.nextLine();

        System.out.print("Ogrenci Numarasi: ");
        String numara = scanner.nextLine();

        if (ogrenciBul(numara) != null) {
            System.out.println("Bu numaraya sahip bir ogrenci zaten kayitli!");
            return;
        }

        double[] notlar = notlariAl();

        Ogrenci yeniOgrenci = new Ogrenci(ad, soyad, numara, notlar);
        ogrenciler.add(yeniOgrenci);
        System.out.println("Ogrenci basariyla eklendi.");
    }

    private static void ogrencileriListele() {
        if (ogrenciler.isEmpty()) {
            System.out.println("Henuz kayitli ogrenci yok.");
            return;
        }

        System.out.println("\n--- Kayitli Ogrenciler ---");
        for (Ogrenci ogrenci : ogrenciler) {
            ogrenci.bilgileriYazdir();
        }
    }

    private static void enYuksekOrtalamaBul() {
        if (ogrenciler.isEmpty()) {
            System.out.println("Henuz kayitli ogrenci yok.");
            return;
        }

        Ogrenci enBasarili = ogrenciler.get(0);
        for (Ogrenci ogrenci : ogrenciler) {
            if (ogrenci.ortalamaHesapla() > enBasarili.ortalamaHesapla()) {
                enBasarili = ogrenci;
            }
        }

        System.out.println("\n--- En Yuksek Ortalamaya Sahip Ogrenci ---");
        enBasarili.bilgileriYazdir();
    }

    private static void numaraIleAra() {
        if (ogrenciler.isEmpty()) {
            System.out.println("Henuz kayitli ogrenci yok.");
            return;
        }

        System.out.print("Aranacak Ogrenci Numarasi: ");
        String arananNo = scanner.nextLine();

        Ogrenci bulunan = ogrenciBul(arananNo);
        if (bulunan != null) {
            System.out.println("\n--- Ogrenci Bulundu ---");
            bulunan.bilgileriYazdir();
        } else {
            System.out.println("Bu numaraya sahip ogrenci bulunamadi.");
        }
    }

    private static void notGuncelle() {
        if (ogrenciler.isEmpty()) {
            System.out.println("Henuz kayitli ogrenci yok.");
            return;
        }

        System.out.print("Notu Guncellenecek Ogrenci Numarasi: ");
        String arananNo = scanner.nextLine();

        Ogrenci bulunan = ogrenciBul(arananNo);
        if (bulunan == null) {
            System.out.println("Bu numaraya sahip ogrenci bulunamadi.");
            return;
        }

        System.out.println("Mevcut Bilgiler:");
        bulunan.bilgileriYazdir();

        System.out.println("Yeni sinav notlarini girin:");
        double[] yeniNotlar = notlariAl();
        bulunan.setNotlar(yeniNotlar);

        System.out.println("Notlar basariyla guncellendi. Guncel durum:");
        bulunan.bilgileriYazdir();
    }

    private static Ogrenci ogrenciBul(String numara) {
        for (Ogrenci ogrenci : ogrenciler) {
            if (ogrenci.getNumara().equals(numara)) {
                return ogrenci;
            }
        }
        return null;
    }

    private static double[] notlariAl() {
        double[] notlar = new double[3];
        for (int i = 0; i < 3; i++) {
            System.out.print((i + 1) + ". Sinav Notu: ");
            notlar[i] = scanner.nextDouble();
        }
        scanner.nextLine();
        return notlar;
    }
}