package View;

import Controller.devicecontroller;
import Model.*;

public class deviceview {
    private devicecontroller controller;

    public deviceview(devicecontroller controller) {
        this.controller = controller;
    }

    public void render() {
        int menu = getMenuInput();
        while (menu != 0) {
            handleMenu(menu);
            try {
                menu = getMenuInput();
                if (menu != 1 || menu !=2 || menu !=3 || menu !=0 ) {
                    throw new InvalidInputException(null);
                }
            } catch (InvalidInputException e) {
                e.getMessage();
            }
            
        }
    }

    private int getMenuInput() {
        
        System.out.println("\n=== MENU ===");
        System.out.println("1. Tambah device");
        System.out.println("2. Tampilkan Semua device");
        System.out.println("tampilkan semua device terurut berdasarkan OS");
        System.out.println("0. Keluar");
        System.out.print("Pilih: ");
        return CLIUtils.getInt();
    }

    private int gettipeos() {
        System.out.println("\n=== PILIH JENIS OS ===");
        System.out.println("1. Windows");
        System.out.println("2. Ubuntu");
        System.out.println("3. Fedora");
        System.out.print("Pilih: ");
        return CLIUtils.getInt();
    }

    private void handleMenu(int menu) {
        switch (menu) {
            case 1 -> tambahFurnitur();
            case 2 -> controller.tampilkanSemua();
            default -> System.out.println("Menu tidak dikenal.");
        }
    }

    private void tambahFurnitur() {
        int jenis = gettipeos();
        System.out.print("Masukkan versi: ");
        double versi = CLIUtils.getDouble();
        String jeniss = "";
        try {
        if (jenis == 1) {
            jeniss = "windows";
        }
        else if (jenis == 2) {
            jeniss ="ubuntu";
        }
        else if (jenis == 3) {
            jeniss = "fedora";
        }
        else if (jenis == 4){
           throw new InvalidOSException(jeniss);
        }
        
        }
        catch(InvalidOSException e){
            e.getMessage();
        }
       



        switch (jenis) {
            case 1 -> {
                controller.tambahdevice(new windows(jeniss, versi));
            }
            case 2 -> {
                 controller.tambahdevice(new ubuntu(jeniss, versi));
            }
            case 3 -> {
                System.out.print("Jumlah laci: ");
                 controller.tambahdevice(new fedora(jeniss, versi));
            }
            default -> System.out.println("Jenis furnitur tidak valid.");
        }
    }
    public static void main(String[] args) {
 Controller.devicecontroller controller = new Controller.devicecontroller();
    deviceview view = new deviceview(controller);
    view.render();
}

}
