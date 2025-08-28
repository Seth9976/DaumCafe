package com.google.common.base;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class Functions.IdentityFunction extends Enum implements Q {
    private static final Functions.IdentityFunction[] $VALUES;
    public static final enum Functions.IdentityFunction INSTANCE;

    private static Functions.IdentityFunction[] $values() [...] // Inlined contents

    static {
        Functions.IdentityFunction.INSTANCE = new Functions.IdentityFunction("INSTANCE", 0);
        Functions.IdentityFunction.$VALUES = new Functions.IdentityFunction[]{Functions.IdentityFunction.INSTANCE};
    }

    private Functions.IdentityFunction(String s, int v) {
        super(s, v);
    }

    @Override  // com.google.common.base.Q
    public Object apply(Object object0) {
        return object0;
    }

    @Override
    public String toString() {
        return "Functions.identity()";
    }

    public static Functions.IdentityFunction valueOf(String s) {
        return (Functions.IdentityFunction)Enum.valueOf(Functions.IdentityFunction.class, s);
    }

    public static Functions.IdentityFunction[] values() {
        return (Functions.IdentityFunction[])Functions.IdentityFunction.$VALUES.clone();
    }
}

