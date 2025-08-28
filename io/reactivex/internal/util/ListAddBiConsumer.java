package io.reactivex.internal.util;

import A7.c;
import java.util.List;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ListAddBiConsumer extends Enum implements c {
    private static final ListAddBiConsumer[] $VALUES;
    public static final enum ListAddBiConsumer INSTANCE;

    static {
        ListAddBiConsumer.INSTANCE = new ListAddBiConsumer("INSTANCE", 0);
        ListAddBiConsumer.$VALUES = new ListAddBiConsumer[]{ListAddBiConsumer.INSTANCE};
    }

    private ListAddBiConsumer(String s, int v) {
        super(s, v);
    }

    @Override  // A7.c
    public Object apply(Object object0, Object object1) {
        return this.apply(((List)object0), object1);
    }

    public List apply(List list0, Object object0) {
        list0.add(object0);
        return list0;
    }

    public static c instance() {
        return ListAddBiConsumer.INSTANCE;
    }

    public static ListAddBiConsumer valueOf(String s) {
        return (ListAddBiConsumer)Enum.valueOf(ListAddBiConsumer.class, s);
    }

    public static ListAddBiConsumer[] values() {
        return (ListAddBiConsumer[])ListAddBiConsumer.$VALUES.clone();
    }
}

