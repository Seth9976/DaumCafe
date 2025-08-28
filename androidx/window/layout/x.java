package androidx.window.layout;

import android.annotation.SuppressLint;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class x {
    public x(s s0) {
        super();
    }

    @SuppressLint({"BanUncheckedReflection"})
    public final int getRawSidecarDevicePosture(SidecarDeviceState sidecarDeviceState0) {
        A.checkNotNullParameter(sidecarDeviceState0, "sidecarDeviceState");
        return sidecarDeviceState0.posture;
    }

    public final int getSidecarDevicePosture$window_release(SidecarDeviceState sidecarDeviceState0) {
        A.checkNotNullParameter(sidecarDeviceState0, "sidecarDeviceState");
        int v = this.getRawSidecarDevicePosture(sidecarDeviceState0);
        return v >= 0 && v <= 4 ? v : 0;
    }

    @SuppressLint({"BanUncheckedReflection"})
    public final List getSidecarDisplayFeatures(SidecarWindowLayoutInfo sidecarWindowLayoutInfo0) {
        A.checkNotNullParameter(sidecarWindowLayoutInfo0, "info");
        return sidecarWindowLayoutInfo0.displayFeatures == null ? h0.emptyList() : sidecarWindowLayoutInfo0.displayFeatures;
    }

    @SuppressLint({"BanUncheckedReflection"})
    public final void setSidecarDevicePosture(SidecarDeviceState sidecarDeviceState0, int v) {
        A.checkNotNullParameter(sidecarDeviceState0, "sidecarDeviceState");
        sidecarDeviceState0.posture = v;
    }

    @SuppressLint({"BanUncheckedReflection"})
    public final void setSidecarDisplayFeatures(SidecarWindowLayoutInfo sidecarWindowLayoutInfo0, List list0) {
        A.checkNotNullParameter(sidecarWindowLayoutInfo0, "info");
        A.checkNotNullParameter(list0, "displayFeatures");
        sidecarWindowLayoutInfo0.displayFeatures = list0;
    }
}

