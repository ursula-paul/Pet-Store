public class Pet {
    // fields (instance variables )
    String name;
    String type;
    double price;

    // constructor

    public Pet(String petName, String petType, double petPrice) {
        name = petName;
        type = petType;
        price = petPrice;
    }

    // method( displayInfo() is a simple action that belongs to the Pet Objects )
    // When i say dog.displayInfo()
    // I am basically saying: "Hello dog, tell me about yourself"

    public void displayInfo() {
        System.out.println(name + "the " + type + " costs $" + price);
    }
}
