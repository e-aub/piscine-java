
import java.util.Objects;

public class CelestialObject {
    private String name;
    private double x;
    private double y;
    private double z;
    private int mass;
    static final double KM_IN_ONE_AU = 150000000; 

    public CelestialObject(String name, double x, double y, double z, int mass){
        this.name = name;
        this.x = x;
        this.y = y;
        this.z = z;
        this.mass = mass;
    };

    public CelestialObject(){
        x = 0.;
        y = 0.;
        z = 0.;
        mass = 0;
        name = "Soleil";
    };

    @Override
    public String toString(){
        return String.format("%s is positioned at (%.3f, %.3f, %.3f)", this.name, this.x, this.y, this.z);
    }

    @Override
    public boolean equals(Object obj){
        if (this == obj){
            return true;
        }

        if (!(obj instanceof CelestialObject)){
            return false;
        }

        CelestialObject that = (CelestialObject) obj;

        return this.name.equals(that.name) && this.x == that.x && this.y == that.y && this.z == that.z && this.mass == that.mass; 
    }

    @Override

    public int hashCode(){
        return Objects.hash(this.name, this.x, this.y, this.z, this.mass);
    }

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

    public void setMass(int mass){
        this.mass = mass;
    }

    public int getMass(){
        return this.mass;
    }

    
    public static double getDistanceBetween(CelestialObject a, CelestialObject b){
        return Math.sqrt(Math.pow(b.getX()- a.getX(), 2) + Math.pow(b.getY()- a.getY(), 2) + Math.pow(b.getZ() - a.getZ(), 2));
    }

    public static double getDistanceBetweenInKm(CelestialObject a, CelestialObject b){
        return getDistanceBetween(a, b) * KM_IN_ONE_AU;
    }



}
