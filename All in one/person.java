public class person {
//  public String name;
//  public int age;
private String name; //Encapsulation Field
public String getName() {
    return name;
}

public void setName(String name) {
    this.name = name;
}

public int getAge() {
    return age;
}

public void setAge(int age) {
    this.age = age;
}

private int age;

 public person(String name, int age){
    this.name = name;
    this.age = age;
 }

 void display(){
    System.out.println("Age: " + age + ", Name:" + name);
 }
}




//read onlyr jnno get. set korar jnno set bosbe...
