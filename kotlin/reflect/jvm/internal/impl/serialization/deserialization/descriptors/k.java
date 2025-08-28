package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.X;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Property;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import m8.g;
import m8.l;
import m8.n;

public final class k extends X implements c {
    public final ProtoBuf.Property D;
    public final g E;
    public final l F;
    public final n G;
    public final f H;

    public k(m m0, h0 h00, i i0, Modality modality0, G g0, boolean z, kotlin.reflect.jvm.internal.impl.name.i i1, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, boolean z1, boolean z2, boolean z3, boolean z4, boolean z5, ProtoBuf.Property protoBuf$Property0, g g1, l l0, n n0, f f0) {
        A.checkNotNullParameter(m0, "containingDeclaration");
        A.checkNotNullParameter(i0, "annotations");
        A.checkNotNullParameter(modality0, "modality");
        A.checkNotNullParameter(g0, "visibility");
        A.checkNotNullParameter(i1, "name");
        A.checkNotNullParameter(callableMemberDescriptor$Kind0, "kind");
        A.checkNotNullParameter(protoBuf$Property0, "proto");
        A.checkNotNullParameter(g1, "nameResolver");
        A.checkNotNullParameter(l0, "typeTable");
        A.checkNotNullParameter(n0, "versionRequirementTable");
        super(m0, h00, i0, modality0, g0, z, i1, callableMemberDescriptor$Kind0, o0.NO_SOURCE, z1, z2, z5, false, z3, z4);
        this.D = protoBuf$Property0;
        this.E = g1;
        this.F = l0;
        this.G = n0;
        this.H = f0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.X
    public final X b(m m0, Modality modality0, G g0, h0 h00, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, kotlin.reflect.jvm.internal.impl.name.i i0, o0 o00) {
        A.checkNotNullParameter(m0, "newOwner");
        A.checkNotNullParameter(modality0, "newModality");
        A.checkNotNullParameter(g0, "newVisibility");
        A.checkNotNullParameter(callableMemberDescriptor$Kind0, "kind");
        A.checkNotNullParameter(i0, "newName");
        A.checkNotNullParameter(o00, "source");
        return new k(m0, h00, this.getAnnotations(), modality0, g0, this.isVar(), i0, callableMemberDescriptor$Kind0, this.isLateInit(), this.isConst(), this.isExternal(), this.isDelegated(), this.isExpect(), this.getProto(), this.getNameResolver(), this.getTypeTable(), this.getVersionRequirementTable(), this.getContainerSource());
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.c
    public f getContainerSource() {
        return this.H;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.c
    public g getNameResolver() {
        return this.E;
    }

    public ProtoBuf.Property getProto() {
        return this.D;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.c
    public E getProto() {
        return this.getProto();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.c
    public l getTypeTable() {
        return this.F;
    }

    public n getVersionRequirementTable() {
        return this.G;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.X, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.c
    public boolean isExternal() {
        Boolean boolean0 = m8.f.IS_EXTERNAL_PROPERTY.get(this.getProto().getFlags());
        A.checkNotNullExpressionValue(boolean0, "IS_EXTERNAL_PROPERTY.get(proto.flags)");
        return boolean0.booleanValue();
    }
}

