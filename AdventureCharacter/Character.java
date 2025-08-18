public class Character {
    private final int maxHealth;
    private int currentHealth;
    private final String name;
    
    public Character(String name, int maxHealth){
        this.maxHealth = maxHealth;
        this.currentHealth = maxHealth;
        this.name = name;
    };

    @Override
    public String toString(){
        return this.currentHealth != 0 ? String.format("%s : %d/%d", this.name, this.currentHealth, this.maxHealth) : String.format("%s : KO", this.name);  
    }

    public void takeDamage(int amount){
        int result = this.currentHealth - amount;
        this.currentHealth = result <= 0 ? 0 : result; 
    }

    public void attack(Character character){
        character.takeDamage(9);
    }

    public String getName(){
        return this.name;
    }

    public int getCurrentHealth(){
        return this.currentHealth;
    }

    public int getMaxHealth(){
        return this.maxHealth;
    }
}
