/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bridge;

/**
 *
 * @author MSI
 */
public class BridgeDemo {
    public static void main(String[] args) {
        DrawingApi api = new CanvasApi();
        Shape circle = new Circle(api);
        circle.draw();
        Shape rectangle = new Rectangle(api);
        rectangle.draw();
    }
}
