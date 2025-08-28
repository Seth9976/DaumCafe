package androidx.compose.ui.input.pointer;

import O.i;
import java.util.List;
import kotlin.collections.h0;
import kotlin.f;
import kotlin.jvm.internal.s;

public final class y {
    public static final int $stable;
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final float e;
    public final long f;
    public final long g;
    public final boolean h;
    public final int i;
    public final long j;
    public final List k;
    public long l;
    public d m;

    public y(long v, long v1, long v2, boolean z, float f, long v3, long v4, boolean z1, boolean z2, int v5, long v6, int v7, s s0) {
        this(v, v1, v2, z, f, v3, v4, z1, z2, ((v7 & 0x200) == 0 ? v5 : M.Companion.getTouch-T8wyACA()), ((v7 & 0x400) == 0 ? v6 : i.Companion.getZero-F1C5BW0()), null);
    }

    public y(long v, long v1, long v2, boolean z, float f, long v3, long v4, boolean z1, boolean z2, int v5, long v6, s s0) {
        super();
        this.a = v;
        this.b = v1;
        this.c = v2;
        this.d = z;
        this.e = f;
        this.f = v3;
        this.g = v4;
        this.h = z1;
        this.i = v5;
        this.j = v6;
        this.l = i.Companion.getZero-F1C5BW0();
        this.m = new d(z2, z2);
    }

    public y(long v, long v1, long v2, boolean z, float f, long v3, long v4, boolean z1, boolean z2, int v5, List list0, long v6, long v7, s s0) {
        this(v, v1, v2, z, f, v3, v4, z1, z2, v5, v6, null);
        this.k = list0;
        this.l = v7;
    }

    public y(long v, long v1, long v2, boolean z, long v3, long v4, boolean z1, d d0, int v5, int v6, s s0) {
        this(v, v1, v2, z, v3, v4, z1, d0, ((v6 & 0x100) == 0 ? v5 : M.Companion.getTouch-T8wyACA()), null);
    }

    @f
    public y(long v, long v1, long v2, boolean z, long v3, long v4, boolean z1, d d0, int v5, s s0) {
        this(v, v1, v2, z, 1.0f, v3, v4, z1, d0.getDownChange() || d0.getPositionChange(), v5, i.Companion.getZero-F1C5BW0(), null);
    }

    public y(long v, long v1, long v2, boolean z, long v3, long v4, boolean z1, boolean z2, int v5, long v6, int v7, s s0) {
        this(v, v1, v2, z, v3, v4, z1, z2, ((v7 & 0x100) == 0 ? v5 : M.Companion.getTouch-T8wyACA()), ((v7 & 0x200) == 0 ? v6 : i.Companion.getZero-F1C5BW0()), null);
    }

    public y(long v, long v1, long v2, boolean z, long v3, long v4, boolean z1, boolean z2, int v5, long v6, s s0) {
        this(v, v1, v2, z, 1.0f, v3, v4, z1, z2, v5, v6, null);
    }

    public final void consume() {
        this.m.setDownChange(true);
        this.m.setPositionChange(true);
    }

    @f
    public final y copy-0GkPj7c(long v, long v1, long v2, boolean z, long v3, long v4, boolean z1, d d0, int v5, long v6) {
        List list0 = this.getHistorical();
        y y0 = new y(v, v1, v2, z, this.e, v3, v4, z1, d0.getDownChange() || d0.getPositionChange(), v5, list0, v6, this.l, null);
        this.m = d0;
        return y0;
    }

    public static y copy-0GkPj7c$default(y y0, long v, long v1, long v2, boolean z, long v3, long v4, boolean z1, d d0, int v5, long v6, int v7, Object object0) {
        long v8 = (v7 & 1) == 0 ? v : y0.a;
        long v9 = (v7 & 2) == 0 ? v1 : y0.b;
        long v10 = (v7 & 4) == 0 ? v2 : y0.c;
        boolean z2 = (v7 & 8) == 0 ? z : y0.d;
        long v11 = (v7 & 16) == 0 ? v3 : y0.f;
        long v12 = (v7 & 0x20) == 0 ? v4 : y0.g;
        boolean z3 = (v7 & 0x40) == 0 ? z1 : y0.h;
        int v13 = (v7 & 0x100) == 0 ? v5 : y0.i;
        return (v7 & 0x200) == 0 ? y0.copy-0GkPj7c(v8, v9, v10, z2, v11, v12, z3, d0, v13, v6) : y0.copy-0GkPj7c(v8, v9, v10, z2, v11, v12, z3, d0, v13, y0.j);
    }

    @f
    public final y copy-Ezr-O64(long v, long v1, long v2, boolean z, long v3, long v4, boolean z1, d d0, int v5) {
        List list0 = this.getHistorical();
        y y0 = new y(v, v1, v2, z, this.e, v3, v4, z1, d0.getDownChange() || d0.getPositionChange(), v5, list0, this.j, this.l, null);
        this.m = d0;
        return y0;
    }

    public static y copy-Ezr-O64$default(y y0, long v, long v1, long v2, boolean z, long v3, long v4, boolean z1, d d0, int v5, int v6, Object object0) {
        long v7 = (v6 & 1) == 0 ? v : y0.a;
        long v8 = (v6 & 2) == 0 ? v1 : y0.b;
        long v9 = (v6 & 4) == 0 ? v2 : y0.c;
        boolean z2 = (v6 & 8) == 0 ? z : y0.d;
        long v10 = (v6 & 16) == 0 ? v3 : y0.f;
        long v11 = (v6 & 0x20) == 0 ? v4 : y0.g;
        boolean z3 = (v6 & 0x40) == 0 ? z1 : y0.h;
        d d1 = (v6 & 0x80) == 0 ? d0 : y0.m;
        return (v6 & 0x100) == 0 ? y0.copy-Ezr-O64(v7, v8, v9, z2, v10, v11, z3, d1, v5) : y0.copy-Ezr-O64(v7, v8, v9, z2, v10, v11, z3, d1, y0.i);
    }

    public final y copy-JKmWfYY(long v, long v1, long v2, boolean z, long v3, long v4, boolean z1, int v5, long v6) {
        List list0 = this.getHistorical();
        return this.copy-wbzehF4(v, v1, v2, z, this.e, v3, v4, z1, v5, list0, v6);
    }

    public static y copy-JKmWfYY$default(y y0, long v, long v1, long v2, boolean z, long v3, long v4, boolean z1, int v5, long v6, int v7, Object object0) {
        long v8 = (v7 & 1) == 0 ? v : y0.a;
        long v9 = (v7 & 2) == 0 ? v1 : y0.b;
        long v10 = (v7 & 4) == 0 ? v2 : y0.c;
        boolean z2 = (v7 & 8) == 0 ? z : y0.d;
        long v11 = (v7 & 16) == 0 ? v3 : y0.f;
        long v12 = (v7 & 0x20) == 0 ? v4 : y0.g;
        boolean z3 = (v7 & 0x40) == 0 ? z1 : y0.h;
        int v13 = (v7 & 0x80) == 0 ? v5 : y0.i;
        return (v7 & 0x100) == 0 ? y0.copy-JKmWfYY(v8, v9, v10, z2, v11, v12, z3, v13, v6) : y0.copy-JKmWfYY(v8, v9, v10, z2, v11, v12, z3, v13, y0.j);
    }

    public final y copy-OHpmEuE(long v, long v1, long v2, boolean z, long v3, long v4, boolean z1, int v5, List list0, long v6) {
        return this.copy-wbzehF4(v, v1, v2, z, this.e, v3, v4, z1, v5, list0, v6);
    }

    public static y copy-OHpmEuE$default(y y0, long v, long v1, long v2, boolean z, long v3, long v4, boolean z1, int v5, List list0, long v6, int v7, Object object0) {
        long v8 = (v7 & 1) == 0 ? v : y0.a;
        long v9 = (v7 & 2) == 0 ? v1 : y0.b;
        long v10 = (v7 & 4) == 0 ? v2 : y0.c;
        boolean z2 = (v7 & 8) == 0 ? z : y0.d;
        long v11 = (v7 & 16) == 0 ? v3 : y0.f;
        long v12 = (v7 & 0x20) == 0 ? v4 : y0.g;
        boolean z3 = (v7 & 0x40) == 0 ? z1 : y0.h;
        int v13 = (v7 & 0x80) == 0 ? v5 : y0.i;
        return (v7 & 0x200) == 0 ? y0.copy-OHpmEuE(v8, v9, v10, z2, v11, v12, z3, v13, list0, v6) : y0.copy-OHpmEuE(v8, v9, v10, z2, v11, v12, z3, v13, list0, y0.j);
    }

    public final y copy-Tn9QgHE(long v, long v1, long v2, boolean z, float f, long v3, long v4, boolean z1, int v5, long v6) {
        y y0 = new y(v, v1, v2, z, f, v3, v4, z1, false, v5, this.getHistorical(), v6, this.l, null);
        y0.m = this.m;
        return y0;
    }

    public static y copy-Tn9QgHE$default(y y0, long v, long v1, long v2, boolean z, float f, long v3, long v4, boolean z1, int v5, long v6, int v7, Object object0) {
        long v8 = (v7 & 1) == 0 ? v : y0.a;
        long v9 = (v7 & 2) == 0 ? v1 : y0.b;
        long v10 = (v7 & 4) == 0 ? v2 : y0.c;
        boolean z2 = (v7 & 8) == 0 ? z : y0.d;
        float f1 = (v7 & 16) == 0 ? f : y0.e;
        long v11 = (v7 & 0x20) == 0 ? v3 : y0.f;
        long v12 = (v7 & 0x40) == 0 ? v4 : y0.g;
        boolean z3 = (v7 & 0x80) == 0 ? z1 : y0.h;
        int v13 = (v7 & 0x100) == 0 ? v5 : y0.i;
        return (v7 & 0x200) == 0 ? y0.copy-Tn9QgHE(v8, v9, v10, z2, f1, v11, v12, z3, v13, v6) : y0.copy-Tn9QgHE(v8, v9, v10, z2, f1, v11, v12, z3, v13, y0.j);
    }

    public final y copy-wbzehF4(long v, long v1, long v2, boolean z, float f, long v3, long v4, boolean z1, int v5, List list0, long v6) {
        y y0 = new y(v, v1, v2, z, f, v3, v4, z1, false, v5, list0, v6, this.l, null);
        y0.m = this.m;
        return y0;
    }

    public static y copy-wbzehF4$default(y y0, long v, long v1, long v2, boolean z, float f, long v3, long v4, boolean z1, int v5, List list0, long v6, int v7, Object object0) {
        long v8 = (v7 & 1) == 0 ? v : y0.a;
        long v9 = (v7 & 2) == 0 ? v1 : y0.b;
        long v10 = (v7 & 4) == 0 ? v2 : y0.c;
        boolean z2 = (v7 & 8) == 0 ? z : y0.d;
        float f1 = (v7 & 16) == 0 ? f : y0.e;
        long v11 = (v7 & 0x20) == 0 ? v3 : y0.f;
        long v12 = (v7 & 0x40) == 0 ? v4 : y0.g;
        boolean z3 = (v7 & 0x80) == 0 ? z1 : y0.h;
        int v13 = (v7 & 0x100) == 0 ? v5 : y0.i;
        List list1 = (v7 & 0x200) == 0 ? list0 : y0.getHistorical();
        return (v7 & 0x400) == 0 ? y0.copy-wbzehF4(v8, v9, v10, z2, f1, v11, v12, z3, v13, list1, v6) : y0.copy-wbzehF4(v8, v9, v10, z2, f1, v11, v12, z3, v13, list1, y0.j);
    }

    public final d getConsumed() {
        return this.m;
    }

    @f
    public static void getConsumed$annotations() {
    }

    public final List getHistorical() {
        return this.k == null ? h0.emptyList() : this.k;
    }

    public static void getHistorical$annotations() {
    }

    public final long getId-J3iCeTQ() {
        return this.a;
    }

    public final long getOriginalEventPosition-F1C5BW0$ui_release() {
        return this.l;
    }

    public final long getPosition-F1C5BW0() {
        return this.c;
    }

    public final boolean getPressed() {
        return this.d;
    }

    public final float getPressure() {
        return this.e;
    }

    public final long getPreviousPosition-F1C5BW0() {
        return this.g;
    }

    public final boolean getPreviousPressed() {
        return this.h;
    }

    public final long getPreviousUptimeMillis() {
        return this.f;
    }

    public final long getScrollDelta-F1C5BW0() {
        return this.j;
    }

    public final int getType-T8wyACA() {
        return this.i;
    }

    public final long getUptimeMillis() {
        return this.b;
    }

    // 去混淆评级： 低(20)
    public final boolean isConsumed() {
        return this.m.getDownChange() || this.m.getPositionChange();
    }

    public static void isConsumed$annotations() {
    }

    public final void setOriginalEventPosition-k-4lQ0M$ui_release(long v) {
        this.l = v;
    }

    @Override
    public String toString() {
        return "PointerInputChange(id=" + x.toString-impl(this.a) + ", uptimeMillis=" + this.b + ", position=" + i.toString-impl(this.c) + ", pressed=" + this.d + ", pressure=" + this.e + ", previousUptimeMillis=" + this.f + ", previousPosition=" + i.toString-impl(this.g) + ", previousPressed=" + this.h + ", isConsumed=" + this.isConsumed() + ", type=" + M.toString-impl(this.i) + ", historical=" + this.getHistorical() + ",scrollDelta=" + i.toString-impl(this.j) + ')';
    }
}

