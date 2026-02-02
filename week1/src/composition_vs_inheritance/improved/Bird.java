package composition_vs_inheritance.improved;

abstract class Bird {
  protected FlyBehavior flyBehavior;

  public void performFly() {
    flyBehavior.fly();
  }
}

