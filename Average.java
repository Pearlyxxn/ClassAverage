public class Average {
    public static void main(String[] args){
        double average1 = calculateClassAverage(40.5, 30.0);
        System.out.println("Average of two scores: " + average1);

        double average2 = calculateClassAverage(10.5, 60.0, 50.0);
        System.out.println("Average of three scores: " + average2);

        double[] scores = {40.0, 45.0, 70.0, 20.0, 80.0};
        double average3 = calculateClassAverage(scores);
        System.out.println("Average of an array of scores: " + average3);

    }

    public static double calculateClassAverage(double score1, double score2){
        return (score1 + score2) / 2;
    }

    public static double calculateClassAverage(double score1, double score2, double score3){
        return (score1 + score2 + score3) / 3;
    }

    public static double calculateClassAverage(double [] scores){
        double sum = 0;
        for (int i = 0; i < scores.length; i++){
            sum += scores[i];
        }
        return sum / scores.length;
    }
}