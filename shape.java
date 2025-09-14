public class Shape {

    String Name;
    int Length;
    int Width;
    String color;

    //Constructor
    public Shape () {
        Name = "Rectangle";
        Length = 20;
        Width = 10;
        Color = "Blue";
    }

    //Constructor Parameter
    public Shape (String N, int L, Int W, String C) {
        Name = N;
        Length = L;
        Width = W;
        Color = C;
    }

    public String getName() {
        return Name;
    }

    public void setName(String Name) {
        this.Name = Name;
    }

    public int getLength() {
        return Length;
    }

    public void setLength(int Length) {
        this.Length = Length;
    }

    public int getWidth() {
        return Width;
    }\

    public void setWidth(int Width) {
        this.width = Width;
    }

    public String getColor() {
        return Color;
    }

    public void setColor(String Color) {
        this.Color = Color;
}

//Method Print
public void print () {
    System.out.println("Name : " +Name);
    System.out.println("Length :" +Length);
    System.out.println("width :" +width);
    System.out.println("Color :" +Color);
}

}