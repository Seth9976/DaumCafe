package com.google.android.gms.internal.measurement;

public class a4 {
    public volatile r4 a;
    public volatile zzhu b;

    static {
    }

    public a4() {
        super();
    }

    public final r4 a(r4 r40) {
        if(this.a == null) {
            __monitor_enter(this);
            if(this.a != null) {
                __monitor_exit(this);
                return this.a;
            }
            this.a = r40;
            this.b = zzhu.zza;
            __monitor_exit(this);
        }
        return this.a;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof a4)) {
            return false;
        }
        r4 r40 = this.a;
        r4 r41 = ((a4)object0).a;
        if(r40 == null && r41 == null) {
            return this.zzc().equals(((a4)object0).zzc());
        }
        if(r40 != null && r41 != null) {
            return r40.equals(r41);
        }
        return r40 == null ? this.a(((Q3)r41).zzcf()).equals(((Q3)r41)) : r40.equals(((a4)object0).a(((Q3)r40).zzcf()));
    }

    @Override
    public int hashCode() {
        return 1;
    }

    public final r4 zza(r4 r40) {
        r4 r41 = this.a;
        this.b = null;
        this.a = r40;
        return r41;
    }

    public final int zzb() {
        if(this.b != null) {
            return this.b.zzb();
        }
        return this.a == null ? 0 : ((Q3)this.a).zzbw();
    }

    public final zzhu zzc() {
        if(this.b != null) {
            return this.b;
        }
        __monitor_enter(this);
        try {
            if(this.b == null) {
                this.b = this.a == null ? zzhu.zza : ((c3)this.a).zzbu();
                goto label_12;
            }
            goto label_14;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_12:
        __monitor_exit(this);
        return this.b;
    label_14:
        __monitor_exit(this);
        return this.b;
    }
}

