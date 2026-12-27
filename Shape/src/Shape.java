public abstract class Shape {
    public abstract Integer calculateArea();

    public abstract Integer calculatePerim();

    public  void showInfo(){
        System.out.println("\nArea " + calculateArea());
        System.out.println("Perimetr " + calculatePerim());
    };
}
