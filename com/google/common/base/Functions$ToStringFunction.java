package com.google.common.base;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class Functions.ToStringFunction extends Enum implements Q {
    private static final Functions.ToStringFunction[] $VALUES;
    public static final enum Functions.ToStringFunction INSTANCE;

    private static Functions.ToStringFunction[] $values() [...] // Inlined contents

    static {
        Functions.ToStringFunction.INSTANCE = new Functions.ToStringFunction("INSTANCE", 0);
        Functions.ToStringFunction.$VALUES = new Functions.ToStringFunction[]{Functions.ToStringFunction.INSTANCE};
    }

    private Functions.ToStringFunction(String s, int v) {
        super(s, v);
    }

    @Override  // com.google.common.base.Q
    public Object apply(Object object0) {
        return this.apply(object0);
    }

    public String apply(Object object0) {
        j0.checkNotNull(object0);
        return object0.toString();
    }

    @Override
    public String toString() {
        return "Functions.toStringFunction()";
    }

    public static Functions.ToStringFunction valueOf(String s) {
        return (Functions.ToStringFunction)Enum.valueOf(Functions.ToStringFunction.class, s);
    }

    public static Functions.ToStringFunction[] values() {
        return (Functions.ToStringFunction[])Functions.ToStringFunction.$VALUES.clone();
    }
}

