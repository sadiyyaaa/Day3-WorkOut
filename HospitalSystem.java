abstract class Patient {
    int patientId;
    String name;

    Patient(int id, String name) {
        this.patientId = id;
        this.name = name;
    }

    abstract double calculateBill();
}

class InPatient extends Patient {
    double roomCharge = 5000;

    InPatient(int id, String name) {
        super(id, name);
    }

    double calculateBill() {
        return roomCharge + 2000;
    }
}

class OutPatient extends Patient {
    OutPatient(int id, String name) {
        super(id, name);
    }

    double calculateBill() {
        return 500;
    }
}

public class HospitalSystem {
    public static void main(String[] args) {

        Patient p1 = new InPatient(1, "Amit");
        Patient p2 = new OutPatient(2, "Neha");

        System.out.println("InPatient Bill: " + p1.calculateBill());
        System.out.println("OutPatient Bill: " + p2.calculateBill());
    }
}
