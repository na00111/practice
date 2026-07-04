public class Main {
    public static void main(String[] args) {
       ex a =() ->{
           System.out.println("ex");
       };

       ex2 b =str  -> {
           System.out.println(str);
       };
       ex3 c = () ->{
           return "R3";
       };
       ex4 d = (x, y) -> {
           return x +y;
       };
    }
}
