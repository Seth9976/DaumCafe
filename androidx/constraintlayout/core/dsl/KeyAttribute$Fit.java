package androidx.constraintlayout.core.dsl;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class KeyAttribute.Fit extends Enum {
    private static final KeyAttribute.Fit[] $VALUES;
    public static final enum KeyAttribute.Fit LINEAR;
    public static final enum KeyAttribute.Fit SPLINE;

    private static KeyAttribute.Fit[] $values() [...] // Inlined contents

    static {
        KeyAttribute.Fit.SPLINE = new KeyAttribute.Fit("SPLINE", 0);
        KeyAttribute.Fit.LINEAR = new KeyAttribute.Fit("LINEAR", 1);
        KeyAttribute.Fit.$VALUES = new KeyAttribute.Fit[]{KeyAttribute.Fit.SPLINE, KeyAttribute.Fit.LINEAR};
    }

    private KeyAttribute.Fit(String s, int v) {
        super(s, v);
    }

    public static KeyAttribute.Fit valueOf(String s) {
        return (KeyAttribute.Fit)Enum.valueOf(KeyAttribute.Fit.class, s);
    }

    public static KeyAttribute.Fit[] values() {
        return (KeyAttribute.Fit[])KeyAttribute.Fit.$VALUES.clone();
    }
}

