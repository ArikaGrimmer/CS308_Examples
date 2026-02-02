package ocp.good;

class Rectangle implements Shape {
  double width;
  double height;

  @Override
  public double area() {
    return width * height;
  }
}
