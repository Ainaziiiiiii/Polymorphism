import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Farm farm = new Farm("Kulatova 12", "Kutman", new Cow[]{}, new Horse[]{}, new Sheep[]{});
        farm.addAnimal(new Cow("Cow1", 2, "White", 198.6));
        System.out.println("COWS");
        System.out.println(Arrays.toString(farm.getCows()));
        farm.addAnimal(new Sheep("Sheep1", 6, "Black", 34.3));
        System.out.println("SHEEP");
        System.out.println(Arrays.toString(farm.getSheep()));

        System.out.println("HORSES");
        System.out.println(Arrays.toString(farm.getHorses()));

    }
}