public class XRayTest extends MedicalTest{
    public XRayTest() {
        super("X-Ray Test");
    }

    @Override
    double calculateTestCost() {
        return 500;
    }
}
