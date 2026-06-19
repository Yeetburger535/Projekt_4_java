import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public class Projekt4_2 {
    public static void kompresuj(String plikWejsciowy, String plikWyjsciowy) {

        try (FileInputStream fis = new FileInputStream(plikWejsciowy);
             FileOutputStream fos = new FileOutputStream(plikWyjsciowy);
             GZIPOutputStream gzipOS = new GZIPOutputStream(fos)) {

            byte[] bufor = new byte[1024];
            int odczytaneBajty;

            while ((odczytaneBajty = fis.read(bufor)) != -1) {
                gzipOS.write(bufor, 0, odczytaneBajty);
            }

            System.out.println("Zakończono kompresję pliku: " + plikWyjsciowy);

        } catch (IOException e) {
            System.err.println("Wystąpił błąd podczas kompresji: " + e.getMessage());
        }
    }

    public static void dekompresuj(String plikWejsciowy, String plikWyjsciowy) {
        try (FileInputStream fis = new FileInputStream(plikWejsciowy);
             GZIPInputStream gzipIS = new GZIPInputStream(fis);
             FileOutputStream fos = new FileOutputStream(plikWyjsciowy)) {

            byte[] bufor = new byte[1024];
            int odczytaneBajty;

            while ((odczytaneBajty = gzipIS.read(bufor)) != -1) {
                fos.write(bufor, 0, odczytaneBajty);
            }

            System.out.println("Zakończono dekompresję pliku: " + plikWyjsciowy);

        } catch (IOException e) {
            System.err.println("Wystąpił błąd podczas dekompresji: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        String plikZrodlowy = "testowy.txt";
        String plikSkompresowany = "testowy.txt.gz";
        String plikRozpakowany = "rozkpakowany_testowy.txt";

        System.out.println("Rozpoczynanie operacji...");

        kompresuj(plikZrodlowy, plikSkompresowany);

        dekompresuj(plikSkompresowany, plikRozpakowany);
    }
}