import java.util.HashMap;

class Solution {

    public void findItinerary(HashMap<String, String> tickets) {

        // Your solution here
        for(String key : tickets.keySet()){
            if(!tickets.containsValue(key)){
                String start = key;
                System.out.print("Start = "+start);
                while(tickets.containsKey(start)){
                    String next = tickets.get(start);
                    System.out.print(" -> " + next);
                    start = next;
                }
                break;
            }
        }

    }
}


public class FindItineraryFromTickets {

    public static void main(String[] args) {

        Solution solution = new Solution();


        // Test Case 1
        HashMap<String, String> tickets1 = new HashMap<>();

        tickets1.put("Chennai", "Bengaluru");
        tickets1.put("Mumbai", "Delhi");
        tickets1.put("Goa", "Chennai");
        tickets1.put("Delhi", "Goa");

        System.out.print("Test 1: ");
        solution.findItinerary(tickets1);
        System.out.println();


        // Test Case 2
        HashMap<String, String> tickets2 = new HashMap<>();

        tickets2.put("Delhi", "Mumbai");
        tickets2.put("Mumbai", "Pune");

        System.out.print("Test 2: ");
        solution.findItinerary(tickets2);
        System.out.println();


        // Test Case 3
        HashMap<String, String> tickets3 = new HashMap<>();

        tickets3.put("Bhubaneswar", "Kolkata");
        tickets3.put("Kolkata", "Delhi");
        tickets3.put("Delhi", "Jaipur");

        System.out.print("Test 3: ");
        solution.findItinerary(tickets3);
        System.out.println();


        // Test Case 4: Single ticket
        HashMap<String, String> tickets4 = new HashMap<>();

        tickets4.put("Mumbai", "Goa");

        System.out.print("Test 4: ");
        solution.findItinerary(tickets4);
        System.out.println();


        // Test Case 5
        HashMap<String, String> tickets5 = new HashMap<>();

        tickets5.put("Hyderabad", "Chennai");
        tickets5.put("Pune", "Mumbai");
        tickets5.put("Delhi", "Pune");
        tickets5.put("Mumbai", "Bengaluru");
        tickets5.put("Chennai", "Kochi");

        System.out.print("Test 5: ");
        solution.findItinerary(tickets5);
        System.out.println();

    }
}