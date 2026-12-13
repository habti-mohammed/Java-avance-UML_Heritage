public class Livre {
    private int ISBN;
    private String titre;
    private String auteur;

    public Livre(String auteur, String titre, int ISBN) {
        this.auteur = auteur;
        this.titre = titre;
        this.ISBN = ISBN;
    }

    @Override
    public String toString() {
        return "Livre{" +
                "ISBN=" + ISBN +
                ", titre='" + titre + '\'' +
                ", auteur='" + auteur + '\'' +
                '}';
    }
}
