package Login;

import java.util.ArrayList;

public class AkunManager {

    private static ArrayList<Akun> daftarAkun = new ArrayList<>();

    // Akun awal
    static {
        daftarAkun.add(new Akun("NAUFAL", "469", Role.PEMBELI));
        daftarAkun.add(new Akun("IAN", "466", Role.PENJUAL));
    }

    // REGISTRASI PEMBELI
    public static boolean registerPembeli(String username, String password) {
        for (Akun a : daftarAkun) {
            if (a.getUsername().equals(username)) {
                return false; // username sudah ada
            }
        }
        daftarAkun.add(new Akun(username, password, Role.PEMBELI));
        return true;
    }

    // LOGIN (PEMBELI / PENJUAL)
    public static boolean login(String username, String password, Role role) {
        for (Akun a : daftarAkun) {
            if (a.getUsername().equals(username)
                    && a.getPassword().equals(password)
                    && a.getRole() == role) {
                return true;
            }
        }
        return false;
    }

    public static Akun loginAkun(String username, String password, Role role) {
        for (Akun a : daftarAkun) {
            if (a.getUsername().equals(username)
                    && a.getPassword().equals(password)
                    && a.getRole() == role) {
                return a; // return akun
            }
        }
        return null;
    }
}