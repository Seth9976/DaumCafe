package androidx.navigation;

import Bb.h;
import android.app.Activity;
import android.os.Bundle;
import android.view.View.OnClickListener;
import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.A;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import s0.l;

public final class w0 {
    public static final w0 INSTANCE;

    static {
        w0.INSTANCE = new w0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final NavController access$getViewNavController(w0 w00, View view0) {
        w00.getClass();
        Object object0 = view0.getTag(D0.nav_controller_view_tag);
        if(object0 instanceof WeakReference) {
            return (NavController)((WeakReference)object0).get();
        }
        return object0 instanceof NavController ? ((NavController)object0) : null;
    }

    public static final View.OnClickListener createNavigateOnClickListener(int v) {
        return w0.createNavigateOnClickListener$default(v, null, 2, null);
    }

    public static final View.OnClickListener createNavigateOnClickListener(int v, Bundle bundle0) {
        return new v0(v, bundle0);
    }

    public static final View.OnClickListener createNavigateOnClickListener(M m0) {
        A.checkNotNullParameter(m0, "directions");
        return new h(m0, 8);
    }

    public static View.OnClickListener createNavigateOnClickListener$default(int v, Bundle bundle0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            bundle0 = null;
        }
        return w0.createNavigateOnClickListener(v, bundle0);
    }

    public static final NavController findNavController(Activity activity0, int v) {
        A.checkNotNullParameter(activity0, "activity");
        View view0 = l.requireViewById(activity0, v);
        A.checkNotNullExpressionValue(view0, "requireViewById<View>(activity, viewId)");
        w0.INSTANCE.getClass();
        NavController navController0 = (NavController)SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.mapNotNull(SequencesKt__SequencesKt.generateSequence(view0, Navigation.findViewNavController.1.INSTANCE), Navigation.findViewNavController.2.INSTANCE));
        if(navController0 == null) {
            throw new IllegalStateException("Activity " + activity0 + " does not have a NavController set on " + v);
        }
        return navController0;
    }

    public static final NavController findNavController(View view0) {
        A.checkNotNullParameter(view0, "view");
        w0.INSTANCE.getClass();
        NavController navController0 = (NavController)SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.mapNotNull(SequencesKt__SequencesKt.generateSequence(view0, Navigation.findViewNavController.1.INSTANCE), Navigation.findViewNavController.2.INSTANCE));
        if(navController0 == null) {
            throw new IllegalStateException("View " + view0 + " does not have a NavController set");
        }
        return navController0;
    }

    public static final void setViewNavController(View view0, NavController navController0) {
        A.checkNotNullParameter(view0, "view");
        view0.setTag(D0.nav_controller_view_tag, navController0);
    }
}

