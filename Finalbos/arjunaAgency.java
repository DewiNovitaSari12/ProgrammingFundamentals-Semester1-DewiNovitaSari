package Finalbos;

import java.util.Scanner;

public class arjunaAgency{
    
    public static void main(String[] args) {
        int language = LanguageSettings();
        int menu_choice = 0;
        String choice = "no";
        
        if (language < 1 || language > 2){
            System.out.println("Invalid input!");
        }else{
            do {
                menu_choice = Menu(language);
                switch(menu_choice) {
                    case 1:
                        FormRegist(language);
                        break;
                    case 2:
                        CampLists(language);
                        break;
                    case 3:
                        break;
                    case 4:
                        if(language == 1){
                            System.out.println("********** Terima Kasih Atas Kunjungan Anda! **********");
                        }else{
                            System.out.println("********** Thank you for your visitation! **********");
                        }
                    default:
                        break;
                }
            }
            while (menu_choice != 4);
        }
    }
    
    public static int LanguageSettings(){
        int language = 0;
        Scanner input = new Scanner(System.in);
        System.out.println("\n=== Select your language ===");
        System.out.println("1. Indonesian");
        System.out.println("2. English");
        System.out.println("............................");
        System.out.print("Input number only 1 or 2: ");
        language = input.nextInt();
        return language;
    }
    
    public static void CampLists(int language) {
        System.out.println("\n............................");
        String[][] camps = {
            {"Pet Bocor", "Kokopan", "Pondokan", "Limbah Kidang", "Pasar Dieng"}, 
            {"Goa Ontoboego", "Tampuono", "Eyang Sakri", "Eyang Semar", "Mangkutoromo", "Candi Sepilar", "Jawa Dipa", "Plawangan"}, 
            {"Alang-alang", "Lincing", "Mahapena", "Gombes", "Plawangan"},
            {"Brakseng", "Watu Gede", "Daplang", "Lembah Lengkehan", "Lapang Kotak", "Pasar Dieng"}
        };
        
        String[] camps_address_idn = {"Pecalukan Barat, Pecalukan, Prigen, Kabupaten Pasuruan, Jawa Timur", "Tambakwatu, Tambak Sari, Kecamatan Purwodadi, Pasuruan, Jawa Timur", "Gemuk Utara, Wonorejo, Lawang, Kabupaten Malang, Jawa Timur", "Jl. Raya Sumber Brantas No. 246, Sumber Brantas, Kecamatan Bumiaji, Kota Batu, Jawa Timur"};
        String[] tracks = {"Tretes", "Tambaksari", "Wonorejo", "Sumberbrantas"};
        String[] camps_address_en = {"Pecalukan Barat, Pecalukan, Prigen, Pasuruan Regency, East Java", "Tambakwatu, Tambak Sari, Purwodadi Subdistrict, Pasuruan, East Java", "Gemuk Utara, Wonorejo, Lawang, Malang Regency, East Java", "Jl. Raya Sumber Brantas No. 246, Sumber Brantas, Bumiaji District, Batu City, East Java"};
        
        for (int i = 0; i < camps.length; i++) {
            if(language == 1) {
                System.out.println("\nVia: " + tracks[i] + "\nAlamat: " + camps_address_idn[i]);
            }else{
                System.out.println("\nVia: " + tracks[i] + "\nAddress: " + camps_address_en[i]);
            }
            System.out.println("\n..............................................");
            for (int j = 0; j < camps[i].length; j++) {
                System.out.print("Pos " + (j + 1) + ": " + camps[i][j] + "\n");
            }
        }
    }
    
    public static int Menu(int language) {
        Scanner input = new Scanner(System.in);
        int choice = 0;
        if (language == 1) {
            System.out.println("\nSelamat datang di agensi gunung arjuna. Apa yang dapat kami bantu?");
            System.out.println("\n=====  Menu  =====");
            System.out.println("1. Registrasi");
            System.out.println("2. Jalur Pendakian");
            System.out.println("3. Daftar Harga");
            System.out.println("4. Keluar");
            System.out.println("...................");
            System.out.print("Pilihan (mohon untuk masukkan angka)? ");
            choice = input.nextInt();
        }else if (language == 2){
            System.out.println("\nWelcome to the Mount Arjuna's Agency. How can we help you?");
            System.out.println("\n=====  Menu  =====");
            System.out.println("1. Registration");
            System.out.println("2. Tracking");
            System.out.println("3. Price List");
            System.out.println("4. Exit");
            System.out.println("...................");
            System.out.print("Choice (please to input number only)? ");
            choice = input.nextInt();
        } else{
            System.out.println("Invalid Input!");
        }return choice;
    }
    
    public static void FormRegist(int language) {
        Scanner input = new Scanner(System.in);
        String names, gender, participant[][], origin;
        int age, total_participant, track = 0, night = 0;
        double sum = 0;
        if (language == 1){
            System.out.println("\n===== Mohon Untuk Mengisi Form Berikut =====");
            System.out.print("\nBerapa banyak jumlah peserta yang akan ikut pendakian ini? ");
            total_participant = input.nextInt();
            input.nextLine();
            if(total_participant > 1){
                participant = new String[total_participant][4];
                for(int i = 0; i < participant.length; i++){
                    System.out.println("\n===== Biodata Peserta ke-" + (1+i) + " =====");
                    for(int j = 0; j < participant[i].length; j++){
                        switch(j){
                            case 0:
                                System.out.print((j+1) + ". Nama\t: ");
                                names = input.nextLine();
                                participant[i][j] = names;
                                break;
                            case 1:
                                System.out.print((j+1) + ". Jenis Kelamin\t: ");
                                gender = input.nextLine();
                                participant[i][j] = gender; 
                                break;
                            case 2:
                                System.out.print((j+1) + ". Usia\t: ");
                                age = input.nextInt();
                                input.nextLine();
                                String age_string = Integer.toString(age);
                                participant[i][j] = age_string; 
                                break;
                            case 3:
                                System.out.print((j+1) + ". Asal Negara\t: ");
                                origin = input.nextLine();
                                participant[i][j] = origin; 
                                break;
                            default:
                                break;
                        }
                    }
                }
                System.out.println("\n===== JALUR =====");
                System.out.println("1. Tretes");
                System.out.println("2. Tambaksari");
                System.out.println("3. Wonorejo");
                System.out.println("4. Sumberbrantas");
                System.out.println("....................");
                System.out.println("\n Jalur apa yang dipilih? Masukkan angka! ");
                track = input.nextInt();
                System.out.println("\n Berapa malam yang direncanakan untuk mencapai puncak? Masukkan angka! ");
                night = input.nextInt();
                sum = SumFee(total_participant, night, track);
                Invoice(total_participant, participant, sum, track);
            }else{
                System.out.println("");
            }
        }else{
            // Language English
        }
    }
    
    public static double SumFee (int participant, int night, int track){
        double[] entry_fee = {25000, 40000, 25000, 30000};
        double parking_fee = 5000;
        double sum = 0;
        sum = (entry_fee[track] * participant * night) + (parking_fee * participant * night);
        return sum;
    }
    
    public static void Invoice(int participant, String[][] participants, double total, int track){
        String[] tracks = {"Tretes", "Tambaksari", "Wonorejo", "Sumberbrantas"};
        if(participant > 1){
            for(int i = 0; i < participants.length; i++){
                System.out.println("\n===== Biodata Peserta ke-" + (1+i) + " =====");
                for(int j = 0; j < participants[i].length; j++){
                    switch(j){
                        case 0:
                            System.out.print((j+1) + ". Nama\t: " + participants[i][j]);
                            break;
                        case 1:
                            System.out.print((j+1) + ". Jenis Kelamin\t: " + participants[i][j]);
                            break;
                        case 2:
                            System.out.print((j+1) + ". Usia\t: " + participants[i][j]);
                            break;
                        case 3:
                            System.out.print((j+1) + ". Asal Negara\t: " + participants[i][j]);
                            break;
                        default:
                            break;
                    }
                }
            }
            System.out.println("\nTrack yang dipilih: " + tracks[(track-1)]);
            System.out.println("\nTotal yang harus dibayarkan: Rp." + total);
        }
        
        else{
            System.out.println("");
        }
    }
}