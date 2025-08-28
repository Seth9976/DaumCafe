package androidx.compose.ui.text.android.animation;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/text/android/animation/SegmentType;", "", "(Ljava/lang/String;I)V", "Document", "Paragraph", "Line", "Word", "Character", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class SegmentType extends Enum {
    private static final SegmentType[] $VALUES;
    public static final enum SegmentType Character;
    public static final enum SegmentType Document;
    public static final enum SegmentType Line;
    public static final enum SegmentType Paragraph;
    public static final enum SegmentType Word;

    private static final SegmentType[] $values() [...] // Inlined contents

    static {
        SegmentType.Document = new SegmentType("Document", 0);
        SegmentType.Paragraph = new SegmentType("Paragraph", 1);
        SegmentType.Line = new SegmentType("Line", 2);
        SegmentType.Word = new SegmentType("Word", 3);
        SegmentType.Character = new SegmentType("Character", 4);
        SegmentType.$VALUES = new SegmentType[]{SegmentType.Document, SegmentType.Paragraph, SegmentType.Line, SegmentType.Word, SegmentType.Character};
    }

    private SegmentType(String s, int v) {
        super(s, v);
    }

    public static SegmentType valueOf(String s) {
        return (SegmentType)Enum.valueOf(SegmentType.class, s);
    }

    public static SegmentType[] values() {
        return (SegmentType[])SegmentType.$VALUES.clone();
    }
}

