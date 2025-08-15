import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
public class Galaxy {
    private List<CelestialObject> celestialObjects;

    public Galaxy(){
        this.celestialObjects = new ArrayList<>(); 
    }

    public List<CelestialObject> getCelestialObjects(){
        return this.celestialObjects;
    }

    public void addCelestialObject(CelestialObject celestialObject){
        this.celestialObjects.add(celestialObject);
    }

    public Map<String, Integer> computeMassRepartition(){
        Map<String, Integer> result = new HashMap<>();

        for (CelestialObject celestialObject : this.celestialObjects){
            if (celestialObject instanceof Star){
                result.put("Star", result.getOrDefault("Star", 0) + celestialObject.getMass());
            }else if (celestialObject instanceof Planet){
                result.put("Planet", result.getOrDefault("Planet", 0) + celestialObject.getMass());
            }else{
                result.put("Other", result.getOrDefault("Other", 0) + celestialObject.getMass());
            }
        }
        return result;
    }

}
