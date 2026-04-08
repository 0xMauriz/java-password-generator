import java.util.Scanner;

public class PasswordGenerator {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        String name, surname, favouriteColor;
        int dayOfBirth, monthOfBirth, yearOfBirth;

        System.out.println("Inserisci il tuo nome: ");

        name = in.nextLine();

        System.out.println("Inserisci il tuo cognome: ");

        surname = in.nextLine();

        System.out.println("Inserisci il tuo colore preferito: ");

        favouriteColor = in.nextLine();

        System.out.println("Inserisci il tuo giorno di nascita: ");

        dayOfBirth = in.nextInt();

        System.out.println("Inserisci il tuo mese di nascita: ");

        monthOfBirth = in.nextInt();

        System.out.println("Inserisci il tuo anno di nascita: ");

        yearOfBirth = in.nextInt();

        int dateSum = dayOfBirth + monthOfBirth + yearOfBirth;

        System.out.println("La tua password e': " + name + "-" + surname + "-" + favouriteColor + "-" + dateSum);

    }

}
