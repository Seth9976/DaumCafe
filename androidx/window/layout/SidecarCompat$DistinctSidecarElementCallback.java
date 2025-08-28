package androidx.window.layout;

import android.os.IBinder;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarInterface.SidecarCallback;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0004\u001A\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001A\u00020\t2\u0006\u0010\b\u001A\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000BJ\u001F\u0010\u0010\u001A\u00020\t2\u0006\u0010\r\u001A\u00020\f2\u0006\u0010\u000F\u001A\u00020\u000EH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"androidx/window/layout/SidecarCompat$DistinctSidecarElementCallback", "Landroidx/window/sidecar/SidecarInterface$SidecarCallback;", "Landroidx/window/layout/SidecarAdapter;", "sidecarAdapter", "callbackInterface", "<init>", "(Landroidx/window/layout/SidecarAdapter;Landroidx/window/sidecar/SidecarInterface$SidecarCallback;)V", "Landroidx/window/sidecar/SidecarDeviceState;", "newDeviceState", "Lkotlin/L;", "onDeviceStateChanged", "(Landroidx/window/sidecar/SidecarDeviceState;)V", "Landroid/os/IBinder;", "token", "Landroidx/window/sidecar/SidecarWindowLayoutInfo;", "newLayout", "onWindowLayoutChanged", "(Landroid/os/IBinder;Landroidx/window/sidecar/SidecarWindowLayoutInfo;)V", "window_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
final class SidecarCompat.DistinctSidecarElementCallback implements SidecarInterface.SidecarCallback {
    public final SidecarAdapter a;
    public final SidecarInterface.SidecarCallback b;
    public final ReentrantLock c;
    public SidecarDeviceState d;
    public final WeakHashMap e;

    public SidecarCompat.DistinctSidecarElementCallback(SidecarAdapter sidecarAdapter0, SidecarInterface.SidecarCallback sidecarInterface$SidecarCallback0) {
        A.checkNotNullParameter(sidecarAdapter0, "sidecarAdapter");
        A.checkNotNullParameter(sidecarInterface$SidecarCallback0, "callbackInterface");
        super();
        this.a = sidecarAdapter0;
        this.b = sidecarInterface$SidecarCallback0;
        this.c = new ReentrantLock();
        this.e = new WeakHashMap();
    }

    public void onDeviceStateChanged(SidecarDeviceState sidecarDeviceState0) {
        A.checkNotNullParameter(sidecarDeviceState0, "newDeviceState");
        ReentrantLock reentrantLock0 = this.c;
        reentrantLock0.lock();
        try {
            if(!this.a.isEqualSidecarDeviceState(this.d, sidecarDeviceState0)) {
                this.d = sidecarDeviceState0;
                this.b.onDeviceStateChanged(sidecarDeviceState0);
                goto label_10;
            }
            goto label_12;
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
    label_10:
        reentrantLock0.unlock();
        return;
    label_12:
        reentrantLock0.unlock();
    }

    public void onWindowLayoutChanged(IBinder iBinder0, SidecarWindowLayoutInfo sidecarWindowLayoutInfo0) {
        A.checkNotNullParameter(iBinder0, "token");
        A.checkNotNullParameter(sidecarWindowLayoutInfo0, "newLayout");
        ReentrantLock reentrantLock0 = this.c;
        __monitor_enter(reentrantLock0);
        try {
            SidecarWindowLayoutInfo sidecarWindowLayoutInfo1 = (SidecarWindowLayoutInfo)this.e.get(iBinder0);
            if(!this.a.isEqualSidecarWindowLayoutInfo(sidecarWindowLayoutInfo1, sidecarWindowLayoutInfo0)) {
                SidecarWindowLayoutInfo sidecarWindowLayoutInfo2 = (SidecarWindowLayoutInfo)this.e.put(iBinder0, sidecarWindowLayoutInfo0);
                goto label_11;
            }
            goto label_14;
        }
        catch(Throwable throwable0) {
            __monitor_exit(reentrantLock0);
            throw throwable0;
        }
    label_11:
        __monitor_exit(reentrantLock0);
        this.b.onWindowLayoutChanged(iBinder0, sidecarWindowLayoutInfo0);
        return;
    label_14:
        __monitor_exit(reentrantLock0);
    }
}

