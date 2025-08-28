package v8;

import androidx.compose.animation.j0;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.U0;
import kotlin.reflect.jvm.internal.impl.types.checker.k;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.m0;
import kotlin.reflect.jvm.internal.impl.types.x0;

public final class g extends T {
    public final x0 c;
    public final o d;
    public final ErrorTypeKind e;
    public final List f;
    public final boolean g;
    public final String[] h;
    public final String i;

    public g(x0 x00, o o0, ErrorTypeKind errorTypeKind0, List list0, boolean z, String[] arr_s) {
        A.checkNotNullParameter(x00, "constructor");
        A.checkNotNullParameter(o0, "memberScope");
        A.checkNotNullParameter(errorTypeKind0, "kind");
        A.checkNotNullParameter(list0, "arguments");
        A.checkNotNullParameter(arr_s, "formatParams");
        super();
        this.c = x00;
        this.d = o0;
        this.e = errorTypeKind0;
        this.f = list0;
        this.g = z;
        this.h = arr_s;
        Object[] arr_object = Arrays.copyOf(arr_s, arr_s.length);
        this.i = j0.n(arr_object.length, errorTypeKind0.getDebugMessage(), "format(format, *args)", arr_object);
    }

    public g(x0 x00, o o0, ErrorTypeKind errorTypeKind0, List list0, boolean z, String[] arr_s, int v, s s0) {
        if((v & 8) != 0) {
            list0 = h0.emptyList();
        }
        if((v & 16) != 0) {
            z = false;
        }
        this(x00, o0, errorTypeKind0, list0, z, arr_s);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.L
    public List getArguments() {
        return this.f;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.L
    public m0 getAttributes() {
        return m0.Companion.getEmpty();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.L
    public x0 getConstructor() {
        return this.c;
    }

    public final String getDebugMessage() {
        return this.i;
    }

    public final ErrorTypeKind getKind() {
        return this.e;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.L
    public o getMemberScope() {
        return this.d;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.L
    public boolean isMarkedNullable() {
        return this.g;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.T
    public T makeNullableAsSpecified(boolean z) {
        Object[] arr_object = Arrays.copyOf(this.h, this.h.length);
        return new g(this.getConstructor(), this.getMemberScope(), this.e, this.getArguments(), z, ((String[])arr_object));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.U0
    public U0 makeNullableAsSpecified(boolean z) {
        return this.makeNullableAsSpecified(z);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.L
    public L refine(k k0) {
        return this.refine(k0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.U0
    public U0 refine(k k0) {
        return this.refine(k0);
    }

    public g refine(k k0) {
        A.checkNotNullParameter(k0, "kotlinTypeRefiner");
        return this;
    }

    public final g replaceArguments(List list0) {
        A.checkNotNullParameter(list0, "newArguments");
        Object[] arr_object = Arrays.copyOf(this.h, this.h.length);
        return new g(this.getConstructor(), this.getMemberScope(), this.e, list0, this.isMarkedNullable(), ((String[])arr_object));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.T
    public T replaceAttributes(m0 m00) {
        A.checkNotNullParameter(m00, "newAttributes");
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.U0
    public U0 replaceAttributes(m0 m00) {
        return this.replaceAttributes(m00);
    }
}

