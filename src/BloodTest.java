public class BloodTest extends MedicalTest{
    public BloodTest() {
        super("Blood Test");
    }

    @Override
    double calculateTestCost() {
        return 200;
    }
}
