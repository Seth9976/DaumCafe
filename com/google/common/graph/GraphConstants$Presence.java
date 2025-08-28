package com.google.common.graph;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class GraphConstants.Presence extends Enum {
    private static final GraphConstants.Presence[] $VALUES;
    public static final enum GraphConstants.Presence EDGE_EXISTS;

    private static GraphConstants.Presence[] $values() [...] // Inlined contents

    static {
        GraphConstants.Presence.EDGE_EXISTS = new GraphConstants.Presence("EDGE_EXISTS", 0);
        GraphConstants.Presence.$VALUES = new GraphConstants.Presence[]{GraphConstants.Presence.EDGE_EXISTS};
    }

    private GraphConstants.Presence(String s, int v) {
        super(s, v);
    }

    public static GraphConstants.Presence valueOf(String s) {
        return (GraphConstants.Presence)Enum.valueOf(GraphConstants.Presence.class, s);
    }

    public static GraphConstants.Presence[] values() {
        return (GraphConstants.Presence[])GraphConstants.Presence.$VALUES.clone();
    }
}

