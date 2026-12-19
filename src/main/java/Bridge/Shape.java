/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bridge;

/**
 *
 * @author MSI
 */
public abstract class Shape {
    DrawingApi api;
    public Shape(DrawingApi api){
        this.api = api;
    }
    abstract void draw();
}
