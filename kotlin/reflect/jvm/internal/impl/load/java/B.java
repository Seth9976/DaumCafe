package kotlin.reflect.jvm.internal.impl.load.java;

import U7.l;
import com.google.common.base.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.U0;
import kotlin.collections.b0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.r;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.KotlinTarget;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.MutabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.j;
import kotlin.reflect.jvm.internal.impl.name.d;

public abstract class b {
    public final C a;
    public final ConcurrentHashMap b;
    public static final LinkedHashMap c;

    static {
        new a(null);
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        AnnotationQualifierApplicabilityType[] arr_annotationQualifierApplicabilityType = AnnotationQualifierApplicabilityType.values();
        for(int v = 0; v < arr_annotationQualifierApplicabilityType.length; ++v) {
            AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType0 = arr_annotationQualifierApplicabilityType[v];
            String s = annotationQualifierApplicabilityType0.getJavaTarget();
            if(linkedHashMap0.get(s) == null) {
                linkedHashMap0.put(s, annotationQualifierApplicabilityType0);
            }
        }
        b.c = linkedHashMap0;
    }

    public b(C c0) {
        A.checkNotNullParameter(c0, "javaTypeEnhancementState");
        super();
        this.a = c0;
        this.b = new ConcurrentHashMap();
    }

    public final j a(l l0, Object object0) {
        j j0 = this.d(object0, ((Boolean)l0.invoke(object0)).booleanValue());
        if(j0 != null) {
            return j0;
        }
        Object object1 = this.resolveTypeQualifierAnnotation(object0);
        if(object1 == null) {
            return null;
        }
        ReportLevel reportLevel0 = this.e(object0);
        if(reportLevel0 == null) {
            reportLevel0 = this.a.getJsr305().getGlobalLevel();
        }
        if(reportLevel0.isIgnore()) {
            return null;
        }
        j j1 = this.d(object1, ((Boolean)l0.invoke(object1)).booleanValue());
        return j1 == null ? null : j.copy$default(j1, null, reportLevel0.isWarning(), 1, null);
    }

    public final Object b(Object object0, d d0) {
        for(Object object1: this.getMetaAnnotations(object0)) {
            if(A.areEqual(this.getFqName(object1), d0)) {
                return object1;
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    public final boolean c(Object object0, d d0) {
        Iterable iterable0 = this.getMetaAnnotations(object0);
        if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
            for(Object object1: iterable0) {
                if(A.areEqual(this.getFqName(object1), d0)) {
                    return true;
                }
                if(false) {
                    break;
                }
            }
        }
        return false;
    }

    public final j d(Object object0, boolean z) {
        NullabilityQualifier nullabilityQualifier0;
        d d0 = this.getFqName(object0);
        if(d0 == null) {
            return null;
        }
        boolean z1 = false;
        ReportLevel reportLevel0 = (ReportLevel)this.a.getGetReportLevelForAnnotation().invoke(d0);
        if(reportLevel0.isIgnore()) {
            return null;
        }
        if(G.getNULLABLE_ANNOTATIONS().contains(d0)) {
            nullabilityQualifier0 = NullabilityQualifier.NULLABLE;
        }
        else {
            if(G.getNOT_NULL_ANNOTATIONS().contains(d0)) {
                nullabilityQualifier0 = NullabilityQualifier.NOT_NULL;
                goto label_42;
            }
            if((A.areEqual(d0, G.getJSPECIFY_OLD_NULLABLE()) ? true : A.areEqual(d0, G.getJSPECIFY_NULLABLE()))) {
                nullabilityQualifier0 = NullabilityQualifier.NULLABLE;
                goto label_42;
            }
            if((A.areEqual(d0, G.getJSPECIFY_OLD_NULLNESS_UNKNOWN()) ? true : A.areEqual(d0, G.getJSPECIFY_NULLNESS_UNKNOWN()))) {
                nullabilityQualifier0 = NullabilityQualifier.FORCE_FLEXIBILITY;
                goto label_42;
            }
            if(A.areEqual(d0, G.getJAVAX_NONNULL_ANNOTATION())) {
                String s = (String)s0.firstOrNull(this.enumArguments(object0, false));
                if(s != null) {
                    switch(s) {
                        case "ALWAYS": {
                            break;
                        }
                        case "MAYBE": 
                        case "NEVER": {
                            nullabilityQualifier0 = NullabilityQualifier.NULLABLE;
                            goto label_42;
                        }
                        case "UNKNOWN": {
                            nullabilityQualifier0 = NullabilityQualifier.FORCE_FLEXIBILITY;
                            goto label_42;
                        }
                        default: {
                            return null;
                        }
                    }
                }
                nullabilityQualifier0 = NullabilityQualifier.NOT_NULL;
                goto label_42;
            }
            if(A.areEqual(d0, G.getCOMPATQUAL_NULLABLE_ANNOTATION())) {
                nullabilityQualifier0 = NullabilityQualifier.NULLABLE;
                goto label_42;
            }
            if(A.areEqual(d0, G.getCOMPATQUAL_NONNULL_ANNOTATION())) {
                nullabilityQualifier0 = NullabilityQualifier.NOT_NULL;
                goto label_42;
            }
            if(A.areEqual(d0, G.getANDROIDX_RECENTLY_NON_NULL_ANNOTATION())) {
                nullabilityQualifier0 = NullabilityQualifier.NOT_NULL;
            }
            else if(A.areEqual(d0, G.getANDROIDX_RECENTLY_NULLABLE_ANNOTATION())) {
                nullabilityQualifier0 = NullabilityQualifier.NULLABLE;
            }
            else {
                return null;
            }
        }
    label_42:
        if(reportLevel0.isWarning() || z) {
            z1 = true;
        }
        return new j(nullabilityQualifier0, z1);
    }

    public final ReportLevel e(Object object0) {
        C c0 = this.a;
        ReportLevel reportLevel0 = (ReportLevel)c0.getJsr305().getUserDefinedLevelForSpecificAnnotation().get(this.getFqName(object0));
        if(reportLevel0 != null) {
            return reportLevel0;
        }
        Object object1 = this.b(object0, c.getMIGRATION_ANNOTATION_FQNAME());
        if(object1 != null) {
            Iterable iterable0 = this.enumArguments(object1, false);
            if(iterable0 != null) {
                String s = (String)s0.firstOrNull(iterable0);
                if(s != null) {
                    ReportLevel reportLevel1 = c0.getJsr305().getMigrationLevel();
                    if(reportLevel1 == null) {
                        switch(s) {
                            case "IGNORE": {
                                return ReportLevel.IGNORE;
                            }
                            case "STRICT": {
                                return ReportLevel.STRICT;
                            }
                            case "WARN": {
                                return ReportLevel.WARN;
                            }
                            default: {
                                return null;
                            }
                        }
                    }
                    return reportLevel1;
                }
            }
        }
        return null;
    }

    public abstract Iterable enumArguments(Object arg1, boolean arg2);

    public final D extractAndMergeDefaultQualifiers(D d0, Iterable iterable0) {
        EnumMap enumMap1;
        Pair pair0;
        q q1;
        ReportLevel reportLevel0;
        A.checkNotNullParameter(iterable0, "annotations");
        C c0 = this.a;
        if(c0.getDisabledDefaultAnnotations()) {
            return d0;
        }
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: iterable0) {
            Object object1 = null;
            if(c0.getDisabledDefaultAnnotations()) {
                q1 = null;
            }
            else {
                q q0 = (q)c.getBUILT_IN_TYPE_QUALIFIER_DEFAULT_ANNOTATIONS().get(this.getFqName(object0));
                if(q0 != null) {
                    d d1 = this.getFqName(object0);
                    if(d1 == null || !c.getJSPECIFY_DEFAULT_ANNOTATIONS().containsKey(d1)) {
                        ReportLevel reportLevel1 = this.e(object0);
                        reportLevel0 = reportLevel1 == null ? c0.getJsr305().getGlobalLevel() : reportLevel1;
                    }
                    else {
                        reportLevel0 = (ReportLevel)c0.getGetReportLevelForAnnotation().invoke(d1);
                    }
                    if(reportLevel0 == ReportLevel.IGNORE) {
                        reportLevel0 = null;
                    }
                    if(reportLevel0 != null) {
                        q1 = q.copy$default(q0, j.copy$default(q0.getNullabilityQualifier(), null, reportLevel0.isWarning(), 1, null), null, false, 6, null);
                    }
                }
            }
            if(q1 == null) {
                if(c0.getJsr305().isDisabled()) {
                    pair0 = null;
                }
                else {
                    Object object2 = this.b(object0, c.getTYPE_QUALIFIER_DEFAULT_FQNAME());
                    if(object2 != null) {
                        for(Object object3: this.getMetaAnnotations(object0)) {
                            if(this.resolveTypeQualifierAnnotation(object3) == null) {
                                continue;
                            }
                            goto label_36;
                        }
                        object3 = null;
                    label_36:
                        if(object3 != null) {
                            Iterable iterable1 = this.enumArguments(object2, true);
                            Set set0 = new LinkedHashSet();
                            for(Object object4: iterable1) {
                                AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType0 = (AnnotationQualifierApplicabilityType)b.c.get(((String)object4));
                                if(annotationQualifierApplicabilityType0 != null) {
                                    set0.add(annotationQualifierApplicabilityType0);
                                }
                            }
                            if(set0.contains(AnnotationQualifierApplicabilityType.TYPE_USE)) {
                                set0 = U0.plus(U0.minus(b0.toSet(AnnotationQualifierApplicabilityType.values()), AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS), set0);
                            }
                            pair0 = new Pair(object3, set0);
                        }
                    }
                }
                if(pair0 != null) {
                    Object object5 = pair0.component1();
                    Set set1 = (Set)pair0.component2();
                    ReportLevel reportLevel2 = this.e(object0);
                    if(reportLevel2 == null) {
                        ReportLevel reportLevel3 = this.e(object5);
                        reportLevel2 = reportLevel3 == null ? c0.getJsr305().getGlobalLevel() : reportLevel3;
                    }
                    if(!reportLevel2.isIgnore()) {
                        j j0 = this.a(AbstractAnnotationTypeQualifierResolver.extractDefaultQualifiers.nullabilityQualifier.1.INSTANCE, object5);
                        if(j0 != null) {
                            object1 = new q(j.copy$default(j0, null, reportLevel2.isWarning(), 1, null), set1, false, 4, null);
                        }
                    }
                }
            }
            else {
                object1 = q1;
            }
            if(object1 != null) {
                arrayList0.add(object1);
            }
        }
        if(arrayList0.isEmpty()) {
            return d0;
        }
        if(d0 == null) {
            enumMap1 = new EnumMap(AnnotationQualifierApplicabilityType.class);
        }
        else {
            EnumMap enumMap0 = d0.getDefaultQualifiers();
            enumMap1 = enumMap0 == null ? new EnumMap(AnnotationQualifierApplicabilityType.class) : new EnumMap(enumMap0);
        }
        boolean z = false;
        for(Object object6: arrayList0) {
            q q2 = (q)object6;
            for(Object object7: q2.getQualifierApplicabilityTypes()) {
                enumMap1.put(((AnnotationQualifierApplicabilityType)object7), q2);
                z = true;
            }
        }
        return z ? new D(enumMap1) : d0;
    }

    public final MutabilityQualifier extractMutability(Iterable iterable0) {
        MutabilityQualifier mutabilityQualifier1;
        A.checkNotNullParameter(iterable0, "annotations");
        MutabilityQualifier mutabilityQualifier0 = null;
        for(Object object0: iterable0) {
            d d0 = this.getFqName(object0);
            if(G.getREAD_ONLY_ANNOTATIONS().contains(d0)) {
                mutabilityQualifier1 = MutabilityQualifier.READ_ONLY;
            }
            else {
                if(!G.getMUTABLE_ANNOTATIONS().contains(d0)) {
                    continue;
                }
                mutabilityQualifier1 = MutabilityQualifier.MUTABLE;
            }
            if(mutabilityQualifier0 != null && mutabilityQualifier0 != mutabilityQualifier1) {
                return null;
            }
            mutabilityQualifier0 = mutabilityQualifier1;
        }
        return mutabilityQualifier0;
    }

    public final j extractNullability(Iterable iterable0, l l0) {
        j j0 = null;
        Iterator iterator0 = z.q(iterable0, "annotations", l0, "forceWarning");
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            j j1 = this.a(l0, object0);
            if(j0 != null) {
                if(j1 == null || A.areEqual(j1, j0) || j1.isForWarningOnly() && !j0.isForWarningOnly()) {
                    continue;
                }
                if(j1.isForWarningOnly() || !j0.isForWarningOnly()) {
                    return null;
                }
            }
            j0 = j1;
        }
        return j0;
    }

    public abstract d getFqName(Object arg1);

    public abstract Object getKey(Object arg1);

    public abstract Iterable getMetaAnnotations(Object arg1);

    public final boolean isTypeUseAnnotation(Object object0) {
        A.checkNotNullParameter(object0, "annotation");
        Object object1 = this.b(object0, r.target);
        if(object1 == null) {
            return false;
        }
        Iterable iterable0 = this.enumArguments(object1, false);
        if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
            for(Object object2: iterable0) {
                if(A.areEqual(((String)object2), KotlinTarget.TYPE.name())) {
                    return true;
                }
                if(false) {
                    break;
                }
            }
        }
        return false;
    }

    public final Object resolveTypeQualifierAnnotation(Object object0) {
        A.checkNotNullParameter(object0, "annotation");
        if(this.a.getJsr305().isDisabled()) {
            return null;
        }
        if(!s0.contains(c.getBUILT_IN_TYPE_QUALIFIER_FQ_NAMES(), this.getFqName(object0)) && !this.c(object0, c.getTYPE_QUALIFIER_FQNAME())) {
            if(!this.c(object0, c.getTYPE_QUALIFIER_NICKNAME_FQNAME())) {
                return null;
            }
            ConcurrentHashMap concurrentHashMap0 = this.b;
            Object object1 = this.getKey(object0);
            Object object2 = concurrentHashMap0.get(object1);
            if(object2 == null) {
                object2 = null;
                for(Object object3: this.getMetaAnnotations(object0)) {
                    Object object4 = this.resolveTypeQualifierAnnotation(object3);
                    if(object4 != null) {
                        object2 = object4;
                        break;
                    }
                }
                if(object2 == null) {
                    return null;
                }
                Object object5 = concurrentHashMap0.putIfAbsent(object1, object2);
                return object5 == null ? object2 : object5;
            }
            return object2;
        }
        return object0;
    }
}

