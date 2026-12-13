//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Figure cer = new Cercle("Circle", 3);
        Figure rect = new Rectangle("Rectangle", 5, 4);

        cer.afficherDetails();
        rect.afficherDetails();
    }
}