public class Templar extends Character implements Healer, Tank {
    private final int healCapacity;
    private final int shield;

    public Templar(String name, int maxHealth, int healCapacity, int shield, Weapon weapon) {
        super(name, maxHealth, weapon);
        this.healCapacity = healCapacity;
        this.shield = shield;
    }

    public int getHealCapacity() {
        return this.healCapacity;
    }
    @Override
    public void heal(Character character) throws DeadCharacterException{
        if (this.getCurrentHealth() == 0){
            throw new DeadCharacterException(this);
        }
        int current = character.getCurrentHealth();
        int some = current + this.healCapacity;
        character.setCurrentHealth(some >= character.getMaxHealth() ? character.getMaxHealth() : some);
    }

    @Override
    public int getShield(){
            return this.shield;
    }

    @Override
    public void takeDamage(int amount) throws DeadCharacterException {
        if (this.getCurrentHealth() == 0){
            throw new DeadCharacterException(this);
        }
        int newHealth = this.getCurrentHealth() - (amount - this.shield);
        this.setCurrentHealth(Math.max(0, newHealth));
        if (this.getCurrentHealth() == 0) {
            throw new DeadCharacterException(this);
        }
    }

    @Override
    public void attack(Character character) throws DeadCharacterException {
        this.heal(this);
        character.takeDamage(this.getWeapon().getDamage());     
    }


    @Override
    public String toString(){
        if (this.getCurrentHealth() != 0){
            return String.format("%s is a strong Templar with %d HP. It can heal %d HP and has a shield of %d. He has the weapon %s",this.getName(), this.getCurrentHealth(), this.healCapacity, this.shield, this.getWeapon().toString());
        }
        return String.format("%s has been beaten, even with its %d shield. So bad, it could heal %d HP. He has the weapon %s", this.getName(),this.shield, this.healCapacity, this.getWeapon().toString());
    }


}
