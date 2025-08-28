package androidx.compose.material3;

import U7.a;
import androidx.compose.animation.j0;
import androidx.compose.foundation.text.selection.W;
import androidx.compose.ui.graphics.b0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class TextFieldColors {
    public static final int $stable;
    public final long A;
    public final long B;
    public final long C;
    public final long D;
    public final long E;
    public final long F;
    public final long G;
    public final long H;
    public final long I;
    public final long J;
    public final long K;
    public final long L;
    public final long M;
    public final long N;
    public final long O;
    public final long P;
    public final long Q;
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
    public final W k;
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
    public final long y;
    public final long z;

    public TextFieldColors(long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, long v8, long v9, W w0, long v10, long v11, long v12, long v13, long v14, long v15, long v16, long v17, long v18, long v19, long v20, long v21, long v22, long v23, long v24, long v25, long v26, long v27, long v28, long v29, long v30, long v31, long v32, long v33, long v34, long v35, long v36, long v37, long v38, long v39, long v40, long v41, s s0) {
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
        this.k = w0;
        this.l = v10;
        this.m = v11;
        this.n = v12;
        this.o = v13;
        this.p = v14;
        this.q = v15;
        this.r = v16;
        this.s = v17;
        this.t = v18;
        this.u = v19;
        this.v = v20;
        this.w = v21;
        this.x = v22;
        this.y = v23;
        this.z = v24;
        this.A = v25;
        this.B = v26;
        this.C = v27;
        this.D = v28;
        this.E = v29;
        this.F = v30;
        this.G = v31;
        this.H = v32;
        this.I = v33;
        this.J = v34;
        this.K = v35;
        this.L = v36;
        this.M = v37;
        this.N = v38;
        this.O = v39;
        this.P = v40;
        this.Q = v41;
    }

    public final long containerColor-XeAY9LY$material3_release(boolean z, boolean z1, boolean z2) {
        if(!z) {
            return this.g;
        }
        if(z1) {
            return this.h;
        }
        return z2 ? this.e : this.f;
    }

    public final TextFieldColors copy-ejIjP34(long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, long v8, long v9, W w0, long v10, long v11, long v12, long v13, long v14, long v15, long v16, long v17, long v18, long v19, long v20, long v21, long v22, long v23, long v24, long v25, long v26, long v27, long v28, long v29, long v30, long v31, long v32, long v33, long v34, long v35, long v36, long v37, long v38, long v39, long v40, long v41) {
        long v42 = v == 16L ? this.a : v;
        long v43 = v1 == 16L ? this.b : v1;
        long v44 = v2 == 16L ? this.c : v2;
        long v45 = v3 == 16L ? this.d : v3;
        long v46 = v4 == 16L ? this.e : v4;
        long v47 = v5 == 16L ? this.f : v5;
        long v48 = v6 == 16L ? this.g : v6;
        long v49 = v7 == 16L ? this.h : v7;
        long v50 = v8 == 16L ? this.i : v8;
        long v51 = v9 == 16L ? this.j : v9;
        W w1 = this.takeOrElse$material3_release(w0, new a() {
            {
                TextFieldColors.this = textFieldColors0;
                super(0);
            }

            public final W invoke() {
                return TextFieldColors.this.getTextSelectionColors();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        long v52 = v10 == 16L ? this.l : v10;
        long v53 = v11 == 16L ? this.m : v11;
        long v54 = v12 == 16L ? this.n : v12;
        long v55 = v13 == 16L ? this.o : v13;
        long v56 = v14 == 16L ? this.p : v14;
        long v57 = v15 == 16L ? this.q : v15;
        long v58 = v16 == 16L ? this.r : v16;
        long v59 = v17 == 16L ? this.s : v17;
        long v60 = v18 == 16L ? this.t : v18;
        long v61 = v19 == 16L ? this.u : v19;
        long v62 = v20 == 16L ? this.v : v20;
        long v63 = v21 == 16L ? this.w : v21;
        long v64 = v22 == 16L ? this.x : v22;
        long v65 = v23 == 16L ? this.y : v23;
        long v66 = v24 == 16L ? this.z : v24;
        long v67 = v25 == 16L ? this.A : v25;
        long v68 = v26 == 16L ? this.B : v26;
        long v69 = v27 == 16L ? this.C : v27;
        long v70 = v28 == 16L ? this.D : v28;
        long v71 = v29 == 16L ? this.E : v29;
        long v72 = v30 == 16L ? this.F : v30;
        long v73 = v31 == 16L ? this.G : v31;
        long v74 = v32 == 16L ? this.H : v32;
        long v75 = v33 == 16L ? this.I : v33;
        long v76 = v34 == 16L ? this.J : v34;
        long v77 = v35 == 16L ? this.K : v35;
        long v78 = v36 == 16L ? this.L : v36;
        long v79 = v37 == 16L ? this.M : v37;
        long v80 = v38 == 16L ? this.N : v38;
        long v81 = v39 == 16L ? this.O : v39;
        long v82 = v40 == 16L ? this.P : v40;
        return v41 == 16L ? new TextFieldColors(v42, v43, v44, v45, v46, v47, v48, v49, v50, v51, w1, v52, v53, v54, v55, v56, v57, v58, v59, v60, v61, v62, v63, v64, v65, v66, v67, v68, v69, v70, v71, v72, v73, v74, v75, v76, v77, v78, v79, v80, v81, v82, this.Q, null) : new TextFieldColors(v42, v43, v44, v45, v46, v47, v48, v49, v50, v51, w1, v52, v53, v54, v55, v56, v57, v58, v59, v60, v61, v62, v63, v64, v65, v66, v67, v68, v69, v70, v71, v72, v73, v74, v75, v76, v77, v78, v79, v80, v81, v82, v41, null);
    }

    public static TextFieldColors copy-ejIjP34$default(TextFieldColors textFieldColors0, long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, long v8, long v9, W w0, long v10, long v11, long v12, long v13, long v14, long v15, long v16, long v17, long v18, long v19, long v20, long v21, long v22, long v23, long v24, long v25, long v26, long v27, long v28, long v29, long v30, long v31, long v32, long v33, long v34, long v35, long v36, long v37, long v38, long v39, long v40, long v41, int v42, int v43, Object object0) {
        long v44 = (v42 & 1) == 0 ? v : textFieldColors0.a;
        long v45 = (v42 & 2) == 0 ? v1 : textFieldColors0.b;
        long v46 = (v42 & 4) == 0 ? v2 : textFieldColors0.c;
        long v47 = (v42 & 8) == 0 ? v3 : textFieldColors0.d;
        long v48 = (v42 & 16) == 0 ? v4 : textFieldColors0.e;
        long v49 = (v42 & 0x20) == 0 ? v5 : textFieldColors0.f;
        long v50 = (v42 & 0x40) == 0 ? v6 : textFieldColors0.g;
        long v51 = (v42 & 0x80) == 0 ? v7 : textFieldColors0.h;
        long v52 = (v42 & 0x100) == 0 ? v8 : textFieldColors0.i;
        long v53 = (v42 & 0x200) == 0 ? v9 : textFieldColors0.j;
        W w1 = (v42 & 0x400) == 0 ? w0 : textFieldColors0.k;
        long v54 = (v42 & 0x800) == 0 ? v10 : textFieldColors0.l;
        long v55 = (v42 & 0x1000) == 0 ? v11 : textFieldColors0.m;
        long v56 = (v42 & 0x2000) == 0 ? v12 : textFieldColors0.n;
        long v57 = (v42 & 0x4000) == 0 ? v13 : textFieldColors0.o;
        long v58 = (0x8000 & v42) == 0 ? v14 : textFieldColors0.p;
        long v59 = (0x10000 & v42) == 0 ? v15 : textFieldColors0.q;
        long v60 = (0x20000 & v42) == 0 ? v16 : textFieldColors0.r;
        long v61 = (0x40000 & v42) == 0 ? v17 : textFieldColors0.s;
        long v62 = (0x80000 & v42) == 0 ? v18 : textFieldColors0.t;
        long v63 = (0x100000 & v42) == 0 ? v19 : textFieldColors0.u;
        long v64 = (0x200000 & v42) == 0 ? v20 : textFieldColors0.v;
        long v65 = (0x400000 & v42) == 0 ? v21 : textFieldColors0.w;
        long v66 = (0x800000 & v42) == 0 ? v22 : textFieldColors0.x;
        long v67 = (0x1000000 & v42) == 0 ? v23 : textFieldColors0.y;
        long v68 = (0x2000000 & v42) == 0 ? v24 : textFieldColors0.z;
        long v69 = (0x4000000 & v42) == 0 ? v25 : textFieldColors0.A;
        long v70 = (0x8000000 & v42) == 0 ? v26 : textFieldColors0.B;
        long v71 = (0x10000000 & v42) == 0 ? v27 : textFieldColors0.C;
        long v72 = (0x20000000 & v42) == 0 ? v28 : textFieldColors0.D;
        long v73 = (0x40000000 & v42) == 0 ? v29 : textFieldColors0.E;
        long v74 = (v42 & 0x80000000) == 0 ? v30 : textFieldColors0.F;
        long v75 = (v43 & 1) == 0 ? v31 : textFieldColors0.G;
        long v76 = (v43 & 2) == 0 ? v32 : textFieldColors0.H;
        long v77 = (v43 & 4) == 0 ? v33 : textFieldColors0.I;
        long v78 = (v43 & 8) == 0 ? v34 : textFieldColors0.J;
        long v79 = (v43 & 16) == 0 ? v35 : textFieldColors0.K;
        long v80 = (v43 & 0x20) == 0 ? v36 : textFieldColors0.L;
        long v81 = (v43 & 0x40) == 0 ? v37 : textFieldColors0.M;
        long v82 = (v43 & 0x80) == 0 ? v38 : textFieldColors0.N;
        long v83 = (v43 & 0x100) == 0 ? v39 : textFieldColors0.O;
        long v84 = (v43 & 0x200) == 0 ? v40 : textFieldColors0.P;
        return (v43 & 0x400) == 0 ? textFieldColors0.copy-ejIjP34(v44, v45, v46, v47, v48, v49, v50, v51, v52, v53, w1, v54, v55, v56, v57, v58, v59, v60, v61, v62, v63, v64, v65, v66, v67, v68, v69, v70, v71, v72, v73, v74, v75, v76, v77, v78, v79, v80, v81, v82, v83, v84, v41) : textFieldColors0.copy-ejIjP34(v44, v45, v46, v47, v48, v49, v50, v51, v52, v53, w1, v54, v55, v56, v57, v58, v59, v60, v61, v62, v63, v64, v65, v66, v67, v68, v69, v70, v71, v72, v73, v74, v75, v76, v77, v78, v79, v80, v81, v82, v83, v84, textFieldColors0.Q);
    }

    // 去混淆评级： 低(20)
    public final long cursorColor-vNxB06k$material3_release(boolean z) {
        return z ? this.j : this.i;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null && object0 instanceof TextFieldColors) {
            TextFieldColors textFieldColors0 = (TextFieldColors)object0;
            if(!b0.equals-impl0(this.a, textFieldColors0.a)) {
                return false;
            }
            if(!b0.equals-impl0(this.b, textFieldColors0.b)) {
                return false;
            }
            if(!b0.equals-impl0(this.c, textFieldColors0.c)) {
                return false;
            }
            if(!b0.equals-impl0(this.d, textFieldColors0.d)) {
                return false;
            }
            if(!b0.equals-impl0(this.e, textFieldColors0.e)) {
                return false;
            }
            if(!b0.equals-impl0(this.f, textFieldColors0.f)) {
                return false;
            }
            if(!b0.equals-impl0(this.g, textFieldColors0.g)) {
                return false;
            }
            if(!b0.equals-impl0(this.h, textFieldColors0.h)) {
                return false;
            }
            if(!b0.equals-impl0(this.i, textFieldColors0.i)) {
                return false;
            }
            if(!b0.equals-impl0(this.j, textFieldColors0.j)) {
                return false;
            }
            if(!A.areEqual(this.k, textFieldColors0.k)) {
                return false;
            }
            if(!b0.equals-impl0(this.l, textFieldColors0.l)) {
                return false;
            }
            if(!b0.equals-impl0(this.m, textFieldColors0.m)) {
                return false;
            }
            if(!b0.equals-impl0(this.n, textFieldColors0.n)) {
                return false;
            }
            if(!b0.equals-impl0(this.o, textFieldColors0.o)) {
                return false;
            }
            if(!b0.equals-impl0(this.p, textFieldColors0.p)) {
                return false;
            }
            if(!b0.equals-impl0(this.q, textFieldColors0.q)) {
                return false;
            }
            if(!b0.equals-impl0(this.r, textFieldColors0.r)) {
                return false;
            }
            if(!b0.equals-impl0(this.s, textFieldColors0.s)) {
                return false;
            }
            if(!b0.equals-impl0(this.t, textFieldColors0.t)) {
                return false;
            }
            if(!b0.equals-impl0(this.u, textFieldColors0.u)) {
                return false;
            }
            if(!b0.equals-impl0(this.v, textFieldColors0.v)) {
                return false;
            }
            if(!b0.equals-impl0(this.w, textFieldColors0.w)) {
                return false;
            }
            if(!b0.equals-impl0(this.x, textFieldColors0.x)) {
                return false;
            }
            if(!b0.equals-impl0(this.y, textFieldColors0.y)) {
                return false;
            }
            if(!b0.equals-impl0(this.z, textFieldColors0.z)) {
                return false;
            }
            if(!b0.equals-impl0(this.A, textFieldColors0.A)) {
                return false;
            }
            if(!b0.equals-impl0(this.B, textFieldColors0.B)) {
                return false;
            }
            if(!b0.equals-impl0(this.C, textFieldColors0.C)) {
                return false;
            }
            if(!b0.equals-impl0(this.D, textFieldColors0.D)) {
                return false;
            }
            if(!b0.equals-impl0(this.E, textFieldColors0.E)) {
                return false;
            }
            if(!b0.equals-impl0(this.F, textFieldColors0.F)) {
                return false;
            }
            if(!b0.equals-impl0(this.G, textFieldColors0.G)) {
                return false;
            }
            if(!b0.equals-impl0(this.H, textFieldColors0.H)) {
                return false;
            }
            if(!b0.equals-impl0(this.I, textFieldColors0.I)) {
                return false;
            }
            if(!b0.equals-impl0(this.J, textFieldColors0.J)) {
                return false;
            }
            if(!b0.equals-impl0(this.K, textFieldColors0.K)) {
                return false;
            }
            if(!b0.equals-impl0(this.L, textFieldColors0.L)) {
                return false;
            }
            if(!b0.equals-impl0(this.M, textFieldColors0.M)) {
                return false;
            }
            if(!b0.equals-impl0(this.N, textFieldColors0.N)) {
                return false;
            }
            if(!b0.equals-impl0(this.O, textFieldColors0.O)) {
                return false;
            }
            return b0.equals-impl0(this.P, textFieldColors0.P) ? b0.equals-impl0(this.Q, textFieldColors0.Q) : false;
        }
        return false;
    }

    public final long getCursorColor-0d7_KjU() {
        return this.i;
    }

    public final long getDisabledContainerColor-0d7_KjU() {
        return this.g;
    }

    public final long getDisabledIndicatorColor-0d7_KjU() {
        return this.n;
    }

    public final long getDisabledLabelColor-0d7_KjU() {
        return this.z;
    }

    public final long getDisabledLeadingIconColor-0d7_KjU() {
        return this.r;
    }

    public final long getDisabledPlaceholderColor-0d7_KjU() {
        return this.D;
    }

    public final long getDisabledPrefixColor-0d7_KjU() {
        return this.L;
    }

    public final long getDisabledSuffixColor-0d7_KjU() {
        return this.P;
    }

    public final long getDisabledSupportingTextColor-0d7_KjU() {
        return this.H;
    }

    public final long getDisabledTextColor-0d7_KjU() {
        return this.c;
    }

    public final long getDisabledTrailingIconColor-0d7_KjU() {
        return this.v;
    }

    public final long getErrorContainerColor-0d7_KjU() {
        return this.h;
    }

    public final long getErrorCursorColor-0d7_KjU() {
        return this.j;
    }

    public final long getErrorIndicatorColor-0d7_KjU() {
        return this.o;
    }

    public final long getErrorLabelColor-0d7_KjU() {
        return this.A;
    }

    public final long getErrorLeadingIconColor-0d7_KjU() {
        return this.s;
    }

    public final long getErrorPlaceholderColor-0d7_KjU() {
        return this.E;
    }

    public final long getErrorPrefixColor-0d7_KjU() {
        return this.M;
    }

    public final long getErrorSuffixColor-0d7_KjU() {
        return this.Q;
    }

    public final long getErrorSupportingTextColor-0d7_KjU() {
        return this.I;
    }

    public final long getErrorTextColor-0d7_KjU() {
        return this.d;
    }

    public final long getErrorTrailingIconColor-0d7_KjU() {
        return this.w;
    }

    public final long getFocusedContainerColor-0d7_KjU() {
        return this.e;
    }

    public final long getFocusedIndicatorColor-0d7_KjU() {
        return this.l;
    }

    public final long getFocusedLabelColor-0d7_KjU() {
        return this.x;
    }

    public final long getFocusedLeadingIconColor-0d7_KjU() {
        return this.p;
    }

    public final long getFocusedPlaceholderColor-0d7_KjU() {
        return this.B;
    }

    public final long getFocusedPrefixColor-0d7_KjU() {
        return this.J;
    }

    public final long getFocusedSuffixColor-0d7_KjU() {
        return this.N;
    }

    public final long getFocusedSupportingTextColor-0d7_KjU() {
        return this.F;
    }

    public final long getFocusedTextColor-0d7_KjU() {
        return this.a;
    }

    public final long getFocusedTrailingIconColor-0d7_KjU() {
        return this.t;
    }

    public final W getTextSelectionColors() {
        return this.k;
    }

    public final long getUnfocusedContainerColor-0d7_KjU() {
        return this.f;
    }

    public final long getUnfocusedIndicatorColor-0d7_KjU() {
        return this.m;
    }

    public final long getUnfocusedLabelColor-0d7_KjU() {
        return this.y;
    }

    public final long getUnfocusedLeadingIconColor-0d7_KjU() {
        return this.q;
    }

    public final long getUnfocusedPlaceholderColor-0d7_KjU() {
        return this.C;
    }

    public final long getUnfocusedPrefixColor-0d7_KjU() {
        return this.K;
    }

    public final long getUnfocusedSuffixColor-0d7_KjU() {
        return this.O;
    }

    public final long getUnfocusedSupportingTextColor-0d7_KjU() {
        return this.G;
    }

    public final long getUnfocusedTextColor-0d7_KjU() {
        return this.b;
    }

    public final long getUnfocusedTrailingIconColor-0d7_KjU() {
        return this.u;
    }

    @Override
    public int hashCode() {
        return b0.hashCode-impl(this.Q) + j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d((this.k.hashCode() + j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(b0.hashCode-impl(this.a) * 0x1F, 0x1F, this.b), 0x1F, this.c), 0x1F, this.d), 0x1F, this.e), 0x1F, this.f), 0x1F, this.g), 0x1F, this.h), 0x1F, this.i), 0x1F, this.j)) * 0x1F, 0x1F, this.l), 0x1F, this.m), 0x1F, this.n), 0x1F, this.o), 0x1F, this.p), 0x1F, this.q), 0x1F, this.r), 0x1F, this.s), 0x1F, this.t), 0x1F, this.u), 0x1F, this.v), 0x1F, this.w), 0x1F, this.x), 0x1F, this.y), 0x1F, this.z), 0x1F, this.A), 0x1F, this.B), 0x1F, this.C), 0x1F, this.D), 0x1F, this.E), 0x1F, this.F), 0x1F, this.G), 0x1F, this.H), 0x1F, this.I), 0x1F, this.J), 0x1F, this.K), 0x1F, this.L), 0x1F, this.M), 0x1F, this.N), 0x1F, this.O), 0x1F, this.P);
    }

    public final long indicatorColor-XeAY9LY$material3_release(boolean z, boolean z1, boolean z2) {
        if(!z) {
            return this.n;
        }
        if(z1) {
            return this.o;
        }
        return z2 ? this.l : this.m;
    }

    public final long labelColor-XeAY9LY$material3_release(boolean z, boolean z1, boolean z2) {
        if(!z) {
            return this.z;
        }
        if(z1) {
            return this.A;
        }
        return z2 ? this.x : this.y;
    }

    public final long leadingIconColor-XeAY9LY$material3_release(boolean z, boolean z1, boolean z2) {
        if(!z) {
            return this.r;
        }
        if(z1) {
            return this.s;
        }
        return z2 ? this.p : this.q;
    }

    public final long placeholderColor-XeAY9LY$material3_release(boolean z, boolean z1, boolean z2) {
        if(!z) {
            return this.D;
        }
        if(z1) {
            return this.E;
        }
        return z2 ? this.B : this.C;
    }

    public final long prefixColor-XeAY9LY$material3_release(boolean z, boolean z1, boolean z2) {
        if(!z) {
            return this.L;
        }
        if(z1) {
            return this.M;
        }
        return z2 ? this.J : this.K;
    }

    public final long suffixColor-XeAY9LY$material3_release(boolean z, boolean z1, boolean z2) {
        if(!z) {
            return this.P;
        }
        if(z1) {
            return this.Q;
        }
        return z2 ? this.N : this.O;
    }

    public final long supportingTextColor-XeAY9LY$material3_release(boolean z, boolean z1, boolean z2) {
        if(!z) {
            return this.H;
        }
        if(z1) {
            return this.I;
        }
        return z2 ? this.F : this.G;
    }

    public final W takeOrElse$material3_release(W w0, a a0) {
        return w0 == null ? ((W)a0.invoke()) : w0;
    }

    public final long textColor-XeAY9LY$material3_release(boolean z, boolean z1, boolean z2) {
        if(!z) {
            return this.c;
        }
        if(z1) {
            return this.d;
        }
        return z2 ? this.a : this.b;
    }

    public final long trailingIconColor-XeAY9LY$material3_release(boolean z, boolean z1, boolean z2) {
        if(!z) {
            return this.v;
        }
        if(z1) {
            return this.w;
        }
        return z2 ? this.t : this.u;
    }
}

