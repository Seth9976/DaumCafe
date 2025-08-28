package androidx.compose.ui.platform;

import U7.p;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import androidx.compose.runtime.A;
import androidx.compose.runtime.r1;
import androidx.compose.runtime.u;
import androidx.compose.runtime.v;
import androidx.compose.ui.B;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.m1;
import java.util.Collections;
import java.util.WeakHashMap;

public abstract class f2 {
    public static final ViewGroup.LayoutParams a;

    static {
        f2.a = new ViewGroup.LayoutParams(-2, -2);
    }

    public static final r1 createSubcomposition(LayoutNode layoutNode0, v v0) {
        return A.ReusableComposition(new m1(layoutNode0), v0);
    }

    public static final u setContent(a a0, v v0, p p0) {
        AndroidComposeView androidComposeView0;
        GlobalSnapshotManager.INSTANCE.ensureStarted();
        u u0 = null;
        if(a0.getChildCount() > 0) {
            View view0 = a0.getChildAt(0);
            androidComposeView0 = view0 instanceof AndroidComposeView ? ((AndroidComposeView)view0) : null;
        }
        else {
            a0.removeAllViews();
            androidComposeView0 = null;
        }
        if(androidComposeView0 == null) {
            androidComposeView0 = new AndroidComposeView(a0.getContext(), v0.getEffectCoroutineContext());
            a0.addView(androidComposeView0, f2.a);
        }
        if(InspectableValueKt.isDebugInspectorInfoEnabled() && androidComposeView0.getTag(B.inspection_slot_table_set) == null) {
            androidComposeView0.setTag(B.inspection_slot_table_set, Collections.newSetFromMap(new WeakHashMap()));
        }
        u u1 = A.Composition(new m1(androidComposeView0.getRoot()), v0);
        Object object0 = androidComposeView0.getTag(B.wrapped_composition_tag);
        if(object0 instanceof WrappedComposition) {
            u0 = (WrappedComposition)object0;
        }
        if(u0 == null) {
            u0 = new WrappedComposition(androidComposeView0, u1);
            androidComposeView0.setTag(B.wrapped_composition_tag, u0);
        }
        ((WrappedComposition)u0).setContent(p0);
        if(!kotlin.jvm.internal.A.areEqual(androidComposeView0.getCoroutineContext(), v0.getEffectCoroutineContext())) {
            androidComposeView0.setCoroutineContext(v0.getEffectCoroutineContext());
        }
        return u0;
    }
}

