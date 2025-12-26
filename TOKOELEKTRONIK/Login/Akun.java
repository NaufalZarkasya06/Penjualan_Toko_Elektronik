package Login;

public class Akun {
    private String username;
    private String password;
    private Role role;
    private int saldo; // saldo hanya berlaku untuk pembeli

    public Akun(String username, String password, Role role) {
        this.username = username;
        this.password = password;
        this.role = role;
        this.saldo = role == Role.PEMBELI ? 1000000 : 0; // saldo awal pembeli Rp 1.000.000
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public Role getRole() { return role; }

    // Saldo
    public int getSaldo() { return saldo; }
    public void setSaldo(int saldo) { this.saldo = saldo; }
    public void kurangiSaldo(int jumlah) { this.saldo -= jumlah; }
}
