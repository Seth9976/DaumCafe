package kotlin.reflect.jvm.internal.impl.types;

import U7.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.types.checker.k;
import x8.f;

public final class IntersectionTypeConstructor implements x0, f {
    public L a;
    public final LinkedHashSet b;
    public final int c;

    public IntersectionTypeConstructor(Collection collection0) {
        A.checkNotNullParameter(collection0, "typesToIntersect");
        super();
        collection0.isEmpty();
        LinkedHashSet linkedHashSet0 = new LinkedHashSet(collection0);
        this.b = linkedHashSet0;
        this.c = linkedHashSet0.hashCode();
    }

    public final o createScopeForKotlinType() {
        return TypeIntersectionScope.Companion.create("member scope for intersection type", this.b);
    }

    public final T createType() {
        return KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(m0.Companion.getEmpty(), this, h0.emptyList(), false, this.createScopeForKotlinType(), new l() {
            {
                IntersectionTypeConstructor.this = intersectionTypeConstructor0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((k)object0));
            }

            public final T invoke(k k0) {
                A.checkNotNullParameter(k0, "kotlinTypeRefiner");
                return IntersectionTypeConstructor.this.refine(k0).createType();
            }
        });
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof IntersectionTypeConstructor ? A.areEqual(this.b, ((IntersectionTypeConstructor)object0).b) : false;
    }

    public final L getAlternativeType() {
        return this.a;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    public n getBuiltIns() {
        Object object0 = this.b.iterator().next();
        n n0 = ((L)object0).getConstructor().getBuiltIns();
        A.checkNotNullExpressionValue(n0, "intersectedTypes.iterato…xt().constructor.builtIns");
        return n0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    public h getDeclarationDescriptor() {
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    public List getParameters() {
        return h0.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    public Collection getSupertypes() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.c;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    public boolean isDenotable() {
        return false;
    }

    public final String makeDebugNameForIntersectionType(l l0) {
        A.checkNotNullParameter(l0, "getProperTypeRelatedToStringify");
        K k0 = new K(l0);
        return s0.joinToString$default(s0.sortedWith(this.b, k0), " & ", "{", "}", 0, null, new l() {
            final l $getProperTypeRelatedToStringify;

            {
                this.$getProperTypeRelatedToStringify = l0;
                super(1);
            }

            public final CharSequence invoke(L l0) {
                A.checkNotNullExpressionValue(l0, "it");
                return this.$getProperTypeRelatedToStringify.invoke(l0).toString();
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((L)object0));
            }
        }, 24, null);
    }

    public static String makeDebugNameForIntersectionType$default(IntersectionTypeConstructor intersectionTypeConstructor0, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            l0 = kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor.makeDebugNameForIntersectionType.1.INSTANCE;
        }
        return intersectionTypeConstructor0.makeDebugNameForIntersectionType(l0);

        final class kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor.makeDebugNameForIntersectionType.1 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor.makeDebugNameForIntersectionType.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor.makeDebugNameForIntersectionType.1.INSTANCE = new kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor.makeDebugNameForIntersectionType.1();
            }

            public kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor.makeDebugNameForIntersectionType.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((L)object0));
            }

            public final String invoke(L l0) {
                A.checkNotNullParameter(l0, "it");
                return l0.toString();
            }
        }

    }

    public IntersectionTypeConstructor refine(k k0) {
        IntersectionTypeConstructor intersectionTypeConstructor0;
        A.checkNotNullParameter(k0, "kotlinTypeRefiner");
        Iterable iterable0 = this.getSupertypes();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        Iterator iterator0 = iterable0.iterator();
        boolean z;
        for(z = false; true; z = true) {
            intersectionTypeConstructor0 = null;
            if(!iterator0.hasNext()) {
                break;
            }
            Object object0 = iterator0.next();
            arrayList0.add(((L)object0).refine(k0));
        }
        if(z) {
            L l0 = this.getAlternativeType();
            if(l0 != null) {
                intersectionTypeConstructor0 = l0.refine(k0);
            }
            intersectionTypeConstructor0 = new IntersectionTypeConstructor(arrayList0).setAlternative(((L)intersectionTypeConstructor0));
        }
        return intersectionTypeConstructor0 == null ? this : intersectionTypeConstructor0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    public x0 refine(k k0) {
        return this.refine(k0);
    }

    public final IntersectionTypeConstructor setAlternative(L l0) {
        IntersectionTypeConstructor intersectionTypeConstructor0 = new IntersectionTypeConstructor(this.b);
        intersectionTypeConstructor0.a = l0;
        return intersectionTypeConstructor0;
    }

    @Override
    public String toString() {
        return IntersectionTypeConstructor.makeDebugNameForIntersectionType$default(this, null, 1, null);
    }
}

