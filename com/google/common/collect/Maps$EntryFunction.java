package com.google.common.collect;

import com.google.common.base.Q;
import java.util.Map.Entry;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
abstract class Maps.EntryFunction extends Enum implements Q {
    private static final Maps.EntryFunction[] $VALUES;
    public static final enum Maps.EntryFunction KEY;
    public static final enum Maps.EntryFunction VALUE;

    private static Maps.EntryFunction[] $values() [...] // Inlined contents

    static {
        Maps.EntryFunction.KEY = new Maps.EntryFunction("KEY", 0) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.collect.Maps$EntryFunction
            public Object apply(Object object0) {
                return this.apply(((Map.Entry)object0));
            }

            public Object apply(Map.Entry map$Entry0) {
                return map$Entry0.getKey();
            }
        };
        Maps.EntryFunction.VALUE = new Maps.EntryFunction("VALUE", 1) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.collect.Maps$EntryFunction
            public Object apply(Object object0) {
                return this.apply(((Map.Entry)object0));
            }

            public Object apply(Map.Entry map$Entry0) {
                return map$Entry0.getValue();
            }
        };
        Maps.EntryFunction.$VALUES = new Maps.EntryFunction[]{Maps.EntryFunction.KEY, Maps.EntryFunction.VALUE};
    }

    private Maps.EntryFunction(String s, int v) {
        super(s, v);
    }

    public Maps.EntryFunction(String s, int v, c4 c40) {
        this(s, v);
    }

    @Override  // com.google.common.base.Q
    public abstract Object apply(Object arg1);

    public static Maps.EntryFunction valueOf(String s) {
        return (Maps.EntryFunction)Enum.valueOf(Maps.EntryFunction.class, s);
    }

    public static Maps.EntryFunction[] values() {
        return (Maps.EntryFunction[])Maps.EntryFunction.$VALUES.clone();
    }
}

