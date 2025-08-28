package androidx.navigation.fragment;

import U7.a;
import androidx.lifecycle.D0;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.A;

public final class j extends D0 {
    public WeakReference completeTransition;

    public j() {
        super();
    }

    public final WeakReference getCompleteTransition() {
        WeakReference weakReference0 = this.completeTransition;
        if(weakReference0 != null) {
            return weakReference0;
        }
        A.throwUninitializedPropertyAccessException("completeTransition");
        return null;
    }

    @Override  // androidx.lifecycle.D0
    public final void onCleared() {
        super.onCleared();
        a a0 = (a)this.getCompleteTransition().get();
        if(a0 != null) {
            a0.invoke();
        }
    }

    public final void setCompleteTransition(WeakReference weakReference0) {
        A.checkNotNullParameter(weakReference0, "<set-?>");
        this.completeTransition = weakReference0;
    }
}

