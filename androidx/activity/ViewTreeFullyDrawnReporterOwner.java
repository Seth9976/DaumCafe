package androidx.activity;

import U7.l;
import android.view.View;
import android.view.ViewParent;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;

public abstract class ViewTreeFullyDrawnReporterOwner {
    public static final C get(View view0) {
        A.checkNotNullParameter(view0, "<this>");
        return (C)SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.mapNotNull(SequencesKt__SequencesKt.generateSequence(view0, androidx.activity.ViewTreeFullyDrawnReporterOwner.findViewTreeFullyDrawnReporterOwner.1.INSTANCE), androidx.activity.ViewTreeFullyDrawnReporterOwner.findViewTreeFullyDrawnReporterOwner.2.INSTANCE));

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/view/View;", "it", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.activity.ViewTreeFullyDrawnReporterOwner.findViewTreeFullyDrawnReporterOwner.1 extends Lambda implements l {
            public static final androidx.activity.ViewTreeFullyDrawnReporterOwner.findViewTreeFullyDrawnReporterOwner.1 INSTANCE;

            static {
                androidx.activity.ViewTreeFullyDrawnReporterOwner.findViewTreeFullyDrawnReporterOwner.1.INSTANCE = new androidx.activity.ViewTreeFullyDrawnReporterOwner.findViewTreeFullyDrawnReporterOwner.1();
            }

            public androidx.activity.ViewTreeFullyDrawnReporterOwner.findViewTreeFullyDrawnReporterOwner.1() {
                super(1);
            }

            public final View invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                ViewParent viewParent0 = view0.getParent();
                return viewParent0 instanceof View ? ((View)viewParent0) : null;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((View)object0));
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/View;", "it", "Landroidx/activity/C;", "invoke", "(Landroid/view/View;)Landroidx/activity/C;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.activity.ViewTreeFullyDrawnReporterOwner.findViewTreeFullyDrawnReporterOwner.2 extends Lambda implements l {
            public static final androidx.activity.ViewTreeFullyDrawnReporterOwner.findViewTreeFullyDrawnReporterOwner.2 INSTANCE;

            static {
                androidx.activity.ViewTreeFullyDrawnReporterOwner.findViewTreeFullyDrawnReporterOwner.2.INSTANCE = new androidx.activity.ViewTreeFullyDrawnReporterOwner.findViewTreeFullyDrawnReporterOwner.2();
            }

            public androidx.activity.ViewTreeFullyDrawnReporterOwner.findViewTreeFullyDrawnReporterOwner.2() {
                super(1);
            }

            public final C invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                Object object0 = view0.getTag(V.report_drawn);
                return object0 instanceof C ? ((C)object0) : null;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((View)object0));
            }
        }

    }

    public static final void set(View view0, C c0) {
        A.checkNotNullParameter(view0, "<this>");
        A.checkNotNullParameter(c0, "fullyDrawnReporterOwner");
        view0.setTag(V.report_drawn, c0);
    }
}

