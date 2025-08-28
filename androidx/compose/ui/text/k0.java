package androidx.compose.ui.text;

import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.j;
import androidx.compose.ui.graphics.u1;
import androidx.compose.ui.text.font.H;
import androidx.compose.ui.text.font.J;
import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.font.t;
import androidx.compose.ui.text.style.B;
import androidx.compose.ui.text.style.G;
import androidx.compose.ui.text.style.O;
import androidx.compose.ui.text.style.TextForegroundStyle;
import androidx.compose.ui.text.style.b;
import androidx.compose.ui.text.style.o;
import androidx.compose.ui.text.style.v;
import androidx.compose.ui.text.style.x;
import androidx.compose.ui.text.style.z;
import f0.g;
import g0.E;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class k0 {
    public static final int $stable;
    public static final j0 Companion;
    public final S a;
    public final C b;
    public final M c;
    public static final k0 d;

    static {
        k0.Companion = new j0(null);
        k0.d = new k0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFF, null);
    }

    public k0(long v, long v1, T t0, H h0, J j0, t t1, String s, long v2, b b0, G g0, g g1, long v3, z z0, u1 u10, j j1, int v4, int v5, long v6, androidx.compose.ui.text.style.J j2, M m0, v v7, int v8, int v9, O o0, int v10, s s1) {
        long v11 = (v10 & 1) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU();
        long v12 = (v10 & 2) == 0 ? v1 : E.Companion.getUnspecified-XSAIIZE();
        long v13 = (v10 & 0x80) == 0 ? v2 : E.Companion.getUnspecified-XSAIIZE();
        long v14 = (v10 & 0x800) == 0 ? v3 : b0.Companion.getUnspecified-0d7_KjU();
        int v15 = (v10 & 0x8000) == 0 ? v4 : x.Companion.getUnspecified-e0LSkKk();
        int v16 = (v10 & 0x10000) == 0 ? v5 : B.Companion.getUnspecified-s_7X-co();
        long v17 = (v10 & 0x20000) == 0 ? v6 : E.Companion.getUnspecified-XSAIIZE();
        int v18 = (v10 & 0x400000) == 0 ? v9 : androidx.compose.ui.text.style.g.Companion.getUnspecified-vmbZdU8();
        this(v11, v12, ((v10 & 4) == 0 ? t0 : null), ((v10 & 8) == 0 ? h0 : null), ((v10 & 16) == 0 ? j0 : null), ((v10 & 0x20) == 0 ? t1 : null), ((v10 & 0x40) == 0 ? s : null), v13, ((v10 & 0x100) == 0 ? b0 : null), ((v10 & 0x200) == 0 ? g0 : null), ((v10 & 0x400) == 0 ? g1 : null), v14, ((v10 & 0x1000) == 0 ? z0 : null), ((v10 & 0x2000) == 0 ? u10 : null), ((v10 & 0x4000) == 0 ? j1 : null), v15, v16, v17, ((v10 & 0x40000) == 0 ? j2 : null), ((v10 & 0x80000) == 0 ? m0 : null), ((v10 & 0x100000) == 0 ? v7 : null), ((v10 & 0x200000) == 0 ? v8 : o.Companion.getUnspecified-rAG3T2k()), v18, ((v10 & 0x800000) == 0 ? o0 : null), null);
    }

    public k0(long v, long v1, T t0, H h0, J j0, t t1, String s, long v2, b b0, G g0, g g1, long v3, z z0, u1 u10, j j1, int v4, int v5, long v6, androidx.compose.ui.text.style.J j2, M m0, v v7, int v8, int v9, O o0, s s1) {
        I i0 = null;
        S s2 = new S(v, v1, t0, h0, j0, t1, s, v2, b0, g0, g1, v3, z0, u10, (m0 == null ? null : m0.getSpanStyle()), j1, null);
        if(m0 != null) {
            i0 = m0.getParagraphStyle();
        }
        this(s2, new C(v4, v5, v6, j2, i0, v7, v8, v9, o0, null), m0);
    }

    public k0(long v, long v1, T t0, H h0, J j0, t t1, String s, long v2, b b0, G g0, g g1, long v3, z z0, u1 u10, j j1, x x0, B b1, long v4, androidx.compose.ui.text.style.J j2, M m0, v v5, o o0, androidx.compose.ui.text.style.g g2, O o1, int v6, s s1) {
        this(((v6 & 1) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU()), ((v6 & 2) == 0 ? v1 : E.Companion.getUnspecified-XSAIIZE()), ((v6 & 4) == 0 ? t0 : null), ((v6 & 8) == 0 ? h0 : null), ((v6 & 16) == 0 ? j0 : null), ((v6 & 0x20) == 0 ? t1 : null), ((v6 & 0x40) == 0 ? s : null), ((v6 & 0x80) == 0 ? v2 : E.Companion.getUnspecified-XSAIIZE()), ((v6 & 0x100) == 0 ? b0 : null), ((v6 & 0x200) == 0 ? g0 : null), ((v6 & 0x400) == 0 ? g1 : null), ((v6 & 0x800) == 0 ? v3 : b0.Companion.getUnspecified-0d7_KjU()), ((v6 & 0x1000) == 0 ? z0 : null), ((v6 & 0x2000) == 0 ? u10 : null), ((v6 & 0x4000) == 0 ? j1 : null), ((v6 & 0x8000) == 0 ? x0 : null), ((v6 & 0x10000) == 0 ? b1 : null), ((v6 & 0x20000) == 0 ? v4 : E.Companion.getUnspecified-XSAIIZE()), ((v6 & 0x40000) == 0 ? j2 : null), ((v6 & 0x80000) == 0 ? m0 : null), ((v6 & 0x100000) == 0 ? v5 : null), ((v6 & 0x200000) == 0 ? o0 : null), ((v6 & 0x400000) == 0 ? g2 : null), ((v6 & 0x800000) == 0 ? o1 : null), null);
    }

    @f
    public k0(long v, long v1, T t0, H h0, J j0, t t1, String s, long v2, b b0, G g0, g g1, long v3, z z0, u1 u10, j j1, x x0, B b1, long v4, androidx.compose.ui.text.style.J j2, M m0, v v5, o o0, androidx.compose.ui.text.style.g g2, O o1, s s1) {
        I i0 = null;
        S s2 = new S(v, v1, t0, h0, j0, t1, s, v2, b0, g0, g1, v3, z0, u10, (m0 == null ? null : m0.getSpanStyle()), j1, null);
        int v6 = x0 == null ? x.Companion.getUnspecified-e0LSkKk() : x0.unbox-impl();
        int v7 = b1 == null ? B.Companion.getUnspecified-s_7X-co() : b1.unbox-impl();
        if(m0 != null) {
            i0 = m0.getParagraphStyle();
        }
        this(s2, new C(v6, v7, v4, j2, i0, v5, (o0 == null ? o.Companion.getUnspecified-rAG3T2k() : o0.unbox-impl()), (g2 == null ? androidx.compose.ui.text.style.g.Companion.getUnspecified-vmbZdU8() : g2.unbox-impl()), o1, null), m0);
    }

    public k0(long v, long v1, T t0, H h0, J j0, t t1, String s, long v2, b b0, G g0, g g1, long v3, z z0, u1 u10, x x0, B b1, long v4, androidx.compose.ui.text.style.J j1, int v5, s s1) {
        this(((v5 & 1) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU()), ((v5 & 2) == 0 ? v1 : E.Companion.getUnspecified-XSAIIZE()), ((v5 & 4) == 0 ? t0 : null), ((v5 & 8) == 0 ? h0 : null), ((v5 & 16) == 0 ? j0 : null), ((v5 & 0x20) == 0 ? t1 : null), ((v5 & 0x40) == 0 ? s : null), ((v5 & 0x80) == 0 ? v2 : E.Companion.getUnspecified-XSAIIZE()), ((v5 & 0x100) == 0 ? b0 : null), ((v5 & 0x200) == 0 ? g0 : null), ((v5 & 0x400) == 0 ? g1 : null), ((v5 & 0x800) == 0 ? v3 : b0.Companion.getUnspecified-0d7_KjU()), ((v5 & 0x1000) == 0 ? z0 : null), ((v5 & 0x2000) == 0 ? u10 : null), ((v5 & 0x4000) == 0 ? x0 : null), ((v5 & 0x8000) == 0 ? b1 : null), ((v5 & 0x10000) == 0 ? v4 : E.Companion.getUnspecified-XSAIIZE()), ((v5 & 0x20000) == 0 ? j1 : null), null);
    }

    public k0(long v, long v1, T t0, H h0, J j0, t t1, String s, long v2, b b0, G g0, g g1, long v3, z z0, u1 u10, x x0, B b1, long v4, androidx.compose.ui.text.style.J j1, M m0, v v5, int v6, s s1) {
        this(((v6 & 1) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU()), ((v6 & 2) == 0 ? v1 : E.Companion.getUnspecified-XSAIIZE()), ((v6 & 4) == 0 ? t0 : null), ((v6 & 8) == 0 ? h0 : null), ((v6 & 16) == 0 ? j0 : null), ((v6 & 0x20) == 0 ? t1 : null), ((v6 & 0x40) == 0 ? s : null), ((v6 & 0x80) == 0 ? v2 : E.Companion.getUnspecified-XSAIIZE()), ((v6 & 0x100) == 0 ? b0 : null), ((v6 & 0x200) == 0 ? g0 : null), ((v6 & 0x400) == 0 ? g1 : null), ((v6 & 0x800) == 0 ? v3 : b0.Companion.getUnspecified-0d7_KjU()), ((v6 & 0x1000) == 0 ? z0 : null), ((v6 & 0x2000) == 0 ? u10 : null), ((v6 & 0x4000) == 0 ? x0 : null), ((v6 & 0x8000) == 0 ? b1 : null), ((v6 & 0x10000) == 0 ? v4 : E.Companion.getUnspecified-XSAIIZE()), ((v6 & 0x20000) == 0 ? j1 : null), ((v6 & 0x40000) == 0 ? m0 : null), ((v6 & 0x80000) == 0 ? v5 : null), null);
    }

    public k0(long v, long v1, T t0, H h0, J j0, t t1, String s, long v2, b b0, G g0, g g1, long v3, z z0, u1 u10, x x0, B b1, long v4, androidx.compose.ui.text.style.J j1, M m0, v v5, o o0, androidx.compose.ui.text.style.g g2, int v6, s s1) {
        this(((v6 & 1) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU()), ((v6 & 2) == 0 ? v1 : E.Companion.getUnspecified-XSAIIZE()), ((v6 & 4) == 0 ? t0 : null), ((v6 & 8) == 0 ? h0 : null), ((v6 & 16) == 0 ? j0 : null), ((v6 & 0x20) == 0 ? t1 : null), ((v6 & 0x40) == 0 ? s : null), ((v6 & 0x80) == 0 ? v2 : E.Companion.getUnspecified-XSAIIZE()), ((v6 & 0x100) == 0 ? b0 : null), ((v6 & 0x200) == 0 ? g0 : null), ((v6 & 0x400) == 0 ? g1 : null), ((v6 & 0x800) == 0 ? v3 : b0.Companion.getUnspecified-0d7_KjU()), ((v6 & 0x1000) == 0 ? z0 : null), ((v6 & 0x2000) == 0 ? u10 : null), ((v6 & 0x4000) == 0 ? x0 : null), ((v6 & 0x8000) == 0 ? b1 : null), ((v6 & 0x10000) == 0 ? v4 : E.Companion.getUnspecified-XSAIIZE()), ((v6 & 0x20000) == 0 ? j1 : null), ((v6 & 0x40000) == 0 ? m0 : null), ((v6 & 0x80000) == 0 ? v5 : null), ((v6 & 0x100000) == 0 ? o0 : null), ((v6 & 0x200000) == 0 ? g2 : null), null);
    }

    @f
    public k0(long v, long v1, T t0, H h0, J j0, t t1, String s, long v2, b b0, G g0, g g1, long v3, z z0, u1 u10, x x0, B b1, long v4, androidx.compose.ui.text.style.J j1, M m0, v v5, o o0, androidx.compose.ui.text.style.g g2, s s1) {
        I i0 = null;
        S s2 = new S(v, v1, t0, h0, j0, t1, s, v2, b0, g0, g1, v3, z0, u10, (m0 == null ? null : m0.getSpanStyle()), null, 0x8000, null);
        int v6 = x0 == null ? x.Companion.getUnspecified-e0LSkKk() : x0.unbox-impl();
        int v7 = b1 == null ? B.Companion.getUnspecified-s_7X-co() : b1.unbox-impl();
        if(m0 != null) {
            i0 = m0.getParagraphStyle();
        }
        this(s2, new C(v6, v7, v4, j1, i0, v5, (o0 == null ? o.Companion.getUnspecified-rAG3T2k() : o0.unbox-impl()), (g2 == null ? androidx.compose.ui.text.style.g.Companion.getUnspecified-vmbZdU8() : g2.unbox-impl()), null, 0x100, null), m0);
    }

    @f
    public k0(long v, long v1, T t0, H h0, J j0, t t1, String s, long v2, b b0, G g0, g g1, long v3, z z0, u1 u10, x x0, B b1, long v4, androidx.compose.ui.text.style.J j1, M m0, v v5, s s1) {
        I i0 = null;
        S s2 = new S(v, v1, t0, h0, j0, t1, s, v2, b0, g0, g1, v3, z0, u10, (m0 == null ? null : m0.getSpanStyle()), null, null);
        int v6 = x0 == null ? x.Companion.getUnspecified-e0LSkKk() : x0.unbox-impl();
        int v7 = b1 == null ? B.Companion.getUnspecified-s_7X-co() : b1.unbox-impl();
        if(m0 != null) {
            i0 = m0.getParagraphStyle();
        }
        int v8 = androidx.compose.ui.text.style.g.Companion.getUnspecified-vmbZdU8();
        this(s2, new C(v6, v7, v4, j1, i0, v5, o.Companion.getUnspecified-rAG3T2k(), v8, null, null), m0);
    }

    @f
    public k0(long v, long v1, T t0, H h0, J j0, t t1, String s, long v2, b b0, G g0, g g1, long v3, z z0, u1 u10, x x0, B b1, long v4, androidx.compose.ui.text.style.J j1, s s1) {
        S s2 = new S(v, v1, t0, h0, j0, t1, s, v2, b0, g0, g1, v3, z0, u10, null, null, null);
        int v5 = x0 == null ? x.Companion.getUnspecified-e0LSkKk() : x0.unbox-impl();
        int v6 = b1 == null ? B.Companion.getUnspecified-s_7X-co() : b1.unbox-impl();
        int v7 = androidx.compose.ui.text.style.g.Companion.getUnspecified-vmbZdU8();
        this(s2, new C(v5, v6, v4, j1, null, null, o.Companion.getUnspecified-rAG3T2k(), v7, null, null), null);
    }

    public k0(P p0, float f, long v, T t0, H h0, J j0, t t1, String s, long v1, b b0, G g0, g g1, long v2, z z0, u1 u10, j j1, int v3, int v4, long v5, androidx.compose.ui.text.style.J j2, M m0, v v6, int v7, int v8, O o0, int v9, s s1) {
        long v10 = (v9 & 4) == 0 ? v : E.Companion.getUnspecified-XSAIIZE();
        long v11 = (v9 & 0x100) == 0 ? v1 : E.Companion.getUnspecified-XSAIIZE();
        long v12 = (v9 & 0x1000) == 0 ? v2 : b0.Companion.getUnspecified-0d7_KjU();
        int v13 = (0x10000 & v9) == 0 ? v3 : x.Companion.getUnspecified-e0LSkKk();
        int v14 = (0x20000 & v9) == 0 ? v4 : B.Companion.getUnspecified-s_7X-co();
        long v15 = (0x40000 & v9) == 0 ? v5 : E.Companion.getUnspecified-XSAIIZE();
        int v16 = (0x800000 & v9) == 0 ? v8 : androidx.compose.ui.text.style.g.Companion.getUnspecified-vmbZdU8();
        this(p0, ((v9 & 2) == 0 ? f : NaNf), v10, ((v9 & 8) == 0 ? t0 : null), ((v9 & 16) == 0 ? h0 : null), ((v9 & 0x20) == 0 ? j0 : null), ((v9 & 0x40) == 0 ? t1 : null), ((v9 & 0x80) == 0 ? s : null), v11, ((v9 & 0x200) == 0 ? b0 : null), ((v9 & 0x400) == 0 ? g0 : null), ((v9 & 0x800) == 0 ? g1 : null), v12, ((v9 & 0x2000) == 0 ? z0 : null), ((v9 & 0x4000) == 0 ? u10 : null), ((0x8000 & v9) == 0 ? j1 : null), v13, v14, v15, ((0x80000 & v9) == 0 ? j2 : null), ((0x100000 & v9) == 0 ? m0 : null), ((0x200000 & v9) == 0 ? v6 : null), ((0x400000 & v9) == 0 ? v7 : o.Companion.getUnspecified-rAG3T2k()), v16, ((v9 & 0x1000000) == 0 ? o0 : null), null);
    }

    public k0(P p0, float f, long v, T t0, H h0, J j0, t t1, String s, long v1, b b0, G g0, g g1, long v2, z z0, u1 u10, j j1, int v3, int v4, long v5, androidx.compose.ui.text.style.J j2, M m0, v v6, int v7, int v8, O o0, s s1) {
        I i0 = null;
        S s2 = new S(p0, f, v, t0, h0, j0, t1, s, v1, b0, g0, g1, v2, z0, u10, (m0 == null ? null : m0.getSpanStyle()), j1, null);
        if(m0 != null) {
            i0 = m0.getParagraphStyle();
        }
        this(s2, new C(v3, v4, v5, j2, i0, v6, v7, v8, o0, null), m0);
    }

    public k0(P p0, float f, long v, T t0, H h0, J j0, t t1, String s, long v1, b b0, G g0, g g1, long v2, z z0, u1 u10, j j1, x x0, B b1, long v3, androidx.compose.ui.text.style.J j2, M m0, v v4, o o0, androidx.compose.ui.text.style.g g2, O o1, int v5, s s1) {
        this(p0, ((v5 & 2) == 0 ? f : NaNf), ((v5 & 4) == 0 ? v : E.Companion.getUnspecified-XSAIIZE()), ((v5 & 8) == 0 ? t0 : null), ((v5 & 16) == 0 ? h0 : null), ((v5 & 0x20) == 0 ? j0 : null), ((v5 & 0x40) == 0 ? t1 : null), ((v5 & 0x80) == 0 ? s : null), ((v5 & 0x100) == 0 ? v1 : E.Companion.getUnspecified-XSAIIZE()), ((v5 & 0x200) == 0 ? b0 : null), ((v5 & 0x400) == 0 ? g0 : null), ((v5 & 0x800) == 0 ? g1 : null), ((v5 & 0x1000) == 0 ? v2 : b0.Companion.getUnspecified-0d7_KjU()), ((v5 & 0x2000) == 0 ? z0 : null), ((v5 & 0x4000) == 0 ? u10 : null), ((0x8000 & v5) == 0 ? j1 : null), ((0x10000 & v5) == 0 ? x0 : null), ((0x20000 & v5) == 0 ? b1 : null), ((0x40000 & v5) == 0 ? v3 : E.Companion.getUnspecified-XSAIIZE()), ((0x80000 & v5) == 0 ? j2 : null), ((0x100000 & v5) == 0 ? m0 : null), ((0x200000 & v5) == 0 ? v4 : null), ((0x400000 & v5) == 0 ? o0 : null), ((0x800000 & v5) == 0 ? g2 : null), ((v5 & 0x1000000) == 0 ? o1 : null), null);
    }

    @f
    public k0(P p0, float f, long v, T t0, H h0, J j0, t t1, String s, long v1, b b0, G g0, g g1, long v2, z z0, u1 u10, j j1, x x0, B b1, long v3, androidx.compose.ui.text.style.J j2, M m0, v v4, o o0, androidx.compose.ui.text.style.g g2, O o1, s s1) {
        I i0 = null;
        S s2 = new S(p0, f, v, t0, h0, j0, t1, s, v1, b0, g0, g1, v2, z0, u10, (m0 == null ? null : m0.getSpanStyle()), j1, null);
        int v5 = x0 == null ? x.Companion.getUnspecified-e0LSkKk() : x0.unbox-impl();
        int v6 = b1 == null ? B.Companion.getUnspecified-s_7X-co() : b1.unbox-impl();
        if(m0 != null) {
            i0 = m0.getParagraphStyle();
        }
        this(s2, new C(v5, v6, v3, j2, i0, v4, (o0 == null ? o.Companion.getUnspecified-rAG3T2k() : o0.unbox-impl()), (g2 == null ? androidx.compose.ui.text.style.g.Companion.getUnspecified-vmbZdU8() : g2.unbox-impl()), o1, null), m0);
    }

    public k0(S s0, C c0) {
        this(s0, c0, m0.access$createPlatformTextStyleInternal(s0.getPlatformStyle(), c0.getPlatformStyle()));
    }

    public k0(S s0, C c0, M m0) {
        super();
        this.a = s0;
        this.b = c0;
        this.c = m0;
    }

    public k0(S s0, C c0, M m0, int v, s s1) {
        if((v & 4) != 0) {
            m0 = null;
        }
        this(s0, c0, m0);
    }

    public static final k0 access$getDefault$cp() {
        return k0.d;
    }

    @f
    public final k0 copy-CXVQc50(long v, long v1, T t0, H h0, J j0, t t1, String s, long v2, b b0, G g0, g g1, long v3, z z0, u1 u10, x x0, B b1, long v4, androidx.compose.ui.text.style.J j1, M m0, v v5, o o0, androidx.compose.ui.text.style.g g2) {
        I i0 = null;
        S s1 = new S((b0.equals-impl0(v, this.a.getColor-0d7_KjU()) ? this.a.getTextForegroundStyle$ui_text_release() : TextForegroundStyle.Companion.from-8_81llA(v)), v1, t0, h0, j0, t1, s, v2, b0, g0, g1, v3, z0, u10, (m0 == null ? null : m0.getSpanStyle()), this.getDrawStyle(), null);
        int v6 = x0 == null ? x.Companion.getUnspecified-e0LSkKk() : x0.unbox-impl();
        int v7 = b1 == null ? B.Companion.getUnspecified-s_7X-co() : b1.unbox-impl();
        if(m0 != null) {
            i0 = m0.getParagraphStyle();
        }
        int v8 = o0 == null ? o.Companion.getUnspecified-rAG3T2k() : o0.unbox-impl();
        return g2 == null ? new k0(s1, new C(v6, v7, v4, j1, i0, v5, v8, androidx.compose.ui.text.style.g.Companion.getUnspecified-vmbZdU8(), this.getTextMotion(), null), m0) : new k0(s1, new C(v6, v7, v4, j1, i0, v5, v8, g2.unbox-impl(), this.getTextMotion(), null), m0);
    }

    public static k0 copy-CXVQc50$default(k0 k00, long v, long v1, T t0, H h0, J j0, t t1, String s, long v2, b b0, G g0, g g1, long v3, z z0, u1 u10, x x0, B b1, long v4, androidx.compose.ui.text.style.J j1, M m0, v v5, o o0, androidx.compose.ui.text.style.g g2, int v6, Object object0) {
        long v7 = (v6 & 1) == 0 ? v : k00.a.getColor-0d7_KjU();
        long v8 = (v6 & 2) == 0 ? v1 : k00.a.getFontSize-XSAIIZE();
        T t2 = (v6 & 4) == 0 ? t0 : k00.a.getFontWeight();
        H h1 = (v6 & 8) == 0 ? h0 : k00.a.getFontStyle-4Lr2A7w();
        J j2 = (v6 & 16) == 0 ? j0 : k00.a.getFontSynthesis-ZQGJjVo();
        t t3 = (v6 & 0x20) == 0 ? t1 : k00.a.getFontFamily();
        String s1 = (v6 & 0x40) == 0 ? s : k00.a.getFontFeatureSettings();
        long v9 = (v6 & 0x80) == 0 ? v2 : k00.a.getLetterSpacing-XSAIIZE();
        b b2 = (v6 & 0x100) == 0 ? b0 : k00.a.getBaselineShift-5SSeXJ0();
        G g3 = (v6 & 0x200) == 0 ? g0 : k00.a.getTextGeometricTransform();
        g g4 = (v6 & 0x400) == 0 ? g1 : k00.a.getLocaleList();
        long v10 = (v6 & 0x800) == 0 ? v3 : k00.a.getBackground-0d7_KjU();
        z z1 = (v6 & 0x1000) == 0 ? z0 : k00.a.getTextDecoration();
        u1 u11 = (v6 & 0x2000) == 0 ? u10 : k00.a.getShadow();
        x x1 = (v6 & 0x4000) == 0 ? x0 : x.box-impl(k00.b.getTextAlign-e0LSkKk());
        B b3 = (v6 & 0x8000) == 0 ? b1 : B.box-impl(k00.b.getTextDirection-s_7X-co());
        long v11 = (v6 & 0x10000) == 0 ? v4 : k00.b.getLineHeight-XSAIIZE();
        androidx.compose.ui.text.style.J j3 = (v6 & 0x20000) == 0 ? j1 : k00.b.getTextIndent();
        M m1 = (v6 & 0x40000) == 0 ? m0 : k00.c;
        v v12 = (v6 & 0x80000) == 0 ? v5 : k00.b.getLineHeightStyle();
        o o1 = (v6 & 0x100000) == 0 ? o0 : o.box-impl(k00.b.getLineBreak-rAG3T2k());
        return (v6 & 0x200000) == 0 ? k00.copy-CXVQc50(v7, v8, t2, h1, j2, t3, s1, v9, b2, g3, g4, v10, z1, u11, x1, b3, v11, j3, m1, v12, o1, g2) : k00.copy-CXVQc50(v7, v8, t2, h1, j2, t3, s1, v9, b2, g3, g4, v10, z1, u11, x1, b3, v11, j3, m1, v12, o1, androidx.compose.ui.text.style.g.box-impl(k00.b.getHyphens-vmbZdU8()));
    }

    @f
    public final k0 copy-HL5avdY(long v, long v1, T t0, H h0, J j0, t t1, String s, long v2, b b0, G g0, g g1, long v3, z z0, u1 u10, x x0, B b1, long v4, androidx.compose.ui.text.style.J j1) {
        S s1 = new S((b0.equals-impl0(v, this.a.getColor-0d7_KjU()) ? this.a.getTextForegroundStyle$ui_text_release() : TextForegroundStyle.Companion.from-8_81llA(v)), v1, t0, h0, j0, t1, s, v2, b0, g0, g1, v3, z0, u10, this.a.getPlatformStyle(), this.a.getDrawStyle(), null);
        int v5 = x0 == null ? x.Companion.getUnspecified-e0LSkKk() : x0.unbox-impl();
        int v6 = b1 == null ? B.Companion.getUnspecified-s_7X-co() : b1.unbox-impl();
        v v7 = this.getLineHeightStyle();
        int v8 = this.getLineBreak-rAG3T2k();
        int v9 = this.getHyphens-vmbZdU8();
        O o0 = this.getTextMotion();
        return new k0(s1, new C(v5, v6, v4, j1, this.b.getPlatformStyle(), v7, v8, v9, o0, null), this.c);
    }

    public static k0 copy-HL5avdY$default(k0 k00, long v, long v1, T t0, H h0, J j0, t t1, String s, long v2, b b0, G g0, g g1, long v3, z z0, u1 u10, x x0, B b1, long v4, androidx.compose.ui.text.style.J j1, int v5, Object object0) {
        long v6 = (v5 & 1) == 0 ? v : k00.a.getColor-0d7_KjU();
        long v7 = (v5 & 2) == 0 ? v1 : k00.a.getFontSize-XSAIIZE();
        T t2 = (v5 & 4) == 0 ? t0 : k00.a.getFontWeight();
        H h1 = (v5 & 8) == 0 ? h0 : k00.a.getFontStyle-4Lr2A7w();
        J j2 = (v5 & 16) == 0 ? j0 : k00.a.getFontSynthesis-ZQGJjVo();
        t t3 = (v5 & 0x20) == 0 ? t1 : k00.a.getFontFamily();
        String s1 = (v5 & 0x40) == 0 ? s : k00.a.getFontFeatureSettings();
        long v8 = (v5 & 0x80) == 0 ? v2 : k00.a.getLetterSpacing-XSAIIZE();
        b b2 = (v5 & 0x100) == 0 ? b0 : k00.a.getBaselineShift-5SSeXJ0();
        G g2 = (v5 & 0x200) == 0 ? g0 : k00.a.getTextGeometricTransform();
        g g3 = (v5 & 0x400) == 0 ? g1 : k00.a.getLocaleList();
        long v9 = (v5 & 0x800) == 0 ? v3 : k00.a.getBackground-0d7_KjU();
        z z1 = (v5 & 0x1000) == 0 ? z0 : k00.a.getTextDecoration();
        u1 u11 = (v5 & 0x2000) == 0 ? u10 : k00.a.getShadow();
        x x1 = (v5 & 0x4000) == 0 ? x0 : x.box-impl(k00.b.getTextAlign-e0LSkKk());
        B b3 = (v5 & 0x8000) == 0 ? b1 : B.box-impl(k00.b.getTextDirection-s_7X-co());
        long v10 = (v5 & 0x10000) == 0 ? v4 : k00.b.getLineHeight-XSAIIZE();
        return (v5 & 0x20000) == 0 ? k00.copy-HL5avdY(v6, v7, t2, h1, j2, t3, s1, v8, b2, g2, g3, v9, z1, u11, x1, b3, v10, j1) : k00.copy-HL5avdY(v6, v7, t2, h1, j2, t3, s1, v8, b2, g2, g3, v9, z1, u11, x1, b3, v10, k00.b.getTextIndent());
    }

    @f
    public final k0 copy-NOaFTUo(long v, long v1, T t0, H h0, J j0, t t1, String s, long v2, b b0, G g0, g g1, long v3, z z0, u1 u10, x x0, B b1, long v4, androidx.compose.ui.text.style.J j1, M m0, v v5) {
        I i0 = null;
        S s1 = new S((b0.equals-impl0(v, this.a.getColor-0d7_KjU()) ? this.a.getTextForegroundStyle$ui_text_release() : TextForegroundStyle.Companion.from-8_81llA(v)), v1, t0, h0, j0, t1, s, v2, b0, g0, g1, v3, z0, u10, (m0 == null ? null : m0.getSpanStyle()), this.a.getDrawStyle(), null);
        int v6 = x0 == null ? x.Companion.getUnspecified-e0LSkKk() : x0.unbox-impl();
        int v7 = b1 == null ? B.Companion.getUnspecified-s_7X-co() : b1.unbox-impl();
        if(m0 != null) {
            i0 = m0.getParagraphStyle();
        }
        return new k0(s1, new C(v6, v7, v4, j1, i0, v5, this.getLineBreak-rAG3T2k(), this.getHyphens-vmbZdU8(), this.getTextMotion(), null), m0);
    }

    public static k0 copy-NOaFTUo$default(k0 k00, long v, long v1, T t0, H h0, J j0, t t1, String s, long v2, b b0, G g0, g g1, long v3, z z0, u1 u10, x x0, B b1, long v4, androidx.compose.ui.text.style.J j1, M m0, v v5, int v6, Object object0) {
        long v7 = (v6 & 1) == 0 ? v : k00.a.getColor-0d7_KjU();
        long v8 = (v6 & 2) == 0 ? v1 : k00.a.getFontSize-XSAIIZE();
        T t2 = (v6 & 4) == 0 ? t0 : k00.a.getFontWeight();
        H h1 = (v6 & 8) == 0 ? h0 : k00.a.getFontStyle-4Lr2A7w();
        J j2 = (v6 & 16) == 0 ? j0 : k00.a.getFontSynthesis-ZQGJjVo();
        t t3 = (v6 & 0x20) == 0 ? t1 : k00.a.getFontFamily();
        String s1 = (v6 & 0x40) == 0 ? s : k00.a.getFontFeatureSettings();
        long v9 = (v6 & 0x80) == 0 ? v2 : k00.a.getLetterSpacing-XSAIIZE();
        b b2 = (v6 & 0x100) == 0 ? b0 : k00.a.getBaselineShift-5SSeXJ0();
        G g2 = (v6 & 0x200) == 0 ? g0 : k00.a.getTextGeometricTransform();
        g g3 = (v6 & 0x400) == 0 ? g1 : k00.a.getLocaleList();
        long v10 = (v6 & 0x800) == 0 ? v3 : k00.a.getBackground-0d7_KjU();
        z z1 = (v6 & 0x1000) == 0 ? z0 : k00.a.getTextDecoration();
        u1 u11 = (v6 & 0x2000) == 0 ? u10 : k00.a.getShadow();
        x x1 = (v6 & 0x4000) == 0 ? x0 : x.box-impl(k00.b.getTextAlign-e0LSkKk());
        B b3 = (v6 & 0x8000) == 0 ? b1 : B.box-impl(k00.b.getTextDirection-s_7X-co());
        long v11 = (v6 & 0x10000) == 0 ? v4 : k00.b.getLineHeight-XSAIIZE();
        androidx.compose.ui.text.style.J j3 = (v6 & 0x20000) == 0 ? j1 : k00.b.getTextIndent();
        M m1 = (v6 & 0x40000) == 0 ? m0 : k00.c;
        return (v6 & 0x80000) == 0 ? k00.copy-NOaFTUo(v7, v8, t2, h1, j2, t3, s1, v9, b2, g2, g3, v10, z1, u11, x1, b3, v11, j3, m1, v5) : k00.copy-NOaFTUo(v7, v8, t2, h1, j2, t3, s1, v9, b2, g2, g3, v10, z1, u11, x1, b3, v11, j3, m1, k00.b.getLineHeightStyle());
    }

    public final k0 copy-Ns73l9s(P p0, float f, long v, T t0, H h0, J j0, t t1, String s, long v1, b b0, G g0, g g1, long v2, z z0, u1 u10, j j1, int v3, int v4, long v5, androidx.compose.ui.text.style.J j2, M m0, v v6, int v7, int v8, O o0) {
        I i0 = null;
        S s1 = new S(p0, f, v, t0, h0, j0, t1, s, v1, b0, g0, g1, v2, z0, u10, (m0 == null ? null : m0.getSpanStyle()), j1, null);
        if(m0 != null) {
            i0 = m0.getParagraphStyle();
        }
        return new k0(s1, new C(v3, v4, v5, j2, i0, v6, v7, v8, o0, null), m0);
    }

    public static k0 copy-Ns73l9s$default(k0 k00, P p0, float f, long v, T t0, H h0, J j0, t t1, String s, long v1, b b0, G g0, g g1, long v2, z z0, u1 u10, j j1, int v3, int v4, long v5, androidx.compose.ui.text.style.J j2, M m0, v v6, int v7, int v8, O o0, int v9, Object object0) {
        float f1 = (v9 & 2) == 0 ? f : k00.a.getAlpha();
        long v10 = (v9 & 4) == 0 ? v : k00.a.getFontSize-XSAIIZE();
        T t2 = (v9 & 8) == 0 ? t0 : k00.a.getFontWeight();
        H h1 = (v9 & 16) == 0 ? h0 : k00.a.getFontStyle-4Lr2A7w();
        J j3 = (v9 & 0x20) == 0 ? j0 : k00.a.getFontSynthesis-ZQGJjVo();
        t t3 = (v9 & 0x40) == 0 ? t1 : k00.a.getFontFamily();
        String s1 = (v9 & 0x80) == 0 ? s : k00.a.getFontFeatureSettings();
        long v11 = (v9 & 0x100) == 0 ? v1 : k00.a.getLetterSpacing-XSAIIZE();
        b b1 = (v9 & 0x200) == 0 ? b0 : k00.a.getBaselineShift-5SSeXJ0();
        G g2 = (v9 & 0x400) == 0 ? g0 : k00.a.getTextGeometricTransform();
        g g3 = (v9 & 0x800) == 0 ? g1 : k00.a.getLocaleList();
        long v12 = (v9 & 0x1000) == 0 ? v2 : k00.a.getBackground-0d7_KjU();
        z z1 = (v9 & 0x2000) == 0 ? z0 : k00.a.getTextDecoration();
        u1 u11 = (v9 & 0x4000) == 0 ? u10 : k00.a.getShadow();
        j j4 = (v9 & 0x8000) == 0 ? j1 : k00.a.getDrawStyle();
        int v13 = (v9 & 0x10000) == 0 ? v3 : k00.b.getTextAlign-e0LSkKk();
        int v14 = (v9 & 0x20000) == 0 ? v4 : k00.b.getTextDirection-s_7X-co();
        long v15 = (v9 & 0x40000) == 0 ? v5 : k00.b.getLineHeight-XSAIIZE();
        androidx.compose.ui.text.style.J j5 = (0x80000 & v9) == 0 ? j2 : k00.b.getTextIndent();
        M m1 = (v9 & 0x100000) == 0 ? m0 : k00.c;
        v v16 = (v9 & 0x200000) == 0 ? v6 : k00.b.getLineHeightStyle();
        int v17 = (v9 & 0x400000) == 0 ? v7 : k00.b.getLineBreak-rAG3T2k();
        if((v9 & 0x800000) != 0) {
            int v18 = k00.b.getHyphens-vmbZdU8();
            return (v9 & 0x1000000) == 0 ? k00.copy-Ns73l9s(p0, f1, v10, t2, h1, j3, t3, s1, v11, b1, g2, g3, v12, z1, u11, j4, v13, v14, v15, j5, m1, v16, v17, v18, o0) : k00.copy-Ns73l9s(p0, f1, v10, t2, h1, j3, t3, s1, v11, b1, g2, g3, v12, z1, u11, j4, v13, v14, v15, j5, m1, v16, v17, v18, k00.b.getTextMotion());
        }
        return (v9 & 0x1000000) == 0 ? k00.copy-Ns73l9s(p0, f1, v10, t2, h1, j3, t3, s1, v11, b1, g2, g3, v12, z1, u11, j4, v13, v14, v15, j5, m1, v16, v17, v8, o0) : k00.copy-Ns73l9s(p0, f1, v10, t2, h1, j3, t3, s1, v11, b1, g2, g3, v12, z1, u11, j4, v13, v14, v15, j5, m1, v16, v17, v8, k00.b.getTextMotion());
    }

    @f
    public final k0 copy-aIRg9q4(P p0, float f, long v, T t0, H h0, J j0, t t1, String s, long v1, b b0, G g0, g g1, long v2, z z0, u1 u10, j j1, x x0, B b1, long v3, androidx.compose.ui.text.style.J j2, M m0, v v4, o o0, androidx.compose.ui.text.style.g g2, O o1) {
        I i0 = null;
        S s1 = new S(p0, f, v, t0, h0, j0, t1, s, v1, b0, g0, g1, v2, z0, u10, (m0 == null ? null : m0.getSpanStyle()), j1, null);
        int v5 = x0 == null ? x.Companion.getUnspecified-e0LSkKk() : x0.unbox-impl();
        int v6 = b1 == null ? B.Companion.getUnspecified-s_7X-co() : b1.unbox-impl();
        if(m0 != null) {
            i0 = m0.getParagraphStyle();
        }
        int v7 = o0 == null ? o.Companion.getUnspecified-rAG3T2k() : o0.unbox-impl();
        return g2 == null ? new k0(s1, new C(v5, v6, v3, j2, i0, v4, v7, androidx.compose.ui.text.style.g.Companion.getUnspecified-vmbZdU8(), o1, null), m0) : new k0(s1, new C(v5, v6, v3, j2, i0, v4, v7, g2.unbox-impl(), o1, null), m0);
    }

    public static k0 copy-aIRg9q4$default(k0 k00, P p0, float f, long v, T t0, H h0, J j0, t t1, String s, long v1, b b0, G g0, g g1, long v2, z z0, u1 u10, j j1, x x0, B b1, long v3, androidx.compose.ui.text.style.J j2, M m0, v v4, o o0, androidx.compose.ui.text.style.g g2, O o1, int v5, Object object0) {
        float f1 = (v5 & 2) == 0 ? f : k00.a.getAlpha();
        long v6 = (v5 & 4) == 0 ? v : k00.a.getFontSize-XSAIIZE();
        T t2 = (v5 & 8) == 0 ? t0 : k00.a.getFontWeight();
        H h1 = (v5 & 16) == 0 ? h0 : k00.a.getFontStyle-4Lr2A7w();
        J j3 = (v5 & 0x20) == 0 ? j0 : k00.a.getFontSynthesis-ZQGJjVo();
        t t3 = (v5 & 0x40) == 0 ? t1 : k00.a.getFontFamily();
        String s1 = (v5 & 0x80) == 0 ? s : k00.a.getFontFeatureSettings();
        long v7 = (v5 & 0x100) == 0 ? v1 : k00.a.getLetterSpacing-XSAIIZE();
        b b2 = (v5 & 0x200) == 0 ? b0 : k00.a.getBaselineShift-5SSeXJ0();
        G g3 = (v5 & 0x400) == 0 ? g0 : k00.a.getTextGeometricTransform();
        g g4 = (v5 & 0x800) == 0 ? g1 : k00.a.getLocaleList();
        long v8 = (v5 & 0x1000) == 0 ? v2 : k00.a.getBackground-0d7_KjU();
        z z1 = (v5 & 0x2000) == 0 ? z0 : k00.a.getTextDecoration();
        u1 u11 = (v5 & 0x4000) == 0 ? u10 : k00.a.getShadow();
        j j4 = (v5 & 0x8000) == 0 ? j1 : k00.a.getDrawStyle();
        x x1 = (v5 & 0x10000) == 0 ? x0 : x.box-impl(k00.b.getTextAlign-e0LSkKk());
        B b3 = (v5 & 0x20000) == 0 ? b1 : B.box-impl(k00.b.getTextDirection-s_7X-co());
        long v9 = (v5 & 0x40000) == 0 ? v3 : k00.b.getLineHeight-XSAIIZE();
        androidx.compose.ui.text.style.J j5 = (0x80000 & v5) == 0 ? j2 : k00.b.getTextIndent();
        M m1 = (v5 & 0x100000) == 0 ? m0 : k00.c;
        v v10 = (v5 & 0x200000) == 0 ? v4 : k00.b.getLineHeightStyle();
        o o2 = (v5 & 0x400000) == 0 ? o0 : o.box-impl(k00.b.getLineBreak-rAG3T2k());
        if((v5 & 0x800000) != 0) {
            androidx.compose.ui.text.style.g g5 = androidx.compose.ui.text.style.g.box-impl(k00.b.getHyphens-vmbZdU8());
            return (v5 & 0x1000000) == 0 ? k00.copy-aIRg9q4(p0, f1, v6, t2, h1, j3, t3, s1, v7, b2, g3, g4, v8, z1, u11, j4, x1, b3, v9, j5, m1, v10, o2, g5, o1) : k00.copy-aIRg9q4(p0, f1, v6, t2, h1, j3, t3, s1, v7, b2, g3, g4, v8, z1, u11, j4, x1, b3, v9, j5, m1, v10, o2, g5, k00.b.getTextMotion());
        }
        return (v5 & 0x1000000) == 0 ? k00.copy-aIRg9q4(p0, f1, v6, t2, h1, j3, t3, s1, v7, b2, g3, g4, v8, z1, u11, j4, x1, b3, v9, j5, m1, v10, o2, g2, o1) : k00.copy-aIRg9q4(p0, f1, v6, t2, h1, j3, t3, s1, v7, b2, g3, g4, v8, z1, u11, j4, x1, b3, v9, j5, m1, v10, o2, g2, k00.b.getTextMotion());
    }

    public final k0 copy-p1EtxEg(long v, long v1, T t0, H h0, J j0, t t1, String s, long v2, b b0, G g0, g g1, long v3, z z0, u1 u10, j j1, int v4, int v5, long v6, androidx.compose.ui.text.style.J j2, M m0, v v7, int v8, int v9, O o0) {
        I i0 = null;
        S s1 = new S((b0.equals-impl0(v, this.a.getColor-0d7_KjU()) ? this.a.getTextForegroundStyle$ui_text_release() : TextForegroundStyle.Companion.from-8_81llA(v)), v1, t0, h0, j0, t1, s, v2, b0, g0, g1, v3, z0, u10, (m0 == null ? null : m0.getSpanStyle()), j1, null);
        if(m0 != null) {
            i0 = m0.getParagraphStyle();
        }
        return new k0(s1, new C(v4, v5, v6, j2, i0, v7, v8, v9, o0, null), m0);
    }

    public static k0 copy-p1EtxEg$default(k0 k00, long v, long v1, T t0, H h0, J j0, t t1, String s, long v2, b b0, G g0, g g1, long v3, z z0, u1 u10, j j1, int v4, int v5, long v6, androidx.compose.ui.text.style.J j2, M m0, v v7, int v8, int v9, O o0, int v10, Object object0) {
        long v11 = (v10 & 1) == 0 ? v : k00.a.getColor-0d7_KjU();
        long v12 = (v10 & 2) == 0 ? v1 : k00.a.getFontSize-XSAIIZE();
        T t2 = (v10 & 4) == 0 ? t0 : k00.a.getFontWeight();
        H h1 = (v10 & 8) == 0 ? h0 : k00.a.getFontStyle-4Lr2A7w();
        J j3 = (v10 & 16) == 0 ? j0 : k00.a.getFontSynthesis-ZQGJjVo();
        t t3 = (v10 & 0x20) == 0 ? t1 : k00.a.getFontFamily();
        String s1 = (v10 & 0x40) == 0 ? s : k00.a.getFontFeatureSettings();
        long v13 = (v10 & 0x80) == 0 ? v2 : k00.a.getLetterSpacing-XSAIIZE();
        b b1 = (v10 & 0x100) == 0 ? b0 : k00.a.getBaselineShift-5SSeXJ0();
        G g2 = (v10 & 0x200) == 0 ? g0 : k00.a.getTextGeometricTransform();
        g g3 = (v10 & 0x400) == 0 ? g1 : k00.a.getLocaleList();
        long v14 = (v10 & 0x800) == 0 ? v3 : k00.a.getBackground-0d7_KjU();
        z z1 = (v10 & 0x1000) == 0 ? z0 : k00.a.getTextDecoration();
        u1 u11 = (v10 & 0x2000) == 0 ? u10 : k00.a.getShadow();
        j j4 = (v10 & 0x4000) == 0 ? j1 : k00.a.getDrawStyle();
        int v15 = (v10 & 0x8000) == 0 ? v4 : k00.b.getTextAlign-e0LSkKk();
        int v16 = (v10 & 0x10000) == 0 ? v5 : k00.b.getTextDirection-s_7X-co();
        long v17 = (v10 & 0x20000) == 0 ? v6 : k00.b.getLineHeight-XSAIIZE();
        androidx.compose.ui.text.style.J j5 = (v10 & 0x40000) == 0 ? j2 : k00.b.getTextIndent();
        M m1 = (v10 & 0x80000) == 0 ? m0 : k00.c;
        v v18 = (v10 & 0x100000) == 0 ? v7 : k00.b.getLineHeightStyle();
        int v19 = (v10 & 0x200000) == 0 ? v8 : k00.b.getLineBreak-rAG3T2k();
        int v20 = (v10 & 0x400000) == 0 ? v9 : k00.b.getHyphens-vmbZdU8();
        return (v10 & 0x800000) == 0 ? k00.copy-p1EtxEg(v11, v12, t2, h1, j3, t3, s1, v13, b1, g2, g3, v14, z1, u11, j4, v15, v16, v17, j5, m1, v18, v19, v20, o0) : k00.copy-p1EtxEg(v11, v12, t2, h1, j3, t3, s1, v13, b1, g2, g3, v14, z1, u11, j4, v15, v16, v17, j5, m1, v18, v19, v20, k00.b.getTextMotion());
    }

    @f
    public final k0 copy-v2rsoow(long v, long v1, T t0, H h0, J j0, t t1, String s, long v2, b b0, G g0, g g1, long v3, z z0, u1 u10, j j1, x x0, B b1, long v4, androidx.compose.ui.text.style.J j2, M m0, v v5, o o0, androidx.compose.ui.text.style.g g2, O o1) {
        I i0 = null;
        S s1 = new S((b0.equals-impl0(v, this.a.getColor-0d7_KjU()) ? this.a.getTextForegroundStyle$ui_text_release() : TextForegroundStyle.Companion.from-8_81llA(v)), v1, t0, h0, j0, t1, s, v2, b0, g0, g1, v3, z0, u10, (m0 == null ? null : m0.getSpanStyle()), j1, null);
        int v6 = x0 == null ? x.Companion.getUnspecified-e0LSkKk() : x0.unbox-impl();
        int v7 = b1 == null ? B.Companion.getUnspecified-s_7X-co() : b1.unbox-impl();
        if(m0 != null) {
            i0 = m0.getParagraphStyle();
        }
        int v8 = o0 == null ? o.Companion.getUnspecified-rAG3T2k() : o0.unbox-impl();
        return g2 == null ? new k0(s1, new C(v6, v7, v4, j2, i0, v5, v8, androidx.compose.ui.text.style.g.Companion.getUnspecified-vmbZdU8(), o1, null), m0) : new k0(s1, new C(v6, v7, v4, j2, i0, v5, v8, g2.unbox-impl(), o1, null), m0);
    }

    public static k0 copy-v2rsoow$default(k0 k00, long v, long v1, T t0, H h0, J j0, t t1, String s, long v2, b b0, G g0, g g1, long v3, z z0, u1 u10, j j1, x x0, B b1, long v4, androidx.compose.ui.text.style.J j2, M m0, v v5, o o0, androidx.compose.ui.text.style.g g2, O o1, int v6, Object object0) {
        long v7 = (v6 & 1) == 0 ? v : k00.a.getColor-0d7_KjU();
        long v8 = (v6 & 2) == 0 ? v1 : k00.a.getFontSize-XSAIIZE();
        T t2 = (v6 & 4) == 0 ? t0 : k00.a.getFontWeight();
        H h1 = (v6 & 8) == 0 ? h0 : k00.a.getFontStyle-4Lr2A7w();
        J j3 = (v6 & 16) == 0 ? j0 : k00.a.getFontSynthesis-ZQGJjVo();
        t t3 = (v6 & 0x20) == 0 ? t1 : k00.a.getFontFamily();
        String s1 = (v6 & 0x40) == 0 ? s : k00.a.getFontFeatureSettings();
        long v9 = (v6 & 0x80) == 0 ? v2 : k00.a.getLetterSpacing-XSAIIZE();
        b b2 = (v6 & 0x100) == 0 ? b0 : k00.a.getBaselineShift-5SSeXJ0();
        G g3 = (v6 & 0x200) == 0 ? g0 : k00.a.getTextGeometricTransform();
        g g4 = (v6 & 0x400) == 0 ? g1 : k00.a.getLocaleList();
        long v10 = (v6 & 0x800) == 0 ? v3 : k00.a.getBackground-0d7_KjU();
        z z1 = (v6 & 0x1000) == 0 ? z0 : k00.a.getTextDecoration();
        u1 u11 = (v6 & 0x2000) == 0 ? u10 : k00.a.getShadow();
        j j4 = (v6 & 0x4000) == 0 ? j1 : k00.a.getDrawStyle();
        x x1 = (v6 & 0x8000) == 0 ? x0 : x.box-impl(k00.b.getTextAlign-e0LSkKk());
        B b3 = (v6 & 0x10000) == 0 ? b1 : B.box-impl(k00.b.getTextDirection-s_7X-co());
        long v11 = (v6 & 0x20000) == 0 ? v4 : k00.b.getLineHeight-XSAIIZE();
        androidx.compose.ui.text.style.J j5 = (v6 & 0x40000) == 0 ? j2 : k00.b.getTextIndent();
        M m1 = (v6 & 0x80000) == 0 ? m0 : k00.c;
        v v12 = (v6 & 0x100000) == 0 ? v5 : k00.b.getLineHeightStyle();
        o o2 = (v6 & 0x200000) == 0 ? o0 : o.box-impl(k00.b.getLineBreak-rAG3T2k());
        androidx.compose.ui.text.style.g g5 = (v6 & 0x400000) == 0 ? g2 : androidx.compose.ui.text.style.g.box-impl(k00.b.getHyphens-vmbZdU8());
        return (v6 & 0x800000) == 0 ? k00.copy-v2rsoow(v7, v8, t2, h1, j3, t3, s1, v9, b2, g3, g4, v10, z1, u11, j4, x1, b3, v11, j5, m1, v12, o2, g5, o1) : k00.copy-v2rsoow(v7, v8, t2, h1, j3, t3, s1, v9, b2, g3, g4, v10, z1, u11, j4, x1, b3, v11, j5, m1, v12, o2, g5, k00.b.getTextMotion());
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof k0)) {
            return false;
        }
        if(!A.areEqual(this.a, ((k0)object0).a)) {
            return false;
        }
        return A.areEqual(this.b, ((k0)object0).b) ? A.areEqual(this.c, ((k0)object0).c) : false;
    }

    public final float getAlpha() {
        return this.a.getAlpha();
    }

    public final long getBackground-0d7_KjU() {
        return this.a.getBackground-0d7_KjU();
    }

    public final b getBaselineShift-5SSeXJ0() {
        return this.a.getBaselineShift-5SSeXJ0();
    }

    public final P getBrush() {
        return this.a.getBrush();
    }

    public final long getColor-0d7_KjU() {
        return this.a.getColor-0d7_KjU();
    }

    public final j getDrawStyle() {
        return this.a.getDrawStyle();
    }

    public final t getFontFamily() {
        return this.a.getFontFamily();
    }

    public final String getFontFeatureSettings() {
        return this.a.getFontFeatureSettings();
    }

    public final long getFontSize-XSAIIZE() {
        return this.a.getFontSize-XSAIIZE();
    }

    public final H getFontStyle-4Lr2A7w() {
        return this.a.getFontStyle-4Lr2A7w();
    }

    public final J getFontSynthesis-ZQGJjVo() {
        return this.a.getFontSynthesis-ZQGJjVo();
    }

    public final T getFontWeight() {
        return this.a.getFontWeight();
    }

    public final androidx.compose.ui.text.style.g getHyphens-EaSxIns() {
        return androidx.compose.ui.text.style.g.box-impl(this.getHyphens-vmbZdU8());
    }

    @f
    public static void getHyphens-EaSxIns$annotations() {
    }

    public final int getHyphens-vmbZdU8() {
        return this.b.getHyphens-vmbZdU8();
    }

    public final long getLetterSpacing-XSAIIZE() {
        return this.a.getLetterSpacing-XSAIIZE();
    }

    public final o getLineBreak-LgCVezo() {
        return o.box-impl(this.getLineBreak-rAG3T2k());
    }

    @f
    public static void getLineBreak-LgCVezo$annotations() {
    }

    public final int getLineBreak-rAG3T2k() {
        return this.b.getLineBreak-rAG3T2k();
    }

    public final long getLineHeight-XSAIIZE() {
        return this.b.getLineHeight-XSAIIZE();
    }

    public final v getLineHeightStyle() {
        return this.b.getLineHeightStyle();
    }

    public final g getLocaleList() {
        return this.a.getLocaleList();
    }

    public final C getParagraphStyle$ui_text_release() {
        return this.b;
    }

    public final M getPlatformStyle() {
        return this.c;
    }

    public final u1 getShadow() {
        return this.a.getShadow();
    }

    public final S getSpanStyle$ui_text_release() {
        return this.a;
    }

    public final x getTextAlign-buA522U() {
        return x.box-impl(this.getTextAlign-e0LSkKk());
    }

    @f
    public static void getTextAlign-buA522U$annotations() {
    }

    public final int getTextAlign-e0LSkKk() {
        return this.b.getTextAlign-e0LSkKk();
    }

    public final z getTextDecoration() {
        return this.a.getTextDecoration();
    }

    public final B getTextDirection-mmuk1to() {
        return B.box-impl(this.getTextDirection-s_7X-co());
    }

    @f
    public static void getTextDirection-mmuk1to$annotations() {
    }

    public final int getTextDirection-s_7X-co() {
        return this.b.getTextDirection-s_7X-co();
    }

    public final G getTextGeometricTransform() {
        return this.a.getTextGeometricTransform();
    }

    public final androidx.compose.ui.text.style.J getTextIndent() {
        return this.b.getTextIndent();
    }

    public final O getTextMotion() {
        return this.b.getTextMotion();
    }

    public final boolean hasSameDrawAffectingAttributes(k0 k00) {
        return this == k00 || this.a.hasSameNonLayoutAttributes$ui_text_release(k00.a);
    }

    // 去混淆评级： 低(20)
    public final boolean hasSameLayoutAffectingAttributes(k0 k00) {
        return this == k00 || A.areEqual(this.b, k00.b) && this.a.hasSameLayoutAffectingAttributes$ui_text_release(k00.a);
    }

    @Override
    public int hashCode() {
        int v = this.a.hashCode();
        int v1 = this.b.hashCode();
        return this.c == null ? (v1 + v * 0x1F) * 0x1F : (v1 + v * 0x1F) * 0x1F + this.c.hashCode();
    }

    public final int hashCodeLayoutAffectingAttributes$ui_text_release() {
        int v = this.a.hashCodeLayoutAffectingAttributes$ui_text_release();
        int v1 = this.b.hashCode();
        return this.c == null ? (v1 + v * 0x1F) * 0x1F : (v1 + v * 0x1F) * 0x1F + this.c.hashCode();
    }

    public final k0 merge(C c0) {
        return new k0(this.toSpanStyle(), this.toParagraphStyle().merge(c0));
    }

    public final k0 merge(S s0) {
        return new k0(this.toSpanStyle().merge(s0), this.toParagraphStyle());
    }

    public final k0 merge(k0 k00) {
        return k00 == null || A.areEqual(k00, k0.d) ? this : new k0(this.toSpanStyle().merge(k00.toSpanStyle()), this.toParagraphStyle().merge(k00.toParagraphStyle()));
    }

    public static k0 merge$default(k0 k00, k0 k01, int v, Object object0) {
        if((v & 1) != 0) {
            k01 = null;
        }
        return k00.merge(k01);
    }

    @f
    public final k0 merge-Z1GrekI(long v, long v1, T t0, H h0, J j0, t t1, String s, long v2, b b0, G g0, g g1, long v3, z z0, u1 u10, j j1, x x0, B b1, long v4, androidx.compose.ui.text.style.J j2, v v5, o o0, androidx.compose.ui.text.style.g g2, M m0, O o1) {
        I i0 = null;
        S s1 = SpanStyleKt.fastMerge-dSHsh3o(this.a, v, null, NaNf, v1, t0, h0, j0, t1, s, v2, b0, g0, g1, v3, z0, u10, (m0 == null ? null : m0.getSpanStyle()), j1);
        int v6 = x0 == null ? x.Companion.getUnspecified-e0LSkKk() : x0.unbox-impl();
        int v7 = b1 == null ? B.Companion.getUnspecified-s_7X-co() : b1.unbox-impl();
        if(m0 != null) {
            i0 = m0.getParagraphStyle();
        }
        int v8 = g2 == null ? androidx.compose.ui.text.style.g.Companion.getUnspecified-vmbZdU8() : g2.unbox-impl();
        C c0 = D.fastMerge-j5T8yCg(this.b, v6, v7, v4, j2, i0, v5, (o0 == null ? o.Companion.getUnspecified-rAG3T2k() : o0.unbox-impl()), v8, o1);
        return this.a != s1 || this.b != c0 ? new k0(s1, c0) : this;
    }

    public static k0 merge-Z1GrekI$default(k0 k00, long v, long v1, T t0, H h0, J j0, t t1, String s, long v2, b b0, G g0, g g1, long v3, z z0, u1 u10, j j1, x x0, B b1, long v4, androidx.compose.ui.text.style.J j2, v v5, o o0, androidx.compose.ui.text.style.g g2, M m0, O o1, int v6, Object object0) {
        long v7 = (v6 & 1) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU();
        long v8 = (v6 & 2) == 0 ? v1 : E.Companion.getUnspecified-XSAIIZE();
        T t2 = (v6 & 4) == 0 ? t0 : null;
        H h1 = (v6 & 8) == 0 ? h0 : null;
        J j3 = (v6 & 16) == 0 ? j0 : null;
        t t3 = (v6 & 0x20) == 0 ? t1 : null;
        String s1 = (v6 & 0x40) == 0 ? s : null;
        long v9 = (v6 & 0x80) == 0 ? v2 : E.Companion.getUnspecified-XSAIIZE();
        b b2 = (v6 & 0x100) == 0 ? b0 : null;
        G g3 = (v6 & 0x200) == 0 ? g0 : null;
        g g4 = (v6 & 0x400) == 0 ? g1 : null;
        long v10 = (v6 & 0x800) == 0 ? v3 : b0.Companion.getUnspecified-0d7_KjU();
        z z1 = (v6 & 0x1000) == 0 ? z0 : null;
        u1 u11 = (v6 & 0x2000) == 0 ? u10 : null;
        j j4 = (v6 & 0x4000) == 0 ? j1 : null;
        x x1 = (v6 & 0x8000) == 0 ? x0 : null;
        B b3 = (v6 & 0x10000) == 0 ? b1 : null;
        long v11 = (v6 & 0x20000) == 0 ? v4 : E.Companion.getUnspecified-XSAIIZE();
        androidx.compose.ui.text.style.J j5 = (v6 & 0x40000) == 0 ? j2 : null;
        v v12 = (v6 & 0x80000) == 0 ? v5 : null;
        o o2 = (v6 & 0x100000) == 0 ? o0 : null;
        androidx.compose.ui.text.style.g g5 = (v6 & 0x200000) == 0 ? g2 : null;
        M m1 = (v6 & 0x400000) == 0 ? m0 : null;
        return (v6 & 0x800000) == 0 ? k00.merge-Z1GrekI(v7, v8, t2, h1, j3, t3, s1, v9, b2, g3, g4, v10, z1, u11, j4, x1, b3, v11, j5, v12, o2, g5, m1, o1) : k00.merge-Z1GrekI(v7, v8, t2, h1, j3, t3, s1, v9, b2, g3, g4, v10, z1, u11, j4, x1, b3, v11, j5, v12, o2, g5, m1, null);
    }

    public final k0 merge-dA7vx0o(long v, long v1, T t0, H h0, J j0, t t1, String s, long v2, b b0, G g0, g g1, long v3, z z0, u1 u10, j j1, int v4, int v5, long v6, androidx.compose.ui.text.style.J j2, v v7, int v8, int v9, M m0, O o0) {
        I i0 = null;
        S s1 = SpanStyleKt.fastMerge-dSHsh3o(this.a, v, null, NaNf, v1, t0, h0, j0, t1, s, v2, b0, g0, g1, v3, z0, u10, (m0 == null ? null : m0.getSpanStyle()), j1);
        if(m0 != null) {
            i0 = m0.getParagraphStyle();
        }
        C c0 = D.fastMerge-j5T8yCg(this.b, v4, v5, v6, j2, i0, v7, v8, v9, o0);
        return this.a != s1 || this.b != c0 ? new k0(s1, c0) : this;
    }

    public static k0 merge-dA7vx0o$default(k0 k00, long v, long v1, T t0, H h0, J j0, t t1, String s, long v2, b b0, G g0, g g1, long v3, z z0, u1 u10, j j1, int v4, int v5, long v6, androidx.compose.ui.text.style.J j2, v v7, int v8, int v9, M m0, O o0, int v10, Object object0) {
        long v11 = (v10 & 1) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU();
        long v12 = (v10 & 2) == 0 ? v1 : E.Companion.getUnspecified-XSAIIZE();
        T t2 = (v10 & 4) == 0 ? t0 : null;
        H h1 = (v10 & 8) == 0 ? h0 : null;
        J j3 = (v10 & 16) == 0 ? j0 : null;
        t t3 = (v10 & 0x20) == 0 ? t1 : null;
        String s1 = (v10 & 0x40) == 0 ? s : null;
        long v13 = (v10 & 0x80) == 0 ? v2 : E.Companion.getUnspecified-XSAIIZE();
        b b1 = (v10 & 0x100) == 0 ? b0 : null;
        G g2 = (v10 & 0x200) == 0 ? g0 : null;
        g g3 = (v10 & 0x400) == 0 ? g1 : null;
        long v14 = (v10 & 0x800) == 0 ? v3 : b0.Companion.getUnspecified-0d7_KjU();
        z z1 = (v10 & 0x1000) == 0 ? z0 : null;
        u1 u11 = (v10 & 0x2000) == 0 ? u10 : null;
        j j4 = (v10 & 0x4000) == 0 ? j1 : null;
        int v15 = (v10 & 0x8000) == 0 ? v4 : x.Companion.getUnspecified-e0LSkKk();
        int v16 = (v10 & 0x10000) == 0 ? v5 : B.Companion.getUnspecified-s_7X-co();
        long v17 = (v10 & 0x20000) == 0 ? v6 : E.Companion.getUnspecified-XSAIIZE();
        androidx.compose.ui.text.style.J j5 = (v10 & 0x40000) == 0 ? j2 : null;
        v v18 = (v10 & 0x80000) == 0 ? v7 : null;
        int v19 = (v10 & 0x100000) == 0 ? v8 : o.Companion.getUnspecified-rAG3T2k();
        int v20 = (v10 & 0x200000) == 0 ? v9 : androidx.compose.ui.text.style.g.Companion.getUnspecified-vmbZdU8();
        M m1 = (v10 & 0x400000) == 0 ? m0 : null;
        return (v10 & 0x800000) == 0 ? k00.merge-dA7vx0o(v11, v12, t2, h1, j3, t3, s1, v13, b1, g2, g3, v14, z1, u11, j4, v15, v16, v17, j5, v18, v19, v20, m1, o0) : k00.merge-dA7vx0o(v11, v12, t2, h1, j3, t3, s1, v13, b1, g2, g3, v14, z1, u11, j4, v15, v16, v17, j5, v18, v19, v20, m1, null);
    }

    public final k0 plus(C c0) {
        return this.merge(c0);
    }

    public final k0 plus(S s0) {
        return this.merge(s0);
    }

    public final k0 plus(k0 k00) {
        return this.merge(k00);
    }

    public final C toParagraphStyle() {
        return this.b;
    }

    public final S toSpanStyle() {
        return this.a;
    }

    @Override
    public String toString() {
        return "TextStyle(color=" + b0.toString-impl(this.getColor-0d7_KjU()) + ", brush=" + this.getBrush() + ", alpha=" + this.getAlpha() + ", fontSize=" + E.toString-impl(this.getFontSize-XSAIIZE()) + ", fontWeight=" + this.getFontWeight() + ", fontStyle=" + this.getFontStyle-4Lr2A7w() + ", fontSynthesis=" + this.getFontSynthesis-ZQGJjVo() + ", fontFamily=" + this.getFontFamily() + ", fontFeatureSettings=" + this.getFontFeatureSettings() + ", letterSpacing=" + E.toString-impl(this.getLetterSpacing-XSAIIZE()) + ", baselineShift=" + this.getBaselineShift-5SSeXJ0() + ", textGeometricTransform=" + this.getTextGeometricTransform() + ", localeList=" + this.getLocaleList() + ", background=" + b0.toString-impl(this.getBackground-0d7_KjU()) + ", textDecoration=" + this.getTextDecoration() + ", shadow=" + this.getShadow() + ", drawStyle=" + this.getDrawStyle() + ", textAlign=" + x.toString-impl(this.getTextAlign-e0LSkKk()) + ", textDirection=" + B.toString-impl(this.getTextDirection-s_7X-co()) + ", lineHeight=" + E.toString-impl(this.getLineHeight-XSAIIZE()) + ", textIndent=" + this.getTextIndent() + ", platformStyle=" + this.c + ", lineHeightStyle=" + this.getLineHeightStyle() + ", lineBreak=" + o.toString-impl(this.getLineBreak-rAG3T2k()) + ", hyphens=" + androidx.compose.ui.text.style.g.toString-impl(this.getHyphens-vmbZdU8()) + ", textMotion=" + this.getTextMotion() + ')';
    }
}

