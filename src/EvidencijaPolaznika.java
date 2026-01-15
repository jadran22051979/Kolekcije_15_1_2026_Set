import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class EvidencijaPolaznika {

    private static Set<Polaznik> polaznici = new HashSet<>();
    private static Scanner scanner = new Scanner(System.in);
   // private static Set<Polaznik> polazniciTree = new TreeSet<>()
    public static void main(String[] args) {

        int izborKorisnika;

        do {
            ispisiIzbornik();
            izborKorisnika = Integer.parseInt(scanner.nextLine());

            switch (izborKorisnika) {
                case 1:
                    dodajPolaznika();
                    break;
                case 2:
                    ispisiPolaznike();
                    break;
                case 0:
                    System.out.println("Izlaz iz programa.");
                    break;
                default:
                    System.out.println("Nevažeći odabir!");
            }

        } while (izborKorisnika != 0);

        scanner.close();
    }

    private static void ispisiIzbornik() {
        System.out.println("\n***Opcije Izbornika ***");
        System.out.println("0 - Izlaz");
        System.out.println("1 - Dodaj polaznika");
        System.out.println("2 - Ispiši sve polaznike");
        System.out.print("Molimo odaberite jednu opciju: ");
    }

    private static void dodajPolaznika() {
        System.out.print("Unesite ime Polaznika: ");
        String ime = scanner.nextLine();

        System.out.print("Unesite prezime Polaznika: ");
        String prezime = scanner.nextLine();

        System.out.print("Unesite e-mail Polaznika: ");
        String email = scanner.nextLine();

        Polaznik noviPolaznik = new Polaznik(ime, prezime, email);

        if (polaznici.add(noviPolaznik)) {
            System.out.println("Polaznik uspješno dodan.");
        } else {
            System.err.println("Greška: Polaznik s tom e-mail adresom već postoji!");
        }
    }

    private static void ispisiPolaznike() {
        if (polaznici.isEmpty()) {
            System.out.println("Nema unesenih polaznika.");
            return;
        }

        for (Polaznik p : polaznici) {
            System.out.println(p);
        }
    }
}
