import java.util.ArrayList;

public class project {
    public static void main(String[] args) {
        System.out.println("======Lambdas======");
        ArrayList<String> Name = new ArrayList<>();
        Name.add("Alice");
        Name.add("Bob");
        Name.add("Charlie");
        Name.add("Eureka");
        Name.forEach((x) -> {System.out.println(x);});
       Name.forEach((x) -> {if(x == "Eureka") System.out.println("Found Eureka!"+ Name.indexOf("Eureka"));});
        }
    }
