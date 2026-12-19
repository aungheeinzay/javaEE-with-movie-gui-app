/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bridge;

/**
 *
 * @author MSI
 */
public class CanvasApi implements DrawingApi {

    @Override
    public void drawCircle() {
        System.out.println("Canvas Circle");
    }

    @Override
    public void drawRectangle() {
        System.out.println("Canvas Rectangle");
    }
    
}
