import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class Main {

    static String[] cardLabels = new String[] {"Jack","2","3", "4", "5", "6", "7", "8", "9", "10", "Queen", "King", "Ace"};
    static int fiveKind = 0;
    static int fourKind = 0;
    static int fullHouse = 0;
    static int threeKind = 0;
    static int twoPair = 0;
    static int pair = 0;
    static int highCard = 0;
    static int handCount = 0;
    static String [][] handNum;
    static int [] bidNum;
    static int [] handTypes;
    static int[] wildTypes;

    public static void main(String[] args) {

        try {
            File f = new File("src/data");



            Scanner r = new Scanner (f);
            int lineNum = 0;
            while (r.hasNextLine()) {
                r.nextLine();
                lineNum++;

            }
            handNum = new String[lineNum][5];
            bidNum = new int[lineNum];
            handTypes = new int[lineNum];
            wildTypes = new int[lineNum];


            Scanner s = new Scanner(f);
            while (s.hasNextLine()) {
                String line = s.nextLine();
                String[] parts = line.split("\\|");
                int bid = Integer.parseInt(parts[1]);
                String[] cards = parts[0].split(",");

                int[] cardsIndex = new int[13];
                int [] wildIndex = new int[13];

                for (int i = 0; i < 5; i++) {
                    handNum[handCount][i] = cards[i];
                    int index = handContains(cards[i]);
                    cardsIndex[index]++;
                    wildIndex[index]++;

                }


                bidNum[handCount] = bid;
               handTypes[handCount] = classifyHand(cardsIndex);
               wildTypes[handCount] = classifyHandWild(wildIndex);
                handCount++;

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


        int totalVal = 0;

        for (int i = 0; i < handCount; i++) {
            int betterCount = 0;

            for (int j = 0; j < handCount; j++) {
                if (i != j && powerScaling(j, i)) {
                    betterCount++;
                }
            }

            int rank = handCount - betterCount;
            totalVal = totalVal + rank * bidNum[i];

        }
        System.out.println("Total bid value: " +totalVal);

        int totalWild = 0;

        for (int i = 0; i < handCount; i++) {

            int betterCount = 0;

            for (int j = 0; j < handCount; j++) {
                if (i != j && powerScalingWild(j, i)) {
                    betterCount++;
                }
            }

            int rank = handCount - betterCount;
            totalWild += rank * bidNum[i];
        }

        System.out.println("Total Bid Value With Jacks Wild: " + totalWild);
    }

    static int handContains(String card) {
        for (int i = 0; i < cardLabels.length; i++) {
            if (cardLabels[i].equals(card)) {
                return i;
            }
        }
        return 0;
    }

    static int handContainsWild(String card) {
        if (card.equals("Jack")) {
            return 0;
        }

        String[] wildOrder = new String[] {
                "Jack","2","3","4","5","6","7","8","9","10","Queen","King","Ace"};
        for (int i = 0; i < wildOrder.length; i++) {
            if (wildOrder[i].equals(card)) {
                return i;
            }
        }
        return 0;
    }

    public static int classifyHand(int[] counts) {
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
            return 6;
        }
        else if (four) {
            fourKind++;
            return 5;
        }
        else if (three && pairCount == 1) {
            fullHouse++;
            return 4;
        }
        else if (three) {
            threeKind++;
            return 3;
        }
        else if (pairCount == 2) {
            twoPair++;
            return 2;
        }
        else if (pairCount == 1) {
            pair++;
            return 1;
        }
        else {
            highCard++;
            return 0;
        }
    }

    static boolean powerScaling(int i,int j) {
        if (handTypes[i] > handTypes[j]) {
            return true;
        }
        if (handTypes[i] < handTypes[j]) {
            return false;
        }

        for (int k = 0; k < 5; k++) {

            int val1 = handContains(handNum[i][k]);
            int val2 = handContains(handNum[j][k]);

            if (val1 > val2) {
                return true;
            }
            if (val1 < val2) {
                return false;
            }
        }

        return false;
    }

    static boolean powerScalingWild(int i,int j) {
        if (wildTypes[i] > wildTypes[j]) {
            return true;
        }
        if (wildTypes[i] < wildTypes[j]) {
            return false;
        }

        for (int k = 0; k < 5; k++) {

            int val1 = handContainsWild(handNum[i][k]);
            int val2 = handContainsWild(handNum[j][k]);

            if (val1 > val2) {
                return true;
            }
            if (val1 < val2) {
                return false;
            }
        }

        return false;
    }

    public static int classifyHandWild(int[] counts) {
        int jackIndex = handContains("Jack");
        int jackCount = counts[jackIndex];
        counts[jackIndex] = 0;
        int largestIndex = 0;
        int largestCount = 0;

        for (int i = 0; i < counts.length; i++) {
            if (counts[i] > largestCount) {
                largestCount = counts[i];
                largestIndex = i;
            }
        }
        counts[largestIndex] += jackCount;

        int pairCount = 0;
        boolean three = false;
        boolean four = false;
        boolean five = false;

        for (int c : counts) {
            if (c == 5) five = true;
            else if (c == 4) four = true;
            else if (c == 3) three = true;
            else if (c == 2) pairCount++;
        }

        if (five) return 6;
        if (four) return 5;
        if (three && pairCount == 1) return 4;
        if (three) return 3;
        if (pairCount == 2) return 2;
        if (pairCount == 1) return 1;
        return 0;
    }

}