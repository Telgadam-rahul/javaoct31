public class swap{
     static int x= 10;
static int y= 20;
public static void swaps(){
    int temp;
    temp=y;
    y=x;
    y=temp;
    System.out.println(y);
}
public static void main(String[] args) {
    swaps();
}
}