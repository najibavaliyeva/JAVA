public class Circle extends Shape {
    public Circle(Integer radius) {
        this.radius = radius;
    }

    public Integer radius;


    @Override
    public Integer calculateArea() {
        return (int) ( Math.PI* radius * radius);
    }
//math.pi = 3,14 default deyeri
    @Override
    public Integer calculatePerim() {
        return(int) (2 * Math.PI * radius);
    }
}
