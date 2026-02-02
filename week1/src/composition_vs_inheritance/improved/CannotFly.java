package composition_vs_inheritance.improved;

public class CannotFly implements FlyBehavior {

  @Override
  public void fly() {
    System.out.println("I cannot fly.");
  }

}
