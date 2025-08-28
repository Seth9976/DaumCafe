package androidx.window.layout;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.IBinder;
import android.util.Log;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarInterface.SidecarCallback;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u001F\u0010\r\u001A\u00020\u00062\u0006\u0010\n\u001A\u00020\t2\u0006\u0010\f\u001A\u00020\u000BH\u0017¢\u0006\u0004\b\r\u0010\u000E¨\u0006\u000F"}, d2 = {"androidx/window/layout/SidecarCompat$TranslatingCallback", "Landroidx/window/sidecar/SidecarInterface$SidecarCallback;", "<init>", "(Landroidx/window/layout/C;)V", "Landroidx/window/sidecar/SidecarDeviceState;", "newDeviceState", "Lkotlin/L;", "onDeviceStateChanged", "(Landroidx/window/sidecar/SidecarDeviceState;)V", "Landroid/os/IBinder;", "windowToken", "Landroidx/window/sidecar/SidecarWindowLayoutInfo;", "newLayout", "onWindowLayoutChanged", "(Landroid/os/IBinder;Landroidx/window/sidecar/SidecarWindowLayoutInfo;)V", "window_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class SidecarCompat.TranslatingCallback implements SidecarInterface.SidecarCallback {
    public final C a;

    public SidecarCompat.TranslatingCallback(C c0) {
        A.checkNotNullParameter(c0, "this$0");
        this.a = c0;
        super();
    }

    @SuppressLint({"SyntheticAccessor"})
    public void onDeviceStateChanged(SidecarDeviceState sidecarDeviceState0) {
        A.checkNotNullParameter(sidecarDeviceState0, "newDeviceState");
        Iterable iterable0 = this.a.c.values();
        C c0 = this.a;
        for(Object object0: iterable0) {
            Activity activity0 = (Activity)object0;
            IBinder iBinder0 = C.Companion.getActivityWindowToken$window_release(activity0);
            SidecarWindowLayoutInfo sidecarWindowLayoutInfo0 = null;
            if(iBinder0 != null) {
                SidecarInterface sidecarInterface0 = c0.getSidecar();
                if(sidecarInterface0 != null) {
                    sidecarWindowLayoutInfo0 = sidecarInterface0.getWindowLayoutInfo(iBinder0);
                }
            }
            g g0 = c0.e;
            if(g0 != null) {
                g0.onWindowLayoutChanged(activity0, c0.b.translate(sidecarWindowLayoutInfo0, sidecarDeviceState0));
            }
        }
    }

    @SuppressLint({"SyntheticAccessor"})
    public void onWindowLayoutChanged(IBinder iBinder0, SidecarWindowLayoutInfo sidecarWindowLayoutInfo0) {
        A.checkNotNullParameter(iBinder0, "windowToken");
        A.checkNotNullParameter(sidecarWindowLayoutInfo0, "newLayout");
        Activity activity0 = (Activity)this.a.c.get(iBinder0);
        if(activity0 == null) {
            Log.w("SidecarCompat", "Unable to resolve activity from window token. Missing a call to #onWindowLayoutChangeListenerAdded()?");
            return;
        }
        SidecarAdapter sidecarAdapter0 = this.a.b;
        SidecarInterface sidecarInterface0 = this.a.getSidecar();
        SidecarDeviceState sidecarDeviceState0 = sidecarInterface0 == null ? null : sidecarInterface0.getDeviceState();
        if(sidecarDeviceState0 == null) {
            sidecarDeviceState0 = new SidecarDeviceState();
        }
        N n0 = sidecarAdapter0.translate(sidecarWindowLayoutInfo0, sidecarDeviceState0);
        g g0 = this.a.e;
        if(g0 != null) {
            g0.onWindowLayoutChanged(activity0, n0);
        }
    }
}

