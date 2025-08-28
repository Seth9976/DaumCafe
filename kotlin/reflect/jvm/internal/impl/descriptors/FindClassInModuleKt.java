package kotlin.reflect.jvm.internal.impl.descriptors;

import U7.l;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.g;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.LazyPackageViewDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.resolve.x;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;

public abstract class FindClassInModuleKt {
    public static final f findClassAcrossModuleDependencies(U u0, c c0) {
        A.checkNotNullParameter(u0, "<this>");
        A.checkNotNullParameter(c0, "classId");
        h h0 = FindClassInModuleKt.findClassifierAcrossModuleDependencies(u0, c0);
        return h0 instanceof f ? ((f)h0) : null;
    }

    public static final h findClassifierAcrossModuleDependencies(U u0, c c0) {
        h h0;
        A.checkNotNullParameter(u0, "<this>");
        A.checkNotNullParameter(c0, "classId");
        U u1 = x.getResolutionAnchorIfAny(u0);
        if(u1 == null) {
            d d0 = c0.getPackageFqName();
            A.checkNotNullExpressionValue(d0, "classId.packageFqName");
            d0 d00 = u0.getPackage(d0);
            List list0 = c0.getRelativeClassName().pathSegments();
            A.checkNotNullExpressionValue(list0, "classId.relativeClassName.pathSegments()");
            o o0 = ((LazyPackageViewDescriptorImpl)d00).getMemberScope();
            Object object0 = s0.first(list0);
            A.checkNotNullExpressionValue(object0, "segments.first()");
            h0 = o0.getContributedClassifier(((i)object0), NoLookupLocation.FROM_DESERIALIZATION);
            if(h0 == null) {
                return null;
            }
            for(Object object1: list0.subList(1, list0.size())) {
                if(!(h0 instanceof f)) {
                    return null;
                }
                o o1 = ((f)h0).getUnsubstitutedInnerClassesScope();
                A.checkNotNullExpressionValue(((i)object1), "name");
                h h1 = o1.getContributedClassifier(((i)object1), NoLookupLocation.FROM_DESERIALIZATION);
                h0 = h1 instanceof f ? ((f)h1) : null;
                if(h0 == null) {
                    return null;
                }
            }
            return h0;
        }
        d d1 = c0.getPackageFqName();
        A.checkNotNullExpressionValue(d1, "classId.packageFqName");
        d0 d01 = u1.getPackage(d1);
        List list1 = c0.getRelativeClassName().pathSegments();
        A.checkNotNullExpressionValue(list1, "classId.relativeClassName.pathSegments()");
        o o2 = ((LazyPackageViewDescriptorImpl)d01).getMemberScope();
        Object object2 = s0.first(list1);
        A.checkNotNullExpressionValue(object2, "segments.first()");
        h h2 = o2.getContributedClassifier(((i)object2), NoLookupLocation.FROM_DESERIALIZATION);
        if(h2 != null) {
            Iterator iterator1 = list1.subList(1, list1.size()).iterator();
            while(true) {
                if(!iterator1.hasNext()) {
                    goto label_51;
                }
                Object object3 = iterator1.next();
                if(!(h2 instanceof f)) {
                    break;
                }
                o o3 = ((f)h2).getUnsubstitutedInnerClassesScope();
                A.checkNotNullExpressionValue(((i)object3), "name");
                h h3 = o3.getContributedClassifier(((i)object3), NoLookupLocation.FROM_DESERIALIZATION);
                h2 = h3 instanceof f ? ((f)h3) : null;
                if(h2 == null) {
                    break;
                }
            }
        }
        h2 = null;
    label_51:
        if(h2 == null) {
            d d2 = c0.getPackageFqName();
            A.checkNotNullExpressionValue(d2, "classId.packageFqName");
            d0 d02 = u0.getPackage(d2);
            List list2 = c0.getRelativeClassName().pathSegments();
            A.checkNotNullExpressionValue(list2, "classId.relativeClassName.pathSegments()");
            o o4 = ((LazyPackageViewDescriptorImpl)d02).getMemberScope();
            Object object4 = s0.first(list2);
            A.checkNotNullExpressionValue(object4, "segments.first()");
            h0 = o4.getContributedClassifier(((i)object4), NoLookupLocation.FROM_DESERIALIZATION);
            if(h0 != null) {
                for(Object object5: list2.subList(1, list2.size())) {
                    if(!(h0 instanceof f)) {
                        return null;
                    }
                    o o5 = ((f)h0).getUnsubstitutedInnerClassesScope();
                    A.checkNotNullExpressionValue(((i)object5), "name");
                    h h4 = o5.getContributedClassifier(((i)object5), NoLookupLocation.FROM_DESERIALIZATION);
                    h0 = h4 instanceof f ? ((f)h4) : null;
                    if(h0 == null) {
                        return null;
                    }
                }
                return h0;
            }
            return null;
        }
        return h2;
    }

    public static final f findNonGenericClassAcrossDependencies(U u0, c c0, NotFoundClasses notFoundClasses0) {
        A.checkNotNullParameter(u0, "<this>");
        A.checkNotNullParameter(c0, "classId");
        A.checkNotNullParameter(notFoundClasses0, "notFoundClasses");
        f f0 = FindClassInModuleKt.findClassAcrossModuleDependencies(u0, c0);
        return f0 == null ? notFoundClasses0.getClass(c0, SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map(SequencesKt__SequencesKt.generateSequence(c0, kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt.findNonGenericClassAcrossDependencies.typeParametersCount.1.INSTANCE), kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt.findNonGenericClassAcrossDependencies.typeParametersCount.2.INSTANCE))) : f0;

        final class kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt.findNonGenericClassAcrossDependencies.typeParametersCount.1 extends FunctionReference implements l {
            public static final kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt.findNonGenericClassAcrossDependencies.typeParametersCount.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt.findNonGenericClassAcrossDependencies.typeParametersCount.1.INSTANCE = new kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt.findNonGenericClassAcrossDependencies.typeParametersCount.1();
            }

            public kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt.findNonGenericClassAcrossDependencies.typeParametersCount.1() {
                super(1);
            }

            @Override  // kotlin.jvm.internal.CallableReference, kotlin.reflect.h
            public final String getName() {
                return "getOuterClassId";
            }

            @Override  // kotlin.jvm.internal.CallableReference
            public final g getOwner() {
                return G.getOrCreateKotlinClass(c.class);
            }

            @Override  // kotlin.jvm.internal.CallableReference
            public final String getSignature() {
                return "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;";
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((c)object0));
            }

            public final c invoke(c c0) {
                A.checkNotNullParameter(c0, "p0");
                return c0.getOuterClassId();
            }
        }


        final class kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt.findNonGenericClassAcrossDependencies.typeParametersCount.2 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt.findNonGenericClassAcrossDependencies.typeParametersCount.2 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt.findNonGenericClassAcrossDependencies.typeParametersCount.2.INSTANCE = new kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt.findNonGenericClassAcrossDependencies.typeParametersCount.2();
            }

            public kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt.findNonGenericClassAcrossDependencies.typeParametersCount.2() {
                super(1);
            }

            public final Integer invoke(c c0) {
                A.checkNotNullParameter(c0, "it");
                return 0;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((c)object0));
            }
        }

    }

    public static final u0 findTypeAliasAcrossModuleDependencies(U u0, c c0) {
        A.checkNotNullParameter(u0, "<this>");
        A.checkNotNullParameter(c0, "classId");
        h h0 = FindClassInModuleKt.findClassifierAcrossModuleDependencies(u0, c0);
        return h0 instanceof u0 ? ((u0)h0) : null;
    }
}

