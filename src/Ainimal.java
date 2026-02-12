public class Ainimal {
    String name;
    int age;
    String colour;
    double weight;

    public Ainimal(String name, int age, String colour, double weight) {
        this.name = name;
        this.age = age;
        this.colour = colour;
        this.weight = weight;
    }


    @Override
    public String toString() {
        return "Ainimal{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", colour='" + colour + '\'' +
                ", weight=" + weight +
                '}';
    }
}
