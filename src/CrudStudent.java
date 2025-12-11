import java.util.Scanner;
import java.util.Arrays;

public class CrudStudent {
    private static String nameStudent;
    private static double[] notesStudent;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        while (choice != 5) {
            showMenu();

            //gestion de la saisie de l'utilisateur
            try{
                System.out.print("veuillez entrer votre choix: ");
                choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        createStudent(scanner);
                        break;
                        case 2:
                            readStudent();
                            break;
                            case 3:
                                updeteNotes(scanner);
                                break;
                                case 4:
                                    deleteStudent();
                                    break;
                                    case 5:
                                        System.out.println("\nAu revoir ! Fermeture du programme !");
                                        break;
                                        default:
                                            System.out.println("\nChoix invalide !");
                                            break;
                }
            }catch (java.util.InputMismatchException e){
                //gestion des saisies non numerique
                System.err.println("\nErreur de saisie. Veuillez entrer un nombre!");
                scanner.nextLine();
                choice = 0;//reinitialiser le choix
            }
            System.out.println("----------------------------------------");
        }
        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\n****** GESTION ETUDIANT (CRUD) ******");
        System.out.println("1- Créer un étudiant (Create)");
        System.out.println("2- Afficher l'étudiant (Read)");
        System.out.println("3- Modifier les notes (Update)");
        System.out.println("4- Supprimer l'étudiant (Delete)");
        System.out.println("5- Quitter");
    }
    private static void createStudent(Scanner scanner) {
        System.out.println("\n------1. Créer un étudiant ------");
        //Saisie du nom
        System.out.print("Saisir le nom de l'étudiant : ");
        nameStudent = scanner.nextLine();

        //saisie des trois notes dans un tables de taille 3
        notesStudent = new double[3];
        for (int i = 0; i < 3; i++) {
            boolean noteValide = false;
            while (!noteValide) {
                try {
                    System.out.printf("Saisir la note %d: ", i + 1);
                    double note = scanner.nextDouble();
                    if (note >= 0 && note <= 20){//ajout d'une simple validation
                        notesStudent[i] = note;
                        noteValide = true;
                    }else {
                        System.err.println("Note invalide. Veuillez entrer note entre 0 e 20!");
                    }
                    scanner.nextLine();
                }catch (java.util.InputMismatchException e){
                    System.err.println("erreur de saisie. Veuillez entrer un nombre pour la note");
                    scanner.nextLine();
                }
            }
        }
        System.out.printf("\n Etudiant %s créé avec succès.", nameStudent);
    }
    private static void readStudent() {
        System.out.println("\n-------2. Read students ------");

        //verfication de l'exisatance d'un étudiant
        if (nameStudent != null && notesStudent != null) {
            System.out.printf("Nom: %s\n", nameStudent);
            System.out.print("Notes: ");
            for (int i = 0; i < notesStudent.length; i++) {
                System.out.printf("\nNotes %d: %.2f", i +1, notesStudent[i], (i < notesStudent.length - 1 ? ", " : ""));
            }
            System.out.println();
        }else {
            System.err.println("Erreur: Aucun étudiant n'est enregistré. Veuillez utiliser l'option 1 d'abord.");
        }
    }
    private static void updeteNotes(Scanner scanner) {
        System.out.println("\n-------3. Update notes -------");
        //verification de l'existance d'un étudiant
        if (nameStudent != null &&  notesStudent != null) {
            System.out.printf("Modifier des notes de **%s**.\n", nameStudent);

            //saisie des nouvelles notes (remplacement des precedentes)
            for (int i = 0; i < 3; i++) {
                boolean noteValide = false;
                while (!noteValide) {
                    try {
                        System.out.printf("Saisir la note %d: ");
                        double note = scanner.nextDouble();
                        if (note >= 0 && note <= 20){
                            notesStudent[i] = note;
                            noteValide = true;
                        }else {
                            System.err.println("Note invalide. Veuillez saisie note entre 0 e 20!");
                        }
                        scanner.nextLine();
                    }catch (java.util.InputMismatchException e){
                        System.err.println("erreur de saisie. Veuillez entrer un nombre!");
                        scanner.nextLine();
                    }
                }
            }
            System.out.println("\nNotes modifiées avec succès.");
        }else {
            //message d'erreur
            System.err.println("Erreur: Aucun étudiant n'est enregistré. Veillez utiliser l'option 1 d'abord.");
        }
    }

    private  static void deleteStudent() {
        System.out.println("\n-------3. Delete students -------");
        
        //Vérification simple
        if (nameStudent != null) {
            String namedelete = nameStudent;
            //supprimer toutes les informations en réinitialisant les variables à null
            nameStudent = null;
            notesStudent = null;
            System.out.printf("\nL'étudiant **%s** a été supprimé. Le programe se comporte comme s'il n'y avait aucun étudiant.", namedelete);
        }else {
            System.out.println("Aucun étudiant n'est enregistré. Aucun suppession nécessaire.");
        }
    }
}