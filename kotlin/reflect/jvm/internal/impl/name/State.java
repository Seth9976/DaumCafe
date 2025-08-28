package kotlin.reflect.jvm.internal.impl.name;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class State extends Enum {
    private static final State[] $VALUES;
    public static final enum State AFTER_DOT;
    public static final enum State BEGINNING;
    public static final enum State MIDDLE;

    private static final State[] $values() [...] // Inlined contents

    static {
        State.BEGINNING = new State("BEGINNING", 0);
        State.MIDDLE = new State("MIDDLE", 1);
        State.AFTER_DOT = new State("AFTER_DOT", 2);
        State.$VALUES = new State[]{State.BEGINNING, State.MIDDLE, State.AFTER_DOT};
    }

    private State(String s, int v) {
        super(s, v);
    }

    public static State valueOf(String s) {
        return (State)Enum.valueOf(State.class, s);
    }

    public static State[] values() {
        return (State[])State.$VALUES.clone();
    }
}

