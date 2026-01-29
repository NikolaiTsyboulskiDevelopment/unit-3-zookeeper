import java.util.Random;

public class Zoo {
    private Cage cage1;
    private Cage cage2;
    private Cage cage3;
   
   
    public Zoo() {
        cage1 = new Cage();
        cage2 = new Cage();
        cage3 = new Cage();
    }
    public Zoo(Animal a1, Animal a2, Animal a3) {
      this.cage1 = new Cage(a1);
      this.cage2 = new Cage(a2);
      this.cage3 = new Cage(a3);
    }
    public int numOfAnimals() {
      return Animal.getAnimalCount();
    }
     public boolean putAnimalInCage(Cage cage, Animal animal) {
        if (cage == cage1 || cage == cage2 || cage == cage3) {
            cage.setAnimal(animal);
            return true; 
        }
        else {
         return false; 
         }
     }
     public String toString() {
         return "Zoo has these cages:\n" + "Cage 1: " + cage1.toString() + "\n" + "Cage 2: " + cage2.toString() + "\n" + "Cage 3: " + cage3.toString();
         }
     public static void main(String[] args) {
        Animal tiger = new Animal("Tiger");
        Animal bear = new Animal("Bear");
        Animal snake = new Animal("Snake");
        Animal cat = new Animal("Cat");
        Animal cow = new Animal("Cow");
        System.out.println(tiger);
        System.out.println(bear);
        System.out.println(snake);
        System.out.println(cat);
        System.out.println( cow);
        System.out.println("Watch animals talk, one talks backwards");
        System.out.println(tiger.speak());
        System.out.println(bear.speak());
        System.out.println(snake.speakBackward());
        System.out.println(cat.speak());
        Zoo zoo = new Zoo();
        System.out.println("zoo is random");
        System.out.println(zoo);
        System.out.println("each goes to its cage");
        zoo.putAnimalInCage(zoo.cage1, tiger);
        zoo.putAnimalInCage(zoo.cage2, bear);
        zoo.putAnimalInCage(zoo.cage3, snake);
        System.out.println(zoo);
        Zoo newZoo = new Zoo(cat, cow, snake);
        System.out.println("ur new zoo" + newZoo);
        System.out.println("num of animals" + zoo.numOfAnimals());
        System.out.println("animals concieved " + Animal.getAnimalCount());
        System.out.println("Cat probably wants catnip: " + cat.speakBackward());
         
     
     
     }
    }
    