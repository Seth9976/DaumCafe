package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.F;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.n;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Constructor;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import m8.g;
import m8.l;

public final class d extends n implements c {
    public final ProtoBuf.Constructor G;
    public final g H;
    public final l I;
    public final m8.n J;
    public final f K;

    public d(kotlin.reflect.jvm.internal.impl.descriptors.f f0, kotlin.reflect.jvm.internal.impl.descriptors.l l0, i i0, boolean z, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, ProtoBuf.Constructor protoBuf$Constructor0, g g0, l l1, m8.n n0, f f1, o0 o00) {
        A.checkNotNullParameter(f0, "containingDeclaration");
        A.checkNotNullParameter(i0, "annotations");
        A.checkNotNullParameter(callableMemberDescriptor$Kind0, "kind");
        A.checkNotNullParameter(protoBuf$Constructor0, "proto");
        A.checkNotNullParameter(g0, "nameResolver");
        A.checkNotNullParameter(l1, "typeTable");
        A.checkNotNullParameter(n0, "versionRequirementTable");
        super(f0, l0, i0, z, callableMemberDescriptor$Kind0, (o00 == null ? o0.NO_SOURCE : o00));
        this.G = protoBuf$Constructor0;
        this.H = g0;
        this.I = l1;
        this.J = n0;
        this.K = f1;
    }

    public d(kotlin.reflect.jvm.internal.impl.descriptors.f f0, kotlin.reflect.jvm.internal.impl.descriptors.l l0, i i0, boolean z, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, ProtoBuf.Constructor protoBuf$Constructor0, g g0, l l1, m8.n n0, f f1, o0 o00, int v, s s0) {
        this(f0, l0, i0, z, callableMemberDescriptor$Kind0, protoBuf$Constructor0, g0, l1, n0, f1, ((v & 0x400) == 0 ? o00 : null));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.n
    public F createSubstitutedCopy(m m0, L l0, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, kotlin.reflect.jvm.internal.impl.name.i i0, i i1, o0 o00) {
        return this.d(m0, l0, callableMemberDescriptor$Kind0, i1, o00);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.n
    public n createSubstitutedCopy(m m0, L l0, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, kotlin.reflect.jvm.internal.impl.name.i i0, i i1, o0 o00) {
        return this.d(m0, l0, callableMemberDescriptor$Kind0, i1, o00);
    }

    public final d d(m m0, L l0, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, i i0, o0 o00) {
        A.checkNotNullParameter(m0, "newOwner");
        A.checkNotNullParameter(callableMemberDescriptor$Kind0, "kind");
        A.checkNotNullParameter(i0, "annotations");
        A.checkNotNullParameter(o00, "source");
        d d0 = new d(((kotlin.reflect.jvm.internal.impl.descriptors.f)m0), ((kotlin.reflect.jvm.internal.impl.descriptors.l)l0), i0, this.F, callableMemberDescriptor$Kind0, this.getProto(), this.getNameResolver(), this.getTypeTable(), this.getVersionRequirementTable(), this.getContainerSource(), o00);
        d0.setHasStableParameterNames(this.hasStableParameterNames());
        return d0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.c
    public f getContainerSource() {
        return this.K;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.c
    public g getNameResolver() {
        return this.H;
    }

    public ProtoBuf.Constructor getProto() {
        return this.G;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.c
    public E getProto() {
        return this.getProto();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.c
    public l getTypeTable() {
        return this.I;
    }

    public m8.n getVersionRequirementTable() {
        return this.J;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.c, kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.e
    public boolean isExternal() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.e
    public boolean isInline() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.e
    public boolean isSuspend() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.e
    public boolean isTailrec() {
        return false;
    }
}

