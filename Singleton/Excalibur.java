// classDiagram
// class Excalibur{
//     -String name
//     -Excalibur INSTANCE$
//     -Excalibur(String name)
//     +getName() String
//     +getInstance()$ Excalibur
// }
// Excalibur <-- Excalibur

public class Excalibur {
    static Excalibur instance;

    String name;

    private Excalibur(String name) {
        this.name = name;
    }

    public static Excalibur getInstance() {
        if (instance == null) {
            instance = new Excalibur("Sword");
            return instance;
        }
        return instance;
    }

    public String getName(){
        return this.name;
    }

}