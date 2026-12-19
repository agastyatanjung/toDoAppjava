import java.util.Scanner;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.io.FileWriter;
import java.io.IOException;




public class toDoApp {

   

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> tugas = new ArrayList<>();
        ArrayList<LocalDate> Deadline = new ArrayList<>();
        DateTimeFormatter outputFormat = DateTimeFormatter.ofPattern("dd MMMM yyyy");
        int pilihan;
        boolean sistemMulai = true;

        System.out.println("Tekan Enter untuk mulai program...");
        input.nextLine();
            
        
        do {
            bersihkanLayar();
            System.out.println("Navigation Menu");
            System.out.println("");
            System.out.println("1. Tambah Tugas");
            System.out.println("2. Lihat Semua Tugas");
            System.out.println("3. Hapus Tugas");
            System.out.println("4. Kembali");
            System.out.println("5. Export Tugas");

            System.out.println("");
            System.out.println("Masukkan pilihanmu");
            pilihan = input.nextInt();
            input.nextLine();
            

            // SISTEM PILIHAN
            switch (pilihan) {

                // SISTEM PENAMBAHAN TUGAS  
                case 1:
                    System.out.println("Tambahkan deskripsi tugas      :");
                    String tambah = input.nextLine();
                    if(tambah.isEmpty()) {System.out.println("Deskripsi tugas tidak boleh kosong!"); break;}

                // MEMASUKKAN TANGGAL UNTUK DEADLINE
                    System.out.println("Masukkan Deadline Tugas");
                    LocalDate tanggalLokal = LocalDate.now();

                    int tahun = 0;
                    while (true) {
                        System.out.println("Masukkan Tahun (contoh: 2026)      :");
                        try {
                            tahun = Integer.parseInt(input.nextLine().trim());
                            if (tahun >= tanggalLokal.getYear()) {
                                break;
                            }
                            System.out.println("Tahun salah. Masukkan tahun yang benar.");
                        } catch (NumberFormatException e) {
                            System.out.println("Tahun salah. Masukkan angka tahun yang benar.");
                        }
                    }

                    int bulan = 0;
                    while (true) {
                        System.out.println("Masukkan Nomor Bulan (1-12)     :");
                        try {
                            bulan = Integer.parseInt(input.nextLine().trim());
                            if (bulan >= 1 && bulan <= 12) {
                                break;
                            }
                            System.out.println("Bulan salah. Masukkan nomor bulan 1-12.");
                        } catch (NumberFormatException e) {
                            System.out.println("Bulan salah. Masukkan angka bulan yang benar.");
                        }
                    }

                    int hari = 0;
                    int maxHari = LocalDate.of(tahun, bulan, 1).lengthOfMonth();
                    while (true) {
                        System.out.println("Masukkan Tanggal (1-" + maxHari + ")     :");
                        try {
                            hari = Integer.parseInt(input.nextLine().trim());
                            if (hari >= 1 && hari <= maxHari) {
                                break;
                            }
                            System.out.println("Tanggal salah. Masukkan tanggal 1-" + maxHari + ".");
                        } catch (NumberFormatException e) {
                            System.out.println("Tanggal salah. Masukkan angka tanggal yang benar.");
                        }
                    }

                    LocalDate tanggal = LocalDate.of(tahun, bulan, hari);

                    // MENGECEK TANGGAL
                    if (tanggal.isBefore(tanggalLokal)){
                        System.out.println("Deadline tidak boleh sebelum hari ini! (" + tanggalLokal.format(outputFormat) + ")");
                        break;
                    }

                    Deadline.add(tanggal);
                    tugas.add(tambah);
                    System.out.println("Tugas Berhasil Dimasukkan!");

                    break;
            
            case 2:
                if(tugas.isEmpty()) {
                    System.out.println("Belum ada tugas....");
                } else {
                    System.out.println("Pilih cara menampilkan tugas:");
                    System.out.println("1. Urutan asli");
                    System.out.println("2. Newest (deadline terdekat dulu)");
                    System.out.println("3. Latest (deadline terjauh dulu)");
                    System.out.println("Masukkan pilihanmu");
                    try {
                        int pilihanLihat = Integer.parseInt(input.nextLine().trim());
                        ArrayList<Integer> urutan = new ArrayList<>();
                        for (int i = 0; i < tugas.size(); i++) {
                            urutan.add(i);
                        }

                        if (pilihanLihat == 2) {
                            urutan.sort((a, b) -> Deadline.get(a).compareTo(Deadline.get(b)));
                        } else if (pilihanLihat == 3) {
                            urutan.sort((a, b) -> Deadline.get(b).compareTo(Deadline.get(a)));
                        } else if (pilihanLihat != 1) {
                            System.out.println("Pilihan tidak tersedia");
                            break;
                        }

                        tampilkanTugas(tugas, Deadline, urutan, outputFormat);
                    } catch (NumberFormatException e) {
                        System.out.println("Hanya masukkan angka");
                    }
                }
                break;


          case 3:
    if (tugas.isEmpty()) {
        System.out.println("Tidak ada tugas untuk dihapus");
    } else {
        for (int i = 0; i < tugas.size(); i++) {
            System.out.println((i + 1) + ") " + tugas.get(i) + " | Deadline : " + Deadline.get(i).format(outputFormat));
        }
        System.out.println("Masukkan nomor yang ingin dihapus:");
        try {
            int idx = Integer.parseInt(input.nextLine().trim()) - 1;
            if (idx >= 0 && idx < tugas.size()) {
                tugas.remove(idx);
                Deadline.remove(idx);
                System.out.println("Tugas berhasil dihapus");
            } else {
                System.out.println("Nomor tugas tidak valid");
            }
        } catch (NumberFormatException e) {
            System.out.println("Hanya masukkan angka");
        }
    }
    break;
                
                case 4:
                    sistemMulai = false;
                    System.out.println("Program Selesai");
                    break;

                case 5:
                    exportTugas(tugas, Deadline, outputFormat);
                    break;

                default:
                System.out.println("Pilihan tidak tersedia");
            }

            if (sistemMulai) {
                System.out.println("");
                System.out.println("Tekan Enter untuk kembali ke menu...");
                input.nextLine();
            }

        } while(sistemMulai);



        input.close();
    }

    public static void bersihkanLayar() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void exportTugas(ArrayList<String> tugas, ArrayList<LocalDate> Deadline, DateTimeFormatter outputFormat) {
        if (tugas.isEmpty()) {
            System.out.println("Belum ada tugas untuk diexport....");
            return;
        }

        try {
            FileWriter writer = new FileWriter("daftar_tugas.txt");
            for (int i = 0; i < tugas.size(); i++) {
                writer.write((i + 1) + ") " + tugas.get(i) + " | Deadline : " + Deadline.get(i).format(outputFormat) + "\n");
            }
            writer.close();
            System.out.println("Tugas berhasil diexport ke daftar_tugas.txt");
        } catch (IOException e) {
            System.out.println("Gagal export tugas ke file");
        }
    }

    public static void tampilkanTugas(ArrayList<String> tugas, ArrayList<LocalDate> Deadline, ArrayList<Integer> urutan, DateTimeFormatter outputFormat) {
        for (int i = 0; i < urutan.size(); i++) {
            int idx = urutan.get(i);
            System.out.println((i + 1) + ")" + tugas.get(idx) + "| Deadline   : " + Deadline.get(idx).format(outputFormat));
        }
    }

}