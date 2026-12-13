public class Main {
    public static void main(String[] args) {

//        Vehicule moto = new Moto("MT", 45000, "Yamaha", 300);
//        Vehicule voiture = new Voiture("BMW", 30000, "Q3", 2020);

//        System.out.println(">> Moto ==> ");
//        moto.emettreSon();
//        moto.afficherInformations();

//        System.out.println(">> Voiture ==> ");
//        voiture.emettreSon();
//        voiture.afficherInformations();

        Vehicule vehicules[] = {
                new Voiture("BMW", 30000, "Q3", 2020),
                new Moto("MT", 45000, "Yamaha", 300)
        };

        for (Vehicule vehicule : vehicules) {

            vehicule.emettreSon();
            vehicule.afficherInformations();

            System.out.println("--------------------");
        }

    }
}