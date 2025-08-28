package b8;

import Z7.q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.L;
import kotlin.collections.A0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassKind;
import kotlin.reflect.jvm.internal.impl.builtins.s;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.F;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.Z;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.g0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.w0;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.n;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.k;
import kotlin.reflect.jvm.internal.impl.types.x0;

public final class e extends kotlin.reflect.jvm.internal.impl.descriptors.impl.e {
    public static final b Companion;
    public final E f;
    public final Z g;
    public final FunctionClassKind h;
    public final int i;
    public final d j;
    public final i k;
    public final List l;
    public static final c m;
    public static final c n;

    static {
        e.Companion = new b(null);
        kotlin.reflect.jvm.internal.impl.name.i i0 = kotlin.reflect.jvm.internal.impl.name.i.identifier("Function");
        e.m = new c(s.BUILT_INS_PACKAGE_FQ_NAME, i0);
        kotlin.reflect.jvm.internal.impl.name.i i1 = kotlin.reflect.jvm.internal.impl.name.i.identifier("KFunction");
        e.n = new c(s.KOTLIN_REFLECT_FQ_NAME, i1);
    }

    public e(E e0, Z z0, FunctionClassKind functionClassKind0, int v) {
        A.checkNotNullParameter(e0, "storageManager");
        A.checkNotNullParameter(z0, "containingDeclaration");
        A.checkNotNullParameter(functionClassKind0, "functionKind");
        super(e0, functionClassKind0.numberedClassName(v));
        this.f = e0;
        this.g = z0;
        this.h = functionClassKind0;
        this.i = v;
        this.j = new d(this);
        this.k = new i(e0, this);
        ArrayList arrayList0 = new ArrayList();
        q q0 = new q(1, v);
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(q0, 10));
        Iterator iterator0 = q0.iterator();
        while(iterator0.hasNext()) {
            kotlin.reflect.jvm.internal.impl.name.i i0 = kotlin.reflect.jvm.internal.impl.name.i.identifier(B.e.j(((A0)iterator0).nextInt(), "P"));
            arrayList0.add(g0.createWithDefaultBound(this, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i.Companion.getEMPTY(), false, Variance.IN_VARIANCE, i0, arrayList0.size(), this.f));
            arrayList1.add(L.INSTANCE);
        }
        kotlin.reflect.jvm.internal.impl.name.i i1 = kotlin.reflect.jvm.internal.impl.name.i.identifier("R");
        arrayList0.add(g0.createWithDefaultBound(this, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i.Companion.getEMPTY(), false, Variance.OUT_VARIANCE, i1, arrayList0.size(), this.f));
        this.l = s0.toList(arrayList0);
    }

    public static final Z access$getContainingDeclaration$p(e e0) {
        return e0.g;
    }

    public static final c access$getFunctionClassId$cp() {
        return e.m;
    }

    public static final c access$getKFunctionClassId$cp() {
        return e.n;
    }

    public static final List access$getParameters$p(e e0) {
        return e0.l;
    }

    public static final E access$getStorageManager$p(e e0) {
        return e0.f;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public kotlin.reflect.jvm.internal.impl.descriptors.annotations.i getAnnotations() {
        return kotlin.reflect.jvm.internal.impl.descriptors.annotations.i.Companion.getEMPTY();
    }

    public final int getArity() {
        return this.i;
    }

    public Void getCompanionObjectDescriptor() [...] // Inlined contents

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public f getCompanionObjectDescriptor() {
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public Collection getConstructors() {
        return this.getConstructors();
    }

    public List getConstructors() {
        return h0.emptyList();
    }

    public Z getContainingDeclaration() {
        return this.g;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public m getContainingDeclaration() {
        return this.getContainingDeclaration();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public List getDeclaredTypeParameters() {
        return this.l;
    }

    public final FunctionClassKind getFunctionKind() {
        return this.h;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public ClassKind getKind() {
        return ClassKind.INTERFACE;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public Modality getModality() {
        return Modality.ABSTRACT;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public Collection getSealedSubclasses() {
        return this.getSealedSubclasses();
    }

    public List getSealedSubclasses() {
        return h0.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public o0 getSource() {
        A.checkNotNullExpressionValue(o0.NO_SOURCE, "NO_SOURCE");
        return o0.NO_SOURCE;
    }

    public n getStaticScope() {
        return n.INSTANCE;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public o getStaticScope() {
        return this.getStaticScope();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public x0 getTypeConstructor() {
        return this.j;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.L
    public o getUnsubstitutedMemberScope(k k0) {
        A.checkNotNullParameter(k0, "kotlinTypeRefiner");
        return this.k;
    }

    public Void getUnsubstitutedPrimaryConstructor() [...] // Inlined contents

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public kotlin.reflect.jvm.internal.impl.descriptors.e getUnsubstitutedPrimaryConstructor() {
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public w0 getValueClassRepresentation() {
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public G getVisibility() {
        A.checkNotNullExpressionValue(F.PUBLIC, "PUBLIC");
        return F.PUBLIC;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public boolean isActual() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public boolean isCompanionObject() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public boolean isData() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public boolean isExpect() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public boolean isExternal() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public boolean isFun() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public boolean isInline() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public boolean isInner() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public boolean isValue() {
        return false;
    }

    @Override
    public String toString() {
        String s = this.getName().asString();
        A.checkNotNullExpressionValue(s, "name.asString()");
        return s;
    }
}

