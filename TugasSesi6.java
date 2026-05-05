import java.util.Scanner;

// Interface Laptop
interface Laptop {
    int MAX_VOL = 100;
    int MIN_VOL = 0;

    void powerOn();
    void powerOff();
    void volumeUp();
    void volumeDown();
}

// Class LaptopUser
class LaptopUser {
    private Laptop laptop;

    public LaptopUser(Laptop laptop) {
        this.laptop = laptop;
    }

    public void turnOnLaptop() {
        laptop.powerOn();
    }

    public void turnOffLaptop() {
        laptop.powerOff();
    }

    public void makeLaptopLouder() {
        laptop.volumeUp();
    }

    public void makeLaptopSilence() {
        laptop.volumeDown();
    }
}

// Class Lenovo
class Lenovo implements Laptop {
    private int volume;
    private boolean isPowerOn;

    public Lenovo() {
        this.volume = 50;
        this.isPowerOn = false;
    }

    @Override
    public void powerOn() {
        isPowerOn = true;
        System.out.println("Laptop Lenovo berhasil dinyalakan.");
    }

    @Override
    public void powerOff() {
        isPowerOn = false;
        System.out.println("Laptop Lenovo berhasil dimatikan.");
    }

    @Override
    public void volumeUp() {
        if (isPowerOn) {
            if (volume >= MAX_VOL) {
                System.out.println("Volume Lenovo sudah maksimal.");
            } else {
                volume += 10;

                if (volume > MAX_VOL) {
                    volume = MAX_VOL;
                }

                System.out.println("Volume Lenovo sekarang: " + volume);
            }
        } else {
            System.out.println("Laptop Lenovo belum menyala. Silakan input ON terlebih dahulu.");
        }
    }

    @Override
    public void volumeDown() {
        if (isPowerOn) {
            if (volume <= MIN_VOL) {
                System.out.println("Volume Lenovo sudah minimal.");
            } else {
                volume -= 10;

                if (volume < MIN_VOL) {
                    volume = MIN_VOL;
                }

                System.out.println("Volume Lenovo sekarang: " + volume);
            }
        } else {
            System.out.println("Laptop Lenovo belum menyala. Silakan input ON terlebih dahulu.");
        }
    }
}

// Class Toshiba
class Toshiba implements Laptop {
    private int volume;
    private boolean isPowerOn;

    public Toshiba() {
        this.volume = 40;
        this.isPowerOn = false;
    }

    @Override
    public void powerOn() {
        isPowerOn = true;
        System.out.println("Laptop Toshiba berhasil dinyalakan.");
    }

    @Override
    public void powerOff() {
        isPowerOn = false;
        System.out.println("Laptop Toshiba berhasil dimatikan.");
    }

    @Override
    public void volumeUp() {
        if (isPowerOn) {
            if (volume >= MAX_VOL) {
                System.out.println("Volume Toshiba sudah maksimal.");
            } else {
                volume += 10;

                if (volume > MAX_VOL) {
                    volume = MAX_VOL;
                }

                System.out.println("Volume Toshiba sekarang: " + volume);
            }
        } else {
            System.out.println("Laptop Toshiba belum menyala. Silakan input ON terlebih dahulu.");
        }
    }

    @Override
    public void volumeDown() {
        if (isPowerOn) {
            if (volume <= MIN_VOL) {
                System.out.println("Volume Toshiba sudah minimal.");
            } else {
                volume -= 10;

                if (volume < MIN_VOL) {
                    volume = MIN_VOL;
                }

                System.out.println("Volume Toshiba sekarang: " + volume);
            }
        } else {
            System.out.println("Laptop Toshiba belum menyala. Silakan input ON terlebih dahulu.");
        }
    }
}

// Class MacBook
class MacBook implements Laptop {
    private int volume;
    private boolean isPowerOn;

    public MacBook() {
        this.volume = 60;
        this.isPowerOn = false;
    }

    @Override
    public void powerOn() {
        isPowerOn = true;
        System.out.println("MacBook berhasil dinyalakan.");
    }

    @Override
    public void powerOff() {
        isPowerOn = false;
        System.out.println("MacBook berhasil dimatikan.");
    }

    @Override
    public void volumeUp() {
        if (isPowerOn) {
            if (volume >= MAX_VOL) {
                System.out.println("Volume MacBook sudah maksimal.");
            } else {
                volume += 10;

                if (volume > MAX_VOL) {
                    volume = MAX_VOL;
                }

                System.out.println("Volume MacBook sekarang: " + volume);
            }
        } else {
            System.out.println("MacBook belum menyala. Silakan input ON terlebih dahulu.");
        }
    }

    @Override
    public void volumeDown() {
        if (isPowerOn) {
            if (volume <= MIN_VOL) {
                System.out.println("Volume MacBook sudah minimal.");
            } else {
                volume -= 10;

                if (volume < MIN_VOL) {
                    volume = MIN_VOL;
                }

                System.out.println("Volume MacBook sekarang: " + volume);
            }
        } else {
            System.out.println("MacBook belum menyala. Silakan input ON terlebih dahulu.");
        }
    }
}

// Class utama
public class TugasSesi6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("======================================");
        System.out.println("        PROGRAM INTERFACE LAPTOP      ");
        System.out.println("======================================");

        System.out.println("Pilih merk laptop:");
        System.out.println("1. Lenovo");
        System.out.println("2. Toshiba");
        System.out.println("3. MacBook");
        System.out.print("Masukkan pilihan laptop: ");

        int pilihanLaptop = input.nextInt();
        input.nextLine();

        Laptop laptop;

        if (pilihanLaptop == 1) {
            laptop = new Lenovo();
            System.out.println("Anda memilih laptop Lenovo.");
        } else if (pilihanLaptop == 2) {
            laptop = new Toshiba();
            System.out.println("Anda memilih laptop Toshiba.");
        } else if (pilihanLaptop == 3) {
            laptop = new MacBook();
            System.out.println("Anda memilih MacBook.");
        } else {
            laptop = new Lenovo();
            System.out.println("Pilihan tidak tersedia. Program otomatis menggunakan Lenovo.");
        }

        LaptopUser user = new LaptopUser(laptop);

        String perintah;

        do {
            System.out.println();
            System.out.println("========== MENU ==========");
            System.out.println("ON   : Menyalakan laptop");
            System.out.println("OFF  : Mematikan laptop");
            System.out.println("UP   : Menambah volume");
            System.out.println("DOWN : Mengurangi volume");
            System.out.println("EXIT : Keluar program");
            System.out.print("Masukkan perintah: ");

            perintah = input.nextLine().toUpperCase();

            switch (perintah) {
                case "ON":
                    user.turnOnLaptop();
                    break;

                case "OFF":
                    user.turnOffLaptop();
                    break;

                case "UP":
                    user.makeLaptopLouder();
                    break;

                case "DOWN":
                    user.makeLaptopSilence();
                    break;

                case "EXIT":
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Perintah tidak dikenal. Gunakan ON, OFF, UP, DOWN, atau EXIT.");
                    break;
            }

        } while (!perintah.equals("EXIT"));

        input.close();
    }
}
    

