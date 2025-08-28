package androidx.constraintlayout.core.dsl;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class KeyAttribute.Visibility extends Enum {
    private static final KeyAttribute.Visibility[] $VALUES;
    public static final enum KeyAttribute.Visibility GONE;
    public static final enum KeyAttribute.Visibility INVISIBLE;
    public static final enum KeyAttribute.Visibility VISIBLE;

    private static KeyAttribute.Visibility[] $values() [...] // Inlined contents

    static {
        KeyAttribute.Visibility.VISIBLE = new KeyAttribute.Visibility("VISIBLE", 0);
        KeyAttribute.Visibility.INVISIBLE = new KeyAttribute.Visibility("INVISIBLE", 1);
        KeyAttribute.Visibility.GONE = new KeyAttribute.Visibility("GONE", 2);
        KeyAttribute.Visibility.$VALUES = new KeyAttribute.Visibility[]{KeyAttribute.Visibility.VISIBLE, KeyAttribute.Visibility.INVISIBLE, KeyAttribute.Visibility.GONE};
    }

    private KeyAttribute.Visibility(String s, int v) {
        super(s, v);
    }

    public static KeyAttribute.Visibility valueOf(String s) {
        return (KeyAttribute.Visibility)Enum.valueOf(KeyAttribute.Visibility.class, s);
    }

    public static KeyAttribute.Visibility[] values() {
        return (KeyAttribute.Visibility[])KeyAttribute.Visibility.$VALUES.clone();
    }
}

