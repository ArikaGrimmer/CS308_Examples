package composition_vs_inheritance.improved;

public class Sparrow extends Bird{

  public Sparrow() {
    flyBehavior = new CanFly();
  }

}
