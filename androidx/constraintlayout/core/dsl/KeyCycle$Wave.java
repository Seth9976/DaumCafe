package androidx.constraintlayout.core.dsl;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class KeyCycle.Wave extends Enum {
    private static final KeyCycle.Wave[] $VALUES;
    public static final enum KeyCycle.Wave COS;
    public static final enum KeyCycle.Wave REVERSE_SAW;
    public static final enum KeyCycle.Wave SAW;
    public static final enum KeyCycle.Wave SIN;
    public static final enum KeyCycle.Wave SQUARE;
    public static final enum KeyCycle.Wave TRIANGLE;

    private static KeyCycle.Wave[] $values() [...] // Inlined contents

    static {
        KeyCycle.Wave.SIN = new KeyCycle.Wave("SIN", 0);
        KeyCycle.Wave.SQUARE = new KeyCycle.Wave("SQUARE", 1);
        KeyCycle.Wave.TRIANGLE = new KeyCycle.Wave("TRIANGLE", 2);
        KeyCycle.Wave.SAW = new KeyCycle.Wave("SAW", 3);
        KeyCycle.Wave.REVERSE_SAW = new KeyCycle.Wave("REVERSE_SAW", 4);
        KeyCycle.Wave.COS = new KeyCycle.Wave("COS", 5);
        KeyCycle.Wave.$VALUES = new KeyCycle.Wave[]{KeyCycle.Wave.SIN, KeyCycle.Wave.SQUARE, KeyCycle.Wave.TRIANGLE, KeyCycle.Wave.SAW, KeyCycle.Wave.REVERSE_SAW, KeyCycle.Wave.COS};
    }

    private KeyCycle.Wave(String s, int v) {
        super(s, v);
    }

    public static KeyCycle.Wave valueOf(String s) {
        return (KeyCycle.Wave)Enum.valueOf(KeyCycle.Wave.class, s);
    }

    public static KeyCycle.Wave[] values() {
        return (KeyCycle.Wave[])KeyCycle.Wave.$VALUES.clone();
    }
}

