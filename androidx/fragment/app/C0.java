package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.A;

public final class c0 {
    public final A0 a;
    public final CopyOnWriteArrayList b;

    public c0(A0 a00) {
        A.checkNotNullParameter(a00, "fragmentManager");
        super();
        this.a = a00;
        this.b = new CopyOnWriteArrayList();
    }

    public final void dispatchOnFragmentActivityCreated(J j0, Bundle bundle0, boolean z) {
        A.checkNotNullParameter(j0, "f");
        A0 a00 = this.a;
        J j1 = a00.z;
        if(j1 != null) {
            A0 a01 = j1.getParentFragmentManager();
            A.checkNotNullExpressionValue(a01, "parent.getParentFragmentManager()");
            a01.p.dispatchOnFragmentActivityCreated(j0, bundle0, true);
        }
        for(Object object0: this.b) {
            b0 b00 = (b0)object0;
            if(!z || b00.getRecursive()) {
                b00.getCallback().onFragmentActivityCreated(a00, j0, bundle0);
            }
        }
    }

    public final void dispatchOnFragmentAttached(J j0, boolean z) {
        A.checkNotNullParameter(j0, "f");
        A0 a00 = this.a;
        Context context0 = a00.getHost().getContext();
        J j1 = a00.z;
        if(j1 != null) {
            A0 a01 = j1.getParentFragmentManager();
            A.checkNotNullExpressionValue(a01, "parent.getParentFragmentManager()");
            a01.p.dispatchOnFragmentAttached(j0, true);
        }
        for(Object object0: this.b) {
            b0 b00 = (b0)object0;
            if(!z || b00.getRecursive()) {
                b00.getCallback().onFragmentAttached(a00, j0, context0);
            }
        }
    }

    public final void dispatchOnFragmentCreated(J j0, Bundle bundle0, boolean z) {
        A.checkNotNullParameter(j0, "f");
        A0 a00 = this.a;
        J j1 = a00.z;
        if(j1 != null) {
            A0 a01 = j1.getParentFragmentManager();
            A.checkNotNullExpressionValue(a01, "parent.getParentFragmentManager()");
            a01.p.dispatchOnFragmentCreated(j0, bundle0, true);
        }
        for(Object object0: this.b) {
            b0 b00 = (b0)object0;
            if(!z || b00.getRecursive()) {
                b00.getCallback().onFragmentCreated(a00, j0, bundle0);
            }
        }
    }

    public final void dispatchOnFragmentDestroyed(J j0, boolean z) {
        A.checkNotNullParameter(j0, "f");
        A0 a00 = this.a;
        J j1 = a00.z;
        if(j1 != null) {
            A0 a01 = j1.getParentFragmentManager();
            A.checkNotNullExpressionValue(a01, "parent.getParentFragmentManager()");
            a01.p.dispatchOnFragmentDestroyed(j0, true);
        }
        for(Object object0: this.b) {
            b0 b00 = (b0)object0;
            if(!z || b00.getRecursive()) {
                b00.getCallback().onFragmentDestroyed(a00, j0);
            }
        }
    }

    public final void dispatchOnFragmentDetached(J j0, boolean z) {
        A.checkNotNullParameter(j0, "f");
        A0 a00 = this.a;
        J j1 = a00.z;
        if(j1 != null) {
            A0 a01 = j1.getParentFragmentManager();
            A.checkNotNullExpressionValue(a01, "parent.getParentFragmentManager()");
            a01.p.dispatchOnFragmentDetached(j0, true);
        }
        for(Object object0: this.b) {
            b0 b00 = (b0)object0;
            if(!z || b00.getRecursive()) {
                b00.getCallback().onFragmentDetached(a00, j0);
            }
        }
    }

    public final void dispatchOnFragmentPaused(J j0, boolean z) {
        A.checkNotNullParameter(j0, "f");
        A0 a00 = this.a;
        J j1 = a00.z;
        if(j1 != null) {
            A0 a01 = j1.getParentFragmentManager();
            A.checkNotNullExpressionValue(a01, "parent.getParentFragmentManager()");
            a01.p.dispatchOnFragmentPaused(j0, true);
        }
        for(Object object0: this.b) {
            b0 b00 = (b0)object0;
            if(!z || b00.getRecursive()) {
                b00.getCallback().onFragmentPaused(a00, j0);
            }
        }
    }

    public final void dispatchOnFragmentPreAttached(J j0, boolean z) {
        A.checkNotNullParameter(j0, "f");
        A0 a00 = this.a;
        Context context0 = a00.getHost().getContext();
        J j1 = a00.z;
        if(j1 != null) {
            A0 a01 = j1.getParentFragmentManager();
            A.checkNotNullExpressionValue(a01, "parent.getParentFragmentManager()");
            a01.p.dispatchOnFragmentPreAttached(j0, true);
        }
        for(Object object0: this.b) {
            b0 b00 = (b0)object0;
            if(!z || b00.getRecursive()) {
                b00.getCallback().onFragmentPreAttached(a00, j0, context0);
            }
        }
    }

    public final void dispatchOnFragmentPreCreated(J j0, Bundle bundle0, boolean z) {
        A.checkNotNullParameter(j0, "f");
        A0 a00 = this.a;
        J j1 = a00.z;
        if(j1 != null) {
            A0 a01 = j1.getParentFragmentManager();
            A.checkNotNullExpressionValue(a01, "parent.getParentFragmentManager()");
            a01.p.dispatchOnFragmentPreCreated(j0, bundle0, true);
        }
        for(Object object0: this.b) {
            b0 b00 = (b0)object0;
            if(!z || b00.getRecursive()) {
                b00.getCallback().onFragmentPreCreated(a00, j0, bundle0);
            }
        }
    }

    public final void dispatchOnFragmentResumed(J j0, boolean z) {
        A.checkNotNullParameter(j0, "f");
        A0 a00 = this.a;
        J j1 = a00.z;
        if(j1 != null) {
            A0 a01 = j1.getParentFragmentManager();
            A.checkNotNullExpressionValue(a01, "parent.getParentFragmentManager()");
            a01.p.dispatchOnFragmentResumed(j0, true);
        }
        for(Object object0: this.b) {
            b0 b00 = (b0)object0;
            if(!z || b00.getRecursive()) {
                b00.getCallback().onFragmentResumed(a00, j0);
            }
        }
    }

    public final void dispatchOnFragmentSaveInstanceState(J j0, Bundle bundle0, boolean z) {
        A.checkNotNullParameter(j0, "f");
        A.checkNotNullParameter(bundle0, "outState");
        A0 a00 = this.a;
        J j1 = a00.z;
        if(j1 != null) {
            A0 a01 = j1.getParentFragmentManager();
            A.checkNotNullExpressionValue(a01, "parent.getParentFragmentManager()");
            a01.p.dispatchOnFragmentSaveInstanceState(j0, bundle0, true);
        }
        for(Object object0: this.b) {
            b0 b00 = (b0)object0;
            if(!z || b00.getRecursive()) {
                b00.getCallback().onFragmentSaveInstanceState(a00, j0, bundle0);
            }
        }
    }

    public final void dispatchOnFragmentStarted(J j0, boolean z) {
        A.checkNotNullParameter(j0, "f");
        A0 a00 = this.a;
        J j1 = a00.z;
        if(j1 != null) {
            A0 a01 = j1.getParentFragmentManager();
            A.checkNotNullExpressionValue(a01, "parent.getParentFragmentManager()");
            a01.p.dispatchOnFragmentStarted(j0, true);
        }
        for(Object object0: this.b) {
            b0 b00 = (b0)object0;
            if(!z || b00.getRecursive()) {
                b00.getCallback().onFragmentStarted(a00, j0);
            }
        }
    }

    public final void dispatchOnFragmentStopped(J j0, boolean z) {
        A.checkNotNullParameter(j0, "f");
        A0 a00 = this.a;
        J j1 = a00.z;
        if(j1 != null) {
            A0 a01 = j1.getParentFragmentManager();
            A.checkNotNullExpressionValue(a01, "parent.getParentFragmentManager()");
            a01.p.dispatchOnFragmentStopped(j0, true);
        }
        for(Object object0: this.b) {
            b0 b00 = (b0)object0;
            if(!z || b00.getRecursive()) {
                b00.getCallback().onFragmentStopped(a00, j0);
            }
        }
    }

    public final void dispatchOnFragmentViewCreated(J j0, View view0, Bundle bundle0, boolean z) {
        A.checkNotNullParameter(j0, "f");
        A.checkNotNullParameter(view0, "v");
        A0 a00 = this.a;
        J j1 = a00.z;
        if(j1 != null) {
            A0 a01 = j1.getParentFragmentManager();
            A.checkNotNullExpressionValue(a01, "parent.getParentFragmentManager()");
            a01.p.dispatchOnFragmentViewCreated(j0, view0, bundle0, true);
        }
        for(Object object0: this.b) {
            b0 b00 = (b0)object0;
            if(!z || b00.getRecursive()) {
                b00.getCallback().onFragmentViewCreated(a00, j0, view0, bundle0);
            }
        }
    }

    public final void dispatchOnFragmentViewDestroyed(J j0, boolean z) {
        A.checkNotNullParameter(j0, "f");
        A0 a00 = this.a;
        J j1 = a00.z;
        if(j1 != null) {
            A0 a01 = j1.getParentFragmentManager();
            A.checkNotNullExpressionValue(a01, "parent.getParentFragmentManager()");
            a01.p.dispatchOnFragmentViewDestroyed(j0, true);
        }
        for(Object object0: this.b) {
            b0 b00 = (b0)object0;
            if(!z || b00.getRecursive()) {
                b00.getCallback().onFragmentViewDestroyed(a00, j0);
            }
        }
    }

    public final void registerFragmentLifecycleCallbacks(r0 r00, boolean z) {
        A.checkNotNullParameter(r00, "cb");
        b0 b00 = new b0(r00, z);
        this.b.add(b00);
    }

    public final void unregisterFragmentLifecycleCallbacks(r0 r00) {
        A.checkNotNullParameter(r00, "cb");
        CopyOnWriteArrayList copyOnWriteArrayList0 = this.b;
        __monitor_enter(copyOnWriteArrayList0);
        try {
            int v = this.b.size();
            for(int v1 = 0; v1 < v; ++v1) {
                if(((b0)this.b.get(v1)).getCallback() == r00) {
                    this.b.remove(v1);
                    break;
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(copyOnWriteArrayList0);
            throw throwable0;
        }
        __monitor_exit(copyOnWriteArrayList0);
    }
}

