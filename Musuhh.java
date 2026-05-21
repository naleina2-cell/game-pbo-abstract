import java.io.Serializable; 
public abstract class Musuhh implements Serializable {
    protected String namaMusuhh;
    protected int health_Point;

    public Musuhh(String name, int hp) {
        this.namaMusuhh = name;
        this.health_Point = hp;
    }

    public void terimaDamage(int damagee) {
        this.health_Point -= damagee;
        System.out.println(this.namaMusuhh + " terkena serangan biasa. Sisa HP: " + this.health_Point);
    }
    public abstract void serangPemain();
    public abstract void suarakhas();
    public void jatuhkanItem() {
        System.out.println(this.namaMusuhh + " tidak menjatuhkan item apapun.");
    }
}
