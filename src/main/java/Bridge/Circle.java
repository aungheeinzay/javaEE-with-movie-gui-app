/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bridge;

/**
 *
 * @author MSI
 */
public class Circle extends Shape{
    public Circle(DrawingApi api){
        super(api);
    }

    @Override
    void draw() {
        this.api.drawCircle();
    }
}
