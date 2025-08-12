public class Chifoumi {
    public enum ChifoumiAction{
        ROCK, PAPER, SCISSOR
    }

    public static ChifoumiAction getActionBeatenBy(ChifoumiAction action){
        switch (action){
            case ROCK:
                return ChifoumiAction.SCISSOR;
            case PAPER:
                return ChifoumiAction.ROCK;
            case SCISSOR:
                return ChifoumiAction.PAPER;
        }
        return ChifoumiAction.SCISSOR;
    }
}
