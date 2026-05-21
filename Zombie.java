public class Zombie extends Musuhh implements bisaloot {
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
    @Override
    public void jatuhkanItem() {
        System.out.println(this.namaMusuhh + " menjatuhkan sebuah liur! Player -10 HP");
    }
}