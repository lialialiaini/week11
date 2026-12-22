package Pertemuan11;

import java.util.Scanner;

public class quiz {

    static String[] nama = {"Toyota Avanza", "Honda Brio", "Honda Beat", "Yamaha R15", "Kawasaki Ninja"};
    static String[] jenis = {"Mobil", "Mobil", "Motor", "Motor", "Motor"};
    static String[] informasi = {"7 kursi", "5 kursi", "Matic", "Sport", "Sport"};
    static int[] harga = {350000, 300000, 80000, 150000, 200000};
    static int[] unit = {3, 0, 5, 2, 2};
    static String[] kondisi = {"Baik", "Baik", "Baik", "Rusak", "Baik"};

    static int transaksiBerhasil = 0;
    static int transaksiGagal = 0;
    static int totalPendapatan = 0;

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Nama petugas: ");
        String namaPetugas = in.nextLine();

        for (int pilihan = -1; pilihan != 0; ) {
            System.out.println("\n=== RENTAL KENDARAAN (Petugas: \"" + namaPetugas + "\") ===");
            System.out.println("1. Daftar kendaraan");
            System.out.println("2. Sewa kendaraan");
            System.out.println("3. Rekap transaksi");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilihan = in.nextInt();
            in.nextLine();

            switch (pilihan) {
                case 1:
                    tampilkanDaftar();
                    break;
                case 2:
                    System.out.print("Nama pelanggan: ");
                    String namaPelanggan = in.nextLine();
                    System.out.print("Nomor kendaraan: ");
                    int nomor = in.nextInt();
                    System.out.print("Lama sewa (hari): ");
                    int hari = in.nextInt();
                    in.nextLine();

                    int indeks = nomor - 1;
                    String status = cekSyarat(indeks, hari);

                    System.out.println("----------------------------------------");
                    System.out.println("Pelanggan : " + namaPelanggan);

                    if (indeks < 0) {
                        System.out.println("Status    : GAGAL");
                        System.out.println("Alasan    : " + status);
                        transaksiGagal++;
                    } else if (indeks >= nama.length) {
                        System.out.println("Status    : GAGAL");
                        System.out.println("Alasan    : " + status);
                        transaksiGagal++;
                    } else {
                        System.out.println("Kendaraan : " + nama[indeks]
                                + " (" + jenis[indeks] + ", " + informasi[indeks] + ")");

                        if (!status.equals("OK")) {
                            System.out.println("Status    : GAGAL");
                            System.out.println("Alasan    : " + status);
                            transaksiGagal++;
                        } else {
                            int tambahan = 0;
                            if (jenis[indeks].equals("Mobil")) {
                                if (informasi[indeks].contains("7")) {
                                    tambahan = 50000;
                                }
                            } else if (jenis[indeks].equals("Motor")) {
                                if (informasi[indeks].equals("Sport")) {
                                    tambahan = 25000;
                                }
                            }

                            int totalBiaya;
                            if (tambahan > 0) {
                                totalBiaya = hitungBiaya(harga[indeks], hari, tambahan);
                            } else {
                                totalBiaya = hitungBiaya(harga[indeks], hari);
                            }

                            unit[indeks] = unit[indeks] - 1;
                            totalPendapatan = totalPendapatan + totalBiaya;
                            transaksiBerhasil++;

                            System.out.println("Status    : BERHASIL");
                            System.out.println("Total     : Rp" + totalBiaya);
                            System.out.println("Sisa unit : " + unit[indeks]);
                        }
                    }
                    break;
                case 3:
                    tampilkanRekap();
                    break;
                case 0:
                    System.out.println("Selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
                    break;
            }
        }

        in.close();
    }

    public static void tampilkanDaftar() {
        System.out.println("No | Nama           | Jenis | Info     | Harga  | Unit | Kondisi");
        for (int i = 0; i < nama.length; i++) {
            System.out.println((i + 1) + "  | " + nama[i] + " | " + jenis[i] + " | "
                    + informasi[i] + " | " + harga[i] + " | " + unit[i] + " | " + kondisi[i]);
        }
    }

    public static int hitungBiaya(int hargaHari, int hari) {
        int total = hargaHari * hari;
        if (hari >= 5) {
            total = total * 90 / 100;
        }
        return total;
    }

    public static int hitungBiaya(int hargaHari, int hari, int tambahan) {
        int total = (hargaHari + tambahan) * hari;
        if (hari >= 5) {
            total = total * 90 / 100;
        }
        return total;
    }

    public static String cekSyarat(int indeks, int hari) {
        if (indeks < 0) {
            return "Nomor kendaraan tidak valid";
        }
        if (indeks >= nama.length) {
            return "Nomor kendaraan tidak valid";
        }
        if (unit[indeks] <= 0) {
            return "Unit kendaraan tidak tersedia";
        }
        if (!kondisi[indeks].equalsIgnoreCase("Baik")) {
            return "Kondisi kendaraan tidak layak";
        }
        if (hari < 1) {
            return "Jumlah hari sewa tidak valid";
        }
        if (hari > 30) {
            return "Jumlah hari sewa tidak valid";
        }
        return "OK";
    }

    public static void tampilkanRekap() {
        System.out.println("--- REKAP TRANSAKSI ---");
        System.out.println("Transaksi berhasil : " + transaksiBerhasil);
        System.out.println("Transaksi gagal    : " + transaksiGagal);
        System.out.println("Total pendapatan   : Rp" + totalPendapatan);
    }
}