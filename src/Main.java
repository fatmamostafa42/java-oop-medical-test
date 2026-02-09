//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        MedicalTest t1 = new BloodTest();
        MedicalTest t2 = new XRayTest();
        MedicalTest t3 = new MRItest();

        System.out.println("Blood Test Cost = " + t1.calculateTestCost());
        System.out.println("X-Ray Test Cost = " + t2.calculateTestCost());
        System.out.println("MRI Test Cost = " + t3.calculateTestCost());
    }
    }
