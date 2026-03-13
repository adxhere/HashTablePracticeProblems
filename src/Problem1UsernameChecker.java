import java.util.HashMap;
public class Problem1UsernameChecker {

        static HashMap<String, Integer> users = new HashMap<>();
        static HashMap<String, Integer> attempts = new HashMap<>();

        static boolean checkAvailability(String username) {

            attempts.put(username, attempts.getOrDefault(username, 0) + 1);

            return !users.containsKey(username);
        }

        static void registerUser(String username, int userId) {
            users.put(username, userId);
        }

        static void suggestAlternatives(String username) {

            System.out.println("Suggestions:");

            for(int i = 1; i <= 3; i++){
                System.out.println(username + i);
            }

            System.out.println(username.replace("_","."));
        }

        public static void main(String[] args) {

            registerUser("john_doe",1);

            String check = "john_doe";

            if(checkAvailability(check)){
                System.out.println("Username available");
            }else{
                System.out.println("Username taken");
                suggestAlternatives(check);
            }
        }
    }
}
