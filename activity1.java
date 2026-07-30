import java.util.ArrayList;

public class activity1 {
    public static void main(String[] args) {
        System.out.println("======Lambdas======");
        ArrayList<Integer> list = new ArrayList<>();
        list.add(35); 
        list.add(48);
        list.add(18);
        list.add(13);
       list.forEach((x) -> {System.out.println(x);});
       list.forEach((x) -> {if(x == 48) System.out.println("Found 48!");});
        }
    }
