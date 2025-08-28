package io.reactivex.internal.operators.observable;

import A7.o;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class ObservableInternalHelper.MapToInt extends Enum implements o {
    private static final ObservableInternalHelper.MapToInt[] $VALUES;
    public static final enum ObservableInternalHelper.MapToInt INSTANCE;

    static {
        ObservableInternalHelper.MapToInt.INSTANCE = new ObservableInternalHelper.MapToInt("INSTANCE", 0);
        ObservableInternalHelper.MapToInt.$VALUES = new ObservableInternalHelper.MapToInt[]{ObservableInternalHelper.MapToInt.INSTANCE};
    }

    private ObservableInternalHelper.MapToInt(String s, int v) {
        super(s, v);
    }

    @Override  // A7.o
    public Object apply(Object object0) {
        return 0;
    }

    public static ObservableInternalHelper.MapToInt valueOf(String s) {
        return (ObservableInternalHelper.MapToInt)Enum.valueOf(ObservableInternalHelper.MapToInt.class, s);
    }

    public static ObservableInternalHelper.MapToInt[] values() {
        return (ObservableInternalHelper.MapToInt[])ObservableInternalHelper.MapToInt.$VALUES.clone();
    }
}

