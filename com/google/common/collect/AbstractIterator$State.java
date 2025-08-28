package com.google.common.collect;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class AbstractIterator.State extends Enum {
    private static final AbstractIterator.State[] $VALUES;
    public static final enum AbstractIterator.State DONE;
    public static final enum AbstractIterator.State FAILED;
    public static final enum AbstractIterator.State NOT_READY;
    public static final enum AbstractIterator.State READY;

    private static AbstractIterator.State[] $values() [...] // Inlined contents

    static {
        AbstractIterator.State.READY = new AbstractIterator.State("READY", 0);
        AbstractIterator.State.NOT_READY = new AbstractIterator.State("NOT_READY", 1);
        AbstractIterator.State.DONE = new AbstractIterator.State("DONE", 2);
        AbstractIterator.State.FAILED = new AbstractIterator.State("FAILED", 3);
        AbstractIterator.State.$VALUES = new AbstractIterator.State[]{AbstractIterator.State.READY, AbstractIterator.State.NOT_READY, AbstractIterator.State.DONE, AbstractIterator.State.FAILED};
    }

    private AbstractIterator.State(String s, int v) {
        super(s, v);
    }

    public static AbstractIterator.State valueOf(String s) {
        return (AbstractIterator.State)Enum.valueOf(AbstractIterator.State.class, s);
    }

    public static AbstractIterator.State[] values() {
        return (AbstractIterator.State[])AbstractIterator.State.$VALUES.clone();
    }
}

