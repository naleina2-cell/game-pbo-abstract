public class Nagaa extends Musuhh implements bisaterbang{
    public Nagaa() { 
        super("Naga Api Hitam", 500);
    }
    @Override
    public void suarakhas() {
        System.out.println(this.namaMusuhh + ": *Rooaarrrr...*");
    }
    public void serangPemain() {
        System.out.println(this.namaMusuhh + " menyemburkan nafas api dari udara!Player -50 HP");
    }
    @Override
    public void lepaslandas() {
        System.out.println(this.namaMusuhh + " lepas landas ke udara, siap untuk serangan udara!");
    }

    @Override
    public void seranganudara() {
        System.out.println(this.namaMusuhh + " menyemburkan badai api! Pemain -80 HP.");
    }
}