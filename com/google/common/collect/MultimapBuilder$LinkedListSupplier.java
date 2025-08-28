package com.google.common.collect;

import com.google.common.base.E0;
import java.util.LinkedList;
import java.util.List;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class MultimapBuilder.LinkedListSupplier extends Enum implements E0 {
    private static final MultimapBuilder.LinkedListSupplier[] $VALUES;
    public static final enum MultimapBuilder.LinkedListSupplier INSTANCE;

    private static MultimapBuilder.LinkedListSupplier[] $values() [...] // Inlined contents

    static {
        MultimapBuilder.LinkedListSupplier.INSTANCE = new MultimapBuilder.LinkedListSupplier("INSTANCE", 0);
        MultimapBuilder.LinkedListSupplier.$VALUES = new MultimapBuilder.LinkedListSupplier[]{MultimapBuilder.LinkedListSupplier.INSTANCE};
    }

    private MultimapBuilder.LinkedListSupplier(String s, int v) {
        super(s, v);
    }

    @Override  // com.google.common.base.E0
    public Object get() {
        return this.get();
    }

    public List get() {
        return new LinkedList();
    }

    public static E0 instance() {
        return MultimapBuilder.LinkedListSupplier.INSTANCE;
    }

    public static MultimapBuilder.LinkedListSupplier valueOf(String s) {
        return (MultimapBuilder.LinkedListSupplier)Enum.valueOf(MultimapBuilder.LinkedListSupplier.class, s);
    }

    public static MultimapBuilder.LinkedListSupplier[] values() {
        return (MultimapBuilder.LinkedListSupplier[])MultimapBuilder.LinkedListSupplier.$VALUES.clone();
    }
}

