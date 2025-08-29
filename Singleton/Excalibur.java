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
    private static Excalibur INSTANCE;

    String name;

    private Excalibur(String name) {
        this.name = name;
    }

    public static Excalibur getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new Excalibur("Sword");
            return INSTANCE;
        }
        return INSTANCE;
    }

    public String getName(){
        return this.name;
    }

}