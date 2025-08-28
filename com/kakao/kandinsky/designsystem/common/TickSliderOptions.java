package com.kakao.kandinsky.designsystem.common;

import B.e;
import androidx.compose.animation.j0;
import androidx.compose.ui.graphics.b0;
import com.google.common.base.z;
import com.kakao.kandinsky.designsystem.theme.ColorKt;
import g0.j;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B\u00B1\u0001\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0004\u0012\b\b\u0002\u0010\b\u001A\u00020\u0004\u0012\b\b\u0002\u0010\t\u001A\u00020\u0004\u0012\b\b\u0002\u0010\n\u001A\u00020\u0004\u0012\b\b\u0002\u0010\u000B\u001A\u00020\u0004\u0012\b\b\u0002\u0010\r\u001A\u00020\f\u0012\b\b\u0002\u0010\u000E\u001A\u00020\f\u0012\b\b\u0002\u0010\u000F\u001A\u00020\f\u0012\b\b\u0002\u0010\u0010\u001A\u00020\f\u0012\b\b\u0002\u0010\u0011\u001A\u00020\f\u0012\b\b\u0002\u0010\u0012\u001A\u00020\u0004\u0012\b\b\u0002\u0010\u0013\u001A\u00020\u0004\u0012\b\b\u0002\u0010\u0014\u001A\u00020\f\u0012\b\b\u0002\u0010\u0015\u001A\u00020\f\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u001C\u001A\u00020\u0004H\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u0016\u0010\u001E\u001A\u00020\u0004H\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b\u001D\u0010\u001BJ\u0016\u0010 \u001A\u00020\u0004H\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b\u001F\u0010\u001BJ\u0016\u0010\"\u001A\u00020\u0004H\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b!\u0010\u001BJ\u0016\u0010$\u001A\u00020\u0004H\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b#\u0010\u001BJ\u0016\u0010&\u001A\u00020\u0004H\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b%\u0010\u001BJ\u0016\u0010(\u001A\u00020\u0004H\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b\'\u0010\u001BJ\u0016\u0010+\u001A\u00020\fH\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b)\u0010*J\u0016\u0010-\u001A\u00020\fH\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b,\u0010*J\u0016\u0010/\u001A\u00020\fH\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b.\u0010*J\u0016\u00101\u001A\u00020\fH\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b0\u0010*J\u0016\u00103\u001A\u00020\fH\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b2\u0010*J\u0016\u00105\u001A\u00020\u0004H\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b4\u0010\u001BJ\u0016\u00107\u001A\u00020\u0004H\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b6\u0010\u001BJ\u0016\u00109\u001A\u00020\fH\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b8\u0010*J\u0016\u0010;\u001A\u00020\fH\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b:\u0010*J\u00BD\u0001\u0010>\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u00042\b\b\u0002\u0010\b\u001A\u00020\u00042\b\b\u0002\u0010\t\u001A\u00020\u00042\b\b\u0002\u0010\n\u001A\u00020\u00042\b\b\u0002\u0010\u000B\u001A\u00020\u00042\b\b\u0002\u0010\r\u001A\u00020\f2\b\b\u0002\u0010\u000E\u001A\u00020\f2\b\b\u0002\u0010\u000F\u001A\u00020\f2\b\b\u0002\u0010\u0010\u001A\u00020\f2\b\b\u0002\u0010\u0011\u001A\u00020\f2\b\b\u0002\u0010\u0012\u001A\u00020\u00042\b\b\u0002\u0010\u0013\u001A\u00020\u00042\b\b\u0002\u0010\u0014\u001A\u00020\f2\b\b\u0002\u0010\u0015\u001A\u00020\fH\u00C6\u0001\u00F8\u0001\u0001\u00A2\u0006\u0004\b<\u0010=J\u0010\u0010@\u001A\u00020?H\u00D6\u0001\u00A2\u0006\u0004\b@\u0010AJ\u0010\u0010B\u001A\u00020\u0002H\u00D6\u0001\u00A2\u0006\u0004\bB\u0010\u0019J\u001A\u0010E\u001A\u00020D2\b\u0010C\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003\u00A2\u0006\u0004\bE\u0010FR\u0017\u0010\u0003\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u0010G\u001A\u0004\bH\u0010\u0019R\u001D\u0010\u0005\u001A\u00020\u00048\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\u0005\u0010I\u001A\u0004\bJ\u0010\u001BR\u001D\u0010\u0006\u001A\u00020\u00048\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\u0006\u0010I\u001A\u0004\bK\u0010\u001BR\u001D\u0010\u0007\u001A\u00020\u00048\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\u0007\u0010I\u001A\u0004\bL\u0010\u001BR\u001D\u0010\b\u001A\u00020\u00048\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\b\u0010I\u001A\u0004\bM\u0010\u001BR\u001D\u0010\t\u001A\u00020\u00048\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\t\u0010I\u001A\u0004\bN\u0010\u001BR\u001D\u0010\n\u001A\u00020\u00048\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\n\u0010I\u001A\u0004\bO\u0010\u001BR\u001D\u0010\u000B\u001A\u00020\u00048\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\u000B\u0010I\u001A\u0004\bP\u0010\u001BR\u001D\u0010\r\u001A\u00020\f8\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\r\u0010Q\u001A\u0004\bR\u0010*R\u001D\u0010\u000E\u001A\u00020\f8\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\u000E\u0010Q\u001A\u0004\bS\u0010*R\u001D\u0010\u000F\u001A\u00020\f8\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\u000F\u0010Q\u001A\u0004\bT\u0010*R\u001D\u0010\u0010\u001A\u00020\f8\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\u0010\u0010Q\u001A\u0004\bU\u0010*R\u001D\u0010\u0011\u001A\u00020\f8\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\u0011\u0010Q\u001A\u0004\bV\u0010*R\u001D\u0010\u0012\u001A\u00020\u00048\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\u0012\u0010I\u001A\u0004\bW\u0010\u001BR\u001D\u0010\u0013\u001A\u00020\u00048\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\u0013\u0010I\u001A\u0004\bX\u0010\u001BR\u001D\u0010\u0014\u001A\u00020\f8\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\u0014\u0010Q\u001A\u0004\bY\u0010*R\u001D\u0010\u0015\u001A\u00020\f8\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\u0015\u0010Q\u001A\u0004\bZ\u0010*\u0082\u0002\u000B\n\u0002\b!\n\u0005\b\u00A1\u001E0\u0001\u00A8\u0006["}, d2 = {"Lcom/kakao/kandinsky/designsystem/common/TickSliderOptions;", "", "", "degreePerTick", "Lg0/j;", "termPerTick", "tickWidth", "tickHeight", "centerTickWidth", "centerTickHeight", "sideTickWidth", "sideTickHeight", "Landroidx/compose/ui/graphics/b0;", "changedCenterTickColor", "unchangedCenterTickColor", "centerTickColor", "accentTickColor", "tickColor", "numberOffset", "backgroundOffset", "numberBackgroundColor", "numberTextColor", "<init>", "(IFFFFFFFJJJJJFFJJLkotlin/jvm/internal/s;)V", "component1", "()I", "component2-D9Ej5fM", "()F", "component2", "component3-D9Ej5fM", "component3", "component4-D9Ej5fM", "component4", "component5-D9Ej5fM", "component5", "component6-D9Ej5fM", "component6", "component7-D9Ej5fM", "component7", "component8-D9Ej5fM", "component8", "component9-0d7_KjU", "()J", "component9", "component10-0d7_KjU", "component10", "component11-0d7_KjU", "component11", "component12-0d7_KjU", "component12", "component13-0d7_KjU", "component13", "component14-D9Ej5fM", "component14", "component15-D9Ej5fM", "component15", "component16-0d7_KjU", "component16", "component17-0d7_KjU", "component17", "copy-4w1sbNw", "(IFFFFFFFJJJJJFFJJ)Lcom/kakao/kandinsky/designsystem/common/TickSliderOptions;", "copy", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getDegreePerTick", "F", "getTermPerTick-D9Ej5fM", "getTickWidth-D9Ej5fM", "getTickHeight-D9Ej5fM", "getCenterTickWidth-D9Ej5fM", "getCenterTickHeight-D9Ej5fM", "getSideTickWidth-D9Ej5fM", "getSideTickHeight-D9Ej5fM", "J", "getChangedCenterTickColor-0d7_KjU", "getUnchangedCenterTickColor-0d7_KjU", "getCenterTickColor-0d7_KjU", "getAccentTickColor-0d7_KjU", "getTickColor-0d7_KjU", "getNumberOffset-D9Ej5fM", "getBackgroundOffset-D9Ej5fM", "getNumberBackgroundColor-0d7_KjU", "getNumberTextColor-0d7_KjU", "designsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class TickSliderOptions {
    public static final int $stable;
    private final long accentTickColor;
    private final float backgroundOffset;
    private final long centerTickColor;
    private final float centerTickHeight;
    private final float centerTickWidth;
    private final long changedCenterTickColor;
    private final int degreePerTick;
    private final long numberBackgroundColor;
    private final float numberOffset;
    private final long numberTextColor;
    private final float sideTickHeight;
    private final float sideTickWidth;
    private final float termPerTick;
    private final long tickColor;
    private final float tickHeight;
    private final float tickWidth;
    private final long unchangedCenterTickColor;

    private TickSliderOptions(int v, float f, float f1, float f2, float f3, float f4, float f5, float f6, long v1, long v2, long v3, long v4, long v5, float f7, float f8, long v6, long v7) {
        super();
        this.degreePerTick = v;
        this.termPerTick = f;
        this.tickWidth = f1;
        this.tickHeight = f2;
        this.centerTickWidth = f3;
        this.centerTickHeight = f4;
        this.sideTickWidth = f5;
        this.sideTickHeight = f6;
        this.changedCenterTickColor = v1;
        this.unchangedCenterTickColor = v2;
        this.centerTickColor = v3;
        this.accentTickColor = v4;
        this.tickColor = v5;
        this.numberOffset = f7;
        this.backgroundOffset = f8;
        this.numberBackgroundColor = v6;
        this.numberTextColor = v7;
    }

    public TickSliderOptions(int v, float f, float f1, float f2, float f3, float f4, float f5, float f6, long v1, long v2, long v3, long v4, long v5, float f7, float f8, long v6, long v7, int v8, s s0) {
        this(((v8 & 1) == 0 ? v : 2), ((v8 & 2) == 0 ? f : 8.2f), ((v8 & 4) == 0 ? f1 : 1.0f), ((v8 & 8) == 0 ? f2 : 12.0f), ((v8 & 16) == 0 ? f3 : 2.0f), ((v8 & 0x20) == 0 ? f4 : 16.0f), ((v8 & 0x40) == 0 ? f5 : 1.2f), ((v8 & 0x80) == 0 ? f6 : 16.0f), ((v8 & 0x100) == 0 ? v1 : ColorKt.getPrimary()), ((v8 & 0x200) == 0 ? v2 : ColorKt.getGray300()), ((v8 & 0x400) == 0 ? v3 : b0.copy-wmQWz5c$default(ColorKt.getWhite(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null)), ((v8 & 0x800) == 0 ? v4 : b0.copy-wmQWz5c$default(ColorKt.getWhite(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null)), ((v8 & 0x1000) == 0 ? v5 : b0.copy-wmQWz5c$default(ColorKt.getWhite(), 0.1f, 0.0f, 0.0f, 0.0f, 14, null)), ((v8 & 0x2000) == 0 ? f7 : 22.0f), ((v8 & 0x4000) == 0 ? f8 : 16.0f), ((v8 & 0x8000) == 0 ? v6 : ColorKt.getPrimary()), ((v8 & 0x10000) == 0 ? v7 : ColorKt.getWhite()), null);
    }

    public TickSliderOptions(int v, float f, float f1, float f2, float f3, float f4, float f5, float f6, long v1, long v2, long v3, long v4, long v5, float f7, float f8, long v6, long v7, s s0) {
        this(v, f, f1, f2, f3, f4, f5, f6, v1, v2, v3, v4, v5, f7, f8, v6, v7);
    }

    public final int component1() {
        return this.degreePerTick;
    }

    public final long component10-0d7_KjU() {
        return this.unchangedCenterTickColor;
    }

    public final long component11-0d7_KjU() {
        return this.centerTickColor;
    }

    public final long component12-0d7_KjU() {
        return this.accentTickColor;
    }

    public final long component13-0d7_KjU() {
        return this.tickColor;
    }

    public final float component14-D9Ej5fM() {
        return this.numberOffset;
    }

    public final float component15-D9Ej5fM() {
        return this.backgroundOffset;
    }

    public final long component16-0d7_KjU() {
        return this.numberBackgroundColor;
    }

    public final long component17-0d7_KjU() {
        return this.numberTextColor;
    }

    public final float component2-D9Ej5fM() {
        return this.termPerTick;
    }

    public final float component3-D9Ej5fM() {
        return this.tickWidth;
    }

    public final float component4-D9Ej5fM() {
        return this.tickHeight;
    }

    public final float component5-D9Ej5fM() {
        return this.centerTickWidth;
    }

    public final float component6-D9Ej5fM() {
        return this.centerTickHeight;
    }

    public final float component7-D9Ej5fM() {
        return this.sideTickWidth;
    }

    public final float component8-D9Ej5fM() {
        return this.sideTickHeight;
    }

    public final long component9-0d7_KjU() {
        return this.changedCenterTickColor;
    }

    public final TickSliderOptions copy-4w1sbNw(int v, float f, float f1, float f2, float f3, float f4, float f5, float f6, long v1, long v2, long v3, long v4, long v5, float f7, float f8, long v6, long v7) {
        return new TickSliderOptions(v, f, f1, f2, f3, f4, f5, f6, v1, v2, v3, v4, v5, f7, f8, v6, v7, null);
    }

    public static TickSliderOptions copy-4w1sbNw$default(TickSliderOptions tickSliderOptions0, int v, float f, float f1, float f2, float f3, float f4, float f5, float f6, long v1, long v2, long v3, long v4, long v5, float f7, float f8, long v6, long v7, int v8, Object object0) {
        int v9 = (v8 & 1) == 0 ? v : tickSliderOptions0.degreePerTick;
        float f9 = (v8 & 2) == 0 ? f : tickSliderOptions0.termPerTick;
        float f10 = (v8 & 4) == 0 ? f1 : tickSliderOptions0.tickWidth;
        float f11 = (v8 & 8) == 0 ? f2 : tickSliderOptions0.tickHeight;
        float f12 = (v8 & 16) == 0 ? f3 : tickSliderOptions0.centerTickWidth;
        float f13 = (v8 & 0x20) == 0 ? f4 : tickSliderOptions0.centerTickHeight;
        float f14 = (v8 & 0x40) == 0 ? f5 : tickSliderOptions0.sideTickWidth;
        float f15 = (v8 & 0x80) == 0 ? f6 : tickSliderOptions0.sideTickHeight;
        long v10 = (v8 & 0x100) == 0 ? v1 : tickSliderOptions0.changedCenterTickColor;
        long v11 = (v8 & 0x200) == 0 ? v2 : tickSliderOptions0.unchangedCenterTickColor;
        long v12 = (v8 & 0x400) == 0 ? v3 : tickSliderOptions0.centerTickColor;
        long v13 = (v8 & 0x800) == 0 ? v4 : tickSliderOptions0.accentTickColor;
        long v14 = (v8 & 0x1000) == 0 ? v5 : tickSliderOptions0.tickColor;
        float f16 = (v8 & 0x2000) == 0 ? f7 : tickSliderOptions0.numberOffset;
        float f17 = (v8 & 0x4000) == 0 ? f8 : tickSliderOptions0.backgroundOffset;
        long v15 = (v8 & 0x8000) == 0 ? v6 : tickSliderOptions0.numberBackgroundColor;
        return (v8 & 0x10000) == 0 ? tickSliderOptions0.copy-4w1sbNw(v9, f9, f10, f11, f12, f13, f14, f15, v10, v11, v12, v13, v14, f16, f17, v15, v7) : tickSliderOptions0.copy-4w1sbNw(v9, f9, f10, f11, f12, f13, f14, f15, v10, v11, v12, v13, v14, f16, f17, v15, tickSliderOptions0.numberTextColor);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof TickSliderOptions)) {
            return false;
        }
        if(this.degreePerTick != ((TickSliderOptions)object0).degreePerTick) {
            return false;
        }
        if(!j.equals-impl0(this.termPerTick, ((TickSliderOptions)object0).termPerTick)) {
            return false;
        }
        if(!j.equals-impl0(this.tickWidth, ((TickSliderOptions)object0).tickWidth)) {
            return false;
        }
        if(!j.equals-impl0(this.tickHeight, ((TickSliderOptions)object0).tickHeight)) {
            return false;
        }
        if(!j.equals-impl0(this.centerTickWidth, ((TickSliderOptions)object0).centerTickWidth)) {
            return false;
        }
        if(!j.equals-impl0(this.centerTickHeight, ((TickSliderOptions)object0).centerTickHeight)) {
            return false;
        }
        if(!j.equals-impl0(this.sideTickWidth, ((TickSliderOptions)object0).sideTickWidth)) {
            return false;
        }
        if(!j.equals-impl0(this.sideTickHeight, ((TickSliderOptions)object0).sideTickHeight)) {
            return false;
        }
        if(!b0.equals-impl0(this.changedCenterTickColor, ((TickSliderOptions)object0).changedCenterTickColor)) {
            return false;
        }
        if(!b0.equals-impl0(this.unchangedCenterTickColor, ((TickSliderOptions)object0).unchangedCenterTickColor)) {
            return false;
        }
        if(!b0.equals-impl0(this.centerTickColor, ((TickSliderOptions)object0).centerTickColor)) {
            return false;
        }
        if(!b0.equals-impl0(this.accentTickColor, ((TickSliderOptions)object0).accentTickColor)) {
            return false;
        }
        if(!b0.equals-impl0(this.tickColor, ((TickSliderOptions)object0).tickColor)) {
            return false;
        }
        if(!j.equals-impl0(this.numberOffset, ((TickSliderOptions)object0).numberOffset)) {
            return false;
        }
        if(!j.equals-impl0(this.backgroundOffset, ((TickSliderOptions)object0).backgroundOffset)) {
            return false;
        }
        return b0.equals-impl0(this.numberBackgroundColor, ((TickSliderOptions)object0).numberBackgroundColor) ? b0.equals-impl0(this.numberTextColor, ((TickSliderOptions)object0).numberTextColor) : false;
    }

    public final long getAccentTickColor-0d7_KjU() {
        return this.accentTickColor;
    }

    public final float getBackgroundOffset-D9Ej5fM() {
        return this.backgroundOffset;
    }

    public final long getCenterTickColor-0d7_KjU() {
        return this.centerTickColor;
    }

    public final float getCenterTickHeight-D9Ej5fM() {
        return this.centerTickHeight;
    }

    public final float getCenterTickWidth-D9Ej5fM() {
        return this.centerTickWidth;
    }

    public final long getChangedCenterTickColor-0d7_KjU() {
        return this.changedCenterTickColor;
    }

    public final int getDegreePerTick() {
        return this.degreePerTick;
    }

    public final long getNumberBackgroundColor-0d7_KjU() {
        return this.numberBackgroundColor;
    }

    public final float getNumberOffset-D9Ej5fM() {
        return this.numberOffset;
    }

    public final long getNumberTextColor-0d7_KjU() {
        return this.numberTextColor;
    }

    public final float getSideTickHeight-D9Ej5fM() {
        return this.sideTickHeight;
    }

    public final float getSideTickWidth-D9Ej5fM() {
        return this.sideTickWidth;
    }

    public final float getTermPerTick-D9Ej5fM() {
        return this.termPerTick;
    }

    public final long getTickColor-0d7_KjU() {
        return this.tickColor;
    }

    public final float getTickHeight-D9Ej5fM() {
        return this.tickHeight;
    }

    public final float getTickWidth-D9Ej5fM() {
        return this.tickWidth;
    }

    public final long getUnchangedCenterTickColor-0d7_KjU() {
        return this.unchangedCenterTickColor;
    }

    @Override
    public int hashCode() {
        return b0.hashCode-impl(this.numberTextColor) + j0.d(j0.b(this.backgroundOffset, j0.b(this.numberOffset, j0.d(j0.d(j0.d(j0.d(j0.d(j0.b(this.sideTickHeight, j0.b(this.sideTickWidth, j0.b(this.centerTickHeight, j0.b(this.centerTickWidth, j0.b(this.tickHeight, j0.b(this.tickWidth, j0.b(this.termPerTick, this.degreePerTick * 0x1F, 0x1F), 0x1F), 0x1F), 0x1F), 0x1F), 0x1F), 0x1F), 0x1F, this.changedCenterTickColor), 0x1F, this.unchangedCenterTickColor), 0x1F, this.centerTickColor), 0x1F, this.accentTickColor), 0x1F, this.tickColor), 0x1F), 0x1F), 0x1F, this.numberBackgroundColor);
    }

    @Override
    public String toString() {
        String s = j.toString-impl(this.termPerTick);
        String s1 = j.toString-impl(this.tickWidth);
        String s2 = j.toString-impl(this.tickHeight);
        String s3 = j.toString-impl(this.centerTickWidth);
        String s4 = j.toString-impl(this.centerTickHeight);
        String s5 = j.toString-impl(this.sideTickWidth);
        String s6 = j.toString-impl(this.sideTickHeight);
        String s7 = b0.toString-impl(this.changedCenterTickColor);
        String s8 = b0.toString-impl(this.unchangedCenterTickColor);
        String s9 = b0.toString-impl(this.centerTickColor);
        String s10 = b0.toString-impl(this.accentTickColor);
        String s11 = b0.toString-impl(this.tickColor);
        String s12 = j.toString-impl(this.numberOffset);
        String s13 = j.toString-impl(this.backgroundOffset);
        String s14 = b0.toString-impl(this.numberBackgroundColor);
        String s15 = b0.toString-impl(this.numberTextColor);
        StringBuilder stringBuilder0 = e.w("TickSliderOptions(degreePerTick=", this.degreePerTick, ", termPerTick=", s, ", tickWidth=");
        z.z(stringBuilder0, s1, ", tickHeight=", s2, ", centerTickWidth=");
        z.z(stringBuilder0, s3, ", centerTickHeight=", s4, ", sideTickWidth=");
        z.z(stringBuilder0, s5, ", sideTickHeight=", s6, ", changedCenterTickColor=");
        z.z(stringBuilder0, s7, ", unchangedCenterTickColor=", s8, ", centerTickColor=");
        z.z(stringBuilder0, s9, ", accentTickColor=", s10, ", tickColor=");
        z.z(stringBuilder0, s11, ", numberOffset=", s12, ", backgroundOffset=");
        z.z(stringBuilder0, s13, ", numberBackgroundColor=", s14, ", numberTextColor=");
        return j0.r(stringBuilder0, s15, ")");
    }
}

