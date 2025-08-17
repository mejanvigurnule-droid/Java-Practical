public class SwappingWithoutVariable {
    public static void main(String[] args){
        int x=4;int y=5;
        x=x+y;
        y=x-y;
        x=x-y;
        System.out.println("The value of x after swapping:"+x);
        System.out.println("The value of y after swapping:"+y);
    }

}
