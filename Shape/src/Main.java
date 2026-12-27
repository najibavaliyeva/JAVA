//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
      Shape[] shapes ={
              new Circle(4),
              new Rectangle(2,5),
              new Circle(6),
              new Rectangle(8,3)
      };
        for (int i = 0; i <shapes.length ; i++) {
            shapes[i].showInfo();
        }
    }
}