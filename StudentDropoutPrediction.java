import java.util.Scanner;

public class StudentDropoutPrediction {

    // Sigmoid function (used in logistic regression)
    public static double sigmoid(double z) {
        return 1.0 / (1.0 + Math.exp(-z));
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input features
        System.out.print("Enter Attendance (%): ");
        double attendance = sc.nextDouble();

        System.out.print("Enter Marks (out of 100): ");
        double marks = sc.nextDouble();

        System.out.print("Enter Study Hours per day: ");
        double studyHours = sc.nextDouble();

        System.out.print("Enter Family Income (in thousands): ");
        double income = sc.nextDouble();

        // Weights (assumed/trained values)
        double w1 = -0.05;   // attendance
        double w2 = -0.04;   // marks
        double w3 = -0.1;    // study hours
        double w4 = -0.02;   // income
        double bias = 5;     // bias term

        // Linear combination
        double z = (w1 * attendance) +
                   (w2 * marks) +
                   (w3 * studyHours) +
                   (w4 * income) +
                   bias;

        // Apply sigmoid
        double probability = sigmoid(z);

        // Output
        System.out.println("\nDropout Probability: " + probability);

        if (probability > 0.5) {
            System.out.println("Prediction: Student is likely to DROPOUT ❌");
        } else {
            System.out.println("Prediction: Student will CONTINUE ✅");
        }

        sc.close();
    }
}