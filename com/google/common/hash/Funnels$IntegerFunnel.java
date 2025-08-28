package com.google.common.hash;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class Funnels.IntegerFunnel extends Enum implements Funnel {
    private static final Funnels.IntegerFunnel[] $VALUES;
    public static final enum Funnels.IntegerFunnel INSTANCE;

    private static Funnels.IntegerFunnel[] $values() [...] // Inlined contents

    static {
        Funnels.IntegerFunnel.INSTANCE = new Funnels.IntegerFunnel("INSTANCE", 0);
        Funnels.IntegerFunnel.$VALUES = new Funnels.IntegerFunnel[]{Funnels.IntegerFunnel.INSTANCE};
    }

    private Funnels.IntegerFunnel(String s, int v) {
        super(s, v);
    }

    public void funnel(Integer integer0, U u0) {
        u0.putInt(((int)integer0));
    }

    @Override  // com.google.common.hash.Funnel
    public void funnel(Object object0, U u0) {
        this.funnel(((Integer)object0), u0);
    }

    @Override
    public String toString() {
        return "Funnels.integerFunnel()";
    }

    public static Funnels.IntegerFunnel valueOf(String s) {
        return (Funnels.IntegerFunnel)Enum.valueOf(Funnels.IntegerFunnel.class, s);
    }

    public static Funnels.IntegerFunnel[] values() {
        return (Funnels.IntegerFunnel[])Funnels.IntegerFunnel.$VALUES.clone();
    }
}

