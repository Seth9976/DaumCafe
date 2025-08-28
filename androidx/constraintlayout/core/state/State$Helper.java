package androidx.constraintlayout.core.state;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class State.Helper extends Enum {
    private static final State.Helper[] $VALUES;
    public static final enum State.Helper ALIGN_HORIZONTALLY;
    public static final enum State.Helper ALIGN_VERTICALLY;
    public static final enum State.Helper BARRIER;
    public static final enum State.Helper COLUMN;
    public static final enum State.Helper FLOW;
    public static final enum State.Helper GRID;
    public static final enum State.Helper HORIZONTAL_CHAIN;
    public static final enum State.Helper HORIZONTAL_FLOW;
    public static final enum State.Helper LAYER;
    public static final enum State.Helper ROW;
    public static final enum State.Helper VERTICAL_CHAIN;
    public static final enum State.Helper VERTICAL_FLOW;

    private static State.Helper[] $values() [...] // Inlined contents

    static {
        State.Helper.HORIZONTAL_CHAIN = new State.Helper("HORIZONTAL_CHAIN", 0);
        State.Helper.VERTICAL_CHAIN = new State.Helper("VERTICAL_CHAIN", 1);
        State.Helper.ALIGN_HORIZONTALLY = new State.Helper("ALIGN_HORIZONTALLY", 2);
        State.Helper.ALIGN_VERTICALLY = new State.Helper("ALIGN_VERTICALLY", 3);
        State.Helper.BARRIER = new State.Helper("BARRIER", 4);
        State.Helper.LAYER = new State.Helper("LAYER", 5);
        State.Helper.HORIZONTAL_FLOW = new State.Helper("HORIZONTAL_FLOW", 6);
        State.Helper.VERTICAL_FLOW = new State.Helper("VERTICAL_FLOW", 7);
        State.Helper.GRID = new State.Helper("GRID", 8);
        State.Helper.ROW = new State.Helper("ROW", 9);
        State.Helper.COLUMN = new State.Helper("COLUMN", 10);
        State.Helper.FLOW = new State.Helper("FLOW", 11);
        State.Helper.$VALUES = new State.Helper[]{State.Helper.HORIZONTAL_CHAIN, State.Helper.VERTICAL_CHAIN, State.Helper.ALIGN_HORIZONTALLY, State.Helper.ALIGN_VERTICALLY, State.Helper.BARRIER, State.Helper.LAYER, State.Helper.HORIZONTAL_FLOW, State.Helper.VERTICAL_FLOW, State.Helper.GRID, State.Helper.ROW, State.Helper.COLUMN, State.Helper.FLOW};
    }

    private State.Helper(String s, int v) {
        super(s, v);
    }

    public static State.Helper valueOf(String s) {
        return (State.Helper)Enum.valueOf(State.Helper.class, s);
    }

    public static State.Helper[] values() {
        return (State.Helper[])State.Helper.$VALUES.clone();
    }
}

