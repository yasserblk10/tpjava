
interface Calcul {
    int executer(int a, int b);
}

public class Exercice1 {
    public static void main(String[] args) {
      
        Calcul addition = (a, b) -> a + b;
        
        Calcul multiplication = (a, b) -> a * b;
        
  
        System.out.println("Addition: 5 + 3 = " + addition.executer(5, 3));
        System.out.println("Multiplication: 4 * 6 = " + multiplication.executer(4, 6));
    }
}

interface Verifier {
    boolean tester(int n);
}

public class Exercice2 {
    public static void main(String[] args) {
        int[] nombres = {5, 8, 13, 20};
        Verifier estPair = n -> n % 2 == 0;
        
        System.out.println("Nombres pairs:");
        for (int n : nombres) {
            if (estPair.tester(n)) {
                System.out.println(n);
            }
        }
    }
interface Transformateur {
    String transformer(String s);
}

public class Exercice3 {
    public static void main(String[] args) {
        String[] chaines = {"java", "lambda", "exercice"};
        Transformateur enMajuscules = s -> s.toUpperCase();
        Transformateur inverser = s -> new StringBuilder(s).reverse().toString();
        
        System.out.println("En majuscules:");
        for (String s : chaines) {
            System.out.println(enMajuscules.transformer(s));
        }
        
        System.out.println("\nInversées:");
        for (String s : chaines) {
            System.out.println(inverser.transformer(s));
        }
    }
}
}
import java.util.Arrays;
import java.util.List;

public class Exercice4 {
    public static void main(String[] args) {
        List<String> fruits = Arrays.asList("Pomme", "Banane", "Orange", "Ananas");
        
        fruits.sort((s1, s2) -> s1.compareTo(s2));
        System.out.println("Tri alphabétique: " + fruits);
        fruits.sort((s1, s2) -> Integer.compare(s1.length(), s2.length()));
        System.out.println("Tri par longueur: " + fruits);
    }
}
interface Operation {
    int calcular(int a, int b);
}

public class Exercice5 {
    public static void main(String[] args) {
        int[] nombres = {1, 2, 3, 4};
        Operation somme = (a, b) -> a + b;
        Operation produit = (a, b) -> a * b;
        int resultatSomme = nombres[0];
        for (int i = 1; i < nombres.length; i++) {
            resultatSomme = somme.calcular(resultatSomme, nombres[i]);
        }
        int resultatProduit = nombres[0];
        for (int i = 1; i < nombres.length; i++) {
            resultatProduit = produit.calcular(resultatProduit, nombres[i]);
        }
        
        System.out.println("Somme: " + resultatSomme);
        System.out.println("Produit: " + resultatProduit);
    }
}

interface Operation {
    int calcular(int a, int b);
}

public class Exercice5 {
    public static void main(String[] args) {
        int[] nombres = {1, 2, 3, 4};
        Operation somme = (a, b) -> a + b;
        Operation produit = (a, b) -> a * b;
        int resultatSomme = nombres[0];
        for (int i = 1; i < nombres.length; i++) {
            resultatSomme = somme.calcular(resultatSomme, nombres[i]);
        }
        int resultatProduit = nombres[0];
        for (int i = 1; i < nombres.length; i++) {
            resultatProduit = produit.calcular(resultatProduit, nombres[i]);
        }
        
        System.out.println("Somme: " + resultatSomme);
        System.out.println("Produit: " + resultatProduit);
    }
}
import java.util.Arrays;
import java.util.List;

interface Filtre {
    boolean verifier(String s);
}

public class Exercice6 {
    public static void main(String[] args) {
        List<String> fruits = Arrays.asList("Ananas", "Banane", "Abricot", "Cerise");
        Filtre commenceParA = s -> s.startsWith("A");
        
        System.out.println("Fruits commençant par 'A':");
        for (String fruit : fruits) {
            if (commenceParA.verifier(fruit)) {
                System.out.println(fruit);
            }
        }
interface Calculateur {
    double effectuer(double x, double y);
}

public class Exercice7 {
    public static void main(String[] args) {
        Calculateur division = (x, y) -> y != 0 ? x / y : Double.NaN;
        Calculateur puissance = (x, y) -> Math.pow(x, y);
        
        System.out.println("Division: 10 / 2 = " + division.effectuer(10, 2));
        System.out.println("Puissance: 2^3 = " + puissance.effectuer(2, 3));
    }
}interface Compareur {
    int comparer(int a, int b);
}

public class Exercice8 {
    public static void main(String[] args) {
        int[] nombres = {12, 5, 8, 20};
        Compareur plusGrand = (a, b) -> a > b ? a : b;
        
        int max = nombres[0];
        for (int i = 1; i < nombres.length; i++) {
            max = plusGrand.comparer(max, nombres[i]);
        }
        
        System.out.println("Le plus grand nombre est: " + max);
    }
}import java.util.function.Predicate;

public class Exercice9 {
    public static void main(String[] args) {
        int[] nombres = {5, 12, 7, 18, 3};
        Predicate<Integer> superieurA10 = n -> n > 10;
        
        System.out.println("Nombres supérieurs à 10:");
        for (int n : nombres) {
            if (superieurA10.test(n)) {
                System.out.println(n);
            }
        }import java.util.Arrays;
import java.util.List;

public class Exercice10 {
    public static void main(String[] args) {
        List<String> animaux = Arrays.asList("chat", "chien", "cheval");
        System.out.println("En majuscules:");
        animaux.stream()
               .map(String::toUpperCase)
               .forEach(System.out::println);
        animaux.sort(String::compareTo);
        System.out.println("\nTri alphabétique: " + animaux);
    }
}
    }
}

    }interface VerifierPalindrome {
    boolean estPalindrome(String s);
}

public class Exercice11 {
    public static void main(String[] args) {
        String[] chaines = {"kayak", "java", "radar", "lambda"};
        VerifierPalindrome estPalindrome = s -> {
            String inverse = new StringBuilder(s).reverse().toString();
            return s.equals(inverse);
        };
        
        for (String s : chaines) {
            System.out.println(s + " est un palindrome? " + estPalindrome.estPalindrome(s));
        }

interface OperationTableau {
    void effectuer(int[] tableau);
}

public class Exercice12 {
    public static void main(String[] args) {
        int[] tableau = {1, 2, 3, 4, 5, 6};
        OperationTableau somme = tab -> {
            int total = 0;
            for (int n : tab) total += n;
            System.out.println("Somme: " + total);
        };

        OperationTableau pairs = tab -> {
            System.out.print("Éléments pairs: ");
            for (int n : tab) {
                if (n % 2 == 0) System.out.print(n + " ");
            }
            System.out.println();
        };
        
        somme.effectuer(tableau);
        pairs.effectuer(tableau);
    }
}
    }
}import java.util.function.BiFunction;

public class Exercice13 {
    public static void main(String[] args) {

        BiFunction<Double, Double, Double> aireRectangle = (longueur, largeur) -> longueur * largeur;
        
        System.out.println("Aire (5, 3): " + aireRectangle.apply(5.0, 3.0));
        System.out.println("Aire (7, 2): " + aireRectangle.apply(7.0, 2.0));
    }
}
}interface Comparateur {
    boolean comparer(String s1, String s2);
}

public class Exercice14 {
    public static void main(String[] args) {
        String[] chaines = {"orange", "pomme", "cerise"};
        Comparateur memeLongueur = (s1, s2) -> s1.length() == s2.length();
        
        System.out.println("Comparaisons par longueur:");
        for (int i = 0; i < chaines.length - 1; i++) {
            for (int j = i + 1; j < chaines.length; j++) {
                boolean resultat = memeLongueur.comparer(chaines[i], chaines[j]);
                System.out.println(chaines[i] + " et " + chaines[j] + 
                                 " ont la même longueur? " + resultat);
            }
        }
    }
}

