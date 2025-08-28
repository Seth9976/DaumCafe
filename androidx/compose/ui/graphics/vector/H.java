package androidx.compose.ui.graphics.vector;

import java.util.ArrayList;
import java.util.List;

public final class h {
    public final ArrayList a;

    public h() {
        super();
        this.a = new ArrayList(0x20);
    }

    public final h arcTo(float f, float f1, float f2, boolean z, boolean z1, float f3, float f4) {
        i i0 = new i(f, f1, f2, z, z1, f3, f4);
        this.a.add(i0);
        return this;
    }

    public final h arcToRelative(float f, float f1, float f2, boolean z, boolean z1, float f3, float f4) {
        r r0 = new r(f, f1, f2, z, z1, f3, f4);
        this.a.add(r0);
        return this;
    }

    public final h close() {
        this.a.add(j.INSTANCE);
        return this;
    }

    public final h curveTo(float f, float f1, float f2, float f3, float f4, float f5) {
        k k0 = new k(f, f1, f2, f3, f4, f5);
        this.a.add(k0);
        return this;
    }

    public final h curveToRelative(float f, float f1, float f2, float f3, float f4, float f5) {
        s s0 = new s(f, f1, f2, f3, f4, f5);
        this.a.add(s0);
        return this;
    }

    public final List getNodes() {
        return this.a;
    }

    public final h horizontalLineTo(float f) {
        l l0 = new l(f);
        this.a.add(l0);
        return this;
    }

    public final h horizontalLineToRelative(float f) {
        t t0 = new t(f);
        this.a.add(t0);
        return this;
    }

    public final h lineTo(float f, float f1) {
        m m0 = new m(f, f1);
        this.a.add(m0);
        return this;
    }

    public final h lineToRelative(float f, float f1) {
        u u0 = new u(f, f1);
        this.a.add(u0);
        return this;
    }

    public final h moveTo(float f, float f1) {
        n n0 = new n(f, f1);
        this.a.add(n0);
        return this;
    }

    public final h moveToRelative(float f, float f1) {
        v v0 = new v(f, f1);
        this.a.add(v0);
        return this;
    }

    public final h quadTo(float f, float f1, float f2, float f3) {
        o o0 = new o(f, f1, f2, f3);
        this.a.add(o0);
        return this;
    }

    public final h quadToRelative(float f, float f1, float f2, float f3) {
        w w0 = new w(f, f1, f2, f3);
        this.a.add(w0);
        return this;
    }

    public final h reflectiveCurveTo(float f, float f1, float f2, float f3) {
        p p0 = new p(f, f1, f2, f3);
        this.a.add(p0);
        return this;
    }

    public final h reflectiveCurveToRelative(float f, float f1, float f2, float f3) {
        x x0 = new x(f, f1, f2, f3);
        this.a.add(x0);
        return this;
    }

    public final h reflectiveQuadTo(float f, float f1) {
        q q0 = new q(f, f1);
        this.a.add(q0);
        return this;
    }

    public final h reflectiveQuadToRelative(float f, float f1) {
        y y0 = new y(f, f1);
        this.a.add(y0);
        return this;
    }

    public final h verticalLineTo(float f) {
        A a0 = new A(f);
        this.a.add(a0);
        return this;
    }

    public final h verticalLineToRelative(float f) {
        z z0 = new z(f);
        this.a.add(z0);
        return this;
    }
}

