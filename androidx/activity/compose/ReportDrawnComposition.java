package androidx.activity.compose;

import U7.a;
import U7.l;
import androidx.activity.B;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.BooleanRef;

public final class ReportDrawnComposition implements a {
    public final B b;
    public final a c;
    public final SnapshotStateObserver d;
    public final l e;

    public ReportDrawnComposition(B b0, a a0) {
        super();
        this.b = b0;
        this.c = a0;
        SnapshotStateObserver snapshotStateObserver0 = new SnapshotStateObserver(androidx.activity.compose.ReportDrawnComposition.snapshotStateObserver.1.INSTANCE);
        snapshotStateObserver0.start();
        this.d = snapshotStateObserver0;
        androidx.activity.compose.ReportDrawnComposition.checkReporter.1 reportDrawnComposition$checkReporter$10 = new l() {
            {
                super(1, object0, ReportDrawnComposition.class, "observeReporter", "observeReporter(Lkotlin/jvm/functions/Function0;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((a)object0));
                return L.INSTANCE;
            }

            public final void invoke(a a0) {
                ReportDrawnComposition.access$observeReporter(((ReportDrawnComposition)this.receiver), a0);
            }
        };
        this.e = reportDrawnComposition$checkReporter$10;
        b0.addOnReportDrawnListener(this);
        if(!b0.isFullyDrawnReported()) {
            b0.addReporter();
            Ref.BooleanRef ref$BooleanRef0 = new Ref.BooleanRef();
            snapshotStateObserver0.observeReads(a0, reportDrawnComposition$checkReporter$10, new ReportDrawnComposition.observeReporter.1(ref$BooleanRef0, a0));
            if(ref$BooleanRef0.element) {
                this.removeReporter();
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0005\u001A\u00020\u00012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/Function0;", "Lkotlin/L;", "command", "invoke", "(LU7/a;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.activity.compose.ReportDrawnComposition.snapshotStateObserver.1 extends Lambda implements l {
            public static final androidx.activity.compose.ReportDrawnComposition.snapshotStateObserver.1 INSTANCE;

            static {
                androidx.activity.compose.ReportDrawnComposition.snapshotStateObserver.1.INSTANCE = new androidx.activity.compose.ReportDrawnComposition.snapshotStateObserver.1();
            }

            public androidx.activity.compose.ReportDrawnComposition.snapshotStateObserver.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((a)object0));
                return L.INSTANCE;
            }

            public final void invoke(a a0) {
                a0.invoke();
            }
        }

    }

    public static final void access$observeReporter(ReportDrawnComposition reportDrawnComposition0, a a0) {
        reportDrawnComposition0.getClass();
        Ref.BooleanRef ref$BooleanRef0 = new Ref.BooleanRef();
        ReportDrawnComposition.observeReporter.1 reportDrawnComposition$observeReporter$10 = new ReportDrawnComposition.observeReporter.1(ref$BooleanRef0, a0);
        reportDrawnComposition0.d.observeReads(a0, reportDrawnComposition0.e, reportDrawnComposition$observeReporter$10);
        if(ref$BooleanRef0.element) {
            reportDrawnComposition0.removeReporter();
        }
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public void invoke() {
        this.d.clear();
        this.d.stop();
    }

    public final void removeReporter() {
        this.d.clear(this.c);
        B b0 = this.b;
        if(!b0.isFullyDrawnReported()) {
            b0.removeReporter();
        }
        this.invoke();
    }
}

