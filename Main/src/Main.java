import java.util.Scanner;
//TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    public class Main {
        public static void main(String[] args) {
            System.out.println("Bonjour Java !");
            double langeur;
            double largeur;
            double S;
            Scanner clavier=new Scanner(System.in);
            System.out.println("saisir la langeur");
            langeur= clavier.nextDouble();
            System.out.println("langeur:"+langeur);
            System.out.println("saisir la largeur");
            largeur= clavier.nextDouble();
            System.out.println("longeur:"+largeur);
            S= langeur*largeur;
            System.out.println("la surface de triangle est:"+S);
        }
    }