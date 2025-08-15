import java.util.Objects;

public class Planet extends CelestialObject {
    private Star centerStar;

    public Planet(){
        super();
        centerStar = new Star();
    }

    public Planet(String name, double x, double y, double z, Star centerStar, int mass){
        super(name, x, y, z, mass);
        this.centerStar = centerStar;
    };


    public Star getCenterStar(){
        return this.centerStar;
    }
    public void setCenterStar(Star centerStar){
        this.centerStar = centerStar;
    }

    @Override
    public boolean equals(Object obj){
        if (this == obj){
            return true;
        }

        if (!(obj instanceof Planet)){
            return false;
        }

        Planet that = (Planet) obj;

        return this.getName().equals(that.getName()) && this.getX() == that.getX() && this.getY() == that.getY() && this.getZ() == that.getZ() && this.centerStar.equals(that.getCenterStar()); 
    }

    @Override

    public int hashCode(){
        return Objects.hash(this.getName(), this.getX(), this.getY(), this.getZ(), this.centerStar.hashCode());
    }

    @Override
    public String toString(){
        return String.format("%s circles around %s at the %.3f AU", this.getName(), this.centerStar.getName(), Star.getDistanceBetween(this, this.getCenterStar()));
    }

}
