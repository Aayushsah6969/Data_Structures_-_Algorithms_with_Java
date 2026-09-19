
public class TeamGame {

    public static void main(String[] args) {

        Solution solution = new Solution();

        // Test cases
        char[] test1 = {'B', 'A', 'B', 'B', 'A'};
        char[] test2 = {'A', 'A', 'A', 'B'};
        char[] test3 = {'A', 'B'};

        System.out.println(solution.teamGame(test1));
        System.out.println(solution.teamGame(test2));
        System.out.println(solution.teamGame(test3));
    }
}


class Solution {

    public String teamGame(char[] games) {
        int i,j;
        int countA = 0, countB = 0;
        for(i=0; i<games.length;i++){
            if(games[i] == 'A') {
                countA++;
            } else {
                countB++;
            }
        }
        // YOUR CODE HERE
        if (countA > countB) {
            return "Team A";
        } else if (countB > countA) {
            return "Team B";
        } else {
            return "Tie";
        }

    }
}