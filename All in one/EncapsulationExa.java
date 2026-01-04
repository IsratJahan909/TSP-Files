public class EncapsulationExa {
    public static void main(String[] args) {
        person person = new person("John Doe", 30);
        person person2 = new person("John ", 25);
        person person3 = new person("Bob", 25);

        person.setName("John Doe");
        person.setAge(110);

        //person.name = "ABCD";
        System.out.println();
    }
}
