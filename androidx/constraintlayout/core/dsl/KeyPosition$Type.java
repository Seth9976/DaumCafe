package androidx.constraintlayout.core.dsl;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class KeyPosition.Type extends Enum {
    private static final KeyPosition.Type[] $VALUES;
    public static final enum KeyPosition.Type CARTESIAN;
    public static final enum KeyPosition.Type PATH;
    public static final enum KeyPosition.Type SCREEN;

    private static KeyPosition.Type[] $values() [...] // Inlined contents

    static {
        KeyPosition.Type.CARTESIAN = new KeyPosition.Type("CARTESIAN", 0);
        KeyPosition.Type.SCREEN = new KeyPosition.Type("SCREEN", 1);
        KeyPosition.Type.PATH = new KeyPosition.Type("PATH", 2);
        KeyPosition.Type.$VALUES = new KeyPosition.Type[]{KeyPosition.Type.CARTESIAN, KeyPosition.Type.SCREEN, KeyPosition.Type.PATH};
    }

    private KeyPosition.Type(String s, int v) {
        super(s, v);
    }

    public static KeyPosition.Type valueOf(String s) {
        return (KeyPosition.Type)Enum.valueOf(KeyPosition.Type.class, s);
    }

    public static KeyPosition.Type[] values() {
        return (KeyPosition.Type[])KeyPosition.Type.$VALUES.clone();
    }
}

