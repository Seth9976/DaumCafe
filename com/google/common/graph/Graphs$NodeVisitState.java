package com.google.common.graph;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class Graphs.NodeVisitState extends Enum {
    private static final Graphs.NodeVisitState[] $VALUES;
    public static final enum Graphs.NodeVisitState COMPLETE;
    public static final enum Graphs.NodeVisitState PENDING;

    private static Graphs.NodeVisitState[] $values() [...] // Inlined contents

    static {
        Graphs.NodeVisitState.PENDING = new Graphs.NodeVisitState("PENDING", 0);
        Graphs.NodeVisitState.COMPLETE = new Graphs.NodeVisitState("COMPLETE", 1);
        Graphs.NodeVisitState.$VALUES = new Graphs.NodeVisitState[]{Graphs.NodeVisitState.PENDING, Graphs.NodeVisitState.COMPLETE};
    }

    private Graphs.NodeVisitState(String s, int v) {
        super(s, v);
    }

    public static Graphs.NodeVisitState valueOf(String s) {
        return (Graphs.NodeVisitState)Enum.valueOf(Graphs.NodeVisitState.class, s);
    }

    public static Graphs.NodeVisitState[] values() {
        return (Graphs.NodeVisitState[])Graphs.NodeVisitState.$VALUES.clone();
    }
}

