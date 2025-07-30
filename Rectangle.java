/**
 * Represents a rectangle by width and height.
 */
public class Rectangle
{
    private int width;
    private int height;

    public Rectangle(int width, int height)
    {
        this.width = width;
        this.height = height;
    }

    public int getWidth()
    {
        return width;
    }
    
    public int getHeight()
    {
        return height;
    }

    public int getArea()
    {
        int area = width * height;
        if (width < 0 || height < 0)
            return 0;
        else
            return area;
    }
}
