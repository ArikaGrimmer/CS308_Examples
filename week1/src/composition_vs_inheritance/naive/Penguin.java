package composition_vs_inheritance.naive;

class Penguin extends Bird {
  @Override
  void fly() {
    // ???
    // penguin can not perform fly
    // do nothing? throw exception? print "cannot fly"?
  }
}

