package com.airbnb.lottie;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class RenderMode extends Enum {
    private static final RenderMode[] $VALUES;
    public static final enum RenderMode AUTOMATIC;
    public static final enum RenderMode HARDWARE;
    public static final enum RenderMode SOFTWARE;

    private static RenderMode[] $values() [...] // Inlined contents

    static {
        RenderMode.AUTOMATIC = new RenderMode("AUTOMATIC", 0);
        RenderMode.HARDWARE = new RenderMode("HARDWARE", 1);
        RenderMode.SOFTWARE = new RenderMode("SOFTWARE", 2);
        RenderMode.$VALUES = new RenderMode[]{RenderMode.AUTOMATIC, RenderMode.HARDWARE, RenderMode.SOFTWARE};
    }

    private RenderMode(String s, int v) {
        super(s, v);
    }

    public boolean useSoftwareRendering(int v, boolean z, int v1) {
        switch(T.a[this.ordinal()]) {
            case 1: {
                return false;
            }
            case 2: {
                return true;
            }
            default: {
                if(z && v < 28) {
                    return true;
                }
                return v1 <= 4 ? v <= 25 : true;
            }
        }
    }

    public static RenderMode valueOf(String s) {
        return (RenderMode)Enum.valueOf(RenderMode.class, s);
    }

    public static RenderMode[] values() {
        return (RenderMode[])RenderMode.$VALUES.clone();
    }
}

