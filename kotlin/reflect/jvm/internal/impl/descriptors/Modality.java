package kotlin.reflect.jvm.internal.impl.descriptors;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class Modality extends Enum {
    private static final Modality[] $VALUES;
    public static final enum Modality ABSTRACT;
    public static final P Companion;
    public static final enum Modality FINAL;
    public static final enum Modality OPEN;
    public static final enum Modality SEALED;

    private static final Modality[] $values() [...] // Inlined contents

    static {
        Modality.FINAL = new Modality("FINAL", 0);
        Modality.SEALED = new Modality("SEALED", 1);
        Modality.OPEN = new Modality("OPEN", 2);
        Modality.ABSTRACT = new Modality("ABSTRACT", 3);
        Modality.$VALUES = new Modality[]{Modality.FINAL, Modality.SEALED, Modality.OPEN, Modality.ABSTRACT};
        Modality.Companion = new P(null);
    }

    private Modality(String s, int v) {
        super(s, v);
    }

    public static Modality valueOf(String s) {
        return (Modality)Enum.valueOf(Modality.class, s);
    }

    public static Modality[] values() {
        return (Modality[])Modality.$VALUES.clone();
    }
}

