package Finalbos;

import java.util.Scanner;
public class ArjunoTiket {
       public static void userRegisterIndo(String name, int age,boolean origin, String gender, int timMember) {
        System.out.print("Welcome to Arjuno Tiketing App"+ name +"!");
        
       
        if (origin){
            System.out.println("Selamat datang, kak "+ name + "di Aplikasi Tiketing Gunung Arjuno kami");
        }
        if (age >=17 && age <=50){
            System.out.println("Jaga keselamatan dan semangat ingat jangan tinggalkan apapun selain jejak");
        } else {
            System.out.println("Warning Pastikan memiliki surat izin dari keluarga dan surat sehat terbaru!!!");
        }

        System.out.println("====Harga Tiket Jalur/Hari====");

        System.out.println("===========Week Day===========");
        System.out.println("1. Sumber Brantas - Rp. 25.000");
        System.out.println("2. Tretes         - Rp. 25.000");
        System.out.println("3. Tambaksari     - Rp. 10.000");
        System.out.println("4. Lawang         - Rp. 25.000");

        System.out.println("===========Week End===========");
        System.out.println("1. Sumber Brantas - Rp. 25.000");
        System.out.println("2. Tretes         - Rp. 25.000");
        System.out.println("3. Tambaksari     - Rp. 15.000");
        System.out.println("4. Lawang         - Rp. 25.000");

        System.out.println("==========Biaya tambahan==========");
        System.out.println("1. Sumber Brantas - Rp. 25.000");
        System.out.println("   a. Asuransi pendakian   - Rp.10.000");
        System.out.println("   b. Gelang Pendakian     - Rp.15.000");
        System.out.println("   c. Tiket masuk Brakseng - Rp.5.000");
        System.out.println("   d. Ojek mobil pick-up   - Rp.30.000");
        System.out.println("   e. Parkir Kendaraan     - Rp.10.000");
        System.out.println("   f. Jasa Porter          - Rp.450.000");
        
        System.out.println("2. Tretes         - Rp. 25.000");
        System.out.println("   a. Asuransi pendakian   - Rp.10.000");
        System.out.println("   b. Surat Ket.Sehat      - Rp.30.000");
        System.out.println("   c. Retribusi kamera     - Rp.150.000");
        System.out.println("   d. Ojek pos 1           - Rp.35.000");
        System.out.println("   e. Parkir Kendaraan     - Rp.10.000");
        System.out.println("   f. Jasa Porter          - Rp.500.000");
        System.out.println("   g. Jasa Guide           - Rp.600.000");
        
        System.out.println("3. Tambaksari     - Rp. 15.000");
        System.out.println("   a. Asuransi pendakian   - Rp.10.000");
        System.out.println("   b. Retribusi/kas desa   - Rp.10.000");
        System.out.println("   c. Retribusi kamera     - Rp.150.000");
        System.out.println("   d. Ojek ke basecamp     - Rp.35.000");
        System.out.println("   e. Parkir Kendaraan     - Rp.10.000");
        System.out.println("   f. Jasa Porter          - Rp.250.000");
        System.out.println("   g. Jasa Guide           - Rp.400.000");
        
        System.out.println("4. Lawang         - Rp. 25.000");
        System.out.println("   a. Asuransi pendakian   - Rp.10.000");
        System.out.println("   b. Tiket kebun teh      - Rp.25.000");
        System.out.println("   c. Surat Ket. Sehat     - Rp.35.000");
        System.out.println("   d. Ojek pintu rimba     - Rp.35.000");
        System.out.println("   e. Parkir Kendaraan     - Rp.10.000");
        System.out.println("   f. Jasa Porter          - Rp.350.000");
        System.out.println("   g. Jasa Guide           - Rp.550.000");

        
        }

        public static void userRegister(String name, int age, boolean origin, String gender, int teamMember) {
        System.out.println("Welcome to the Arjuno Ticketing App, " + name + "!");
        if (origin){
            System.out.println("Welcome, " + name + ", to our Mount Arjuno Ticketing App");
        }
        if (age >= 17 && age <= 48){
            System.out.println("Keep your Spirit and leave nothing but footprints");
        } else {
            System.out.println("Warning! Make sure you have a permit form your Family and an up-to-date health certificate!!!");
        }

        System.out.println("====Ticket Price per Trail/Day====");

        System.out.println("===========Weekday===========");
        System.out.println("1. Sumber Brantas - Rp. 25.000");
        System.out.println("2. Tretes         - Rp. 25.000");
        System.out.println("3. Tambaksari     - Rp. 10.000");
        System.out.println("4. Lawang         - Rp. 25.000");

        System.out.println("===========Weekend===========");
        System.out.println("1. Sumber Brantas - Rp. 25.000");
        System.out.println("2. Tretes         - Rp. 25.000");
        System.out.println("3. Tambaksari     - Rp. 15.000");
        System.out.println("4. Lawang         - Rp. 25.000");

        System.out.println("=============Additional Fees==============");
        System.out.println("1. Sumber Brantas - Rp. 25.000");
        System.out.println("   a. Hiking insurance         - Rp.10.000");
        System.out.println("   b. Hiking wristband         - Rp.15.000");
        System.out.println("   c. Brakseng entrance ticket - Rp.5.000");
        System.out.println("   d. Pick-up truck ride       - Rp.30.000");
        System.out.println("   e. Vehicle parking          - Rp.10.000");
        System.out.println("   f. Porter service           - Rp.450.000");

        System.out.println("2. Tretes         - Rp. 25.000");
        System.out.println("   a. Hiking insurance         - Rp.10.000");
        System.out.println("   b. Health certificate       - Rp.30.000");
        System.out.println("   c. Camera fee               - Rp.150.000");
        System.out.println("   d. Bike taxi to Post 1      - Rp.35.000");
        System.out.println("   e. Vehicle parking          - Rp.10.000");
        System.out.println("   f. Porter service           - Rp.500.000");
        System.out.println("   g. Guide service            - Rp.600.000");

        System.out.println("3. Tambaksari     - Rp. 15.000");
        System.out.println("   a. Hiking insurance         - Rp.10.000");
        System.out.println("   b. Village fee/fund         - Rp.10.000");
        System.out.println("   c. Camera fee               - Rp.150.000");
        System.out.println("   d. Bike taxi to basecamp    - Rp.35.000");
        System.out.println("   e. Vehicle parking          - Rp.10.000");
        System.out.println("   f. Porter service           - Rp.250.000");
        System.out.println("   g. Guide service            - Rp.400.000");

        System.out.println("4. Lawang         - Rp. 25.000");
        System.out.println("   a. Hiking insurance         - Rp.10.000");
        System.out.println("   b. Tea plantation ticket    - Rp.25.000");
        System.out.println("   c. Health certificate       - Rp.35.000");
        System.out.println("   d. Bike taxi to forest gate - Rp.35.000");
        System.out.println("   e. Vehicle parking          - Rp.10.000");
        System.out.println("   f. Porter service           - Rp.350.000");
        System.out.println("   g. Guide service            - Rp.550.000");
        }

        public static int calculateTiketPriceWeekDay(int menuChoice, int itemCount){
            int[] itemPrices = {25000,25000,10000,25000};
            int tiketPrice= itemPrices[menuChoice-1]* itemCount;
            return tiketPrice;
        }
        public static int calculateTiketPriceWeekEnd(int menuChoice, int itemCount){
            int[] itemPrices = {25000,25000,15000,25000};
            int tiketPrice= itemPrices[menuChoice-1]* itemCount;
            return tiketPrice;
        }

        public static int memberTiketingEng(int totaltiket, int teamMember){
            int memberTiketing = totaltiket * teamMember;
            return memberTiketing;
        }

        public static int memberTiketingInd(int totaltiket, int tiMember){
            int memberTiketing = totaltiket * tiMember;
            return memberTiketing;
        }
      

         
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Weekday/weekend");
            boolean day = sc.nextLine().equalsIgnoreCase("weekday");
            System.out.print("Origin Indonesian? (y/n)");
            boolean origin = sc.nextLine().equalsIgnoreCase("y");
            
            

            if(origin){
                System.out.print(" Nama: ");
                String nama = sc.nextLine();
                System.out.print(" Jenis Kelamin: ");
                String gender = sc.nextLine();
                System.out.print(" Umur: ");
                int umur = sc.nextInt();
                System.out.print(" Jumlah anggota tim:");
                int timMember = sc.nextInt();
            
                System.out.println();
                userRegisterIndo(nama, umur, origin, gender, timMember);

                System.out.println();
                System.out.println();
                memberTiketingInd(umur, timMember);
            }else{
                System.out.print(" Name: ");
                String name = sc.nextLine();
                System.out.print(" Gender: ");
                String gender = sc.nextLine();
                System.out.print(" Age: ");
                int age = sc.nextInt();
                System.out.print(" Team Member:");
                int teamMember = sc.nextInt();

                System.out.println();
                userRegister(name,age, origin, gender, teamMember);

                System.out.println();
                memberTiketingEng(age, teamMember);

            }
                 
        }
    }

