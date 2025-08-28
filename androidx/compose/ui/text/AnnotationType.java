package androidx.compose.ui.text;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/text/AnnotationType;", "", "(Ljava/lang/String;I)V", "Paragraph", "Span", "VerbatimTts", "Url", "Link", "Clickable", "String", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class AnnotationType extends Enum {
    private static final AnnotationType[] $VALUES;
    public static final enum AnnotationType Clickable;
    public static final enum AnnotationType Link;
    public static final enum AnnotationType Paragraph;
    public static final enum AnnotationType Span;
    public static final enum AnnotationType String;
    public static final enum AnnotationType Url;
    public static final enum AnnotationType VerbatimTts;

    private static final AnnotationType[] $values() [...] // Inlined contents

    static {
        AnnotationType.Paragraph = new AnnotationType("Paragraph", 0);
        AnnotationType.Span = new AnnotationType("Span", 1);
        AnnotationType.VerbatimTts = new AnnotationType("VerbatimTts", 2);
        AnnotationType.Url = new AnnotationType("Url", 3);
        AnnotationType.Link = new AnnotationType("Link", 4);
        AnnotationType.Clickable = new AnnotationType("Clickable", 5);
        AnnotationType.String = new AnnotationType("String", 6);
        AnnotationType.$VALUES = new AnnotationType[]{AnnotationType.Paragraph, AnnotationType.Span, AnnotationType.VerbatimTts, AnnotationType.Url, AnnotationType.Link, AnnotationType.Clickable, AnnotationType.String};
    }

    private AnnotationType(String s, int v) {
        super(s, v);
    }

    public static AnnotationType valueOf(String s) {
        return (AnnotationType)Enum.valueOf(AnnotationType.class, s);
    }

    public static AnnotationType[] values() {
        return (AnnotationType[])AnnotationType.$VALUES.clone();
    }
}

