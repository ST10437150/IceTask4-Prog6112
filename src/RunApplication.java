public class RunApplication {
    public static void main(String[] args) {
        WeightLossModel model = new WeightLossModel();
        model.CustomerName = "Joe Bloggs";
        model.WeightLoss = 10.0;

        PrintWeightLoss printWeightLoss = new PrintWeightLoss(model);
        printWeightLoss.Print();
    }
}