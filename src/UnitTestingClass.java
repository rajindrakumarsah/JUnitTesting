public class UnitTestingClass {
    public static int add(int a, int b){
        int res = a+b;
        return res;
    }
    public static int multiply(int a, int b){
        int res = a*b;
        return  res;
    }

    public static int count(String... str){
        int count = 0;
        for(String i: str){
            System.out.println(i);
            count++;
        }
        return count;

    }
}
