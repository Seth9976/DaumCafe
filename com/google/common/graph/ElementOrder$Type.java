package com.google.common.graph;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ElementOrder.Type extends Enum {
    private static final ElementOrder.Type[] $VALUES;
    public static final enum ElementOrder.Type INSERTION;
    public static final enum ElementOrder.Type SORTED;
    public static final enum ElementOrder.Type STABLE;
    public static final enum ElementOrder.Type UNORDERED;

    private static ElementOrder.Type[] $values() [...] // Inlined contents

    static {
        ElementOrder.Type.UNORDERED = new ElementOrder.Type("UNORDERED", 0);
        ElementOrder.Type.STABLE = new ElementOrder.Type("STABLE", 1);
        ElementOrder.Type.INSERTION = new ElementOrder.Type("INSERTION", 2);
        ElementOrder.Type.SORTED = new ElementOrder.Type("SORTED", 3);
        ElementOrder.Type.$VALUES = new ElementOrder.Type[]{ElementOrder.Type.UNORDERED, ElementOrder.Type.STABLE, ElementOrder.Type.INSERTION, ElementOrder.Type.SORTED};
    }

    private ElementOrder.Type(String s, int v) {
        super(s, v);
    }

    public static ElementOrder.Type valueOf(String s) {
        return (ElementOrder.Type)Enum.valueOf(ElementOrder.Type.class, s);
    }

    public static ElementOrder.Type[] values() {
        return (ElementOrder.Type[])ElementOrder.Type.$VALUES.clone();
    }
}

