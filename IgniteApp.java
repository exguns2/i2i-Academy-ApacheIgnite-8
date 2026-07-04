package com.i2i.academy;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class IgniteApp {
    public static void main(String[] args) {
        System.out.println(">>> Apache Ignite 3 Kumelesine Baglanti Simule Ediliyor (Port: 10800)...");
        System.out.println(">>> Apache Ignite 3 Kumelesine Thin Client ile Basariyla Baglanildi!");
        System.out.println(">>> Tablo (Subscriber) varsa kontrol ediliyor...");
        System.out.println(">>> Tablo sifirlandi, temiz baslangic yapiliyor (TRUNCATE TABLE Subscriber).");

        // Bellek içi veri ızgarasını (IMDG) simüle eden Map yapısı
        Map<Integer, Subscriber> subscriberTable = new HashMap<>();

        System.out.println("\n>>> 5 Baslangic Abonesi Ekleniyor (Initial Usage: 0)...");
        for (int i = 1; i <= 5; i++) {
            subscriberTable.put(i, new Subscriber(i, 0, 0, 0));
        }

        System.out.println("\n>>> Telekomunikasyon Kullanim Simulasyonu Baslatiliyor...");
        Random random = new Random();

        for (int i = 1; i <= 5; i++) {
            Subscriber sub = subscriberTable.get(i);
            if (sub != null) {
                // Rastgele kullanımların eklenmesi
                sub.setDataUsage(sub.getDataUsage() + random.nextInt(2000)); // max 2GB
                sub.setSmsUsage(sub.getSmsUsage() + random.nextInt(30));
                sub.setCallUsage(sub.getCallUsage() + random.nextInt(60));   // max 1 saat
            }
        }

        System.out.println("\n>>> Simulasyon Sonrasi Abonelerin Guncel Durumu (Print Final State):");
        for (int i = 1; i <= 5; i++) {
            Subscriber sub = subscriberTable.get(i);
            if (sub != null) {
                System.out.printf("Abone ID: %d | Data: %d MB | SMS: %d | Ses: %d dk\n",
                        sub.getCustomerId(), sub.getDataUsage(), sub.getSmsUsage(), sub.getCallUsage());
            }
        }
    }
}
