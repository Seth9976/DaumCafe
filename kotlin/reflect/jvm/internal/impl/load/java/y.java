package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.j;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.t;

public abstract class y {
    public static final d a;
    public static final d[] b;
    public static final NullabilityAnnotationStatesImpl c;
    public static final A d;

    static {
        d d0 = new d("org.jspecify.nullness");
        d d1 = new d("org.jspecify.annotations");
        y.a = d1;
        d d2 = new d("io.reactivex.rxjava3.annotations");
        d d3 = new d("org.checkerframework.checker.nullness.compatqual");
        String s = d2.asString();
        kotlin.jvm.internal.A.checkNotNullExpressionValue(s, "RXJAVA3_ANNOTATIONS_PACKAGE.asString()");
        y.b = new d[]{new d(s + ".Nullable"), new d(s + ".NonNull")};
        Pair pair0 = t.to(new d("org.jetbrains.annotations"), A.Companion.getDEFAULT());
        Pair pair1 = t.to(new d("androidx.annotation"), A.Companion.getDEFAULT());
        Pair pair2 = t.to(new d("android.support.annotation"), A.Companion.getDEFAULT());
        Pair pair3 = t.to(new d("android.annotation"), A.Companion.getDEFAULT());
        Pair pair4 = t.to(new d("com.android.annotations"), A.Companion.getDEFAULT());
        Pair pair5 = t.to(new d("org.eclipse.jdt.annotation"), A.Companion.getDEFAULT());
        Pair pair6 = t.to(new d("org.checkerframework.checker.nullness.qual"), A.Companion.getDEFAULT());
        Pair pair7 = t.to(d3, A.Companion.getDEFAULT());
        Pair pair8 = t.to(new d("javax.annotation"), A.Companion.getDEFAULT());
        Pair pair9 = t.to(new d("edu.umd.cs.findbugs.annotations"), A.Companion.getDEFAULT());
        Pair pair10 = t.to(new d("io.reactivex.annotations"), A.Companion.getDEFAULT());
        Pair pair11 = t.to(new d("androidx.annotation.RecentlyNullable"), new A(ReportLevel.WARN, null, null, 4, null));
        Pair pair12 = t.to(new d("androidx.annotation.RecentlyNonNull"), new A(ReportLevel.WARN, null, null, 4, null));
        Pair pair13 = t.to(new d("lombok"), A.Companion.getDEFAULT());
        j j0 = new j(1, 9);
        Pair pair14 = t.to(d0, new A(ReportLevel.WARN, j0, ReportLevel.STRICT));
        j j1 = new j(1, 9);
        Pair pair15 = t.to(d1, new A(ReportLevel.WARN, j1, ReportLevel.STRICT));
        j j2 = new j(1, 8);
        y.c = new NullabilityAnnotationStatesImpl(G0.mapOf(new Pair[]{pair0, pair1, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, pair15, t.to(d2, new A(ReportLevel.WARN, j2, ReportLevel.STRICT))}));
        y.d = new A(ReportLevel.WARN, null, null, 4, null);
    }

    public static final Jsr305Settings getDefaultJsr305Settings(j j0) {
        ReportLevel reportLevel0;
        kotlin.jvm.internal.A.checkNotNullParameter(j0, "configuredKotlinVersion");
        A a0 = y.d;
        if(a0.getSinceVersion() != null && a0.getSinceVersion().compareTo(j0) <= 0) {
            reportLevel0 = a0.getReportLevelAfter();
            return new Jsr305Settings(reportLevel0, y.getDefaultMigrationJsr305ReportLevelForGivenGlobal(reportLevel0), null, 4, null);
        }
        reportLevel0 = a0.getReportLevelBefore();
        return new Jsr305Settings(reportLevel0, y.getDefaultMigrationJsr305ReportLevelForGivenGlobal(reportLevel0), null, 4, null);
    }

    public static Jsr305Settings getDefaultJsr305Settings$default(j j0, int v, Object object0) {
        if((v & 1) != 0) {
            j0 = j.CURRENT;
        }
        return y.getDefaultJsr305Settings(j0);
    }

    public static final ReportLevel getDefaultMigrationJsr305ReportLevelForGivenGlobal(ReportLevel reportLevel0) {
        kotlin.jvm.internal.A.checkNotNullParameter(reportLevel0, "globalReportLevel");
        return reportLevel0 == ReportLevel.WARN ? null : reportLevel0;
    }

    public static final ReportLevel getDefaultReportLevelForAnnotation(d d0) {
        kotlin.jvm.internal.A.checkNotNullParameter(d0, "annotationFqName");
        return y.getReportLevelForAnnotation$default(d0, I.Companion.getEMPTY(), null, 4, null);
    }

    public static final d getJSPECIFY_ANNOTATIONS_PACKAGE() {
        return y.a;
    }

    public static final d[] getRXJAVA3_ANNOTATIONS() {
        return y.b;
    }

    public static final ReportLevel getReportLevelForAnnotation(d d0, I i0, j j0) {
        kotlin.jvm.internal.A.checkNotNullParameter(d0, "annotation");
        kotlin.jvm.internal.A.checkNotNullParameter(i0, "configuredReportLevels");
        kotlin.jvm.internal.A.checkNotNullParameter(j0, "configuredKotlinVersion");
        ReportLevel reportLevel0 = (ReportLevel)((NullabilityAnnotationStatesImpl)i0).get(d0);
        if(reportLevel0 != null) {
            return reportLevel0;
        }
        A a0 = (A)y.c.get(d0);
        if(a0 == null) {
            return ReportLevel.IGNORE;
        }
        return a0.getSinceVersion() == null || a0.getSinceVersion().compareTo(j0) > 0 ? a0.getReportLevelBefore() : a0.getReportLevelAfter();
    }

    public static ReportLevel getReportLevelForAnnotation$default(d d0, I i0, j j0, int v, Object object0) {
        if((v & 4) != 0) {
            j0 = new j(1, 7, 20);
        }
        return y.getReportLevelForAnnotation(d0, i0, j0);
    }
}

