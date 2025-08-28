package com.kakao.kandinsky.textedit;

import B.e;
import com.google.common.base.z;
import g0.E;
import g0.F;
import g0.k;
import g0.q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0012\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000F\b\u0083\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0005\u0012\b\b\u0002\u0010\t\u001A\u00020\b\u0012\b\b\u0002\u0010\u000B\u001A\u00020\n\u00A2\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000E\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u000E\u0010\u000FJ\u0010\u0010\u0010\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0010\u0010\u000FJ\u0016\u0010\u0013\u001A\u00020\u0005H\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0015\u001A\u00020\u0005H\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b\u0014\u0010\u0012J\u0016\u0010\u0017\u001A\u00020\bH\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b\u0016\u0010\u0012J\u0010\u0010\u0018\u001A\u00020\nH\u00C6\u0003\u00A2\u0006\u0004\b\u0018\u0010\u0019JO\u0010\u001C\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0004\u001A\u00020\u00022\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u00052\b\b\u0002\u0010\t\u001A\u00020\b2\b\b\u0002\u0010\u000B\u001A\u00020\nH\u00C6\u0001\u00F8\u0001\u0001\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u0010\u0010\u001E\u001A\u00020\u001DH\u00D6\u0001\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\u0010\u0010!\u001A\u00020 H\u00D6\u0001\u00A2\u0006\u0004\b!\u0010\"J\u001A\u0010$\u001A\u00020\n2\b\u0010#\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003\u00A2\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u0010&\u001A\u0004\b\'\u0010\u000FR\u0017\u0010\u0004\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0004\u0010&\u001A\u0004\b(\u0010\u000FR\u001D\u0010\u0006\u001A\u00020\u00058\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\u0006\u0010)\u001A\u0004\b*\u0010\u0012R\u001D\u0010\u0007\u001A\u00020\u00058\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\u0007\u0010)\u001A\u0004\b+\u0010\u0012R\u001D\u0010\t\u001A\u00020\b8\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\t\u0010)\u001A\u0004\b,\u0010\u0012R\u0017\u0010\u000B\u001A\u00020\n8\u0006\u00A2\u0006\f\n\u0004\b\u000B\u0010-\u001A\u0004\b.\u0010\u0019\u0082\u0002\u000B\n\u0002\b!\n\u0005\b\u00A1\u001E0\u0001\u00A8\u0006/"}, d2 = {"Lcom/kakao/kandinsky/textedit/TextEditorOption;", "", "", "textAlpha", "backgroundAlpha", "Lg0/E;", "fontSize", "lineHeight", "Lg0/q;", "padding", "", "enableWaterMark", "<init>", "(FFJJJZLkotlin/jvm/internal/s;)V", "component1", "()F", "component2", "component3-XSAIIZE", "()J", "component3", "component4-XSAIIZE", "component4", "component5-MYxV2XQ", "component5", "component6", "()Z", "copy-82Fk1v0", "(FFJJJZ)Lcom/kakao/kandinsky/textedit/TextEditorOption;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "F", "getTextAlpha", "getBackgroundAlpha", "J", "getFontSize-XSAIIZE", "getLineHeight-XSAIIZE", "getPadding-MYxV2XQ", "Z", "getEnableWaterMark", "textedit_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
final class TextEditorOption {
    private final float backgroundAlpha;
    private final boolean enableWaterMark;
    private final long fontSize;
    private final long lineHeight;
    private final long padding;
    private final float textAlpha;

    private TextEditorOption(float f, float f1, long v, long v1, long v2, boolean z) {
        super();
        this.textAlpha = f;
        this.backgroundAlpha = f1;
        this.fontSize = v;
        this.lineHeight = v1;
        this.padding = v2;
        this.enableWaterMark = z;
    }

    public TextEditorOption(float f, float f1, long v, long v1, long v2, boolean z, int v3, s s0) {
        this(((v3 & 1) == 0 ? f : 100.0f), ((v3 & 2) == 0 ? f1 : 0.0f), ((v3 & 4) == 0 ? v : F.getSp(30)), ((v3 & 8) == 0 ? v1 : F.getSp(39)), ((v3 & 16) == 0 ? v2 : k.DpSize-YgX7TsA(8.0f, 4.0f)), ((v3 & 0x20) == 0 ? z : false), null);
    }

    public TextEditorOption(float f, float f1, long v, long v1, long v2, boolean z, s s0) {
        this(f, f1, v, v1, v2, z);
    }

    public final float component1() {
        return this.textAlpha;
    }

    public final float component2() {
        return this.backgroundAlpha;
    }

    public final long component3-XSAIIZE() {
        return this.fontSize;
    }

    public final long component4-XSAIIZE() {
        return this.lineHeight;
    }

    public final long component5-MYxV2XQ() {
        return this.padding;
    }

    public final boolean component6() {
        return this.enableWaterMark;
    }

    public final TextEditorOption copy-82Fk1v0(float f, float f1, long v, long v1, long v2, boolean z) {
        return new TextEditorOption(f, f1, v, v1, v2, z, null);
    }

    public static TextEditorOption copy-82Fk1v0$default(TextEditorOption textEditorOption0, float f, float f1, long v, long v1, long v2, boolean z, int v3, Object object0) {
        float f2 = (v3 & 1) == 0 ? f : textEditorOption0.textAlpha;
        float f3 = (v3 & 2) == 0 ? f1 : textEditorOption0.backgroundAlpha;
        long v4 = (v3 & 4) == 0 ? v : textEditorOption0.fontSize;
        long v5 = (v3 & 8) == 0 ? v1 : textEditorOption0.lineHeight;
        long v6 = (v3 & 16) == 0 ? v2 : textEditorOption0.padding;
        return (v3 & 0x20) == 0 ? textEditorOption0.copy-82Fk1v0(f2, f3, v4, v5, v6, z) : textEditorOption0.copy-82Fk1v0(f2, f3, v4, v5, v6, textEditorOption0.enableWaterMark);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof TextEditorOption)) {
            return false;
        }
        if(Float.compare(this.textAlpha, ((TextEditorOption)object0).textAlpha) != 0) {
            return false;
        }
        if(Float.compare(this.backgroundAlpha, ((TextEditorOption)object0).backgroundAlpha) != 0) {
            return false;
        }
        if(!E.equals-impl0(this.fontSize, ((TextEditorOption)object0).fontSize)) {
            return false;
        }
        if(!E.equals-impl0(this.lineHeight, ((TextEditorOption)object0).lineHeight)) {
            return false;
        }
        return q.equals-impl0(this.padding, ((TextEditorOption)object0).padding) ? this.enableWaterMark == ((TextEditorOption)object0).enableWaterMark : false;
    }

    public final float getBackgroundAlpha() {
        return this.backgroundAlpha;
    }

    public final boolean getEnableWaterMark() {
        return this.enableWaterMark;
    }

    public final long getFontSize-XSAIIZE() {
        return this.fontSize;
    }

    public final long getLineHeight-XSAIIZE() {
        return this.lineHeight;
    }

    public final long getPadding-MYxV2XQ() {
        return this.padding;
    }

    public final float getTextAlpha() {
        return this.textAlpha;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.enableWaterMark) + (q.hashCode-impl(this.padding) + (E.hashCode-impl(this.lineHeight) + (E.hashCode-impl(this.fontSize) + e.a(this.backgroundAlpha, Float.hashCode(this.textAlpha) * 0x1F, 0x1F)) * 0x1F) * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        String s = E.toString-impl(this.fontSize);
        String s1 = E.toString-impl(this.lineHeight);
        String s2 = q.toString-impl(this.padding);
        StringBuilder stringBuilder0 = new StringBuilder("TextEditorOption(textAlpha=");
        stringBuilder0.append(this.textAlpha);
        stringBuilder0.append(", backgroundAlpha=");
        stringBuilder0.append(this.backgroundAlpha);
        stringBuilder0.append(", fontSize=");
        z.z(stringBuilder0, s, ", lineHeight=", s1, ", padding=");
        stringBuilder0.append(s2);
        stringBuilder0.append(", enableWaterMark=");
        stringBuilder0.append(this.enableWaterMark);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

