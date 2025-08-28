package me.saket.telephoto.subsamplingimage.internal;

import Z7.B;
import android.app.ActivityManager.MemoryInfo;
import android.app.ActivityManager;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import u0.h;

public final class u {
    public u(s s0) {
        super();
    }

    public final q Factory(q q0) {
        A.checkNotNullParameter(q0, "delegate");
        return new PooledImageRegionDecoder.Companion.Factory.1(q0);
    }

    public static final int access$calculatePoolCount-O0kMr_c(u u0, r r0, long v) {
        Integer integer0 = u0.getOverriddenPoolCount$sub_sampling_image_release();
        if(integer0 != null) {
            return integer0.intValue();
        }
        Object object0 = h.getSystemService(r0.getContext(), ActivityManager.class);
        A.checkNotNull(object0);
        ActivityManager.MemoryInfo activityManager$MemoryInfo0 = new ActivityManager.MemoryInfo();
        ((ActivityManager)object0).getMemoryInfo(activityManager$MemoryInfo0);
        return activityManager$MemoryInfo0.lowMemory || ((ActivityManager)object0).isLowRamDevice() || n.getMinDimension-ozmzZPI(v) >= 0x870 ? 1 : B.coerceAtMost(Runtime.getRuntime().availableProcessors(), 2);
    }

    public final Integer getOverriddenPoolCount$sub_sampling_image_release() {
        return PooledImageRegionDecoder.d;
    }

    public static void getOverriddenPoolCount$sub_sampling_image_release$annotations() {
    }

    public final void setOverriddenPoolCount$sub_sampling_image_release(Integer integer0) {
        PooledImageRegionDecoder.d = integer0;
    }
}

