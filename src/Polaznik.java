import java.util.Objects;

public class Polaznik implements Comparable<Polaznik> {
    private String ime;
    private String prezime;
    private String email;

    public Polaznik(String ime, String prezime, String email) {
        this.ime = ime;
        this.prezime = prezime;
        this.email = email.toLowerCase();
    }

    public String getIme() {
        return ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "Polaznik{" +
                "ime='" + ime + '\'' +
                ", prezime='" + prezime + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Polaznik polaznik = (Polaznik) o;
        return Objects.equals(email, polaznik.email);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(email);
    }

    // Comparable za TreeSet - sortiranje po e-mailu
    @Override
    public int compareTo(Polaznik other) {
        return this.email.compareToIgnoreCase(other.email);
    }
}
