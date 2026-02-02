package ocp.good;

class Circle implements Shape {
  double radius;

  @Override
  public double area() {
    return Math.PI * radius * radius;
  }
}
