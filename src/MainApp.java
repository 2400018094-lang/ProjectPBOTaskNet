package tasknest;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        TaskManager manager = new TaskManager();
        int choice;

        do {
            System.out.println("\n=== TASKNEST ===");
            System.out.println("1. Tambah Tugas Personal");
            System.out.println("2. Tambah Tugas Grup");
            System.out.println("3. Lihat Semua Tugas");
            System.out.println("4. Tandai Tugas Selesai");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Judul tugas: ");
                    manager.addTask(new PersonalTask(input.nextLine()));
                    break;

                case 2:
                    System.out.print("Judul tugas: ");
                    String title = input.nextLine();
                    System.out.print("Nama grup: ");
                    manager.addTask(new GroupTask(title, input.nextLine()));
                    break;

                case 3:
                    manager.showTasks();
                    break;

                case 4:
                    manager.showTasks();
                    System.out.print("Nomor tugas: ");
                    manager.finishTask(input.nextInt() - 1);
                    break;
            }
        } while (choice != 0);

        System.out.println("Terima kasih!");
    }
}
