package Animal;
public class Animal {

    protected String specie;
    protected int numOFLegs;

    Animal(String specie, int numOFLegs){
        this.specie = specie;
        this.numOFLegs = numOFLegs;
    }

    public String getSpecie() {
        return specie;
    }

    public void setSpecie(String specie) {
        this.specie = specie;
    }

    public int getNumOFLegs() {
        return numOFLegs;
    }

    public void setNumOFLegs(int numOFLegs) {
        this.numOFLegs = numOFLegs;
    }

    public final void shout(){
        System.out.println("Shouting");
    }
    //display
    public void walk(){
        System.out.println("Animal Walks.");
    }


}
