public class Monster extends Character {

    public Monster(String name, int maxHealth, Weapon weapon) {
        super(name, maxHealth, weapon);
    };

    @Override
    public void takeDamage(int amount) throws DeadCharacterException {
        if (this.getCurrentHealth() == 0) {
            throw new DeadCharacterException(this);
        }
        int actualDamage = (int) Math.floor(amount * 0.8);
        int newHealth = this.getCurrentHealth() - actualDamage;
        this.setCurrentHealth(Math.max(0, newHealth));
        if (this.getCurrentHealth() == 0) {
            throw new DeadCharacterException(this);
        }
    }

    @Override
    public void attack(Character character) throws DeadCharacterException {
        character.takeDamage(this.getWeapon().getDamage());
        // 7
    }

    @Override
    public String toString() {
        if (this.getCurrentHealth() == 0) {
            return String.format("%s is a monster and is dead. He has the weapon %s", this.getName(),
                    this.getWeapon().toString());
        } else {
            return String.format("%s is a monster with %d HP. He has the weapon %s", this.getName(),
                    this.getCurrentHealth(), this.getWeapon().toString());
        }
    }
}
