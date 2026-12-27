public class Rectangle extends Shape {
    public Rectangle(Integer height, Integer width) {
        this.height = height;
        this.width = width;
    }

    public Integer height;
    public Integer width;


    @Override
    public Integer calculateArea() {
        return height * width;
    }

    @Override
    public Integer calculatePerim() {
        return 2 * (height + width);
    }
}
