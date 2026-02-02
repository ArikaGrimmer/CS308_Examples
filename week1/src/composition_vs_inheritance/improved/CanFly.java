package composition_vs_inheritance.improved;

public class CanFly implements FlyBehavior{

  @Override
  public void fly() {
    System.out.println("Flying!");
  }
}
