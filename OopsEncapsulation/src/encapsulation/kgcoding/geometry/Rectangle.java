package encapsulation.kgcoding.geometry;

public class Rectangle {
    private double lengthInCm;
    private double widthInCm;
    public Rectangle(double lengthInCm , double widthInCm){
        if (lengthInCm <=0 || widthInCm <=0){
            System.out.println("Invalid input.");
        } else {
            this.lengthInCm = lengthInCm;
            this.widthInCm = widthInCm;
        }
    }

    public double getLengthInCm() {
        return lengthInCm;
    }

    public void setLengthInCm(double lengthInCm) {
        this.lengthInCm = lengthInCm;
    }

    public double getWidthInCm() {
        return widthInCm;
    }

    public void setWidthInCm(double widthInCm) {
        this.widthInCm = widthInCm;
    }
}
