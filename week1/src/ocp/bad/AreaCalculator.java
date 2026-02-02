package ocp.bad;

class AreaCalculator {

  public double area(Object shape) {

    // need to add new if statement whenever adding a new shape
    if (shape instanceof Rectangle) {
      Rectangle r = (Rectangle) shape;
      return r.width * r.height;
    } else if (shape instanceof Circle) {
      Circle c = (Circle) shape;
      return Math.PI * c.radius * c.radius;
    }

    // may silently fall into this undesired behavior
    return 0;
  }
}



