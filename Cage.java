public class Cage {
    private Animal animal;
    public Cage() {
      this.animal = new Animal();
    }
    public Cage(Animal animal1) {
        this.animal = animal1;
    }
    public Animal getAnimal() {
      return this.animal;
    }
    public void setAnimal(Animal animal) {
      this.animal = animal;
    }
    public String toString() {
        return "This cage contains a " + animal.toString() + "you should know this, you work at a zoo";
    }

}
