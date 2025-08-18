public class Sorcerer extends Character implements Healer  {
    final private int healCapacity;

    public Sorcerer(String name, int maxHealth, int healCapacity){
        super(name, maxHealth);
        this.healCapacity = healCapacity;
    }

    @Override

    public int getHealCapacity(){
        return this.healCapacity;
    }

    public void heal(Character character){
        int current = character.getCurrentHealth();
        int some = current + this.healCapacity;
        character.setCurrentHealth(some >= character.getMaxHealth() ? character.getMaxHealth() : some);
    }

    @Override
    public void takeDamage(int amount) {
        int newHealth = this.getCurrentHealth() - amount;
        this.setCurrentHealth(Math.max(0, newHealth));
    }

    @Override
    public void attack(Character character) {
        this.heal(this);
        character.takeDamage(10);     
    }

    @Override
    public String toString(){
        if (this.getCurrentHealth() != 0){
            return String.format("%s is a sorcerer with %d HP. It can heal %d HP.",this.getName(), this.getCurrentHealth(), this.healCapacity);
        }
        return String.format("%s is a dead sorcerer. So bad, it could heal %d HP.", this.getName(), this.healCapacity);
    }
}
