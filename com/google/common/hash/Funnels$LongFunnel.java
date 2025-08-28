package com.google.common.hash;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class Funnels.LongFunnel extends Enum implements Funnel {
    private static final Funnels.LongFunnel[] $VALUES;
    public static final enum Funnels.LongFunnel INSTANCE;

    private static Funnels.LongFunnel[] $values() [...] // Inlined contents

    static {
        Funnels.LongFunnel.INSTANCE = new Funnels.LongFunnel("INSTANCE", 0);
        Funnels.LongFunnel.$VALUES = new Funnels.LongFunnel[]{Funnels.LongFunnel.INSTANCE};
    }

    private Funnels.LongFunnel(String s, int v) {
        super(s, v);
    }

    public void funnel(Long long0, U u0) {
        u0.putLong(((long)long0));
    }

    @Override  // com.google.common.hash.Funnel
    public void funnel(Object object0, U u0) {
        this.funnel(((Long)object0), u0);
    }

    @Override
    public String toString() {
        return "Funnels.longFunnel()";
    }

    public static Funnels.LongFunnel valueOf(String s) {
        return (Funnels.LongFunnel)Enum.valueOf(Funnels.LongFunnel.class, s);
    }

    public static Funnels.LongFunnel[] values() {
        return (Funnels.LongFunnel[])Funnels.LongFunnel.$VALUES.clone();
    }
}

