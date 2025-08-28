package kotlin.reflect.jvm.internal.impl.types;

import U7.a;
import androidx.compose.animation.j0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.S0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.w;
import kotlin.reflect.jvm.internal.impl.types.checker.f;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.t;
import v8.g;
import v8.i;

public final class TypeParameterUpperBoundEraser {
    public static final C0 Companion;
    public final B a;
    public final B0 b;
    public final l c;
    public final w d;

    static {
        TypeParameterUpperBoundEraser.Companion = new C0(null);
    }

    public TypeParameterUpperBoundEraser(B b0, B0 b00) {
        A.checkNotNullParameter(b0, "projectionComputer");
        A.checkNotNullParameter(b00, "options");
        super();
        this.a = b0;
        this.b = b00;
        v v0 = new v("Type parameter upper bound erasure results");
        this.c = n.lazy(new a() {
            {
                TypeParameterUpperBoundEraser.this = typeParameterUpperBoundEraser0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final g invoke() {
                return i.createErrorType(ErrorTypeKind.CANNOT_COMPUTE_ERASED_BOUND, new String[]{TypeParameterUpperBoundEraser.this.toString()});
            }
        });
        w w0 = v0.createMemoizedFunction(new U7.l() {
            {
                TypeParameterUpperBoundEraser.this = typeParameterUpperBoundEraser0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((D0)object0));
            }

            public final L invoke(D0 d00) {
                return TypeParameterUpperBoundEraser.access$getErasedUpperBoundInternal(TypeParameterUpperBoundEraser.this, d00.getTypeParameter(), d00.getTypeAttr());
            }
        });
        A.checkNotNullExpressionValue(w0, "storage.createMemoizedFu…ameter, typeAttr) }\n    }");
        this.d = w0;
    }

    public TypeParameterUpperBoundEraser(B b0, B0 b00, int v, s s0) {
        if((v & 2) != 0) {
            b00 = new B0(false, false);
        }
        this(b0, b00);
    }

    public final L a(C c0) {
        T t0 = c0.getDefaultType();
        if(t0 != null) {
            L l0 = TypeUtilsKt.replaceArgumentsWithStarProjections(t0);
            if(l0 != null) {
                return l0;
            }
        }
        return (g)this.c.getValue();
    }

    public static final L access$getErasedUpperBoundInternal(TypeParameterUpperBoundEraser typeParameterUpperBoundEraser0, v0 v00, C c0) {
        E0 e00;
        typeParameterUpperBoundEraser0.getClass();
        Set set0 = c0.getVisitedTypeParameters();
        if(set0 != null && set0.contains(v00.getOriginal())) {
            return typeParameterUpperBoundEraser0.a(c0);
        }
        T t0 = v00.getDefaultType();
        A.checkNotNullExpressionValue(t0, "typeParameter.defaultType");
        Iterable iterable0 = TypeUtilsKt.extractTypeParametersFromUpperBounds(t0, set0);
        LinkedHashMap linkedHashMap0 = new LinkedHashMap(j0.h(iterable0, 10, 16));
        for(Object object0: iterable0) {
            v0 v01 = (v0)object0;
            if(set0 == null || !set0.contains(v01)) {
                L l0 = typeParameterUpperBoundEraser0.getErasedUpperBound(v01, c0.withNewVisitedTypeParameter(v00));
                e00 = typeParameterUpperBoundEraser0.a.computeProjection(v01, c0, typeParameterUpperBoundEraser0, l0);
            }
            else {
                e00 = R0.makeStarProjection(v01, c0);
                A.checkNotNullExpressionValue(e00, "makeStarProjection(it, typeAttr)");
            }
            Pair pair0 = t.to(v01.getTypeConstructor(), e00);
            linkedHashMap0.put(pair0.getFirst(), pair0.getSecond());
        }
        O0 o00 = O0.create(z0.createByConstructorsMap$default(A0.Companion, linkedHashMap0, false, 2, null));
        A.checkNotNullExpressionValue(o00, "create(TypeConstructorSu…ap(erasedTypeParameters))");
        List list0 = v00.getUpperBounds();
        A.checkNotNullExpressionValue(list0, "typeParameter.upperBounds");
        Set set1 = typeParameterUpperBoundEraser0.b(o00, list0, c0);
        if(!set1.isEmpty()) {
            if(!typeParameterUpperBoundEraser0.b.getIntersectUpperBounds()) {
                if(set1.size() != 1) {
                    throw new IllegalArgumentException("Should only be one computed upper bound if no need to intersect all bounds");
                }
                return (L)s0.single(set1);
            }
            Iterable iterable1 = s0.toList(set1);
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable1, 10));
            for(Object object1: iterable1) {
                arrayList0.add(((L)object1).unwrap());
            }
            return f.intersectTypes(arrayList0);
        }
        return typeParameterUpperBoundEraser0.a(c0);
    }

    public final Set b(O0 o00, List list0, C c0) {
        Set set0 = S0.createSetBuilder();
        for(Object object0: list0) {
            L l0 = (L)object0;
            h h0 = l0.getConstructor().getDeclarationDescriptor();
            B0 b00 = this.b;
            if(h0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.f) {
                Set set1 = c0.getVisitedTypeParameters();
                set0.add(TypeParameterUpperBoundEraser.Companion.replaceArgumentsOfUpperBound(l0, o00, set1, b00.getLeaveNonTypeParameterTypes()));
            }
            else if(h0 instanceof v0) {
                Set set2 = c0.getVisitedTypeParameters();
                if(set2 == null || !set2.contains(h0)) {
                    List list1 = ((v0)h0).getUpperBounds();
                    A.checkNotNullExpressionValue(list1, "declaration.upperBounds");
                    set0.addAll(this.b(o00, list1, c0));
                }
                else {
                    set0.add(this.a(c0));
                }
            }
            if(!b00.getIntersectUpperBounds()) {
                break;
            }
        }
        return S0.build(set0);
    }

    public final L getErasedUpperBound(v0 v00, C c0) {
        A.checkNotNullParameter(v00, "typeParameter");
        A.checkNotNullParameter(c0, "typeAttr");
        D0 d00 = new D0(v00, c0);
        Object object0 = ((kotlin.reflect.jvm.internal.impl.storage.t)this.d).invoke(d00);
        A.checkNotNullExpressionValue(object0, "getErasedUpperBound(Data…typeParameter, typeAttr))");
        return (L)object0;
    }
}

