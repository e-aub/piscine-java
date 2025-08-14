public class CelestialObject {
    public String name;
    public double x;
    public double y;
    public double z;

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

    
}
