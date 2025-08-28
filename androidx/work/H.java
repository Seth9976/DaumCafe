package androidx.work;

import W1.f;
import android.net.Uri;
import java.time.Duration;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public final class h {
    public boolean a;
    public boolean b;
    public NetworkType c;
    public boolean d;
    public boolean e;
    public long f;
    public long g;
    public final Set h;

    public h() {
        super();
        this.c = NetworkType.NOT_REQUIRED;
        this.f = -1L;
        this.g = -1L;
        this.h = new LinkedHashSet();
    }

    public h(k k0) {
        A.checkNotNullParameter(k0, "constraints");
        super();
        this.c = NetworkType.NOT_REQUIRED;
        this.f = -1L;
        this.g = -1L;
        this.h = new LinkedHashSet();
        this.a = k0.requiresCharging();
        this.b = k0.requiresDeviceIdle();
        this.c = k0.getRequiredNetworkType();
        this.d = k0.requiresBatteryNotLow();
        this.e = k0.requiresStorageNotLow();
        this.f = k0.getContentTriggerUpdateDelayMillis();
        this.g = k0.getContentTriggerMaxDelayMillis();
        this.h = s0.toMutableSet(k0.getContentUriTriggers());
    }

    public final h addContentUriTrigger(Uri uri0, boolean z) {
        A.checkNotNullParameter(uri0, "uri");
        j j0 = new j(uri0, z);
        this.h.add(j0);
        return this;
    }

    public final k build() {
        Set set0 = s0.toSet(this.h);
        return new k(this.c, this.a, this.b, this.d, this.e, this.f, this.g, set0);
    }

    public final h setRequiredNetworkType(NetworkType networkType0) {
        A.checkNotNullParameter(networkType0, "networkType");
        this.c = networkType0;
        return this;
    }

    public final h setRequiresBatteryNotLow(boolean z) {
        this.d = z;
        return this;
    }

    public final h setRequiresCharging(boolean z) {
        this.a = z;
        return this;
    }

    public final h setRequiresDeviceIdle(boolean z) {
        this.b = z;
        return this;
    }

    public final h setRequiresStorageNotLow(boolean z) {
        this.e = z;
        return this;
    }

    public final h setTriggerContentMaxDelay(long v, TimeUnit timeUnit0) {
        A.checkNotNullParameter(timeUnit0, "timeUnit");
        this.g = timeUnit0.toMillis(v);
        return this;
    }

    public final h setTriggerContentMaxDelay(Duration duration0) {
        A.checkNotNullParameter(duration0, "duration");
        this.g = f.toMillisCompat(duration0);
        return this;
    }

    public final h setTriggerContentUpdateDelay(long v, TimeUnit timeUnit0) {
        A.checkNotNullParameter(timeUnit0, "timeUnit");
        this.f = timeUnit0.toMillis(v);
        return this;
    }

    public final h setTriggerContentUpdateDelay(Duration duration0) {
        A.checkNotNullParameter(duration0, "duration");
        this.f = f.toMillisCompat(duration0);
        return this;
    }
}

