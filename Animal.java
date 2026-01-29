import java.util.Random;

public class Animal {
    private String animalType;
    private static int animalCount = 0;
    
    public Animal() {
      this.animalType = randAnimal();
      animalCount++;
    
    }
    public Animal(String animalType) {
        this.animalType = animalType;
        animalCount++;
    }
    public String getAnimalType() {
        return animalType;
    }
    public static int getAnimalCount() {
         return animalCount;
    }
    public void setAnimalType(String animalType) {
        this.animalType = animalType;
    }
    public String speak() {
        String testcase = animalType.toLowerCase();
        if(testcase.equals("tiger")) {
            return "Grr";
        }
        if(testcase.equals("bear")) {
            return "Roar";
        }
        if(testcase.equals("snake")) {
            return "Hiss";
        }
        if(testcase.equals("rat")) {
            return "rat noises";
        }
        if(testcase.equals("cat")) {
            return "Meow";
        }
        if(testcase.equals("cow")) {
            return "Moo";
        }
        if(testcase.equals("human")) {
           return "let me out or i will sue.";
        }
        else {
            return "idk, call the government";
        }
    }
    public String speakBackward() {
        String sound = speak();
        return new StringBuilder(sound).reverse().toString();
    }
    public String toString() {
        return "This is a " + animalType + ". It makes a " + speak() + " sound.";
    }
    public static String randAnimal() {
        String[] animals = {"Tiger", "Bear", "Dog", "Cat", "Cow"};
        Random random = new Random();
        return animals[random.nextInt(animals.length)];
    }

}
