package androidx.constraintlayout.core.dsl;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class KeyPositions.Type extends Enum {
    private static final KeyPositions.Type[] $VALUES;
    public static final enum KeyPositions.Type CARTESIAN;
    public static final enum KeyPositions.Type PATH;
    public static final enum KeyPositions.Type SCREEN;

    private static KeyPositions.Type[] $values() [...] // Inlined contents

    static {
        KeyPositions.Type.CARTESIAN = new KeyPositions.Type("CARTESIAN", 0);
        KeyPositions.Type.SCREEN = new KeyPositions.Type("SCREEN", 1);
        KeyPositions.Type.PATH = new KeyPositions.Type("PATH", 2);
        KeyPositions.Type.$VALUES = new KeyPositions.Type[]{KeyPositions.Type.CARTESIAN, KeyPositions.Type.SCREEN, KeyPositions.Type.PATH};
    }

    private KeyPositions.Type(String s, int v) {
        super(s, v);
    }

    public static KeyPositions.Type valueOf(String s) {
        return (KeyPositions.Type)Enum.valueOf(KeyPositions.Type.class, s);
    }

    public static KeyPositions.Type[] values() {
        return (KeyPositions.Type[])KeyPositions.Type.$VALUES.clone();
    }
}

