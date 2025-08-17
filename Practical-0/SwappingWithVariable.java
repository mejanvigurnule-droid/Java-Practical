
public class SwappingWithVariable {
    public static void main(String[] args){
        int x=4;int y=5;
        int temp;
        temp=x;
        x=y;
        y=temp;
        System.out.println("The value of x after swapping:"+x);
        System.out.println("The value of y after swapping:"+y);
    }
}
