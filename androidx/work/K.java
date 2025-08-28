package androidx.work;

import android.annotation.SuppressLint;
import java.util.Set;
import kotlin.collections.T0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class k {
    public static final i Companion;
    public static final k NONE;
    public final NetworkType a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final long f;
    public final long g;
    public final Set h;

    static {
        k.Companion = new i(null);
        k.NONE = new k(null, false, false, false, 15, null);
    }

    @SuppressLint({"NewApi"})
    public k(NetworkType networkType0, boolean z, boolean z1, boolean z2) {
        A.checkNotNullParameter(networkType0, "requiredNetworkType");
        this(networkType0, z, false, z1, z2);
    }

    public k(NetworkType networkType0, boolean z, boolean z1, boolean z2, int v, s s0) {
        if((v & 1) != 0) {
            networkType0 = NetworkType.NOT_REQUIRED;
        }
        if((v & 2) != 0) {
            z = false;
        }
        if((v & 4) != 0) {
            z1 = false;
        }
        if((v & 8) != 0) {
            z2 = false;
        }
        this(networkType0, z, z1, z2);
    }

    @SuppressLint({"NewApi"})
    public k(NetworkType networkType0, boolean z, boolean z1, boolean z2, boolean z3) {
        A.checkNotNullParameter(networkType0, "requiredNetworkType");
        this(networkType0, z, z1, z2, z3, -1L, 0L, null, 0xC0, null);
    }

    public k(NetworkType networkType0, boolean z, boolean z1, boolean z2, boolean z3, int v, s s0) {
        if((v & 1) != 0) {
            networkType0 = NetworkType.NOT_REQUIRED;
        }
        this(networkType0, ((v & 2) == 0 ? z : false), ((v & 4) == 0 ? z1 : false), ((v & 8) == 0 ? z2 : false), ((v & 16) == 0 ? z3 : false));
    }

    public k(NetworkType networkType0, boolean z, boolean z1, boolean z2, boolean z3, long v, long v1, Set set0) {
        A.checkNotNullParameter(networkType0, "requiredNetworkType");
        A.checkNotNullParameter(set0, "contentUriTriggers");
        super();
        this.a = networkType0;
        this.b = z;
        this.c = z1;
        this.d = z2;
        this.e = z3;
        this.f = v;
        this.g = v1;
        this.h = set0;
    }

    public k(NetworkType networkType0, boolean z, boolean z1, boolean z2, boolean z3, long v, long v1, Set set0, int v2, s s0) {
        this(((v2 & 1) == 0 ? networkType0 : NetworkType.NOT_REQUIRED), ((v2 & 2) == 0 ? z : false), ((v2 & 4) == 0 ? z1 : false), ((v2 & 8) == 0 ? z2 : false), ((v2 & 16) == 0 ? z3 : false), ((v2 & 0x20) == 0 ? v : -1L), ((v2 & 0x40) == 0 ? v1 : -1L), ((v2 & 0x80) == 0 ? set0 : T0.emptySet()));
    }

    @SuppressLint({"NewApi"})
    public k(k k0) {
        A.checkNotNullParameter(k0, "other");
        super();
        this.b = k0.b;
        this.c = k0.c;
        this.a = k0.a;
        this.d = k0.d;
        this.e = k0.e;
        this.h = k0.h;
        this.f = k0.f;
        this.g = k0.g;
    }

    @Override
    @SuppressLint({"NewApi"})
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            if(!A.areEqual(k.class, class0) || this.b != ((k)object0).b) {
                return false;
            }
            if(this.c != ((k)object0).c) {
                return false;
            }
            if(this.d != ((k)object0).d) {
                return false;
            }
            if(this.e != ((k)object0).e) {
                return false;
            }
            if(this.f != ((k)object0).f) {
                return false;
            }
            if(this.g != ((k)object0).g) {
                return false;
            }
            return this.a == ((k)object0).a ? A.areEqual(this.h, ((k)object0).h) : false;
        }
        return false;
    }

    public final long getContentTriggerMaxDelayMillis() {
        return this.g;
    }

    public final long getContentTriggerUpdateDelayMillis() {
        return this.f;
    }

    public final Set getContentUriTriggers() {
        return this.h;
    }

    public final NetworkType getRequiredNetworkType() {
        return this.a;
    }

    public final boolean hasContentUriTriggers() {
        return !this.h.isEmpty();
    }

    @Override
    @SuppressLint({"NewApi"})
    public int hashCode() {
        return this.h.hashCode() + ((((((this.a.hashCode() * 0x1F + this.b) * 0x1F + this.c) * 0x1F + this.d) * 0x1F + this.e) * 0x1F + ((int)(this.f ^ this.f >>> 0x20))) * 0x1F + ((int)(this.g ^ this.g >>> 0x20))) * 0x1F;
    }

    public final boolean requiresBatteryNotLow() {
        return this.d;
    }

    public final boolean requiresCharging() {
        return this.b;
    }

    public final boolean requiresDeviceIdle() {
        return this.c;
    }

    public final boolean requiresStorageNotLow() {
        return this.e;
    }

    @Override
    @SuppressLint({"NewApi"})
    public String toString() {
        return "Constraints{requiredNetworkType=" + this.a + ", requiresCharging=" + this.b + ", requiresDeviceIdle=" + this.c + ", requiresBatteryNotLow=" + this.d + ", requiresStorageNotLow=" + this.e + ", contentTriggerUpdateDelayMillis=" + this.f + ", contentTriggerMaxDelayMillis=" + this.g + ", contentUriTriggers=" + this.h + ", }";
    }
}

