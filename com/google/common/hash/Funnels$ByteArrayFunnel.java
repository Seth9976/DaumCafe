package com.google.common.hash;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class Funnels.ByteArrayFunnel extends Enum implements Funnel {
    private static final Funnels.ByteArrayFunnel[] $VALUES;
    public static final enum Funnels.ByteArrayFunnel INSTANCE;

    private static Funnels.ByteArrayFunnel[] $values() [...] // Inlined contents

    static {
        Funnels.ByteArrayFunnel.INSTANCE = new Funnels.ByteArrayFunnel("INSTANCE", 0);
        Funnels.ByteArrayFunnel.$VALUES = new Funnels.ByteArrayFunnel[]{Funnels.ByteArrayFunnel.INSTANCE};
    }

    private Funnels.ByteArrayFunnel(String s, int v) {
        super(s, v);
    }

    @Override  // com.google.common.hash.Funnel
    public void funnel(Object object0, U u0) {
        this.funnel(((byte[])object0), u0);
    }

    public void funnel(byte[] arr_b, U u0) {
        u0.putBytes(arr_b);
    }

    @Override
    public String toString() {
        return "Funnels.byteArrayFunnel()";
    }

    public static Funnels.ByteArrayFunnel valueOf(String s) {
        return (Funnels.ByteArrayFunnel)Enum.valueOf(Funnels.ByteArrayFunnel.class, s);
    }

    public static Funnels.ByteArrayFunnel[] values() {
        return (Funnels.ByteArrayFunnel[])Funnels.ByteArrayFunnel.$VALUES.clone();
    }
}

