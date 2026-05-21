public class Slimee extends Musuhh implements bisaloot {
    public Slimee() {
        super("Slimee Asam", 50);
    }
    @Override
    public void suarakhas() {
        System.out.println(this.namaMusuhh + ": blub..blub..blub...");
    }
    public void serangPemain(){
        System.out.println(this.namaMusuhh + "melompat dan meyiram cairan asam! Player -15 HP");
}
    @Override
    public void jatuhkanItem() {
        System.out.println(this.namaMusuhh + " menjatuhkan sebuah botol cairan asam! Player -5 HP");
    }
}