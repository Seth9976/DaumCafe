package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build.VERSION;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 \u00122\u00020\u0001:\u0003\u000E\u0013\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001A\u00020\u00062\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000F\u0010\t\u001A\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000F\u0010\n\u001A\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u000F\u0010\u000B\u001A\u00020\u0006H\u0016¢\u0006\u0004\b\u000B\u0010\u0003J\u000F\u0010\f\u001A\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\u0003J\u000F\u0010\r\u001A\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u0010\u001A\u00020\u00062\b\u0010\u000F\u001A\u0004\u0018\u00010\u000E¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Landroidx/lifecycle/n0;", "Landroid/app/Fragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/L;", "onActivityCreated", "(Landroid/os/Bundle;)V", "onStart", "onResume", "onPause", "onStop", "onDestroy", "Landroidx/lifecycle/j0;", "processListener", "setProcessListener", "(Landroidx/lifecycle/j0;)V", "Companion", "androidx/lifecycle/k0", "androidx/lifecycle/m0", "lifecycle-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public class n0 extends Fragment {
    public static final k0 Companion;
    public j0 b;

    static {
        n0.Companion = new k0(null);
    }

    public n0() {
        super();
    }

    public final void a(Lifecycle.Event lifecycle$Event0) {
        if(Build.VERSION.SDK_INT < 29) {
            Activity activity0 = this.getActivity();
            A.checkNotNullExpressionValue(activity0, "activity");
            n0.Companion.dispatch$lifecycle_runtime_release(activity0, lifecycle$Event0);
        }
    }

    public static final void dispatch$lifecycle_runtime_release(Activity activity0, Lifecycle.Event lifecycle$Event0) {
        n0.Companion.dispatch$lifecycle_runtime_release(activity0, lifecycle$Event0);
    }

    public static final n0 get(Activity activity0) {
        return n0.Companion.get(activity0);
    }

    public static final void injectIfNeededIn(Activity activity0) {
        n0.Companion.injectIfNeededIn(activity0);
    }

    @Override  // android.app.Fragment
    public void onActivityCreated(Bundle bundle0) {
        super.onActivityCreated(bundle0);
        j0 j00 = this.b;
        if(j00 != null) {
            ((g0)j00).onCreate();
        }
        this.a(Lifecycle.Event.ON_CREATE);
    }

    @Override  // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.a(Lifecycle.Event.ON_DESTROY);
        this.b = null;
    }

    @Override  // android.app.Fragment
    public void onPause() {
        super.onPause();
        this.a(Lifecycle.Event.ON_PAUSE);
    }

    @Override  // android.app.Fragment
    public void onResume() {
        super.onResume();
        j0 j00 = this.b;
        if(j00 != null) {
            ((g0)j00).onResume();
        }
        this.a(Lifecycle.Event.ON_RESUME);
    }

    @Override  // android.app.Fragment
    public void onStart() {
        super.onStart();
        j0 j00 = this.b;
        if(j00 != null) {
            ((g0)j00).onStart();
        }
        this.a(Lifecycle.Event.ON_START);
    }

    @Override  // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.a(Lifecycle.Event.ON_STOP);
    }

    public final void setProcessListener(j0 j00) {
        this.b = j00;
    }
}

