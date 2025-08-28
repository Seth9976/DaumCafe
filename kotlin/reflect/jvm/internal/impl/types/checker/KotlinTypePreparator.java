package kotlin.reflect.jvm.internal.impl.types.checker;

import U7.l;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.c;
import kotlin.reflect.jvm.internal.impl.types.E0;
import kotlin.reflect.jvm.internal.impl.types.E;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.T0;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.U0;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.j;
import kotlin.reflect.jvm.internal.impl.types.m0;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.x0;
import x8.g;

public abstract class KotlinTypePreparator extends j {
    public KotlinTypePreparator() {
        super();
    }

    public static T a(T t0) {
        x0 x00 = t0.getConstructor();
        L l0 = null;
        if(x00 instanceof c) {
            E0 e00 = ((c)x00).getProjection();
            if(e00.getProjectionKind() != Variance.IN_VARIANCE) {
                e00 = null;
            }
            if(e00 != null) {
                L l1 = e00.getType();
                if(l1 != null) {
                    l0 = l1.unwrap();
                }
            }
            if(((c)x00).getNewTypeConstructor() == null) {
                E0 e01 = ((c)x00).getProjection();
                Iterable iterable0 = ((c)x00).getSupertypes();
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                for(Object object0: iterable0) {
                    arrayList0.add(((L)object0).unwrap());
                }
                ((c)x00).setNewTypeConstructor(new NewCapturedTypeConstructor(e01, arrayList0, null, 4, null));
            }
            NewCapturedTypeConstructor newCapturedTypeConstructor0 = ((c)x00).getNewTypeConstructor();
            A.checkNotNull(newCapturedTypeConstructor0);
            m0 m00 = t0.getAttributes();
            boolean z = t0.isMarkedNullable();
            return new m(CaptureStatus.FOR_SUBTYPING, newCapturedTypeConstructor0, l0, m00, z, false, 0x20, null);
        }
        if(x00 instanceof IntersectionTypeConstructor && t0.isMarkedNullable()) {
            IntersectionTypeConstructor intersectionTypeConstructor0 = (IntersectionTypeConstructor)x00;
            Iterable iterable1 = intersectionTypeConstructor0.getSupertypes();
            ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(iterable1, 10));
            boolean z1 = false;
            for(Object object1: iterable1) {
                arrayList1.add(TypeUtilsKt.makeNullable(((L)object1)));
                z1 = true;
            }
            if(z1) {
                L l2 = intersectionTypeConstructor0.getAlternativeType();
                if(l2 != null) {
                    l0 = TypeUtilsKt.makeNullable(l2);
                }
                l0 = new IntersectionTypeConstructor(arrayList1).setAlternative(l0);
            }
            if(l0 != null) {
                intersectionTypeConstructor0 = l0;
            }
            return intersectionTypeConstructor0.createType();
        }
        return t0;
    }

    public U0 prepareType(g g0) {
        A.checkNotNullParameter(g0, "type");
        if(!(g0 instanceof L)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        U0 u00 = ((L)g0).unwrap();
        if(u00 instanceof T) {
            return T0.inheritEnhancement(KotlinTypePreparator.a(((T)u00)), u00, new l() {
                {
                    super(1, object0);
                }

                @Override  // kotlin.jvm.internal.CallableReference, kotlin.reflect.h
                public final String getName() {
                    return "prepareType";
                }

                @Override  // kotlin.jvm.internal.CallableReference
                public final kotlin.reflect.g getOwner() {
                    return G.getOrCreateKotlinClass(KotlinTypePreparator.class);
                }

                @Override  // kotlin.jvm.internal.CallableReference
                public final String getSignature() {
                    return "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;";
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((g)object0));
                }

                public final U0 invoke(g g0) {
                    A.checkNotNullParameter(g0, "p0");
                    return ((KotlinTypePreparator)this.receiver).prepareType(g0);
                }
            });
        }
        if(!(u00 instanceof E)) {
            throw new NoWhenBranchMatchedException();
        }
        T t0 = KotlinTypePreparator.a(((E)u00).getLowerBound());
        T t1 = KotlinTypePreparator.a(((E)u00).getUpperBound());
        return t0 != ((E)u00).getLowerBound() || t1 != ((E)u00).getUpperBound() ? T0.inheritEnhancement(KotlinTypeFactory.flexibleType(t0, t1), u00, new l() {
            {
                super(1, object0);
            }

            @Override  // kotlin.jvm.internal.CallableReference, kotlin.reflect.h
            public final String getName() {
                return "prepareType";
            }

            @Override  // kotlin.jvm.internal.CallableReference
            public final kotlin.reflect.g getOwner() {
                return G.getOrCreateKotlinClass(KotlinTypePreparator.class);
            }

            @Override  // kotlin.jvm.internal.CallableReference
            public final String getSignature() {
                return "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;";
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((g)object0));
            }

            public final U0 invoke(g g0) {
                A.checkNotNullParameter(g0, "p0");
                return ((KotlinTypePreparator)this.receiver).prepareType(g0);
            }
        }) : T0.inheritEnhancement(u00, u00, new l() {
            {
                super(1, object0);
            }

            @Override  // kotlin.jvm.internal.CallableReference, kotlin.reflect.h
            public final String getName() {
                return "prepareType";
            }

            @Override  // kotlin.jvm.internal.CallableReference
            public final kotlin.reflect.g getOwner() {
                return G.getOrCreateKotlinClass(KotlinTypePreparator.class);
            }

            @Override  // kotlin.jvm.internal.CallableReference
            public final String getSignature() {
                return "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;";
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((g)object0));
            }

            public final U0 invoke(g g0) {
                A.checkNotNullParameter(g0, "p0");
                return ((KotlinTypePreparator)this.receiver).prepareType(g0);
            }
        });
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.j
    public g prepareType(g g0) {
        return this.prepareType(g0);
    }
}

