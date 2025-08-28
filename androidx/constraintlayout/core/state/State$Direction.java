package androidx.constraintlayout.core.state;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class State.Direction extends Enum {
    private static final State.Direction[] $VALUES;
    public static final enum State.Direction BOTTOM;
    public static final enum State.Direction END;
    public static final enum State.Direction LEFT;
    public static final enum State.Direction RIGHT;
    public static final enum State.Direction START;
    public static final enum State.Direction TOP;

    private static State.Direction[] $values() [...] // Inlined contents

    static {
        State.Direction.LEFT = new State.Direction("LEFT", 0);
        State.Direction.RIGHT = new State.Direction("RIGHT", 1);
        State.Direction.START = new State.Direction("START", 2);
        State.Direction.END = new State.Direction("END", 3);
        State.Direction.TOP = new State.Direction("TOP", 4);
        State.Direction.BOTTOM = new State.Direction("BOTTOM", 5);
        State.Direction.$VALUES = new State.Direction[]{State.Direction.LEFT, State.Direction.RIGHT, State.Direction.START, State.Direction.END, State.Direction.TOP, State.Direction.BOTTOM};
    }

    private State.Direction(String s, int v) {
        super(s, v);
    }

    public static State.Direction valueOf(String s) {
        return (State.Direction)Enum.valueOf(State.Direction.class, s);
    }

    public static State.Direction[] values() {
        return (State.Direction[])State.Direction.$VALUES.clone();
    }
}

