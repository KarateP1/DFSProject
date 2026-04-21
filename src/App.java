import java.util.*;
import java.io.*;

public class App {

    public static void main(String[] args) throws Exception {
        Scanner in = new Scanner(new File("src/txt.txt"));
        int size = in.nextInt();
        int[][] matrix = new int[size][size];
        while (in.hasNext()) {
            int first = in.nextInt();
            int second = in.nextInt();

            matrix[first][second] = 1;
            matrix[second][first] = 1;
        }

        for (int i = 0; i < matrix.length; ++i) {
            for (int j = 0; j < matrix[0].length; ++j) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        // Starting Node
        Scanner userIn = new Scanner(System.in);
        System.out.print("What node would you like to start at?: ");
        int start = userIn.nextInt();
        while (start > 8) {
            System.out.print("Please pick a number between 0-8: ");
            start = in.nextInt();
        }

        // Lists for stuff
        boolean[] hasVisted = new boolean[8];
        Stack<Integer> toExplore = new Stack<>();
        toExplore.add(start);

        ArrayList<Integer> list = new ArrayList<>();
        while (!(hasVisted[0] && hasVisted[1] && hasVisted[2] && hasVisted[3] && hasVisted[4] && hasVisted[5]
                && hasVisted[6] && hasVisted[7] || toExplore.size() == 0)) {

            int topOfQueue = toExplore.pop();
            list.add(topOfQueue);
            hasVisted[topOfQueue] = true;

            for (int i = 0; i < matrix[0].length; ++i) {
                int spot = matrix[topOfQueue][i];
                if (spot == 1 && !toExplore.contains(i) && !hasVisted[i]) {
                    toExplore.add(i);
                }
            }

        }

        for (int i = 0; i < list.size(); ++i) {
            System.out.println(list.get(i));
        }

    }

}
