import java.util.Scanner;
public class Main {

    private static Scanner saisie = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Calcul d'IMC avancé");
        char sexe = SaisirLettre("Entrez votre genre", 'H', 'F','X');
        // Saisie des paramètres (age, poids, taille)
        float age = SaisirNombre("Entrez votre âge", 17f, 100f);
        float poids = SaisirNombre("Entrez votre poids (kg)", 30f, 250f);
        float taille = SaisirNombre("Entrez votre taille (m)", 1f, 2.5f);
        // Calcul de l'IMC
        double imc = CalculerIMC(poids, taille);
        System.out.printf("Votre IMC est de : %.2f\n", imc);
        // Détermination de la catégorie
        String categorie = DeterminerCategorie(imc, (int)age, sexe);
        System.out.println("Catégorie : " + categorie);
        saisie.close();
    }
    public static float CalculerIMC(float taille, float poids) {
        if ((taille > 0.5 && taille < 2.5) && (poids > 25 && poids < 300)) {
            return poids/(taille*taille);
        }
        return -1;
    }
    public static float SaisirNombre(String question, Float min, Float max) {
        Float ligne=max+1;
        do {
            System.out.print(question+" ");
            try {
                ligne = saisie.nextFloat();
                if (ligne < min || ligne > max) {
                    System.out.println("Veuillez saisir un nombre entre " + min + " et " + max);
                    ligne = max+1;
                }
            } catch (Exception e) {
                System.out.println("⚠\uFE0F Le nombre n'est pas au format attendu (ex. 10,5)");
                saisie.nextLine();
                ligne = max+1;
            }
        } while (ligne>max);
        return ligne;
    }
    private static final double[][] SEUILS_HOMME = {
            // {age_min, age_max, maigre, mince, moyen, leger_embonpoint, embonpoint}
            {17, 19, 7, 12, 18, 23, 30},
            {20, 29, 9, 15, 20, 25, 32},
            {30, 39, 15, 19, 23, 27, 34},
            {40, 49, 16, 22, 27, 31, 35},
            {50, 59, 17, 23, 29, 35, 37},
            {60, 99, 18, 25, 31, 36, 40}
    };
    // Définition des tableaux pour les seuils IMC femmes
    private static final double[][] SEUILS_FEMME = {
            // {age_min, age_max, maigre, mince, moyen, leger_embonpoint, embonpoint}
            {17, 19, 14, 19, 24, 29, 28},
            {20, 29, 14, 19, 24, 26, 30},
            {20, 29, 15, 20, 25, 29, 30},
            {40, 49, 16, 22, 27, 31, 35},
            {50, 59, 17, 23, 29, 35, 37},
            {60, 99, 18, 25, 31, 36, 40}
    };
    public static char SaisirLettre(String question, char choix1, char choix2, char choix3) {
        String chaine;
        char monChoix = ' ';
        do {
            System.out.print(question + " " + "("+choix1+"/"+choix2+"/"+choix3+ ":");
            chaine = saisie.next().toUpperCase();
            if (!chaine.isEmpty()) {
                monChoix = chaine.charAt(0);
                if (monChoix != choix1 && monChoix != choix2) {
                    System.out.println("Veuillez saisir uniquement " + choix1 + " ou " + choix2 + " ou " + choix3);
                }
            } else {
                System.out.println("Veuillez saisir une lettre puis [Entrée]");
            }
        } while (monChoix != choix1 && monChoix != choix2 && monChoix != choix3);
        return monChoix;
    }

    private static String DeterminerCategorie(double imc, int age, char genre) {
        double[][] seuils = genre=='H' ? SEUILS_HOMME : SEUILS_FEMME;
        // Recherche de la tranche d'âge correspondante
        for (double[] tranche : seuils) {
            if (age >= tranche[0] && age <= tranche[1]) {
                if (imc < tranche[2]) return "Maigre";
                if (imc < tranche[3]) return "Mince";
                if (imc < tranche[4]) return "Moyen";
                if (imc < tranche[5]) return "Fort";
                if (imc < tranche[6]) return "Embonpoint";
                return "Obésité";
            }
        }
        return "Tranche d'âge non définie";
    }


    }