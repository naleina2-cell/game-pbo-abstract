import java.io.";
import java.util.ArrayList;

public class SistemPenyimpanan {
    private static final String NAMA_FILE = "data_game.ser";
    public static void simpanGame(ArrayList<Musuhh> dataMonster) {
        try{
            FileOutputStream fileOut = new FileOutputStream(NAMA_FILE);
            ObjectOutputStream objectOut = new ObjectOutputStream(fileOut);

            objectOut.writeObject(dataMonster);
            objectOut.close();
            fileOut.close();

            System.out.println("[SISTEM] Progress permainan berhasil disimpan.");

        } catch (Exception e) {
            System.out.println("[SISTEM] Gagal menyimpan progress permainan: " + e.getMessage());  
        }
    }
    public static ArrayList<Musuhh> loadGame() {
        try{
            FileInputStream fileIn = new FileInputStream(NAMA_FILE);
            ObjectInputStream objectIn = new ObjectInputStream(fileIn);

            ArrayList<Musuhh> dataTermuat = (ArrayList<Musuhh>) objectIn.readObject();
            objectIn.close();
            fileIn.close();

            System.out.println("[SISTEM] Progress permainan berhasil dimuat.");
            return dataTermuat;
        } catch (IOException e|ClassNotFoundException e) {
            System.out.println("[SISTEM] Tidak ada save data. Memulai game baru. ");
        }
        return dataTermuat;
    }
}