import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class Main {

    static String[] cardLabels = new String[] {"2","3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King", "Ace"};
    static int fiveKind = 0;
    static int fourKind = 0;
    static int fullHouse = 0;
    static int threeKind = 0;
    static int twoPair = 0;
    static int pair = 0;
    static int highCard = 0;

    public static void main(String[] args) {

        try {
            File f = new File("src/data");
            Scanner s = new Scanner(f);
            while (s.hasNextLine()) {
                String line = s.nextLine();
                String[] parts = line.split("\\|");
                String[] cards = parts[0].split(",");

                int[] cardsIndex = new int[13];

                for (String card : cards) {
                    int index = handContains(card);
                    cardsIndex[index]++;
                }

                classifyHand(cardsIndex);

            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }

        System.out.println("Number of five of a kind hands: " + fiveKind);
        System.out.println("Number of full house hands: " + fullHouse);
        System.out.println("Number of four of a kind hands: " + fourKind);
        System.out.println("Number of three of a kind hands: " + threeKind);
        System.out.println("Number of two pair hands: " + twoPair);
        System.out.println("Number of one pair hands: " + pair);
        System.out.println("Number of high card hands: " + highCard);

    }

    static int handContains(String card) {
        for (int i = 0; i < cardLabels.length; i++) {
            if (cardLabels[i].equals(card)) {
                return i;
            }
        }
        return 0;
    }

    public static void classifyHand(int[] counts) {
        int pairCount = 0;
        boolean three = false;
        boolean four = false;
        boolean five = false;

        for (int c : counts) {
            if (c == 5) {
                five = true;
            }
            else if (c == 4) {
                four = true;
            }
            else if (c == 3) {
                three = true;
            }
            else if (c == 2) {
                pairCount++;
            }
        }

        if (five) {
            fiveKind++;
        }
        else if (four) {
            fourKind++;
        }
        else if (three && pairCount == 1) {
            fullHouse++;
        }
        else if (three) {
            threeKind++;
        }
        else if (pairCount == 2) {
            twoPair++;
        }
        else if (pairCount == 1) {
            pair++;
        }
        else {
            highCard++;
        }
    }
}