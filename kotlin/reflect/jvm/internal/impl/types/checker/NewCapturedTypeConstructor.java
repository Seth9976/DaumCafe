package kotlin.reflect.jvm.internal.impl.types.checker;

import U7.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.b;
import kotlin.reflect.jvm.internal.impl.types.E0;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.U0;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.x0;

public final class NewCapturedTypeConstructor implements b {
    public final E0 a;
    public a b;
    public final NewCapturedTypeConstructor c;
    public final v0 d;
    public final l e;

    public NewCapturedTypeConstructor(E0 e00, a a0, NewCapturedTypeConstructor newCapturedTypeConstructor0, v0 v00) {
        A.checkNotNullParameter(e00, "projection");
        super();
        this.a = e00;
        this.b = a0;
        this.c = newCapturedTypeConstructor0;
        this.d = v00;
        kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeConstructor._supertypes.2 newCapturedTypeConstructor$_supertypes$20 = new a() {
            {
                NewCapturedTypeConstructor.this = newCapturedTypeConstructor0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                a a0 = NewCapturedTypeConstructor.access$getSupertypesComputation$p(NewCapturedTypeConstructor.this);
                return a0 == null ? null : ((List)a0.invoke());
            }
        };
        this.e = n.lazy(LazyThreadSafetyMode.PUBLICATION, newCapturedTypeConstructor$_supertypes$20);
    }

    public NewCapturedTypeConstructor(E0 e00, a a0, NewCapturedTypeConstructor newCapturedTypeConstructor0, v0 v00, int v, s s0) {
        if((v & 2) != 0) {
            a0 = null;
        }
        if((v & 4) != 0) {
            newCapturedTypeConstructor0 = null;
        }
        if((v & 8) != 0) {
            v00 = null;
        }
        this(e00, a0, newCapturedTypeConstructor0, v00);
    }

    public NewCapturedTypeConstructor(E0 e00, List list0, NewCapturedTypeConstructor newCapturedTypeConstructor0) {
        A.checkNotNullParameter(e00, "projection");
        A.checkNotNullParameter(list0, "supertypes");
        this(e00, new a() {
            final List $supertypes;

            {
                this.$supertypes = list0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                return this.$supertypes;
            }
        }, newCapturedTypeConstructor0, null, 8, null);
    }

    public NewCapturedTypeConstructor(E0 e00, List list0, NewCapturedTypeConstructor newCapturedTypeConstructor0, int v, s s0) {
        if((v & 4) != 0) {
            newCapturedTypeConstructor0 = null;
        }
        this(e00, list0, newCapturedTypeConstructor0);
    }

    public static final a access$getSupertypesComputation$p(NewCapturedTypeConstructor newCapturedTypeConstructor0) {
        return newCapturedTypeConstructor0.b;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        Class class0 = object0 == null ? null : object0.getClass();
        if(!A.areEqual(NewCapturedTypeConstructor.class, class0)) {
            return false;
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedTypeConstructor");
        NewCapturedTypeConstructor newCapturedTypeConstructor0 = (NewCapturedTypeConstructor)object0;
        NewCapturedTypeConstructor newCapturedTypeConstructor1 = this.c == null ? this : this.c;
        NewCapturedTypeConstructor newCapturedTypeConstructor2 = newCapturedTypeConstructor0.c;
        if(newCapturedTypeConstructor2 != null) {
            newCapturedTypeConstructor0 = newCapturedTypeConstructor2;
        }
        return newCapturedTypeConstructor1 == newCapturedTypeConstructor0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.calls.inference.b
    public kotlin.reflect.jvm.internal.impl.builtins.n getBuiltIns() {
        L l0 = this.getProjection().getType();
        A.checkNotNullExpressionValue(l0, "projection.type");
        return TypeUtilsKt.getBuiltIns(l0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.calls.inference.b
    public h getDeclarationDescriptor() {
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.calls.inference.b
    public List getParameters() {
        return h0.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.calls.inference.b
    public E0 getProjection() {
        return this.a;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.calls.inference.b
    public Collection getSupertypes() {
        return this.getSupertypes();
    }

    public List getSupertypes() {
        List list0 = (List)this.e.getValue();
        return list0 == null ? h0.emptyList() : list0;
    }

    @Override
    public int hashCode() {
        return this.c == null ? super.hashCode() : this.c.hashCode();
    }

    public final void initializeSupertypes(List list0) {
        A.checkNotNullParameter(list0, "supertypes");
        this.b = new a() {
            final List $supertypes;

            {
                this.$supertypes = list0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                return this.$supertypes;
            }
        };
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.calls.inference.b
    public boolean isDenotable() {
        return false;
    }

    public NewCapturedTypeConstructor refine(k k0) {
        A.checkNotNullParameter(k0, "kotlinTypeRefiner");
        E0 e00 = this.getProjection().refine(k0);
        A.checkNotNullExpressionValue(e00, "projection.refine(kotlinTypeRefiner)");
        return new NewCapturedTypeConstructor(e00, (this.b == null ? null : new a(k0) {
            final k $kotlinTypeRefiner;

            {
                NewCapturedTypeConstructor.this = newCapturedTypeConstructor0;
                this.$kotlinTypeRefiner = k0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                Iterable iterable0 = NewCapturedTypeConstructor.this.getSupertypes();
                k k0 = this.$kotlinTypeRefiner;
                List list0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                for(Object object0: iterable0) {
                    list0.add(((U0)object0).refine(k0));
                }
                return list0;
            }
        }), (this.c == null ? this : this.c), this.d);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.calls.inference.b
    public x0 refine(k k0) {
        return this.refine(k0);
    }

    @Override
    public String toString() {
        return "CapturedType(" + this.getProjection() + ')';
    }
}

