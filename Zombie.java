public class Zombie extends Musuhh {
    public Zombie() {
        super("Zombie Merangkak", 150);
    }
    @Override
    public void suarakhas() {
        System.out.println(this.namaMusuhh + ": Groarr...brainsss...");
    }
    public void serangPemain() {
        System.out.println(this.namaMusuhh + "menyerang! HP pemain berkurang 20.");
    }
}