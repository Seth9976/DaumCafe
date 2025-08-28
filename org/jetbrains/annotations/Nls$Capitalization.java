package org.jetbrains.annotations;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class Nls.Capitalization extends Enum {
    private static final Nls.Capitalization[] $VALUES;
    public static final enum Nls.Capitalization NotSpecified;
    public static final enum Nls.Capitalization Sentence;
    public static final enum Nls.Capitalization Title;

    static {
        Nls.Capitalization.NotSpecified = new Nls.Capitalization("NotSpecified", 0);
        Nls.Capitalization.Title = new Nls.Capitalization("Title", 1);
        Nls.Capitalization.Sentence = new Nls.Capitalization("Sentence", 2);
        Nls.Capitalization.$VALUES = new Nls.Capitalization[]{Nls.Capitalization.NotSpecified, Nls.Capitalization.Title, Nls.Capitalization.Sentence};
    }

    private Nls.Capitalization(String s, int v) {
        super(s, v);
    }

    public static Nls.Capitalization valueOf(String s) {
        return (Nls.Capitalization)Enum.valueOf(Nls.Capitalization.class, s);
    }

    public static Nls.Capitalization[] values() {
        return (Nls.Capitalization[])Nls.Capitalization.$VALUES.clone();
    }
}

