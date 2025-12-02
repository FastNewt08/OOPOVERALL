package Animal;
public class Dog extends Animal{ //1st Subclass

    //kay dog lang to (wala kay animal or cat)
    private String color;

    Dog(String s, int n, String color){
        //call super to call constructor
        // yung string s para kay specie, int n kay numoflegs
        super(s, n);
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
    public void display(){
        System.out.println(super.specie);
        System.out.println(super.numOFLegs);
        System.out.println(this.color);
    }

    public void run(){
        System.out.println("Before running");
        walk(); //would still print because nakapublic yung method sa parent
        super.walk();
        System.out.println("Now running");
    }
    //method overriding
    @Override
    public void walk(){
        System.out.println("Another type of walk.");
    }

}
//class Cat extends Animal{ // second subclass
//
//
//}
class DogDemo{
    static void main() {
       // Animal animal = new Animal();
        Dog dog = new Dog("Aspin", 4,"Black");


        //both of them would say animal walks even though they're different object
      //  animal.walk();
        dog.walk();

//        Cat cat = new Cat();
//        cat.walk();
//        System.out.println();
//        //
//        cat.numOFLegs = 3; //protected
        dog.setColor("Red");
        System.out.println("Dog Color: " + dog.getColor());
        System.out.println();
        //
        dog.walk();
        dog.run();
        System.out.println();
        //
        dog.display();
        System.out.println();
        //set
        dog.setNumOFLegs(2);
        dog.setColor("Yellow");
        dog.setSpecie("Golden Retriever");
        dog.display();

        System.out.println();
        Animal animal = new Animal("meow", 4);
        animal.walk();
        dog.walk();
        //kung saan kang class may override, dun lang nagtatake effect yung change.

        System.out.println();
        Animal dog1 = new Dog("Aso", 3, "yellow");
        System.out.println(dog1.getSpecie()); //still Animal not Dog
    }
}