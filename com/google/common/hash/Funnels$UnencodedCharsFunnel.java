package com.google.common.hash;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class Funnels.UnencodedCharsFunnel extends Enum implements Funnel {
    private static final Funnels.UnencodedCharsFunnel[] $VALUES;
    public static final enum Funnels.UnencodedCharsFunnel INSTANCE;

    private static Funnels.UnencodedCharsFunnel[] $values() [...] // Inlined contents

    static {
        Funnels.UnencodedCharsFunnel.INSTANCE = new Funnels.UnencodedCharsFunnel("INSTANCE", 0);
        Funnels.UnencodedCharsFunnel.$VALUES = new Funnels.UnencodedCharsFunnel[]{Funnels.UnencodedCharsFunnel.INSTANCE};
    }

    private Funnels.UnencodedCharsFunnel(String s, int v) {
        super(s, v);
    }

    public void funnel(CharSequence charSequence0, U u0) {
        u0.putUnencodedChars(charSequence0);
    }

    @Override  // com.google.common.hash.Funnel
    public void funnel(Object object0, U u0) {
        this.funnel(((CharSequence)object0), u0);
    }

    @Override
    public String toString() {
        return "Funnels.unencodedCharsFunnel()";
    }

    public static Funnels.UnencodedCharsFunnel valueOf(String s) {
        return (Funnels.UnencodedCharsFunnel)Enum.valueOf(Funnels.UnencodedCharsFunnel.class, s);
    }

    public static Funnels.UnencodedCharsFunnel[] values() {
        return (Funnels.UnencodedCharsFunnel[])Funnels.UnencodedCharsFunnel.$VALUES.clone();
    }
}

