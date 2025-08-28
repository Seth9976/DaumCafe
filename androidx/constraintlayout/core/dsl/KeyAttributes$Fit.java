package androidx.constraintlayout.core.dsl;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class KeyAttributes.Fit extends Enum {
    private static final KeyAttributes.Fit[] $VALUES;
    public static final enum KeyAttributes.Fit LINEAR;
    public static final enum KeyAttributes.Fit SPLINE;

    private static KeyAttributes.Fit[] $values() [...] // Inlined contents

    static {
        KeyAttributes.Fit.SPLINE = new KeyAttributes.Fit("SPLINE", 0);
        KeyAttributes.Fit.LINEAR = new KeyAttributes.Fit("LINEAR", 1);
        KeyAttributes.Fit.$VALUES = new KeyAttributes.Fit[]{KeyAttributes.Fit.SPLINE, KeyAttributes.Fit.LINEAR};
    }

    private KeyAttributes.Fit(String s, int v) {
        super(s, v);
    }

    public static KeyAttributes.Fit valueOf(String s) {
        return (KeyAttributes.Fit)Enum.valueOf(KeyAttributes.Fit.class, s);
    }

    public static KeyAttributes.Fit[] values() {
        return (KeyAttributes.Fit[])KeyAttributes.Fit.$VALUES.clone();
    }
}

