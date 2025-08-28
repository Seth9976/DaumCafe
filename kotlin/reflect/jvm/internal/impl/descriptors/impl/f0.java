package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.b;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.e;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.l;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.p;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.name.k;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.types.O0;

public final class f0 extends F implements d0 {
    public static final e0 Companion;
    public final E F;
    public final u0 G;
    public e H;

    static {
        G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(f0.class), "withDispatchReceiver", "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;"));
        f0.Companion = new e0(null);
    }

    public f0(E e0, u0 u00, e e1, d0 d00, i i0, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, o0 o00) {
        super(u00, d00, callableMemberDescriptor$Kind0, k.INIT, i0, o00);
        this.F = e0;
        this.G = u00;
        this.setActual(((AbstractTypeAliasDescriptor)this.getTypeAliasDescriptor()).isActual());
        ((v)e0).createNullableLazyValue(new TypeAliasConstructorDescriptorImpl.withDispatchReceiver.2(this, e1));
        this.H = e1;
    }

    public f0(E e0, u0 u00, e e1, d0 d00, i i0, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, o0 o00, s s0) {
        this(e0, u00, e1, d00, i0, callableMemberDescriptor$Kind0, o00);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F
    public L copy(m m0, Modality modality0, kotlin.reflect.jvm.internal.impl.descriptors.G g0, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, boolean z) {
        return this.copy(m0, modality0, g0, callableMemberDescriptor$Kind0, z);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.impl.d0
    public c copy(m m0, Modality modality0, kotlin.reflect.jvm.internal.impl.descriptors.G g0, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, boolean z) {
        return this.copy(m0, modality0, g0, callableMemberDescriptor$Kind0, z);
    }

    public d0 copy(m m0, Modality modality0, kotlin.reflect.jvm.internal.impl.descriptors.G g0, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, boolean z) {
        A.checkNotNullParameter(m0, "newOwner");
        A.checkNotNullParameter(modality0, "modality");
        A.checkNotNullParameter(g0, "visibility");
        A.checkNotNullParameter(callableMemberDescriptor$Kind0, "kind");
        L l0 = this.newCopyBuilder().setOwner(m0).setModality(modality0).setVisibility(g0).setKind(callableMemberDescriptor$Kind0).setCopyOverrides(z).build();
        A.checkNotNull(l0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (d0)l0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F
    public F createSubstitutedCopy(m m0, L l0, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, kotlin.reflect.jvm.internal.impl.name.i i0, i i1, o0 o00) {
        A.checkNotNullParameter(m0, "newOwner");
        A.checkNotNullParameter(callableMemberDescriptor$Kind0, "kind");
        A.checkNotNullParameter(i1, "annotations");
        A.checkNotNullParameter(o00, "source");
        return new f0(this.F, this.getTypeAliasDescriptor(), this.getUnderlyingConstructorDescriptor(), this, i1, CallableMemberDescriptor.Kind.DECLARATION, o00);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.d0
    public f getConstructedClass() {
        f f0 = ((n)this.getUnderlyingConstructorDescriptor()).getConstructedClass();
        A.checkNotNullExpressionValue(f0, "underlyingConstructorDescriptor.constructedClass");
        return f0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.d0
    public kotlin.reflect.jvm.internal.impl.descriptors.i getContainingDeclaration() {
        return this.getContainingDeclaration();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.d0, kotlin.reflect.jvm.internal.impl.descriptors.impl.s, kotlin.reflect.jvm.internal.impl.descriptors.L
    public m getContainingDeclaration() {
        return this.getContainingDeclaration();
    }

    public u0 getContainingDeclaration() {
        return this.getTypeAliasDescriptor();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.impl.d0
    public L getOriginal() {
        return this.getOriginal();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.impl.d0
    public b getOriginal() {
        return this.getOriginal();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.impl.d0
    public c getOriginal() {
        return this.getOriginal();
    }

    public d0 getOriginal() {
        L l0 = super.getOriginal();
        A.checkNotNull(l0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (d0)l0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.impl.d0
    public m getOriginal() {
        return this.getOriginal();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F
    public p getOriginal() {
        return this.getOriginal();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.impl.d0
    public kotlin.reflect.jvm.internal.impl.types.L getReturnType() {
        kotlin.reflect.jvm.internal.impl.types.L l0 = super.getReturnType();
        A.checkNotNull(l0);
        return l0;
    }

    public final E getStorageManager() {
        return this.F;
    }

    public u0 getTypeAliasDescriptor() {
        return this.G;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.d0
    public e getUnderlyingConstructorDescriptor() {
        return this.H;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.d0
    public boolean isPrimary() {
        return ((n)this.getUnderlyingConstructorDescriptor()).isPrimary();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.impl.d0
    public L substitute(O0 o00) {
        return this.substitute(o00);
    }

    public d0 substitute(O0 o00) {
        A.checkNotNullParameter(o00, "substitutor");
        L l0 = super.substitute(o00);
        A.checkNotNull(l0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl");
        O0 o01 = O0.create(((f0)l0).getReturnType());
        A.checkNotNullExpressionValue(o01, "create(substitutedTypeAliasConstructor.returnType)");
        e e0 = ((n)((n)this.getUnderlyingConstructorDescriptor()).getOriginal()).substitute(o01);
        if(e0 == null) {
            return null;
        }
        ((f0)l0).H = e0;
        return (f0)l0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.d0
    public l substitute(O0 o00) {
        return this.substitute(o00);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.impl.d0
    public kotlin.reflect.jvm.internal.impl.descriptors.n substitute(O0 o00) {
        return this.substitute(o00);
    }
}

