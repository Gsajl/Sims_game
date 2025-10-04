package Model;

public abstract class Object extends GameObject implements Activable,Deletable {
    public Object(int x, int y, int color) {
        super(x, y, color);
    }

}