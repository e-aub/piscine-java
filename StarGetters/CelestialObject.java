public class CelestialObject {
    private String name;
    private double x;
    private double y;
    private double z;

    public CelestialObject(String name, double x, double y, double z){
        this.name = name;
        this.x = x;
        this.y = y;
        this.z = z;
    };

    public CelestialObject(){
        x = 0.;
        y = 0.;
        z = 0.;
        name = "Soleil";
    };

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return this.name;
    }

    public void setX(double x){
        this.x = x;
    }

    public double getX(){
        return this.x;
    }

    public void setY(double y){
        this.y = y;
    }

    public double getY(){
        return this.y;
    }

    public void setZ(double z){
        this.z = z;
    }

    public double getZ(){
        return this.z;
    }

}
