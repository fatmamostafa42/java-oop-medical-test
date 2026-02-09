public class MRItest extends MedicalTest{
    public MRItest() {
        super("MRI Test");
    }

    @Override
    double calculateTestCost() {
        return 1500;
    }
}
