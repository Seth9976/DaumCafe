package androidx.compose.material3.tokens;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0011\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000Ej\u0002\b\u000Fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/material3/tokens/TypographyKeyTokens;", "", "(Ljava/lang/String;I)V", "BodyLarge", "BodyMedium", "BodySmall", "DisplayLarge", "DisplayMedium", "DisplaySmall", "HeadlineLarge", "HeadlineMedium", "HeadlineSmall", "LabelLarge", "LabelMedium", "LabelSmall", "TitleLarge", "TitleMedium", "TitleSmall", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class TypographyKeyTokens extends Enum {
    private static final TypographyKeyTokens[] $VALUES;
    public static final enum TypographyKeyTokens BodyLarge;
    public static final enum TypographyKeyTokens BodyMedium;
    public static final enum TypographyKeyTokens BodySmall;
    public static final enum TypographyKeyTokens DisplayLarge;
    public static final enum TypographyKeyTokens DisplayMedium;
    public static final enum TypographyKeyTokens DisplaySmall;
    public static final enum TypographyKeyTokens HeadlineLarge;
    public static final enum TypographyKeyTokens HeadlineMedium;
    public static final enum TypographyKeyTokens HeadlineSmall;
    public static final enum TypographyKeyTokens LabelLarge;
    public static final enum TypographyKeyTokens LabelMedium;
    public static final enum TypographyKeyTokens LabelSmall;
    public static final enum TypographyKeyTokens TitleLarge;
    public static final enum TypographyKeyTokens TitleMedium;
    public static final enum TypographyKeyTokens TitleSmall;

    private static final TypographyKeyTokens[] $values() [...] // Inlined contents

    static {
        TypographyKeyTokens.BodyLarge = new TypographyKeyTokens("BodyLarge", 0);
        TypographyKeyTokens.BodyMedium = new TypographyKeyTokens("BodyMedium", 1);
        TypographyKeyTokens.BodySmall = new TypographyKeyTokens("BodySmall", 2);
        TypographyKeyTokens.DisplayLarge = new TypographyKeyTokens("DisplayLarge", 3);
        TypographyKeyTokens.DisplayMedium = new TypographyKeyTokens("DisplayMedium", 4);
        TypographyKeyTokens.DisplaySmall = new TypographyKeyTokens("DisplaySmall", 5);
        TypographyKeyTokens.HeadlineLarge = new TypographyKeyTokens("HeadlineLarge", 6);
        TypographyKeyTokens.HeadlineMedium = new TypographyKeyTokens("HeadlineMedium", 7);
        TypographyKeyTokens.HeadlineSmall = new TypographyKeyTokens("HeadlineSmall", 8);
        TypographyKeyTokens.LabelLarge = new TypographyKeyTokens("LabelLarge", 9);
        TypographyKeyTokens.LabelMedium = new TypographyKeyTokens("LabelMedium", 10);
        TypographyKeyTokens.LabelSmall = new TypographyKeyTokens("LabelSmall", 11);
        TypographyKeyTokens.TitleLarge = new TypographyKeyTokens("TitleLarge", 12);
        TypographyKeyTokens.TitleMedium = new TypographyKeyTokens("TitleMedium", 13);
        TypographyKeyTokens.TitleSmall = new TypographyKeyTokens("TitleSmall", 14);
        TypographyKeyTokens.$VALUES = new TypographyKeyTokens[]{TypographyKeyTokens.BodyLarge, TypographyKeyTokens.BodyMedium, TypographyKeyTokens.BodySmall, TypographyKeyTokens.DisplayLarge, TypographyKeyTokens.DisplayMedium, TypographyKeyTokens.DisplaySmall, TypographyKeyTokens.HeadlineLarge, TypographyKeyTokens.HeadlineMedium, TypographyKeyTokens.HeadlineSmall, TypographyKeyTokens.LabelLarge, TypographyKeyTokens.LabelMedium, TypographyKeyTokens.LabelSmall, TypographyKeyTokens.TitleLarge, TypographyKeyTokens.TitleMedium, TypographyKeyTokens.TitleSmall};
    }

    private TypographyKeyTokens(String s, int v) {
        super(s, v);
    }

    public static TypographyKeyTokens valueOf(String s) {
        return (TypographyKeyTokens)Enum.valueOf(TypographyKeyTokens.class, s);
    }

    public static TypographyKeyTokens[] values() {
        return (TypographyKeyTokens[])TypographyKeyTokens.$VALUES.clone();
    }
}

