import java.util.Scanner;

public class table {
    public static void main(String[] args) {
        System.out.println("bonjour sur java");
        Scanner clavier=new Scanner(System.in);
        int T[]= new int[5];
        int S=0;
        for(int i=0;i<T.length;i++){
            System.out.println("créer la valeur numero "+(i+1));
            T[i]= clavier.nextInt();

            if(T[i] == 2){
                System.out.println("valeur trouvé");
            }
            else {
                System.out.println("pas trouvée");
            }
        }
        for(int i=0;i<T.length;i++) {
            S = S + T[i];
        }
        System.out.println("la somme est:"+S);

        int min = T[0];
        for (int i = 1; i < T.length; i++) {
            if (T[i] < min) {
                min = T[i];
            }
        }
        System.out.println("le minimum dans la table est:"+ min);
        clavier.close();
    }
}
