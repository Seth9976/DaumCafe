package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.types.E0;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.U0;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import kotlin.reflect.jvm.internal.impl.types.m0;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.x0;
import v8.i;
import x8.b;

public final class m extends T implements b {
    public final CaptureStatus c;
    public final NewCapturedTypeConstructor d;
    public final U0 e;
    public final m0 f;
    public final boolean g;
    public final boolean h;

    public m(CaptureStatus captureStatus0, U0 u00, E0 e00, v0 v00) {
        A.checkNotNullParameter(captureStatus0, "captureStatus");
        A.checkNotNullParameter(e00, "projection");
        A.checkNotNullParameter(v00, "typeParameter");
        this(captureStatus0, new NewCapturedTypeConstructor(e00, null, null, v00, 6, null), u00, null, false, false, 56, null);
    }

    public m(CaptureStatus captureStatus0, NewCapturedTypeConstructor newCapturedTypeConstructor0, U0 u00, m0 m00, boolean z, boolean z1) {
        A.checkNotNullParameter(captureStatus0, "captureStatus");
        A.checkNotNullParameter(newCapturedTypeConstructor0, "constructor");
        A.checkNotNullParameter(m00, "attributes");
        super();
        this.c = captureStatus0;
        this.d = newCapturedTypeConstructor0;
        this.e = u00;
        this.f = m00;
        this.g = z;
        this.h = z1;
    }

    public m(CaptureStatus captureStatus0, NewCapturedTypeConstructor newCapturedTypeConstructor0, U0 u00, m0 m00, boolean z, boolean z1, int v, s s0) {
        if((v & 8) != 0) {
            m00 = m0.Companion.getEmpty();
        }
        this(captureStatus0, newCapturedTypeConstructor0, u00, m00, ((v & 16) == 0 ? z : false), ((v & 0x20) == 0 ? z1 : false));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.L
    public List getArguments() {
        return h0.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.L
    public m0 getAttributes() {
        return this.f;
    }

    public final CaptureStatus getCaptureStatus() {
        return this.c;
    }

    public NewCapturedTypeConstructor getConstructor() {
        return this.d;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.L
    public x0 getConstructor() {
        return this.getConstructor();
    }

    public final U0 getLowerType() {
        return this.e;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.L
    public o getMemberScope() {
        return i.createErrorScope(ErrorScopeKind.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.L
    public boolean isMarkedNullable() {
        return this.g;
    }

    public final boolean isProjectionNotNull() {
        return this.h;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.T
    public T makeNullableAsSpecified(boolean z) {
        return this.makeNullableAsSpecified(z);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.U0
    public U0 makeNullableAsSpecified(boolean z) {
        return this.makeNullableAsSpecified(z);
    }

    public m makeNullableAsSpecified(boolean z) {
        return new m(this.c, this.getConstructor(), this.e, this.getAttributes(), z, false, 0x20, null);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.L
    public L refine(k k0) {
        return this.refine(k0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.U0
    public U0 refine(k k0) {
        return this.refine(k0);
    }

    public m refine(k k0) {
        A.checkNotNullParameter(k0, "kotlinTypeRefiner");
        NewCapturedTypeConstructor newCapturedTypeConstructor0 = this.getConstructor().refine(k0);
        U0 u00 = this.e;
        if(u00 != null) {
            U0 u01 = k0.refineType(u00).unwrap();
            return new m(this.c, newCapturedTypeConstructor0, u01, this.getAttributes(), this.isMarkedNullable(), false, 0x20, null);
        }
        return new m(this.c, newCapturedTypeConstructor0, null, this.getAttributes(), this.isMarkedNullable(), false, 0x20, null);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.T
    public T replaceAttributes(m0 m00) {
        A.checkNotNullParameter(m00, "newAttributes");
        return new m(this.c, this.getConstructor(), this.e, m00, this.isMarkedNullable(), this.h);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.U0
    public U0 replaceAttributes(m0 m00) {
        return this.replaceAttributes(m00);
    }
}

