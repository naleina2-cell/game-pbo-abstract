public class slime extends Musuh {
    public slime() {
        this.namaMusuh = "Slime Berlendir";
        this.healthPoint = 50;
    }
    @Override
public void terimaDamage(int damage) {
    super.terimaDamage(damage);
    System.out.println("Efek Pasif: " + this.namaMusuh + " membelah diri menjadi dua karena diserang!");
}
}