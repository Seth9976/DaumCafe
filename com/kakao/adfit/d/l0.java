package com.kakao.adfit.d;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class l0 extends Enum {
    public static final enum l0 a;
    public static final enum l0 b;
    public static final enum l0 c;
    public static final enum l0 d;
    private static final l0[] e;

    static {
        l0.a = new l0("IDLE", 0);
        l0.b = new l0("LOADING", 1);
        l0.c = new l0("INITIALIZED", 2);
        l0.d = new l0("ERROR", 3);
        l0.e = new l0[]{l0.a, l0.b, l0.c, l0.d};
    }

    private l0(String s, int v) {
        super(s, v);
    }

    private static final l0[] a() [...] // Inlined contents

    public static l0 valueOf(String s) {
        return (l0)Enum.valueOf(l0.class, s);
    }

    public static l0[] values() {
        return (l0[])l0.e.clone();
    }
}

