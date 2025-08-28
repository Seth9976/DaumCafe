package com.kakao.kandinsky.signature.database;

import B.e;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000B\n\u0002\bB\b\u0087\b\u0018\u00002\u00020\u0001B\u00E3\u0001\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\b\u0002\u0010\b\u001A\u00020\u0005\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\n\u0012\b\b\u0002\u0010\f\u001A\u00020\n\u0012\b\b\u0002\u0010\r\u001A\u00020\n\u0012\b\b\u0002\u0010\u000E\u001A\u00020\u0005\u0012\b\b\u0002\u0010\u000F\u001A\u00020\n\u0012\b\b\u0002\u0010\u0010\u001A\u00020\n\u0012\b\b\u0002\u0010\u0011\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001A\u00020\n\u0012\b\b\u0002\u0010\u0013\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001A\u00020\n\u0012\b\b\u0002\u0010\u0015\u001A\u00020\u0005\u0012\b\b\u0002\u0010\u0016\u001A\u00020\u0005\u0012\b\b\u0002\u0010\u0017\u001A\u00020\u0018\u0012\b\b\u0002\u0010\u0019\u001A\u00020\u0018\u0012\b\b\u0002\u0010\u001A\u001A\u00020\u0018\u0012\b\b\u0002\u0010\u001B\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u001C\u001A\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u001D\u001A\u00020\u0018\u00A2\u0006\u0002\u0010\u001EJ\t\u0010=\u001A\u00020\u0003H\u00C6\u0003J\t\u0010>\u001A\u00020\nH\u00C6\u0003J\t\u0010?\u001A\u00020\nH\u00C6\u0003J\t\u0010@\u001A\u00020\u0003H\u00C6\u0003J\t\u0010A\u001A\u00020\nH\u00C6\u0003J\t\u0010B\u001A\u00020\u0003H\u00C6\u0003J\t\u0010C\u001A\u00020\nH\u00C6\u0003J\t\u0010D\u001A\u00020\u0005H\u00C6\u0003J\t\u0010E\u001A\u00020\u0005H\u00C6\u0003J\t\u0010F\u001A\u00020\u0018H\u00C6\u0003J\t\u0010G\u001A\u00020\u0018H\u00C6\u0003J\t\u0010H\u001A\u00020\u0005H\u00C6\u0003J\t\u0010I\u001A\u00020\u0018H\u00C6\u0003J\t\u0010J\u001A\u00020\u0003H\u00C6\u0003J\u0010\u0010K\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003\u00A2\u0006\u0002\u0010-J\t\u0010L\u001A\u00020\u0018H\u00C6\u0003J\t\u0010M\u001A\u00020\u0007H\u00C6\u0003J\t\u0010N\u001A\u00020\u0005H\u00C6\u0003J\t\u0010O\u001A\u00020\nH\u00C6\u0003J\t\u0010P\u001A\u00020\nH\u00C6\u0003J\t\u0010Q\u001A\u00020\nH\u00C6\u0003J\t\u0010R\u001A\u00020\nH\u00C6\u0003J\t\u0010S\u001A\u00020\u0005H\u00C6\u0003J\u00F6\u0001\u0010T\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\u00052\b\b\u0002\u0010\t\u001A\u00020\n2\b\b\u0002\u0010\u000B\u001A\u00020\n2\b\b\u0002\u0010\f\u001A\u00020\n2\b\b\u0002\u0010\r\u001A\u00020\n2\b\b\u0002\u0010\u000E\u001A\u00020\u00052\b\b\u0002\u0010\u000F\u001A\u00020\n2\b\b\u0002\u0010\u0010\u001A\u00020\n2\b\b\u0002\u0010\u0011\u001A\u00020\u00032\b\b\u0002\u0010\u0012\u001A\u00020\n2\b\b\u0002\u0010\u0013\u001A\u00020\u00032\b\b\u0002\u0010\u0014\u001A\u00020\n2\b\b\u0002\u0010\u0015\u001A\u00020\u00052\b\b\u0002\u0010\u0016\u001A\u00020\u00052\b\b\u0002\u0010\u0017\u001A\u00020\u00182\b\b\u0002\u0010\u0019\u001A\u00020\u00182\b\b\u0002\u0010\u001A\u001A\u00020\u00182\b\b\u0002\u0010\u001B\u001A\u00020\u00032\n\b\u0002\u0010\u001C\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001D\u001A\u00020\u0018H\u00C6\u0001\u00A2\u0006\u0002\u0010UJ\u0013\u0010V\u001A\u00020\u00182\b\u0010W\u001A\u0004\u0018\u00010\u0001H\u0096\u0002J\t\u0010X\u001A\u00020\u0003H\u00D6\u0001J\t\u0010Y\u001A\u00020\u0005H\u00D6\u0001R\u0011\u0010\u001B\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010 R\u0011\u0010\u0012\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\"R\u0011\u0010\u000B\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010\"R\u0011\u0010\u0013\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010 R\u0011\u0010\u0014\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010\"R\u0011\u0010\u0017\u001A\u00020\u0018\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\'R\u0011\u0010\u0015\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010)R\u0011\u0010\u0011\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010 R\u0011\u0010\b\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b+\u0010)R\u0015\u0010\u001C\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\n\n\u0002\u0010.\u001A\u0004\b,\u0010-R\u0011\u0010\u000F\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b/\u0010\"R\u0011\u0010\f\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b0\u0010\"R\u0011\u0010\u0019\u001A\u00020\u0018\u00A2\u0006\b\n\u0000\u001A\u0004\b1\u0010\'R\u0011\u0010\u0010\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b2\u0010\"R\u0011\u0010\u000E\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b3\u0010)R\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b4\u0010\"R\u0011\u0010\u0016\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b5\u0010)R\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b6\u0010)R\u0016\u0010\u0002\u001A\u00020\u00038\u0006X\u0087\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b7\u0010 R\u0011\u0010\u001A\u001A\u00020\u0018\u00A2\u0006\b\n\u0000\u001A\u0004\b8\u0010\'R\u0011\u0010\u0006\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b9\u0010:R\u0011\u0010\r\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b;\u0010\"R\u0011\u0010\u001D\u001A\u00020\u0018\u00A2\u0006\b\n\u0000\u001A\u0004\b<\u0010\'\u00A8\u0006Z"}, d2 = {"Lcom/kakao/kandinsky/signature/database/SignatureEntity;", "", "uid", "", "type", "", "updatedTime", "", "data", "size", "", "angle", "horizontalPaddingRatio", "verticalPaddingRatio", "originalSize", "fontSize", "lineHeight", "color", "alpha", "background", "backgroundAlpha", "boundsSize", "textPadding", "bold", "", "italic", "underLine", "align", "font", "watermark", "(ILjava/lang/String;JLjava/lang/String;FFFFLjava/lang/String;FFIFIFLjava/lang/String;Ljava/lang/String;ZZZILjava/lang/Integer;Z)V", "getAlign", "()I", "getAlpha", "()F", "getAngle", "getBackground", "getBackgroundAlpha", "getBold", "()Z", "getBoundsSize", "()Ljava/lang/String;", "getColor", "getData", "getFont", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFontSize", "getHorizontalPaddingRatio", "getItalic", "getLineHeight", "getOriginalSize", "getSize", "getTextPadding", "getType", "getUid", "getUnderLine", "getUpdatedTime", "()J", "getVerticalPaddingRatio", "getWatermark", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(ILjava/lang/String;JLjava/lang/String;FFFFLjava/lang/String;FFIFIFLjava/lang/String;Ljava/lang/String;ZZZILjava/lang/Integer;Z)Lcom/kakao/kandinsky/signature/database/SignatureEntity;", "equals", "other", "hashCode", "toString", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class SignatureEntity {
    public static final int $stable;
    private final int align;
    private final float alpha;
    private final float angle;
    private final int background;
    private final float backgroundAlpha;
    private final boolean bold;
    private final String boundsSize;
    private final int color;
    private final String data;
    private final Integer font;
    private final float fontSize;
    private final float horizontalPaddingRatio;
    private final boolean italic;
    private final float lineHeight;
    private final String originalSize;
    private final float size;
    private final String textPadding;
    private final String type;
    private final int uid;
    private final boolean underLine;
    private final long updatedTime;
    private final float verticalPaddingRatio;
    private final boolean watermark;

    public SignatureEntity(int v, String s, long v1, String s1, float f, float f1, float f2, float f3, String s2, float f4, float f5, int v2, float f6, int v3, float f7, String s3, String s4, boolean z, boolean z1, boolean z2, int v4, Integer integer0, boolean z3) {
        A.checkNotNullParameter(s, "type");
        A.checkNotNullParameter(s1, "data");
        A.checkNotNullParameter(s2, "originalSize");
        A.checkNotNullParameter(s3, "boundsSize");
        A.checkNotNullParameter(s4, "textPadding");
        super();
        this.uid = v;
        this.type = s;
        this.updatedTime = v1;
        this.data = s1;
        this.size = f;
        this.angle = f1;
        this.horizontalPaddingRatio = f2;
        this.verticalPaddingRatio = f3;
        this.originalSize = s2;
        this.fontSize = f4;
        this.lineHeight = f5;
        this.color = v2;
        this.alpha = f6;
        this.background = v3;
        this.backgroundAlpha = f7;
        this.boundsSize = s3;
        this.textPadding = s4;
        this.bold = z;
        this.italic = z1;
        this.underLine = z2;
        this.align = v4;
        this.font = integer0;
        this.watermark = z3;
    }

    public SignatureEntity(int v, String s, long v1, String s1, float f, float f1, float f2, float f3, String s2, float f4, float f5, int v2, float f6, int v3, float f7, String s3, String s4, boolean z, boolean z1, boolean z2, int v4, Integer integer0, boolean z3, int v5, s s5) {
        this(v, s, v1, ((v5 & 8) == 0 ? s1 : ""), f, f1, ((v5 & 0x40) == 0 ? f2 : 0.0f), ((v5 & 0x80) == 0 ? f3 : 0.0f), ((v5 & 0x100) == 0 ? s2 : ""), ((v5 & 0x200) == 0 ? f4 : 10.0f), ((v5 & 0x400) == 0 ? f5 : 15.0f), ((v5 & 0x800) == 0 ? v2 : 0), ((v5 & 0x1000) == 0 ? f6 : 100.0f), ((v5 & 0x2000) == 0 ? v3 : 0), ((v5 & 0x4000) == 0 ? f7 : 0.0f), ((0x8000 & v5) == 0 ? s3 : ""), ((0x10000 & v5) == 0 ? s4 : ""), ((0x20000 & v5) == 0 ? z : false), ((0x40000 & v5) == 0 ? z1 : false), ((0x80000 & v5) == 0 ? z2 : false), ((0x100000 & v5) == 0 ? v4 : 0), ((0x200000 & v5) == 0 ? integer0 : null), ((v5 & 0x400000) == 0 ? z3 : false));
    }

    public final int component1() {
        return this.uid;
    }

    public final float component10() {
        return this.fontSize;
    }

    public final float component11() {
        return this.lineHeight;
    }

    public final int component12() {
        return this.color;
    }

    public final float component13() {
        return this.alpha;
    }

    public final int component14() {
        return this.background;
    }

    public final float component15() {
        return this.backgroundAlpha;
    }

    public final String component16() {
        return this.boundsSize;
    }

    public final String component17() {
        return this.textPadding;
    }

    public final boolean component18() {
        return this.bold;
    }

    public final boolean component19() {
        return this.italic;
    }

    public final String component2() {
        return this.type;
    }

    public final boolean component20() {
        return this.underLine;
    }

    public final int component21() {
        return this.align;
    }

    public final Integer component22() {
        return this.font;
    }

    public final boolean component23() {
        return this.watermark;
    }

    public final long component3() {
        return this.updatedTime;
    }

    public final String component4() {
        return this.data;
    }

    public final float component5() {
        return this.size;
    }

    public final float component6() {
        return this.angle;
    }

    public final float component7() {
        return this.horizontalPaddingRatio;
    }

    public final float component8() {
        return this.verticalPaddingRatio;
    }

    public final String component9() {
        return this.originalSize;
    }

    public final SignatureEntity copy(int v, String s, long v1, String s1, float f, float f1, float f2, float f3, String s2, float f4, float f5, int v2, float f6, int v3, float f7, String s3, String s4, boolean z, boolean z1, boolean z2, int v4, Integer integer0, boolean z3) {
        A.checkNotNullParameter(s, "type");
        A.checkNotNullParameter(s1, "data");
        A.checkNotNullParameter(s2, "originalSize");
        A.checkNotNullParameter(s3, "boundsSize");
        A.checkNotNullParameter(s4, "textPadding");
        return new SignatureEntity(v, s, v1, s1, f, f1, f2, f3, s2, f4, f5, v2, f6, v3, f7, s3, s4, z, z1, z2, v4, integer0, z3);
    }

    public static SignatureEntity copy$default(SignatureEntity signatureEntity0, int v, String s, long v1, String s1, float f, float f1, float f2, float f3, String s2, float f4, float f5, int v2, float f6, int v3, float f7, String s3, String s4, boolean z, boolean z1, boolean z2, int v4, Integer integer0, boolean z3, int v5, Object object0) {
        int v6 = (v5 & 1) == 0 ? v : signatureEntity0.uid;
        String s5 = (v5 & 2) == 0 ? s : signatureEntity0.type;
        long v7 = (v5 & 4) == 0 ? v1 : signatureEntity0.updatedTime;
        String s6 = (v5 & 8) == 0 ? s1 : signatureEntity0.data;
        float f8 = (v5 & 16) == 0 ? f : signatureEntity0.size;
        float f9 = (v5 & 0x20) == 0 ? f1 : signatureEntity0.angle;
        float f10 = (v5 & 0x40) == 0 ? f2 : signatureEntity0.horizontalPaddingRatio;
        float f11 = (v5 & 0x80) == 0 ? f3 : signatureEntity0.verticalPaddingRatio;
        String s7 = (v5 & 0x100) == 0 ? s2 : signatureEntity0.originalSize;
        float f12 = (v5 & 0x200) == 0 ? f4 : signatureEntity0.fontSize;
        float f13 = (v5 & 0x400) == 0 ? f5 : signatureEntity0.lineHeight;
        int v8 = (v5 & 0x800) == 0 ? v2 : signatureEntity0.color;
        float f14 = (v5 & 0x1000) == 0 ? f6 : signatureEntity0.alpha;
        int v9 = (v5 & 0x2000) == 0 ? v3 : signatureEntity0.background;
        float f15 = (v5 & 0x4000) == 0 ? f7 : signatureEntity0.backgroundAlpha;
        String s8 = (v5 & 0x8000) == 0 ? s3 : signatureEntity0.boundsSize;
        String s9 = (v5 & 0x10000) == 0 ? s4 : signatureEntity0.textPadding;
        boolean z4 = (v5 & 0x20000) == 0 ? z : signatureEntity0.bold;
        boolean z5 = (v5 & 0x40000) == 0 ? z1 : signatureEntity0.italic;
        boolean z6 = (v5 & 0x80000) == 0 ? z2 : signatureEntity0.underLine;
        int v10 = (v5 & 0x100000) == 0 ? v4 : signatureEntity0.align;
        Integer integer1 = (v5 & 0x200000) == 0 ? integer0 : signatureEntity0.font;
        return (v5 & 0x400000) == 0 ? signatureEntity0.copy(v6, s5, v7, s6, f8, f9, f10, f11, s7, f12, f13, v8, f14, v9, f15, s8, s9, z4, z5, z6, v10, integer1, z3) : signatureEntity0.copy(v6, s5, v7, s6, f8, f9, f10, f11, s7, f12, f13, v8, f14, v9, f15, s8, s9, z4, z5, z6, v10, integer1, signatureEntity0.watermark);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        if(!(object0 instanceof SignatureEntity)) {
            return false;
        }
        return A.areEqual(this.type, ((SignatureEntity)object0).type) ? A.areEqual(((SignatureEntity)object0).data, this.data) && ((SignatureEntity)object0).color == this.color && ((SignatureEntity)object0).alpha == this.alpha && ((SignatureEntity)object0).background == this.background && ((SignatureEntity)object0).backgroundAlpha == this.backgroundAlpha && A.areEqual(((SignatureEntity)object0).boundsSize, this.boundsSize) && A.areEqual(((SignatureEntity)object0).textPadding, this.textPadding) && ((SignatureEntity)object0).bold == this.bold && ((SignatureEntity)object0).italic == this.italic && ((SignatureEntity)object0).underLine == this.underLine && ((SignatureEntity)object0).align == this.align && A.areEqual(((SignatureEntity)object0).font, this.font) && ((SignatureEntity)object0).size == this.size && ((SignatureEntity)object0).angle == this.angle && ((SignatureEntity)object0).watermark == this.watermark && ((SignatureEntity)object0).horizontalPaddingRatio == this.horizontalPaddingRatio && ((SignatureEntity)object0).verticalPaddingRatio == this.verticalPaddingRatio : false;
    }

    public final int getAlign() {
        return this.align;
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final float getAngle() {
        return this.angle;
    }

    public final int getBackground() {
        return this.background;
    }

    public final float getBackgroundAlpha() {
        return this.backgroundAlpha;
    }

    public final boolean getBold() {
        return this.bold;
    }

    public final String getBoundsSize() {
        return this.boundsSize;
    }

    public final int getColor() {
        return this.color;
    }

    public final String getData() {
        return this.data;
    }

    public final Integer getFont() {
        return this.font;
    }

    public final float getFontSize() {
        return this.fontSize;
    }

    public final float getHorizontalPaddingRatio() {
        return this.horizontalPaddingRatio;
    }

    public final boolean getItalic() {
        return this.italic;
    }

    public final float getLineHeight() {
        return this.lineHeight;
    }

    public final String getOriginalSize() {
        return this.originalSize;
    }

    public final float getSize() {
        return this.size;
    }

    public final String getTextPadding() {
        return this.textPadding;
    }

    public final String getType() {
        return this.type;
    }

    public final int getUid() {
        return this.uid;
    }

    public final boolean getUnderLine() {
        return this.underLine;
    }

    public final long getUpdatedTime() {
        return this.updatedTime;
    }

    public final float getVerticalPaddingRatio() {
        return this.verticalPaddingRatio;
    }

    public final boolean getWatermark() {
        return this.watermark;
    }

    @Override
    public int hashCode() {
        int v = j0.c(this.align, j0.f(j0.f(j0.f(j0.e(j0.e(e.a(this.backgroundAlpha, j0.c(this.background, e.a(this.alpha, j0.c(this.color, e.a(this.lineHeight, e.a(this.fontSize, j0.e(e.a(this.verticalPaddingRatio, e.a(this.horizontalPaddingRatio, e.a(this.angle, e.a(this.size, j0.e(a.c(j0.e(this.uid * 0x1F, 0x1F, this.type), 0x1F, this.updatedTime), 0x1F, this.data), 0x1F), 0x1F), 0x1F), 0x1F), 0x1F, this.originalSize), 0x1F), 0x1F), 0x1F), 0x1F), 0x1F), 0x1F), 0x1F, this.boundsSize), 0x1F, this.textPadding), 0x1F, this.bold), 0x1F, this.italic), 0x1F, this.underLine), 0x1F);
        return this.font == null ? Boolean.hashCode(this.watermark) + v * 0x1F : Boolean.hashCode(this.watermark) + (v + this.font.hashCode()) * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = e.w("SignatureEntity(uid=", this.uid, ", type=", this.type, ", updatedTime=");
        stringBuilder0.append(this.updatedTime);
        stringBuilder0.append(", data=");
        stringBuilder0.append(this.data);
        stringBuilder0.append(", size=");
        stringBuilder0.append(this.size);
        stringBuilder0.append(", angle=");
        stringBuilder0.append(this.angle);
        stringBuilder0.append(", horizontalPaddingRatio=");
        stringBuilder0.append(this.horizontalPaddingRatio);
        stringBuilder0.append(", verticalPaddingRatio=");
        stringBuilder0.append(this.verticalPaddingRatio);
        stringBuilder0.append(", originalSize=");
        stringBuilder0.append(this.originalSize);
        stringBuilder0.append(", fontSize=");
        stringBuilder0.append(this.fontSize);
        stringBuilder0.append(", lineHeight=");
        stringBuilder0.append(this.lineHeight);
        stringBuilder0.append(", color=");
        stringBuilder0.append(this.color);
        stringBuilder0.append(", alpha=");
        stringBuilder0.append(this.alpha);
        stringBuilder0.append(", background=");
        stringBuilder0.append(this.background);
        stringBuilder0.append(", backgroundAlpha=");
        stringBuilder0.append(this.backgroundAlpha);
        stringBuilder0.append(", boundsSize=");
        stringBuilder0.append(this.boundsSize);
        stringBuilder0.append(", textPadding=");
        stringBuilder0.append(this.textPadding);
        stringBuilder0.append(", bold=");
        stringBuilder0.append(this.bold);
        stringBuilder0.append(", italic=");
        stringBuilder0.append(this.italic);
        stringBuilder0.append(", underLine=");
        stringBuilder0.append(this.underLine);
        stringBuilder0.append(", align=");
        stringBuilder0.append(this.align);
        stringBuilder0.append(", font=");
        stringBuilder0.append(this.font);
        stringBuilder0.append(", watermark=");
        stringBuilder0.append(this.watermark);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

