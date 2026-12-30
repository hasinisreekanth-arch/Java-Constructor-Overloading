class Vehicle {
    String brand;
    String model;
    int year;
    Vehicle() {
        brand = "Toyota";
        model = "Fortuner";
        year = 2027;
    }
    Vehicle(String b) {
        brand = b;
        model = "Not specified";
        year = 2020;
    }
    Vehicle(String b, String m, int y) {
        brand = b;
        model = m;
        year = y;
    }

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println();
    }
}
class Constructor {
    public static void main(String[] args) {
        Vehicle v1 = new Vehicle();
        Vehicle v2 = new Vehicle("Toyota");
        Vehicle v3 = new Vehicle("Mahindra", "Thar rox", 2024);

        v1.display();
        v2.display();
        v3.display();
    }
}
