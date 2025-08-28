package androidx.compose.ui.platform;

import android.view.View.OnAttachStateChangeListener;
import android.view.View;
import androidx.lifecycle.F;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Ref.ObjectRef;

public final class B1 implements View.OnAttachStateChangeListener {
    public final a b;
    public final Ref.ObjectRef c;

    public B1(a a0, Ref.ObjectRef ref$ObjectRef0) {
        super();
        this.b = a0;
        this.c = ref$ObjectRef0;
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view0) {
        a a0 = this.b;
        F f0 = ViewTreeLifecycleOwner.get(a0);
        if(f0 != null) {
            this.c.element = E1.access$installForLifecycle(a0, f0.getLifecycle());
            a0.removeOnAttachStateChangeListener(this);
            return;
        }
        W.a.throwIllegalStateExceptionForNullCheck(("View tree for " + a0 + " has no ViewTreeLifecycleOwner"));
        throw new KotlinNothingValueException();
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view0) {
    }
}

