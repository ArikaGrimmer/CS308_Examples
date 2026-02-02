package composition_vs_inheritance.improved;

public class Penguin extends Bird{

  public Penguin() {
    flyBehavior = new CannotFly();
  }

}
