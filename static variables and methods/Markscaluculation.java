public class Markscaluculation {   
static double s1 = 80;
    static double s2 = 85;
    static double s3 = 90;

    public static void totalmarks() {
        System.out.println(s1 + s2 + s3);
    }

    public static void average() {
        totalmarks();
        double s1=80;
        double avg = (s1 + s2 + s3 )/2;
        System.out.println(avg);

    } 
    public static void main(String[] args) {
        average();
}
}