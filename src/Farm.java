import java.util.Arrays;

public class Farm {
    private String address;
    private String ownerName;
    private Cow[] cows;
    private Horse[] horses;
    private Sheep[] sheep;

    public Farm(String address, String ownerName, Cow[] cows, Horse[] horses, Sheep[] sheep) {
        this.address = address;
        this.ownerName = ownerName;
        this.cows = cows;
        this.horses = horses;
        this.sheep = sheep;
    }


    public void addAnimal(Ainimal ainimal){
        if(ainimal instanceof Cow){
            add(ainimal, cows, "Cow");
        } else if (ainimal instanceof Horse) {
            add(ainimal, horses, "Horse");
        }
        else {
            add(ainimal, sheep, "Sheep");
        }
    }

    private void add(Ainimal ainimal, Ainimal[] ainimals, String type){
        Ainimal[] ainimals1 = Arrays.copyOf(ainimals, ainimals.length+1);
        ainimals1[ainimals1.length-1] = ainimal;
        if(type.equalsIgnoreCase("Cow")){
            cows = (Cow[]) ainimals1;
        }else if(type.equalsIgnoreCase("Horse")){
            horses = (Horse[]) ainimals1;
        } else {
            sheep = (Sheep[]) ainimals1;
        }
    }

    public void printInfo(Ainimal[] ainimals){
        for (Ainimal a : ainimals){
            System.out.println(a);
        }
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public Cow[] getCows() {
        return cows;
    }

    public void setCows(Cow[] cows) {
        this.cows = cows;
    }

    public Horse[] getHorses() {
        return horses;
    }

    public void setHorses(Horse[] horses) {
        this.horses = horses;
    }

    public Sheep[] getSheep() {
        return sheep;
    }

    public void setSheep(Sheep[] sheep) {
        this.sheep = sheep;
    }
}
