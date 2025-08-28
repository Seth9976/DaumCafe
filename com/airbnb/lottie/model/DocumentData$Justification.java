package com.airbnb.lottie.model;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class DocumentData.Justification extends Enum {
    private static final DocumentData.Justification[] $VALUES;
    public static final enum DocumentData.Justification CENTER;
    public static final enum DocumentData.Justification LEFT_ALIGN;
    public static final enum DocumentData.Justification RIGHT_ALIGN;

    private static DocumentData.Justification[] $values() [...] // Inlined contents

    static {
        DocumentData.Justification.LEFT_ALIGN = new DocumentData.Justification("LEFT_ALIGN", 0);
        DocumentData.Justification.RIGHT_ALIGN = new DocumentData.Justification("RIGHT_ALIGN", 1);
        DocumentData.Justification.CENTER = new DocumentData.Justification("CENTER", 2);
        DocumentData.Justification.$VALUES = new DocumentData.Justification[]{DocumentData.Justification.LEFT_ALIGN, DocumentData.Justification.RIGHT_ALIGN, DocumentData.Justification.CENTER};
    }

    private DocumentData.Justification(String s, int v) {
        super(s, v);
    }

    public static DocumentData.Justification valueOf(String s) {
        return (DocumentData.Justification)Enum.valueOf(DocumentData.Justification.class, s);
    }

    public static DocumentData.Justification[] values() {
        return (DocumentData.Justification[])DocumentData.Justification.$VALUES.clone();
    }
}

