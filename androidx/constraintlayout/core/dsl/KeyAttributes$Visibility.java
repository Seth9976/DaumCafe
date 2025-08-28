package androidx.constraintlayout.core.dsl;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class KeyAttributes.Visibility extends Enum {
    private static final KeyAttributes.Visibility[] $VALUES;
    public static final enum KeyAttributes.Visibility GONE;
    public static final enum KeyAttributes.Visibility INVISIBLE;
    public static final enum KeyAttributes.Visibility VISIBLE;

    private static KeyAttributes.Visibility[] $values() [...] // Inlined contents

    static {
        KeyAttributes.Visibility.VISIBLE = new KeyAttributes.Visibility("VISIBLE", 0);
        KeyAttributes.Visibility.INVISIBLE = new KeyAttributes.Visibility("INVISIBLE", 1);
        KeyAttributes.Visibility.GONE = new KeyAttributes.Visibility("GONE", 2);
        KeyAttributes.Visibility.$VALUES = new KeyAttributes.Visibility[]{KeyAttributes.Visibility.VISIBLE, KeyAttributes.Visibility.INVISIBLE, KeyAttributes.Visibility.GONE};
    }

    private KeyAttributes.Visibility(String s, int v) {
        super(s, v);
    }

    public static KeyAttributes.Visibility valueOf(String s) {
        return (KeyAttributes.Visibility)Enum.valueOf(KeyAttributes.Visibility.class, s);
    }

    public static KeyAttributes.Visibility[] values() {
        return (KeyAttributes.Visibility[])KeyAttributes.Visibility.$VALUES.clone();
    }
}

