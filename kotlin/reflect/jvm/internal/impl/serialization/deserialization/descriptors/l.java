package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.F;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.b0;
import kotlin.reflect.jvm.internal.impl.descriptors.m0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Function;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import m8.g;
import m8.n;

public final class l extends b0 implements c {
    public final ProtoBuf.Function F;
    public final g G;
    public final m8.l H;
    public final n I;
    public final f J;

    public l(m m0, m0 m00, i i0, kotlin.reflect.jvm.internal.impl.name.i i1, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, ProtoBuf.Function protoBuf$Function0, g g0, m8.l l0, n n0, f f0, o0 o00) {
        A.checkNotNullParameter(m0, "containingDeclaration");
        A.checkNotNullParameter(i0, "annotations");
        A.checkNotNullParameter(i1, "name");
        A.checkNotNullParameter(callableMemberDescriptor$Kind0, "kind");
        A.checkNotNullParameter(protoBuf$Function0, "proto");
        A.checkNotNullParameter(g0, "nameResolver");
        A.checkNotNullParameter(l0, "typeTable");
        A.checkNotNullParameter(n0, "versionRequirementTable");
        super(m0, m00, i0, i1, callableMemberDescriptor$Kind0, (o00 == null ? o0.NO_SOURCE : o00));
        this.F = protoBuf$Function0;
        this.G = g0;
        this.H = l0;
        this.I = n0;
        this.J = f0;
    }

    public l(m m0, m0 m00, i i0, kotlin.reflect.jvm.internal.impl.name.i i1, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, ProtoBuf.Function protoBuf$Function0, g g0, m8.l l0, n n0, f f0, o0 o00, int v, s s0) {
        this(m0, m00, i0, i1, callableMemberDescriptor$Kind0, protoBuf$Function0, g0, l0, n0, f0, ((v & 0x400) == 0 ? o00 : null));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.b0
    public final F createSubstitutedCopy(m m0, L l0, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, kotlin.reflect.jvm.internal.impl.name.i i0, i i1, o0 o00) {
        kotlin.reflect.jvm.internal.impl.name.i i3;
        A.checkNotNullParameter(m0, "newOwner");
        A.checkNotNullParameter(callableMemberDescriptor$Kind0, "kind");
        A.checkNotNullParameter(i1, "annotations");
        A.checkNotNullParameter(o00, "source");
        if(i0 == null) {
            kotlin.reflect.jvm.internal.impl.name.i i2 = this.getName();
            A.checkNotNullExpressionValue(i2, "name");
            i3 = i2;
        }
        else {
            i3 = i0;
        }
        F f0 = new l(m0, ((m0)l0), i1, i3, callableMemberDescriptor$Kind0, this.getProto(), this.getNameResolver(), this.getTypeTable(), this.getVersionRequirementTable(), this.getContainerSource(), o00);
        f0.setHasStableParameterNames(this.hasStableParameterNames());
        return f0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.c
    public f getContainerSource() {
        return this.J;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.c
    public g getNameResolver() {
        return this.G;
    }

    public ProtoBuf.Function getProto() {
        return this.F;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.c
    public E getProto() {
        return this.getProto();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.c
    public m8.l getTypeTable() {
        return this.H;
    }

    public n getVersionRequirementTable() {
        return this.I;
    }
}

