public class Main {
    public static void main(String[] args) {

        Personne a = new Adherent("habti",
                "mohammed",
                "habti@gmail.com",
                "0601010101",
                30,
                5
                );
        Livre liv = new Livre("hugo", "mesirable", 13645);

        System.out.println("Adherent : "+ a);
        System.out.println("livre : "+ liv);
    }

}