package ud;

import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.ui.graphics.b0;
import kotlin.jvm.internal.s;

public final class b {
    public static final int $stable;
    public final D0 a;
    public final D0 b;
    public final D0 c;
    public final D0 d;
    public final D0 e;
    public final D0 f;
    public final D0 g;
    public final D0 h;
    public final D0 i;
    public final D0 j;
    public final D0 k;
    public final D0 l;
    public final D0 m;
    public final D0 n;
    public final D0 o;
    public final D0 p;
    public final D0 q;

    public b(long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, long v8, long v9, long v10, long v11, long v12, long v13, long v14, long v15, boolean z, s s0) {
        super();
        this.a = S1.mutableStateOf$default(b0.box-impl(v), null, 2, null);
        this.b = S1.mutableStateOf$default(b0.box-impl(v1), null, 2, null);
        this.c = S1.mutableStateOf$default(b0.box-impl(v2), null, 2, null);
        this.d = S1.mutableStateOf$default(b0.box-impl(v3), null, 2, null);
        this.e = S1.mutableStateOf$default(b0.box-impl(v4), null, 2, null);
        this.f = S1.mutableStateOf$default(b0.box-impl(v5), null, 2, null);
        this.g = S1.mutableStateOf$default(b0.box-impl(v6), null, 2, null);
        this.h = S1.mutableStateOf$default(b0.box-impl(v7), null, 2, null);
        this.i = S1.mutableStateOf$default(b0.box-impl(v8), null, 2, null);
        this.j = S1.mutableStateOf$default(b0.box-impl(v9), null, 2, null);
        this.k = S1.mutableStateOf$default(b0.box-impl(v10), null, 2, null);
        this.l = S1.mutableStateOf$default(b0.box-impl(v11), null, 2, null);
        this.m = S1.mutableStateOf$default(b0.box-impl(v12), null, 2, null);
        this.n = S1.mutableStateOf$default(b0.box-impl(v13), null, 2, null);
        this.o = S1.mutableStateOf$default(b0.box-impl(v14), null, 2, null);
        this.p = S1.mutableStateOf$default(b0.box-impl(v15), null, 2, null);
        this.q = S1.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
    }

    public final b copy-64gwKD8(long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, long v8, long v9, long v10, long v11, long v12, long v13, long v14, long v15, boolean z) {
        return new b(v, v1, v2, v3, v4, v5, v6, v7, v8, v9, v10, v11, v12, v13, v14, v15, z, null);
    }

    public static b copy-64gwKD8$default(b b0, long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, long v8, long v9, long v10, long v11, long v12, long v13, long v14, long v15, boolean z, int v16, Object object0) {
        long v17 = (v16 & 1) == 0 ? v : b0.getType2-0d7_KjU();
        long v18 = (v16 & 2) == 0 ? v1 : b0.getType3-0d7_KjU();
        long v19 = (v16 & 4) == 0 ? v2 : b0.getType4-0d7_KjU();
        long v20 = (v16 & 8) == 0 ? v3 : b0.getTypeRed-0d7_KjU();
        long v21 = (v16 & 16) == 0 ? v4 : b0.getTypeOnlyDarkRed-0d7_KjU();
        long v22 = (v16 & 0x20) == 0 ? v5 : b0.getBtnLineGrey-0d7_KjU();
        long v23 = (v16 & 0x40) == 0 ? v6 : b0.getIcYellow-0d7_KjU();
        long v24 = (v16 & 0x80) == 0 ? v7 : b0.getIcBlankPaging-0d7_KjU();
        long v25 = (v16 & 0x100) == 0 ? v8 : b0.getIcMildBlack-0d7_KjU();
        long v26 = (v16 & 0x200) == 0 ? v9 : b0.getIcFeedbackOnly-0d7_KjU();
        long v27 = (v16 & 0x400) == 0 ? v10 : b0.getIcOnlyDarkRed-0d7_KjU();
        long v28 = (v16 & 0x800) == 0 ? v11 : b0.getDimPage50-0d7_KjU();
        long v29 = (v16 & 0x1000) == 0 ? v12 : b0.getDim30-0d7_KjU();
        long v30 = (v16 & 0x2000) == 0 ? v13 : b0.getDim20-0d7_KjU();
        long v31 = (v16 & 0x4000) == 0 ? v14 : b0.getDim10-0d7_KjU();
        long v32 = (v16 & 0x8000) == 0 ? v15 : b0.getTab40TextActive-0d7_KjU();
        return (v16 & 0x10000) == 0 ? b0.copy-64gwKD8(v17, v18, v19, v20, v21, v22, v23, v24, v25, v26, v27, v28, v29, v30, v31, v32, z) : b0.copy-64gwKD8(v17, v18, v19, v20, v21, v22, v23, v24, v25, v26, v27, v28, v29, v30, v31, v32, b0.isLight());
    }

    public final long getBtnLineGrey-0d7_KjU() {
        return ((b0)this.f.getValue()).unbox-impl();
    }

    public final long getDim10-0d7_KjU() {
        return ((b0)this.o.getValue()).unbox-impl();
    }

    public final long getDim20-0d7_KjU() {
        return ((b0)this.n.getValue()).unbox-impl();
    }

    public final long getDim30-0d7_KjU() {
        return ((b0)this.m.getValue()).unbox-impl();
    }

    public final long getDimPage50-0d7_KjU() {
        return ((b0)this.l.getValue()).unbox-impl();
    }

    public final long getIcBlankPaging-0d7_KjU() {
        return ((b0)this.h.getValue()).unbox-impl();
    }

    public final long getIcFeedbackOnly-0d7_KjU() {
        return ((b0)this.j.getValue()).unbox-impl();
    }

    public final long getIcMildBlack-0d7_KjU() {
        return ((b0)this.i.getValue()).unbox-impl();
    }

    public final long getIcOnlyDarkRed-0d7_KjU() {
        return ((b0)this.k.getValue()).unbox-impl();
    }

    public final long getIcYellow-0d7_KjU() {
        return ((b0)this.g.getValue()).unbox-impl();
    }

    public final long getTab40TextActive-0d7_KjU() {
        return ((b0)this.p.getValue()).unbox-impl();
    }

    public final long getType2-0d7_KjU() {
        return ((b0)this.a.getValue()).unbox-impl();
    }

    public final long getType3-0d7_KjU() {
        return ((b0)this.b.getValue()).unbox-impl();
    }

    public final long getType4-0d7_KjU() {
        return ((b0)this.c.getValue()).unbox-impl();
    }

    public final long getTypeOnlyDarkRed-0d7_KjU() {
        return ((b0)this.e.getValue()).unbox-impl();
    }

    public final long getTypeRed-0d7_KjU() {
        return ((b0)this.d.getValue()).unbox-impl();
    }

    public final boolean isLight() {
        return ((Boolean)this.q.getValue()).booleanValue();
    }

    public final void setBtnLineGrey-8_81llA$app_prodRelease(long v) {
        b0 b00 = b0.box-impl(v);
        this.f.setValue(b00);
    }

    public final void setDim10-8_81llA$app_prodRelease(long v) {
        b0 b00 = b0.box-impl(v);
        this.o.setValue(b00);
    }

    public final void setDim20-8_81llA$app_prodRelease(long v) {
        b0 b00 = b0.box-impl(v);
        this.n.setValue(b00);
    }

    public final void setDim30-8_81llA$app_prodRelease(long v) {
        b0 b00 = b0.box-impl(v);
        this.m.setValue(b00);
    }

    public final void setDimPage50-8_81llA$app_prodRelease(long v) {
        b0 b00 = b0.box-impl(v);
        this.l.setValue(b00);
    }

    public final void setIcBlankPaging-8_81llA$app_prodRelease(long v) {
        b0 b00 = b0.box-impl(v);
        this.h.setValue(b00);
    }

    public final void setIcFeedbackOnly-8_81llA$app_prodRelease(long v) {
        b0 b00 = b0.box-impl(v);
        this.j.setValue(b00);
    }

    public final void setIcMildBlack-8_81llA$app_prodRelease(long v) {
        b0 b00 = b0.box-impl(v);
        this.i.setValue(b00);
    }

    public final void setIcOnlyDarkRed-8_81llA$app_prodRelease(long v) {
        b0 b00 = b0.box-impl(v);
        this.k.setValue(b00);
    }

    public final void setIcYellow-8_81llA$app_prodRelease(long v) {
        b0 b00 = b0.box-impl(v);
        this.g.setValue(b00);
    }

    public final void setLight$app_prodRelease(boolean z) {
        this.q.setValue(Boolean.valueOf(z));
    }

    public final void setTab40TextActive-8_81llA$app_prodRelease(long v) {
        b0 b00 = b0.box-impl(v);
        this.p.setValue(b00);
    }

    public final void setType2-8_81llA$app_prodRelease(long v) {
        b0 b00 = b0.box-impl(v);
        this.a.setValue(b00);
    }

    public final void setType3-8_81llA$app_prodRelease(long v) {
        b0 b00 = b0.box-impl(v);
        this.b.setValue(b00);
    }

    public final void setType4-8_81llA$app_prodRelease(long v) {
        b0 b00 = b0.box-impl(v);
        this.c.setValue(b00);
    }

    public final void setTypeOnlyDarkRed-8_81llA$app_prodRelease(long v) {
        b0 b00 = b0.box-impl(v);
        this.e.setValue(b00);
    }

    public final void setTypeRed-8_81llA$app_prodRelease(long v) {
        b0 b00 = b0.box-impl(v);
        this.d.setValue(b00);
    }
}

