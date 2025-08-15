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

        result.put("Star", 0);
        result.put("Planet", 0);
        result.put("Other", 0);

        for (CelestialObject celestialObject : this.celestialObjects){
            if (celestialObject instanceof Star){
                result.put("Star", result.get("Star") + celestialObject.getMass());
            }else if (celestialObject instanceof Planet){
                result.put("Planet", result.get("Planet") + celestialObject.getMass());
            }else{
                result.put("Other", result.get("Other") + celestialObject.getMass());
            }
        }
        return result;
    }

}
