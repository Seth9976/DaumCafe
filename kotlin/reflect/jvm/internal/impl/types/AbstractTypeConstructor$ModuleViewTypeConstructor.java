package kotlin.reflect.jvm.internal.impl.types;

import U7.a;
import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.types.checker.k;

public final class AbstractTypeConstructor.ModuleViewTypeConstructor implements x0 {
    public final k a;
    public final l b;
    public final AbstractTypeConstructor c;

    public AbstractTypeConstructor.ModuleViewTypeConstructor(AbstractTypeConstructor abstractTypeConstructor0, k k0) {
        A.checkNotNullParameter(k0, "kotlinTypeRefiner");
        this.c = abstractTypeConstructor0;
        super();
        this.a = k0;
        kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor.ModuleViewTypeConstructor.refinedSupertypes.2 abstractTypeConstructor$ModuleViewTypeConstructor$refinedSupertypes$20 = new a(abstractTypeConstructor0) {
            {
                AbstractTypeConstructor.ModuleViewTypeConstructor.this = abstractTypeConstructor$ModuleViewTypeConstructor0;
                AbstractTypeConstructor.this = abstractTypeConstructor0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                return kotlin.reflect.jvm.internal.impl.types.checker.l.refineTypes(AbstractTypeConstructor.ModuleViewTypeConstructor.access$getKotlinTypeRefiner$p(AbstractTypeConstructor.ModuleViewTypeConstructor.this), AbstractTypeConstructor.this.getSupertypes());
            }
        };
        this.b = n.lazy(LazyThreadSafetyMode.PUBLICATION, abstractTypeConstructor$ModuleViewTypeConstructor$refinedSupertypes$20);
    }

    public static final k access$getKotlinTypeRefiner$p(AbstractTypeConstructor.ModuleViewTypeConstructor abstractTypeConstructor$ModuleViewTypeConstructor0) {
        return abstractTypeConstructor$ModuleViewTypeConstructor0.a;
    }

    @Override
    public boolean equals(Object object0) {
        return this.c.equals(object0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    public kotlin.reflect.jvm.internal.impl.builtins.n getBuiltIns() {
        kotlin.reflect.jvm.internal.impl.builtins.n n0 = this.c.getBuiltIns();
        A.checkNotNullExpressionValue(n0, "this@AbstractTypeConstructor.builtIns");
        return n0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    public h getDeclarationDescriptor() {
        return this.c.getDeclarationDescriptor();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    public List getParameters() {
        List list0 = this.c.getParameters();
        A.checkNotNullExpressionValue(list0, "this@AbstractTypeConstructor.parameters");
        return list0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    public Collection getSupertypes() {
        return this.getSupertypes();
    }

    public List getSupertypes() {
        return (List)this.b.getValue();
    }

    @Override
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    public boolean isDenotable() {
        return this.c.isDenotable();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    public x0 refine(k k0) {
        A.checkNotNullParameter(k0, "kotlinTypeRefiner");
        return this.c.refine(k0);
    }

    @Override
    public String toString() {
        return this.c.toString();
    }
}

