package androidx.constraintlayout.core.state;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class State.Constraint extends Enum {
    private static final State.Constraint[] $VALUES;
    public static final enum State.Constraint BASELINE_TO_BASELINE;
    public static final enum State.Constraint BASELINE_TO_BOTTOM;
    public static final enum State.Constraint BASELINE_TO_TOP;
    public static final enum State.Constraint BOTTOM_TO_BASELINE;
    public static final enum State.Constraint BOTTOM_TO_BOTTOM;
    public static final enum State.Constraint BOTTOM_TO_TOP;
    public static final enum State.Constraint CENTER_HORIZONTALLY;
    public static final enum State.Constraint CENTER_VERTICALLY;
    public static final enum State.Constraint CIRCULAR_CONSTRAINT;
    public static final enum State.Constraint END_TO_END;
    public static final enum State.Constraint END_TO_START;
    public static final enum State.Constraint LEFT_TO_LEFT;
    public static final enum State.Constraint LEFT_TO_RIGHT;
    public static final enum State.Constraint RIGHT_TO_LEFT;
    public static final enum State.Constraint RIGHT_TO_RIGHT;
    public static final enum State.Constraint START_TO_END;
    public static final enum State.Constraint START_TO_START;
    public static final enum State.Constraint TOP_TO_BASELINE;
    public static final enum State.Constraint TOP_TO_BOTTOM;
    public static final enum State.Constraint TOP_TO_TOP;

    private static State.Constraint[] $values() [...] // Inlined contents

    static {
        State.Constraint.LEFT_TO_LEFT = new State.Constraint("LEFT_TO_LEFT", 0);
        State.Constraint.LEFT_TO_RIGHT = new State.Constraint("LEFT_TO_RIGHT", 1);
        State.Constraint.RIGHT_TO_LEFT = new State.Constraint("RIGHT_TO_LEFT", 2);
        State.Constraint.RIGHT_TO_RIGHT = new State.Constraint("RIGHT_TO_RIGHT", 3);
        State.Constraint.START_TO_START = new State.Constraint("START_TO_START", 4);
        State.Constraint.START_TO_END = new State.Constraint("START_TO_END", 5);
        State.Constraint.END_TO_START = new State.Constraint("END_TO_START", 6);
        State.Constraint.END_TO_END = new State.Constraint("END_TO_END", 7);
        State.Constraint.TOP_TO_TOP = new State.Constraint("TOP_TO_TOP", 8);
        State.Constraint.TOP_TO_BOTTOM = new State.Constraint("TOP_TO_BOTTOM", 9);
        State.Constraint.TOP_TO_BASELINE = new State.Constraint("TOP_TO_BASELINE", 10);
        State.Constraint.BOTTOM_TO_TOP = new State.Constraint("BOTTOM_TO_TOP", 11);
        State.Constraint.BOTTOM_TO_BOTTOM = new State.Constraint("BOTTOM_TO_BOTTOM", 12);
        State.Constraint.BOTTOM_TO_BASELINE = new State.Constraint("BOTTOM_TO_BASELINE", 13);
        State.Constraint.BASELINE_TO_BASELINE = new State.Constraint("BASELINE_TO_BASELINE", 14);
        State.Constraint.BASELINE_TO_TOP = new State.Constraint("BASELINE_TO_TOP", 15);
        State.Constraint.BASELINE_TO_BOTTOM = new State.Constraint("BASELINE_TO_BOTTOM", 16);
        State.Constraint.CENTER_HORIZONTALLY = new State.Constraint("CENTER_HORIZONTALLY", 17);
        State.Constraint.CENTER_VERTICALLY = new State.Constraint("CENTER_VERTICALLY", 18);
        State.Constraint.CIRCULAR_CONSTRAINT = new State.Constraint("CIRCULAR_CONSTRAINT", 19);
        State.Constraint.$VALUES = new State.Constraint[]{State.Constraint.LEFT_TO_LEFT, State.Constraint.LEFT_TO_RIGHT, State.Constraint.RIGHT_TO_LEFT, State.Constraint.RIGHT_TO_RIGHT, State.Constraint.START_TO_START, State.Constraint.START_TO_END, State.Constraint.END_TO_START, State.Constraint.END_TO_END, State.Constraint.TOP_TO_TOP, State.Constraint.TOP_TO_BOTTOM, State.Constraint.TOP_TO_BASELINE, State.Constraint.BOTTOM_TO_TOP, State.Constraint.BOTTOM_TO_BOTTOM, State.Constraint.BOTTOM_TO_BASELINE, State.Constraint.BASELINE_TO_BASELINE, State.Constraint.BASELINE_TO_TOP, State.Constraint.BASELINE_TO_BOTTOM, State.Constraint.CENTER_HORIZONTALLY, State.Constraint.CENTER_VERTICALLY, State.Constraint.CIRCULAR_CONSTRAINT};
    }

    private State.Constraint(String s, int v) {
        super(s, v);
    }

    public static State.Constraint valueOf(String s) {
        return (State.Constraint)Enum.valueOf(State.Constraint.class, s);
    }

    public static State.Constraint[] values() {
        return (State.Constraint[])State.Constraint.$VALUES.clone();
    }
}

