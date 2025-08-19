public class DeadCharacterException extends Exception {
    private final Character character;
    public DeadCharacterException(Character character){
        this.character = character;
    }


    public Character getCharacter(){
        return this.character;
    }
    
    public String getMessage(){
        String type = "";
        if (this.character instanceof Templar){
            type = "templar";
        }else if (this.character instanceof Sorcerer){
            type = "sorcerer";
        }else if (this.character instanceof Monster){
            type = "monster";
        }
        return String.format("The %s %s is dead.", type, character.getName());
    }
}