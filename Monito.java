
/**
 * Esta clase dibuja un monito.
 *
 * @author (Cecilia Curlango Rosas)
 * @version (4 febrero 2026)
 */
public class Monito
{
    private Triangle cara;
    private Square ojoIzquierdo, ojoDerecho;
    private Circle boca;
    private int posicionX, posicionY;
    
    public Monito(int x, int y) {
        posicionX = x;
        posicionY = y;
        cara = new Triangle(posicionX, posicionY);
        crearOjosYBoca();
        posicionarOjosYBoca();
    }
    
    public void crearOjosYBoca() {
        int ojoTamaño = (int)(.15 * cara.getWidth());
    
        ojoDerecho = new Square();
        ojoDerecho.changeColor("yellow");
        ojoDerecho.changeSize(ojoTamaño);
        ojoDerecho.makeVisible();
        
        ojoIzquierdo = new Square();
        ojoIzquierdo.changeColor("yellow");
        ojoIzquierdo.changeSize(ojoTamaño);
        ojoIzquierdo.makeVisible();
        
        int bocaTamaño = (int)(.20 * cara.getWidth());
        boca = new Circle();
        boca.changeColor("yellow");
        boca.changeSize(bocaTamaño);
        boca.makeVisible();
    }
    public void posicionarOjosYBoca() {
        int x1 = posicionX - (int)(.15 * cara.getWidth());
        int y1 = posicionY + (int)(.40 * cara.getHeight());
        ojoIzquierdo.moveTo(x1, y1);
        int x2 = posicionX + (int)(.05 * cara.getWidth());
        int y2 = y1;
        ojoDerecho.moveTo(x2, y2);
        int x3 = posicionX - (int)(.10 * cara.getWidth());
        int y3 = posicionY + (int)(.70 * cara.getHeight());
        boca.moveTo(x3, y3);
    }
    /**
     * Change the color. Valid colors are "red", "yellow", "blue", "green",
     * "magenta" and "black".
     */
    public void cambiarColorDeOjos(String color) {
        ojoDerecho.changeColor(color);
        ojoIzquierdo.changeColor(color);
    }
    
    /**
     * Change the color. Valid colors are "red", "yellow", "blue", "green",
     * "magenta" and "black".
     */
    public void cambiarColorDeBoca(String color) {
        boca.changeColor(color);
    }
    
    /**
     * Change the color. Valid colors are "red", "yellow", "blue", "green",
     * "magenta" and "black".
     */
    public void cambiarColorDeCara(String color) {
        cara.changeColor(color);
    }
    
    public void moveTo(int newX, int newY) {
        posicionX = newX;
        posicionY = newY;
        cara.moveTo(posicionX, posicionY);
        posicionarOjosYBoca();
    }
    
    
    
    
}