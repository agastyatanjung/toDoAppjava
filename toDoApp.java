import java.util.Scanner;
import java.util.ArrayList;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;




public class toDoApp {

   

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> tugas = new ArrayList<>();
        ArrayList<LocalDate> Deadline = new ArrayList<>();
        DateTimeFormatter outputFormat = DateTimeFormatter.ofPattern("dd MMMM yyyy");
        int pilihan;
        boolean sistemMulai = true;
            
        
        do {
            System.out.println("Tekan Enter untuk mulai program...");
            input.nextLine();
            System.out.println("Navigation Menu");
            System.out.println("");
            System.out.println("1. Tambah Tugas");
            System.out.println("2. Lihat Semua Tugas");
            System.out.println("3. Hapus Tugas");
            System.out.println("4. Kembali");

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
                    try {
                    System.out.println("Masukkan Deadline Tugas");
                    
                    System.out.println("Masukkan Tahun (contoh: 2026)      :");
                    int tahun = Integer.parseInt(input.nextLine().trim());
                    System.out.println("Masukkan Nomor Bulan (1-12)     :");
                    int bulan = Integer.parseInt(input.nextLine().trim());
                    System.out.println("Masukkan Tanggal (1-31)     :");
                    int hari = Integer.parseInt(input.nextLine().trim());
                    
                    LocalDate tanggalLokal = LocalDate.now();                    
                    LocalDate tanggal = LocalDate.of(tahun, bulan, hari);
                    
                    // MENGECEK TANGGAL
                    if (tanggal.isBefore(tanggalLokal)){
                        System.out.println("Deadline tidak boleh sebelum hari ini! (" + tanggalLokal.format(outputFormat) + ")");
                        break;
                    } 
                
                    Deadline.add(tanggal);
                    tugas.add(tambah);
                    System.out.println("Tugas Berhasil Dimasukkan!");                    
                } catch(NumberFormatException e) {
                    System.out.println("Input tanggal, bulan, dan tahun harus berupa angka");
                } catch(DateTimeException e) {
                    System.out.println("Kombinasi tanggal, bulan, atau tahun tidak valid");
                }

                    break;
            
            case 2:
                if(tugas.isEmpty()) {
                    System.out.println("Belum ada tugas....");
                } else {
                    for(int i = 0 ;i < tugas.size(); i++) {
                        System.out.println((i + 1) + ")" + tugas.get(i) + "| Deadline   : " + Deadline.get(i).format(outputFormat));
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


                default:
                System.out.println("Pilihan tidak tersedia");
            }




        } while(sistemMulai);



        input.close();
    }




}