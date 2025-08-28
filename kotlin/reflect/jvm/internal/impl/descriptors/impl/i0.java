package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import U7.a;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.B0;
import kotlin.reflect.jvm.internal.impl.descriptors.F;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.b;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.n;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.o;
import kotlin.reflect.jvm.internal.impl.descriptors.p;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.resolve.constants.g;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.O0;

public class i0 extends j0 implements z0 {
    public static final h0 Companion;
    public final int g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final L k;
    public final z0 l;

    static {
        i0.Companion = new h0(null);
    }

    public i0(b b0, z0 z00, int v, i i0, kotlin.reflect.jvm.internal.impl.name.i i1, L l0, boolean z, boolean z1, boolean z2, L l1, o0 o00) {
        A.checkNotNullParameter(b0, "containingDeclaration");
        A.checkNotNullParameter(i0, "annotations");
        A.checkNotNullParameter(i1, "name");
        A.checkNotNullParameter(l0, "outType");
        A.checkNotNullParameter(o00, "source");
        super(b0, i0, i1, l0, o00);
        this.g = v;
        this.h = z;
        this.i = z1;
        this.j = z2;
        this.k = l1;
        z0 z01 = z00 == null ? this : z00;
        this.l = z01;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.j0, kotlin.reflect.jvm.internal.impl.descriptors.z0
    public Object accept(o o0, Object object0) {
        A.checkNotNullParameter(o0, "visitor");
        return o0.visitValueParameterDescriptor(this, object0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.z0
    public z0 copy(b b0, kotlin.reflect.jvm.internal.impl.name.i i0, int v) {
        A.checkNotNullParameter(b0, "newOwner");
        A.checkNotNullParameter(i0, "newName");
        i i1 = this.getAnnotations();
        A.checkNotNullExpressionValue(i1, "annotations");
        L l0 = this.getType();
        A.checkNotNullExpressionValue(l0, "type");
        boolean z = this.declaresDefaultValue();
        A.checkNotNullExpressionValue(o0.NO_SOURCE, "NO_SOURCE");
        return new i0(b0, null, v, i1, i0, l0, z, this.isCrossinline(), this.isNoinline(), this.getVarargElementType(), o0.NO_SOURCE);
    }

    public static final i0 createWithDestructuringDeclarations(b b0, z0 z00, int v, i i0, kotlin.reflect.jvm.internal.impl.name.i i1, L l0, boolean z, boolean z1, boolean z2, L l1, o0 o00, a a0) {
        return i0.Companion.createWithDestructuringDeclarations(b0, z00, v, i0, i1, l0, z, z1, z2, l1, o00, a0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.z0
    public boolean declaresDefaultValue() {
        if(this.h) {
            b b0 = this.getContainingDeclaration();
            A.checkNotNull(b0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableMemberDescriptor");
            return ((c)b0).getKind().isReal();
        }
        return false;
    }

    public Void getCompileTimeInitializer() [...] // Inlined contents

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.j0, kotlin.reflect.jvm.internal.impl.descriptors.z0
    public g getCompileTimeInitializer() {
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.z0
    public b getContainingDeclaration() {
        m m0 = super.getContainingDeclaration();
        A.checkNotNull(m0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        return (b)m0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.z0, kotlin.reflect.jvm.internal.impl.descriptors.impl.s, kotlin.reflect.jvm.internal.impl.descriptors.B0
    public m getContainingDeclaration() {
        return this.getContainingDeclaration();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.z0
    public int getIndex() {
        return this.g;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.j0
    public B0 getOriginal() {
        return this.getOriginal();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.j0, kotlin.reflect.jvm.internal.impl.descriptors.z0
    public b getOriginal() {
        return this.getOriginal();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.j0, kotlin.reflect.jvm.internal.impl.descriptors.z0
    public m getOriginal() {
        return this.getOriginal();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.j0
    public p getOriginal() {
        return this.getOriginal();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.z0
    public z0 getOriginal() {
        z0 z00 = this.l;
        return z00 == this ? this : ((i0)z00).getOriginal();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.j0, kotlin.reflect.jvm.internal.impl.descriptors.z0
    public Collection getOverriddenDescriptors() {
        Collection collection0 = this.getContainingDeclaration().getOverriddenDescriptors();
        A.checkNotNullExpressionValue(collection0, "containingDeclaration.overriddenDescriptors");
        Collection collection1 = new ArrayList(kotlin.collections.i0.collectionSizeOrDefault(collection0, 10));
        for(Object object0: collection0) {
            collection1.add(((z0)((b)object0).getValueParameters().get(this.getIndex())));
        }
        return collection1;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.z0
    public L getVarargElementType() {
        return this.k;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.j0, kotlin.reflect.jvm.internal.impl.descriptors.z0
    public G getVisibility() {
        A.checkNotNullExpressionValue(F.LOCAL, "LOCAL");
        return F.LOCAL;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.z0
    public boolean isCrossinline() {
        return this.i;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.j0, kotlin.reflect.jvm.internal.impl.descriptors.z0
    public boolean isLateInit() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.z0
    public boolean isNoinline() {
        return this.j;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.j0, kotlin.reflect.jvm.internal.impl.descriptors.z0
    public boolean isVar() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.j0, kotlin.reflect.jvm.internal.impl.descriptors.z0
    public B0 substitute(O0 o00) {
        return this.substitute(o00);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.j0, kotlin.reflect.jvm.internal.impl.descriptors.z0
    public n substitute(O0 o00) {
        return this.substitute(o00);
    }

    public z0 substitute(O0 o00) {
        A.checkNotNullParameter(o00, "substitutor");
        if(!o00.isEmpty()) {
            throw new UnsupportedOperationException();
        }
        return this;
    }
}

