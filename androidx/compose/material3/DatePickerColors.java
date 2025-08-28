package androidx.compose.material3;

import U7.a;
import androidx.compose.animation.core.f;
import androidx.compose.animation.e0;
import androidx.compose.animation.j0;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.ui.graphics.b0;
import kotlin.jvm.internal.s;

public final class DatePickerColors {
    public static final int $stable;
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final long l;
    public final long m;
    public final long n;
    public final long o;
    public final long p;
    public final long q;
    public final long r;
    public final long s;
    public final long t;
    public final long u;
    public final long v;
    public final long w;
    public final long x;
    public final TextFieldColors y;

    public DatePickerColors(long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, long v8, long v9, long v10, long v11, long v12, long v13, long v14, long v15, long v16, long v17, long v18, long v19, long v20, long v21, long v22, long v23, TextFieldColors textFieldColors0, s s0) {
        super();
        this.a = v;
        this.b = v1;
        this.c = v2;
        this.d = v3;
        this.e = v4;
        this.f = v5;
        this.g = v6;
        this.h = v7;
        this.i = v8;
        this.j = v9;
        this.k = v10;
        this.l = v11;
        this.m = v12;
        this.n = v13;
        this.o = v14;
        this.p = v15;
        this.q = v16;
        this.r = v17;
        this.s = v18;
        this.t = v19;
        this.u = v20;
        this.v = v21;
        this.w = v22;
        this.x = v23;
        this.y = textFieldColors0;
    }

    public final DatePickerColors copy-tNwlRmA(long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, long v8, long v9, long v10, long v11, long v12, long v13, long v14, long v15, long v16, long v17, long v18, long v19, long v20, long v21, long v22, long v23, TextFieldColors textFieldColors0) {
        long v24 = v == 16L ? this.a : v;
        long v25 = v1 == 16L ? this.b : v1;
        long v26 = v2 == 16L ? this.c : v2;
        long v27 = v3 == 16L ? this.d : v3;
        long v28 = v4 == 16L ? this.e : v4;
        long v29 = v5 == 16L ? this.f : v5;
        long v30 = v6 == 16L ? this.g : v6;
        long v31 = v7 == 16L ? this.h : v7;
        long v32 = v8 == 16L ? this.i : v8;
        long v33 = v9 == 16L ? this.j : v9;
        long v34 = v10 == 16L ? this.k : v10;
        long v35 = v11 == 16L ? this.l : v11;
        long v36 = v12 == 16L ? this.m : v12;
        long v37 = v13 == 16L ? this.n : v13;
        long v38 = v14 == 16L ? this.o : v14;
        long v39 = v15 == 16L ? this.p : v15;
        long v40 = v16 == 16L ? this.q : v16;
        long v41 = v17 == 16L ? this.r : v17;
        long v42 = v18 == 16L ? this.s : v18;
        long v43 = v19 == 16L ? this.t : v19;
        long v44 = v20 == 16L ? this.u : v20;
        long v45 = v21 == 16L ? this.v : v21;
        long v46 = v22 == 16L ? this.w : v22;
        return v23 == 16L ? new DatePickerColors(v24, v25, v26, v27, v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, this.x, this.takeOrElse$material3_release(textFieldColors0, new a() {
            {
                DatePickerColors.this = datePickerColors0;
                super(0);
            }

            public final TextFieldColors invoke() {
                return DatePickerColors.this.getDateTextFieldColors();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }), null) : new DatePickerColors(v24, v25, v26, v27, v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, v23, this.takeOrElse$material3_release(textFieldColors0, new a() {
            {
                DatePickerColors.this = datePickerColors0;
                super(0);
            }

            public final TextFieldColors invoke() {
                return DatePickerColors.this.getDateTextFieldColors();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }), null);
    }

    public static DatePickerColors copy-tNwlRmA$default(DatePickerColors datePickerColors0, long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, long v8, long v9, long v10, long v11, long v12, long v13, long v14, long v15, long v16, long v17, long v18, long v19, long v20, long v21, long v22, long v23, TextFieldColors textFieldColors0, int v24, Object object0) {
        long v25 = (v24 & 1) == 0 ? v : datePickerColors0.a;
        long v26 = (v24 & 2) == 0 ? v1 : datePickerColors0.b;
        long v27 = (v24 & 4) == 0 ? v2 : datePickerColors0.c;
        long v28 = (v24 & 8) == 0 ? v3 : datePickerColors0.d;
        long v29 = (v24 & 16) == 0 ? v4 : datePickerColors0.e;
        long v30 = (v24 & 0x20) == 0 ? v5 : datePickerColors0.f;
        long v31 = (v24 & 0x40) == 0 ? v6 : datePickerColors0.g;
        long v32 = (v24 & 0x80) == 0 ? v7 : datePickerColors0.h;
        long v33 = (v24 & 0x100) == 0 ? v8 : datePickerColors0.i;
        long v34 = (v24 & 0x200) == 0 ? v9 : datePickerColors0.j;
        long v35 = (v24 & 0x400) == 0 ? v10 : datePickerColors0.k;
        long v36 = (v24 & 0x800) == 0 ? v11 : datePickerColors0.l;
        long v37 = (v24 & 0x1000) == 0 ? v12 : datePickerColors0.m;
        long v38 = (v24 & 0x2000) == 0 ? v13 : datePickerColors0.n;
        long v39 = (v24 & 0x4000) == 0 ? v14 : datePickerColors0.o;
        long v40 = (v24 & 0x8000) == 0 ? v15 : datePickerColors0.p;
        long v41 = (v24 & 0x10000) == 0 ? v16 : datePickerColors0.q;
        long v42 = (v24 & 0x20000) == 0 ? v17 : datePickerColors0.r;
        long v43 = (v24 & 0x40000) == 0 ? v18 : datePickerColors0.s;
        long v44 = (v24 & 0x80000) == 0 ? v19 : datePickerColors0.t;
        long v45 = (v24 & 0x100000) == 0 ? v20 : datePickerColors0.u;
        long v46 = (v24 & 0x200000) == 0 ? v21 : datePickerColors0.v;
        long v47 = (v24 & 0x400000) == 0 ? v22 : datePickerColors0.w;
        long v48 = (v24 & 0x800000) == 0 ? v23 : datePickerColors0.x;
        return (v24 & 0x1000000) == 0 ? datePickerColors0.copy-tNwlRmA(v25, v26, v27, v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, v47, v48, textFieldColors0) : datePickerColors0.copy-tNwlRmA(v25, v26, v27, v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, v47, v48, datePickerColors0.y);
    }

    public final a2 dayContainerColor$material3_release(boolean z, boolean z1, boolean z2, o o0, int v) {
        a2 a20;
        long v1;
        if(!z) {
            v1 = b0.Companion.getTransparent-0d7_KjU();
        }
        else if(z1) {
            v1 = this.r;
        }
        else {
            v1 = this.s;
        }
        if(z2) {
            ((androidx.compose.runtime.s)o0).startReplaceGroup(0xF30B4D33);
            a20 = e0.animateColorAsState-euL9pac(v1, f.tween$default(100, 0, null, 6, null), null, null, ((androidx.compose.runtime.s)o0), 0, 12);
            ((androidx.compose.runtime.s)o0).endReplaceGroup();
            return a20;
        }
        ((androidx.compose.runtime.s)o0).startReplaceGroup(0xF30D0F2F);
        a20 = N1.rememberUpdatedState(b0.box-impl(v1), ((androidx.compose.runtime.s)o0), 0);
        ((androidx.compose.runtime.s)o0).endReplaceGroup();
        return a20;
    }

    public final a2 dayContentColor$material3_release(boolean z, boolean z1, boolean z2, boolean z3, o o0, int v) {
        a2 a20;
        long v1;
        if(z1 && z3) {
            v1 = this.p;
        }
        else if(z1 && !z3) {
            v1 = this.q;
        }
        else if(!z2 || !z3) {
            v1 = this.o;
            if(!z2 || z3) {
                if(z) {
                    v1 = this.t;
                }
                else if(z3) {
                    v1 = this.n;
                }
            }
        }
        else {
            v1 = this.w;
        }
        if(z2) {
            ((androidx.compose.runtime.s)o0).startReplaceGroup(-828303257);
            a20 = N1.rememberUpdatedState(b0.box-impl(v1), ((androidx.compose.runtime.s)o0), 0);
            ((androidx.compose.runtime.s)o0).endReplaceGroup();
            return a20;
        }
        ((androidx.compose.runtime.s)o0).startReplaceGroup(0xCEA209DD);
        a20 = e0.animateColorAsState-euL9pac(v1, f.tween$default(100, 0, null, 6, null), null, null, ((androidx.compose.runtime.s)o0), 0, 12);
        ((androidx.compose.runtime.s)o0).endReplaceGroup();
        return a20;
    }

    @Override
    public boolean equals(Object object0) {
        if(!(object0 instanceof DatePickerColors)) {
            return false;
        }
        DatePickerColors datePickerColors0 = (DatePickerColors)object0;
        if(!b0.equals-impl0(this.a, datePickerColors0.a)) {
            return false;
        }
        if(!b0.equals-impl0(this.b, datePickerColors0.b)) {
            return false;
        }
        if(!b0.equals-impl0(this.c, datePickerColors0.c)) {
            return false;
        }
        if(!b0.equals-impl0(this.d, datePickerColors0.d)) {
            return false;
        }
        if(!b0.equals-impl0(this.e, datePickerColors0.e)) {
            return false;
        }
        if(!b0.equals-impl0(this.g, datePickerColors0.g)) {
            return false;
        }
        if(!b0.equals-impl0(this.h, datePickerColors0.h)) {
            return false;
        }
        if(!b0.equals-impl0(this.i, datePickerColors0.i)) {
            return false;
        }
        if(!b0.equals-impl0(this.j, datePickerColors0.j)) {
            return false;
        }
        if(!b0.equals-impl0(this.k, datePickerColors0.k)) {
            return false;
        }
        if(!b0.equals-impl0(this.l, datePickerColors0.l)) {
            return false;
        }
        if(!b0.equals-impl0(this.m, datePickerColors0.m)) {
            return false;
        }
        if(!b0.equals-impl0(this.n, datePickerColors0.n)) {
            return false;
        }
        if(!b0.equals-impl0(this.o, datePickerColors0.o)) {
            return false;
        }
        if(!b0.equals-impl0(this.p, datePickerColors0.p)) {
            return false;
        }
        if(!b0.equals-impl0(this.q, datePickerColors0.q)) {
            return false;
        }
        if(!b0.equals-impl0(this.r, datePickerColors0.r)) {
            return false;
        }
        if(!b0.equals-impl0(this.s, datePickerColors0.s)) {
            return false;
        }
        if(!b0.equals-impl0(this.t, datePickerColors0.t)) {
            return false;
        }
        if(!b0.equals-impl0(this.u, datePickerColors0.u)) {
            return false;
        }
        return b0.equals-impl0(this.v, datePickerColors0.v) ? b0.equals-impl0(this.w, datePickerColors0.w) : false;
    }

    public final long getContainerColor-0d7_KjU() {
        return this.a;
    }

    public final long getCurrentYearContentColor-0d7_KjU() {
        return this.i;
    }

    public final TextFieldColors getDateTextFieldColors() {
        return this.y;
    }

    public final long getDayContentColor-0d7_KjU() {
        return this.n;
    }

    public final long getDayInSelectionRangeContainerColor-0d7_KjU() {
        return this.v;
    }

    public final long getDayInSelectionRangeContentColor-0d7_KjU() {
        return this.w;
    }

    public final long getDisabledDayContentColor-0d7_KjU() {
        return this.o;
    }

    public final long getDisabledSelectedDayContainerColor-0d7_KjU() {
        return this.s;
    }

    public final long getDisabledSelectedDayContentColor-0d7_KjU() {
        return this.q;
    }

    public final long getDisabledSelectedYearContainerColor-0d7_KjU() {
        return this.m;
    }

    public final long getDisabledSelectedYearContentColor-0d7_KjU() {
        return this.k;
    }

    public final long getDisabledYearContentColor-0d7_KjU() {
        return this.h;
    }

    public final long getDividerColor-0d7_KjU() {
        return this.x;
    }

    public final long getHeadlineContentColor-0d7_KjU() {
        return this.c;
    }

    public final long getNavigationContentColor-0d7_KjU() {
        return this.f;
    }

    public final long getSelectedDayContainerColor-0d7_KjU() {
        return this.r;
    }

    public final long getSelectedDayContentColor-0d7_KjU() {
        return this.p;
    }

    public final long getSelectedYearContainerColor-0d7_KjU() {
        return this.l;
    }

    public final long getSelectedYearContentColor-0d7_KjU() {
        return this.j;
    }

    public final long getSubheadContentColor-0d7_KjU() {
        return this.e;
    }

    public final long getTitleContentColor-0d7_KjU() {
        return this.b;
    }

    public final long getTodayContentColor-0d7_KjU() {
        return this.t;
    }

    public final long getTodayDateBorderColor-0d7_KjU() {
        return this.u;
    }

    public final long getWeekdayContentColor-0d7_KjU() {
        return this.d;
    }

    public final long getYearContentColor-0d7_KjU() {
        return this.g;
    }

    @Override
    public int hashCode() {
        return b0.hashCode-impl(this.w) + j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(b0.hashCode-impl(this.a) * 0x1F, 0x1F, this.b), 0x1F, this.c), 0x1F, this.d), 0x1F, this.e), 0x1F, this.g), 0x1F, this.h), 0x1F, this.i), 0x1F, this.j), 0x1F, this.k), 0x1F, this.l), 0x1F, this.m), 0x1F, this.n), 0x1F, this.o), 0x1F, this.p), 0x1F, this.q), 0x1F, this.r), 0x1F, this.s), 0x1F, this.t), 0x1F, this.u), 0x1F, this.v);
    }

    public final TextFieldColors takeOrElse$material3_release(TextFieldColors textFieldColors0, a a0) {
        return textFieldColors0 == null ? ((TextFieldColors)a0.invoke()) : textFieldColors0;
    }

    public final a2 yearContainerColor$material3_release(boolean z, boolean z1, o o0, int v) {
        if(z) {
            return z1 ? e0.animateColorAsState-euL9pac(this.l, f.tween$default(100, 0, null, 6, null), null, null, o0, 0, 12) : e0.animateColorAsState-euL9pac(this.m, f.tween$default(100, 0, null, 6, null), null, null, o0, 0, 12);
        }
        return e0.animateColorAsState-euL9pac(b0.Companion.getTransparent-0d7_KjU(), f.tween$default(100, 0, null, 6, null), null, null, o0, 0, 12);
    }

    public final a2 yearContentColor$material3_release(boolean z, boolean z1, boolean z2, o o0, int v) {
        if(z1 && z2) {
            return e0.animateColorAsState-euL9pac(this.j, f.tween$default(100, 0, null, 6, null), null, null, o0, 0, 12);
        }
        if(z1 && !z2) {
            return e0.animateColorAsState-euL9pac(this.k, f.tween$default(100, 0, null, 6, null), null, null, o0, 0, 12);
        }
        if(z) {
            return e0.animateColorAsState-euL9pac(this.i, f.tween$default(100, 0, null, 6, null), null, null, o0, 0, 12);
        }
        return z2 ? e0.animateColorAsState-euL9pac(this.g, f.tween$default(100, 0, null, 6, null), null, null, o0, 0, 12) : e0.animateColorAsState-euL9pac(this.h, f.tween$default(100, 0, null, 6, null), null, null, o0, 0, 12);
    }
}

