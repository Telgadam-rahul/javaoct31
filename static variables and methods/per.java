public class per {   
static double s1 = 78;
    static double s2 = 85;
    static double s3 = 90;

    public static void totalmarks() {
        System.out.println(s1 + s2 + s3);
    }

    public static void percentage() {
        totalmarks();
        double per = (s1 + s2 + s3 )/ 300*100;
        System.out.println(per);

    } 
    public static void main(String[] args) {
        percentage();
}
}