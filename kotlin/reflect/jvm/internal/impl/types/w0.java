package kotlin.reflect.jvm.internal.impl.types;

import U7.l;
import java.util.ArrayDeque;
import java.util.Set;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.utils.t;
import x8.b;
import x8.g;
import x8.i;
import x8.o;

public class w0 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final o d;
    public final j e;
    public final k f;
    public int g;
    public ArrayDeque h;
    public t i;

    public w0(boolean z, boolean z1, boolean z2, o o0, j j0, k k0) {
        A.checkNotNullParameter(o0, "typeSystemContext");
        A.checkNotNullParameter(j0, "kotlinTypePreparator");
        A.checkNotNullParameter(k0, "kotlinTypeRefiner");
        super();
        this.a = z;
        this.b = z1;
        this.c = z2;
        this.d = o0;
        this.e = j0;
        this.f = k0;
    }

    public Boolean addSubtypeConstraint(g g0, g g1, boolean z) {
        A.checkNotNullParameter(g0, "subType");
        A.checkNotNullParameter(g1, "superType");
        return null;
    }

    public static Boolean addSubtypeConstraint$default(w0 w00, g g0, g g1, boolean z, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addSubtypeConstraint");
        }
        if((v & 4) != 0) {
            z = false;
        }
        return w00.addSubtypeConstraint(g0, g1, z);
    }

    public final void clear() {
        ArrayDeque arrayDeque0 = this.h;
        A.checkNotNull(arrayDeque0);
        arrayDeque0.clear();
        t t0 = this.i;
        A.checkNotNull(t0);
        t0.clear();
    }

    public boolean customIsSubtypeOf(g g0, g g1) {
        A.checkNotNullParameter(g0, "subType");
        A.checkNotNullParameter(g1, "superType");
        return true;
    }

    public TypeCheckerState.LowerCapturedTypePolicy getLowerCapturedTypePolicy(i i0, b b0) {
        A.checkNotNullParameter(i0, "subType");
        A.checkNotNullParameter(b0, "superType");
        return TypeCheckerState.LowerCapturedTypePolicy.CHECK_SUBTYPE_AND_LOWER;
    }

    public final ArrayDeque getSupertypesDeque() {
        return this.h;
    }

    public final Set getSupertypesSet() {
        return this.i;
    }

    public final o getTypeSystemContext() {
        return this.d;
    }

    public final void initialize() {
        if(this.h == null) {
            this.h = new ArrayDeque(4);
        }
        if(this.i == null) {
            this.i = t.Companion.create();
        }
    }

    public final boolean isAllowedTypeVariable(g g0) {
        A.checkNotNullParameter(g0, "type");
        return this.c && this.d.isTypeVariableType(g0);
    }

    public final boolean isErrorTypeEqualsToAnything() {
        return this.a;
    }

    public final boolean isStubTypeEqualsToAnything() {
        return this.b;
    }

    public final g prepareType(g g0) {
        A.checkNotNullParameter(g0, "type");
        return this.e.prepareType(g0);
    }

    public final g refineType(g g0) {
        A.checkNotNullParameter(g0, "type");
        return this.f.refineType(g0);
    }

    public boolean runForkingPoint(l l0) {
        A.checkNotNullParameter(l0, "block");
        p0 p00 = new p0();
        l0.invoke(p00);
        return p00.getResult();
    }
}

