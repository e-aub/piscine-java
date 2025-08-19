import java.util.ArrayList;
import java.util.List;

abstract public class Character {
    private final int maxHealth;
    private int currentHealth;
    private final String name;
    private static List<Character> allCharacters = new ArrayList<Character>();
    private Weapon weapon;

    public Character(String name, int maxHealth, Weapon weapon){
        this.maxHealth = maxHealth;
        this.currentHealth = maxHealth;
        this.name = name;
        this.weapon = weapon;
        allCharacters.add(this);
    };

    @Override
    public String toString(){
        return this.currentHealth != 0 ? String.format("%s : %d/%d", this.name, this.currentHealth, this.maxHealth) : String.format("%s : KO", this.name);  
    }

    public static String printStatus(){
        String formaterHeader = "------------------------------------------\n";
        String title = "Characters currently fighting :\n";
        String nobody = "Nobody's fighting right now !\n";
        StringBuilder result = new StringBuilder();
        result.append(formaterHeader);
        if (Character.allCharacters.size() == 0){
            result.append(nobody);
            result.append(formaterHeader);
            return result.toString();
        }
        result.append(title);
        for (Character character : Character.allCharacters){
            result.append(" - ");
            result.append(character.toString());
            result.append("\n");
        }
        result.append(formaterHeader);
        return result.toString();
    }

    public static Character fight(Character first, Character second){
        while(true){
            first.attack(second);
            if (second.currentHealth == 0){
                return first;
            }

            second.attack(first);
            if (first.currentHealth == 0){
                return second;
            }
        }
    }

    abstract public void takeDamage(int amount);
    // {
    //     int result = this.currentHealth - amount;
    //     this.currentHealth = result <= 0 ? 0 : result; 
    // }

    abstract public void attack(Character character);
    // {
    //     character.takeDamage(9);
    // }

    public Weapon getWeapon(){
        return this.weapon;
    }

    public String getName(){
        return this.name;
    }

    public int getCurrentHealth(){
        return this.currentHealth;
    }

    protected void setCurrentHealth(int value){
        this.currentHealth = value;
    }

    public int getMaxHealth(){
        return this.maxHealth;
    }
}
