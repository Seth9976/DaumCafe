package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.m;
import kotlin.reflect.jvm.internal.impl.types.checker.k;
import kotlin.reflect.jvm.internal.impl.types.x0;

public final class h implements x0 {
    public final AbstractTypeAliasDescriptor a;

    public h(AbstractTypeAliasDescriptor abstractTypeAliasDescriptor0) {
        super();
        this.a = abstractTypeAliasDescriptor0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    public n getBuiltIns() {
        return DescriptorUtilsKt.getBuiltIns(this.getDeclarationDescriptor());
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    public kotlin.reflect.jvm.internal.impl.descriptors.h getDeclarationDescriptor() {
        return this.getDeclarationDescriptor();
    }

    public u0 getDeclarationDescriptor() {
        return this.a;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    public List getParameters() {
        return this.a.c();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    public Collection getSupertypes() {
        Collection collection0 = ((m)this.getDeclarationDescriptor()).getUnderlyingType().getConstructor().getSupertypes();
        A.checkNotNullExpressionValue(collection0, "declarationDescriptor.un…pe.constructor.supertypes");
        return collection0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    public boolean isDenotable() {
        return true;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    public x0 refine(k k0) {
        A.checkNotNullParameter(k0, "kotlinTypeRefiner");
        return this;
    }

    @Override
    public String toString() {
        return "[typealias " + ((r)this.getDeclarationDescriptor()).getName().asString() + ']';
    }
}

