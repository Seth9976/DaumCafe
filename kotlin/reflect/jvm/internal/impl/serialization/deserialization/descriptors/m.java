package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeAlias;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.types.L0;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.O0;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import m8.l;
import m8.n;

public final class m extends AbstractTypeAliasDescriptor implements g {
    public final E i;
    public final ProtoBuf.TypeAlias j;
    public final m8.g k;
    public final l l;
    public final n m;
    public final f n;
    public T o;
    public T p;
    public List q;
    public T r;

    public m(E e0, kotlin.reflect.jvm.internal.impl.descriptors.m m0, i i0, kotlin.reflect.jvm.internal.impl.name.i i1, G g0, ProtoBuf.TypeAlias protoBuf$TypeAlias0, m8.g g1, l l0, n n0, f f0) {
        A.checkNotNullParameter(e0, "storageManager");
        A.checkNotNullParameter(m0, "containingDeclaration");
        A.checkNotNullParameter(i0, "annotations");
        A.checkNotNullParameter(i1, "name");
        A.checkNotNullParameter(g0, "visibility");
        A.checkNotNullParameter(protoBuf$TypeAlias0, "proto");
        A.checkNotNullParameter(g1, "nameResolver");
        A.checkNotNullParameter(l0, "typeTable");
        A.checkNotNullParameter(n0, "versionRequirementTable");
        A.checkNotNullExpressionValue(o0.NO_SOURCE, "NO_SOURCE");
        super(m0, i0, i1, o0.NO_SOURCE, g0);
        this.i = e0;
        this.j = protoBuf$TypeAlias0;
        this.k = g1;
        this.l = l0;
        this.m = n0;
        this.n = f0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor
    public final List c() {
        List list0 = this.q;
        if(list0 == null) {
            A.throwUninitializedPropertyAccessException("typeConstructorParameters");
            return null;
        }
        return list0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor
    public kotlin.reflect.jvm.internal.impl.descriptors.f getClassDescriptor() {
        if(!N.isError(this.getExpandedType())) {
            h h0 = this.getExpandedType().getConstructor().getDeclarationDescriptor();
            return h0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.f ? ((kotlin.reflect.jvm.internal.impl.descriptors.f)h0) : null;
        }
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.g
    public f getContainerSource() {
        return this.n;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor
    public T getDefaultType() {
        T t0 = this.r;
        if(t0 == null) {
            A.throwUninitializedPropertyAccessException("defaultTypeImpl");
            return null;
        }
        return t0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor
    public T getExpandedType() {
        T t0 = this.p;
        if(t0 != null) {
            return t0;
        }
        A.throwUninitializedPropertyAccessException("expandedType");
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.g
    public m8.g getNameResolver() {
        return this.k;
    }

    public ProtoBuf.TypeAlias getProto() {
        return this.j;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.g
    public kotlin.reflect.jvm.internal.impl.protobuf.E getProto() {
        return this.getProto();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor
    public final E getStorageManager() {
        return this.i;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.g
    public l getTypeTable() {
        return this.l;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor
    public T getUnderlyingType() {
        T t0 = this.o;
        if(t0 != null) {
            return t0;
        }
        A.throwUninitializedPropertyAccessException("underlyingType");
        return null;
    }

    public n getVersionRequirementTable() {
        return this.m;
    }

    public final void initialize(List list0, T t0, T t1) {
        A.checkNotNullParameter(list0, "declaredTypeParameters");
        A.checkNotNullParameter(t0, "underlyingType");
        A.checkNotNullParameter(t1, "expandedType");
        this.initialize(list0);
        this.o = t0;
        this.p = t1;
        this.q = TypeParameterUtilsKt.computeConstructorTypeParameters(this);
        this.r = this.b();
        this.getTypeAliasConstructors();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor
    public kotlin.reflect.jvm.internal.impl.descriptors.n substitute(O0 o00) {
        return this.substitute(o00);
    }

    public u0 substitute(O0 o00) {
        A.checkNotNullParameter(o00, "substitutor");
        if(o00.isEmpty()) {
            return this;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.m m0 = this.getContainingDeclaration();
        A.checkNotNullExpressionValue(m0, "containingDeclaration");
        i i0 = this.getAnnotations();
        A.checkNotNullExpressionValue(i0, "annotations");
        kotlin.reflect.jvm.internal.impl.name.i i1 = this.getName();
        A.checkNotNullExpressionValue(i1, "name");
        G g0 = this.getVisibility();
        u0 u00 = new m(this.i, m0, i0, i1, g0, this.getProto(), this.getNameResolver(), this.getTypeTable(), this.getVersionRequirementTable(), this.getContainerSource());
        List list0 = this.getDeclaredTypeParameters();
        L l0 = o00.safeSubstitute(this.getUnderlyingType(), Variance.INVARIANT);
        A.checkNotNullExpressionValue(l0, "substitutor.safeSubstitu…Type, Variance.INVARIANT)");
        T t0 = L0.asSimpleType(l0);
        L l1 = o00.safeSubstitute(this.getExpandedType(), Variance.INVARIANT);
        A.checkNotNullExpressionValue(l1, "substitutor.safeSubstitu…Type, Variance.INVARIANT)");
        ((m)u00).initialize(list0, t0, L0.asSimpleType(l1));
        return u00;
    }
}

