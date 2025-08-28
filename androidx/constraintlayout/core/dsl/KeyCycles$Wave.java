package androidx.constraintlayout.core.dsl;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class KeyCycles.Wave extends Enum {
    private static final KeyCycles.Wave[] $VALUES;
    public static final enum KeyCycles.Wave COS;
    public static final enum KeyCycles.Wave REVERSE_SAW;
    public static final enum KeyCycles.Wave SAW;
    public static final enum KeyCycles.Wave SIN;
    public static final enum KeyCycles.Wave SQUARE;
    public static final enum KeyCycles.Wave TRIANGLE;

    private static KeyCycles.Wave[] $values() [...] // Inlined contents

    static {
        KeyCycles.Wave.SIN = new KeyCycles.Wave("SIN", 0);
        KeyCycles.Wave.SQUARE = new KeyCycles.Wave("SQUARE", 1);
        KeyCycles.Wave.TRIANGLE = new KeyCycles.Wave("TRIANGLE", 2);
        KeyCycles.Wave.SAW = new KeyCycles.Wave("SAW", 3);
        KeyCycles.Wave.REVERSE_SAW = new KeyCycles.Wave("REVERSE_SAW", 4);
        KeyCycles.Wave.COS = new KeyCycles.Wave("COS", 5);
        KeyCycles.Wave.$VALUES = new KeyCycles.Wave[]{KeyCycles.Wave.SIN, KeyCycles.Wave.SQUARE, KeyCycles.Wave.TRIANGLE, KeyCycles.Wave.SAW, KeyCycles.Wave.REVERSE_SAW, KeyCycles.Wave.COS};
    }

    private KeyCycles.Wave(String s, int v) {
        super(s, v);
    }

    public static KeyCycles.Wave valueOf(String s) {
        return (KeyCycles.Wave)Enum.valueOf(KeyCycles.Wave.class, s);
    }

    public static KeyCycles.Wave[] values() {
        return (KeyCycles.Wave[])KeyCycles.Wave.$VALUES.clone();
    }
}

