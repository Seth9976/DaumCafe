package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import U7.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.e;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.o;
import kotlin.reflect.jvm.internal.impl.descriptors.p;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.n;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.O0;
import kotlin.reflect.jvm.internal.impl.types.R0;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.U0;
import kotlin.reflect.jvm.internal.impl.types.x0;

public abstract class AbstractTypeAliasDescriptor extends s implements u0 {
    public final G f;
    public List g;
    public final h h;

    public AbstractTypeAliasDescriptor(m m0, i i0, kotlin.reflect.jvm.internal.impl.name.i i1, o0 o00, G g0) {
        A.checkNotNullParameter(m0, "containingDeclaration");
        A.checkNotNullParameter(i0, "annotations");
        A.checkNotNullParameter(i1, "name");
        A.checkNotNullParameter(o00, "sourceElement");
        A.checkNotNullParameter(g0, "visibilityImpl");
        super(m0, i0, i1, o00);
        this.f = g0;
        this.h = new h(this);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.s, kotlin.reflect.jvm.internal.impl.descriptors.u0
    public Object accept(o o0, Object object0) {
        A.checkNotNullParameter(o0, "visitor");
        return o0.visitTypeAliasDescriptor(this, object0);
    }

    public final T b() {
        kotlin.reflect.jvm.internal.impl.resolve.scopes.o o0;
        f f0 = this.getClassDescriptor();
        if(f0 == null) {
            o0 = n.INSTANCE;
        }
        else {
            o0 = f0.getUnsubstitutedMemberScope();
            if(o0 == null) {
                o0 = n.INSTANCE;
            }
        }
        T t0 = R0.makeUnsubstitutedType(this, o0, new AbstractTypeAliasDescriptor.computeDefaultType.1(this));
        A.checkNotNullExpressionValue(t0, "@OptIn(TypeRefinement::c…s)?.defaultType\n        }");
        return t0;
    }

    public abstract List c();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.u0
    public abstract f getClassDescriptor();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.u0
    public List getDeclaredTypeParameters() {
        List list0 = this.g;
        if(list0 == null) {
            A.throwUninitializedPropertyAccessException("declaredTypeParametersImpl");
            return null;
        }
        return list0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.u0
    public abstract T getDefaultType();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.u0
    public abstract T getExpandedType();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.u0
    public Modality getModality() {
        return Modality.FINAL;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.u0
    public kotlin.reflect.jvm.internal.impl.descriptors.h getOriginal() {
        return this.getOriginal();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.s, kotlin.reflect.jvm.internal.impl.descriptors.u0
    public m getOriginal() {
        return this.getOriginal();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.s
    public p getOriginal() {
        return this.getOriginal();
    }

    public u0 getOriginal() {
        p p0 = super.getOriginal();
        A.checkNotNull(p0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeAliasDescriptor");
        return (u0)p0;
    }

    public abstract E getStorageManager();

    public final Collection getTypeAliasConstructors() {
        f f0 = this.getClassDescriptor();
        if(f0 == null) {
            return h0.emptyList();
        }
        Collection collection0 = f0.getConstructors();
        A.checkNotNullExpressionValue(collection0, "classDescriptor.constructors");
        Collection collection1 = new ArrayList();
        for(Object object0: collection0) {
            E e0 = this.getStorageManager();
            A.checkNotNullExpressionValue(((e)object0), "it");
            d0 d00 = f0.Companion.createIfAvailable(e0, this, ((e)object0));
            if(d00 != null) {
                ((ArrayList)collection1).add(d00);
            }
        }
        return collection1;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.u0
    public x0 getTypeConstructor() {
        return this.h;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.u0
    public abstract T getUnderlyingType();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.u0
    public G getVisibility() {
        return this.f;
    }

    public final void initialize(List list0) {
        A.checkNotNullParameter(list0, "declaredTypeParameters");
        this.g = list0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.u0
    public boolean isActual() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.u0
    public boolean isExpect() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.u0
    public boolean isExternal() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.u0
    public boolean isInner() {
        return R0.contains(this.getUnderlyingType(), new l() {
            {
                AbstractTypeAliasDescriptor.this = abstractTypeAliasDescriptor0;
                super(1);
            }

            public final Boolean invoke(U0 u00) {
                A.checkNotNullExpressionValue(u00, "type");
                if(!N.isError(u00)) {
                    kotlin.reflect.jvm.internal.impl.descriptors.h h0 = u00.getConstructor().getDeclarationDescriptor();
                    return !(h0 instanceof v0) || A.areEqual(((v0)h0).getContainingDeclaration(), AbstractTypeAliasDescriptor.this) ? false : true;
                }
                return false;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((U0)object0));
            }
        });
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.u0
    public abstract kotlin.reflect.jvm.internal.impl.descriptors.n substitute(O0 arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.r
    public String toString() {
        return "typealias " + this.getName().asString();
    }
}

