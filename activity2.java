import java.util.ArrayList;

public class activity2 {
    public static void main(String[] args) {
        System.out.println("======Lambdas======");
        ArrayList<String> Animals = new ArrayList<>();
        Animals.add("Lion"); 
        Animals.add("Cheetah");
        Animals.add("Bob-Cat");
        Animals.add("Ostrich");
       System.out.println("Printing current Array");
       System.out.println(Animals);
         Animals.clear();
         System.out.println("Printing Array after clearing");
        
         System.out.println("Empty Array : " + Animals);
         if(Animals.isEmpty()){
             System.out.println("Array is empty");
            } else {
             System.out.println("Array is not empty");
        }
        Animals.add("Lion");
        Animals.add("Cheetah");
        Animals.add("Bob-Cat");
        Animals.add("Ostrich");
        System.out.println("The size of the Array is : " + Animals.size());
        System.out.println("Adding more animals :" + Animals.add("Eagle"));
        System.out.println(Animals);
        Animals.remove(3);
        System.out.println(Animals);
    }
}