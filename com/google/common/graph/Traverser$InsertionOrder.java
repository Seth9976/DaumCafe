package com.google.common.graph;

import java.util.Deque;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
abstract class Traverser.InsertionOrder extends Enum {
    private static final Traverser.InsertionOrder[] $VALUES;
    public static final enum Traverser.InsertionOrder BACK;
    public static final enum Traverser.InsertionOrder FRONT;

    private static Traverser.InsertionOrder[] $values() [...] // Inlined contents

    static {
        Traverser.InsertionOrder.FRONT = new Traverser.InsertionOrder("FRONT", 0) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.graph.Traverser$InsertionOrder
            public void insertInto(Deque deque0, Object object0) {
                deque0.addFirst(object0);
            }
        };
        Traverser.InsertionOrder.BACK = new Traverser.InsertionOrder("BACK", 1) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.graph.Traverser$InsertionOrder
            public void insertInto(Deque deque0, Object object0) {
                deque0.addLast(object0);
            }
        };
        Traverser.InsertionOrder.$VALUES = new Traverser.InsertionOrder[]{Traverser.InsertionOrder.FRONT, Traverser.InsertionOrder.BACK};
    }

    private Traverser.InsertionOrder(String s, int v) {
        super(s, v);
    }

    public Traverser.InsertionOrder(String s, int v, b b0) {
        this(s, v);
    }

    public abstract void insertInto(Deque arg1, Object arg2);

    public static Traverser.InsertionOrder valueOf(String s) {
        return (Traverser.InsertionOrder)Enum.valueOf(Traverser.InsertionOrder.class, s);
    }

    public static Traverser.InsertionOrder[] values() {
        return (Traverser.InsertionOrder[])Traverser.InsertionOrder.$VALUES.clone();
    }
}

