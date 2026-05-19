public class BmiService {
    public int calculate(double heightMeters, int weightKg) {

        double bmi = weightKg / (heightMeters * heightMeters);
        return (int) bmi;
    }
}