package DataStructureAndAlgorithm.FinancialForecasting;

public class predictAmount {
    public double predict(double currentValue, double interest, int year) {
        if (year == 0) {
            return currentValue;
        }
        return predict(currentValue * (1 + interest), interest, year - 1);
    }
}