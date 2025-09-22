public class Main {
    public static void main(String[] args) {

        // create pets (instances of Pet)

        Pet dog = new Pet("Browne: ", "Dog", 160.0);
        Pet cat = new Pet("Kitty: ", "Cat", 120.0);

        // crate a store

        PetStore happyPets = new PetStore("Happy Pats ");

        // display pet info
        dog.displayInfo();
        cat.displayInfo();

        // sell a pet
        happyPets.sellPet(dog);
        happyPets.sellPet(cat);

    }
}
