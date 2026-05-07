public class Musuh {
    protected String namaMusuh;
    protected int healthPoint;

    public Musuh() {
        this.namaMusuh = "Musuh";
        this.healthPoint = 100;
     }
    public void serang() {
        System.out.println(this.namaMusuh + " menyerang! Pemain kehilangan 10 HP.");
    }
    public void serang(String elemensihir) {
        System.out.println(this.namaMusuh + " mengeluarkan sihir " + elemensihir + "! Pemain kehilangan 30 HP.");
    }
    public void terimaDamage(int damage) {
        this.healthPoint -= damage;
        System.out.println(this.namaMusuh + " terkena serangan biasa. Sisa HP: " + this.healthPoint);
    }
}
