package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;

public final class z3 implements q5 {
    public final x3 a;

    public z3(x3 x30) {
        super();
        if(x30 == null) {
            throw new NullPointerException("output");
        }
        this.a = x30;
        x30.a = this;
    }

    public static z3 zza(x3 x30) {
        z3 z30 = x30.a;
        return z30 == null ? new z3(x30) : z30;
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final int zza() {
        return s5.zza;
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    @Deprecated
    public final void zza(int v) {
        this.a.zzc(v, 4);
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zza(int v, double f) {
        this.a.zzb(v, f);
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zza(int v, float f) {
        this.a.zzb(v, f);
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zza(int v, int v1) {
        this.a.zzb(v, v1);
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zza(int v, long v1) {
        this.a.zza(v, v1);
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zza(int v, m4 m40, Map map0) {
        Iterator iterator0 = map0.entrySet().iterator();
        if(!iterator0.hasNext()) {
            return;
        }
        Object object0 = iterator0.next();
        this.a.zzc(v, 2);
        ((Map.Entry)object0).getKey();
        ((Map.Entry)object0).getValue();
        throw null;
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zza(int v, zzhu zzhu0) {
        this.a.zza(v, zzhu0);
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zza(int v, Object object0) {
        x3 x30 = this.a;
        if(object0 instanceof zzhu) {
            x30.zzb(v, ((zzhu)object0));
            return;
        }
        x30.zza(v, ((r4)object0));
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zza(int v, Object object0, I4 i40) {
        this.a.zzc(v, 3);
        i40.zza(((r4)object0), this.a.a);
        this.a.zzc(v, 4);
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zza(int v, String s) {
        this.a.zza(v, s);
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zza(int v, List list0) {
        for(int v1 = 0; v1 < list0.size(); ++v1) {
            zzhu zzhu0 = (zzhu)list0.get(v1);
            this.a.zza(v, zzhu0);
        }
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zza(int v, List list0, I4 i40) {
        for(int v1 = 0; v1 < list0.size(); ++v1) {
            this.zza(v, list0.get(v1), i40);
        }
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zza(int v, List list0, boolean z) {
        int v1 = 0;
        x3 x30 = this.a;
        if(z) {
            x30.zzc(v, 2);
            int v3 = 0;
            for(int v2 = 0; v2 < list0.size(); ++v2) {
                v3 += x3.zza(((Boolean)list0.get(v2)).booleanValue());
            }
            x30.zzc(v3);
            while(v1 < list0.size()) {
                x30.zzb(((Boolean)list0.get(v1)).booleanValue());
                ++v1;
            }
            return;
        }
        while(v1 < list0.size()) {
            x30.zza(v, ((Boolean)list0.get(v1)).booleanValue());
            ++v1;
        }
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zza(int v, boolean z) {
        this.a.zza(v, z);
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    @Deprecated
    public final void zzb(int v) {
        this.a.zzc(v, 3);
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zzb(int v, int v1) {
        this.a.zza(v, v1);
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zzb(int v, long v1) {
        this.a.zzb(v, v1);
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zzb(int v, Object object0, I4 i40) {
        ((w3)this.a).zzc(v, 2);
        int v1 = ((c3)(((r4)object0))).a(i40);
        ((w3)this.a).zzc(v1);
        i40.zza(((r4)object0), ((w3)this.a).a);
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zzb(int v, List list0) {
        int v1 = 0;
        x3 x30 = this.a;
        if(list0 instanceof b4) {
            while(v1 < list0.size()) {
                Object object0 = ((b4)list0).zzb(v1);
                if(object0 instanceof String) {
                    x30.zza(v, ((String)object0));
                }
                else {
                    x30.zza(v, ((zzhu)object0));
                }
                ++v1;
            }
            return;
        }
        while(v1 < list0.size()) {
            x30.zza(v, ((String)list0.get(v1)));
            ++v1;
        }
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zzb(int v, List list0, I4 i40) {
        for(int v1 = 0; v1 < list0.size(); ++v1) {
            this.zzb(v, list0.get(v1), i40);
        }
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zzb(int v, List list0, boolean z) {
        int v1 = 0;
        x3 x30 = this.a;
        if(z) {
            x30.zzc(v, 2);
            int v3 = 0;
            for(int v2 = 0; v2 < list0.size(); ++v2) {
                v3 += x3.zza(((double)(((Double)list0.get(v2)))));
            }
            x30.zzc(v3);
            while(v1 < list0.size()) {
                x30.zzb(((double)(((Double)list0.get(v1)))));
                ++v1;
            }
            return;
        }
        while(v1 < list0.size()) {
            x30.zzb(v, ((double)(((Double)list0.get(v1)))));
            ++v1;
        }
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zzc(int v, int v1) {
        this.a.zzb(v, v1);
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zzc(int v, long v1) {
        this.a.zza(v, v1);
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zzc(int v, List list0, boolean z) {
        int v1 = 0;
        x3 x30 = this.a;
        if(z) {
            x30.zzc(v, 2);
            int v3 = 0;
            for(int v2 = 0; v2 < list0.size(); ++v2) {
                v3 += x3.zzd(((int)(((Integer)list0.get(v2)))));
            }
            x30.zzc(v3);
            while(v1 < list0.size()) {
                x30.zzb(((int)(((Integer)list0.get(v1)))));
                ++v1;
            }
            return;
        }
        while(v1 < list0.size()) {
            x30.zzb(v, ((int)(((Integer)list0.get(v1)))));
            ++v1;
        }
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zzd(int v, int v1) {
        this.a.zza(v, v1);
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zzd(int v, long v1) {
        this.a.zzh(v, v1);
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zzd(int v, List list0, boolean z) {
        int v1 = 0;
        x3 x30 = this.a;
        if(z) {
            x30.zzc(v, 2);
            int v3 = 0;
            for(int v2 = 0; v2 < list0.size(); ++v2) {
                v3 += x3.zze(((int)(((Integer)list0.get(v2)))));
            }
            x30.zzc(v3);
            while(v1 < list0.size()) {
                x30.zza(((int)(((Integer)list0.get(v1)))));
                ++v1;
            }
            return;
        }
        while(v1 < list0.size()) {
            x30.zza(v, ((int)(((Integer)list0.get(v1)))));
            ++v1;
        }
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zze(int v, int v1) {
        this.a.zzk(v, v1);
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zze(int v, long v1) {
        this.a.zzb(v, v1);
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zze(int v, List list0, boolean z) {
        int v1 = 0;
        x3 x30 = this.a;
        if(z) {
            x30.zzc(v, 2);
            int v3 = 0;
            for(int v2 = 0; v2 < list0.size(); ++v2) {
                v3 += x3.zzc(((long)(((Long)list0.get(v2)))));
            }
            x30.zzc(v3);
            while(v1 < list0.size()) {
                x30.zza(((long)(((Long)list0.get(v1)))));
                ++v1;
            }
            return;
        }
        while(v1 < list0.size()) {
            x30.zza(v, ((long)(((Long)list0.get(v1)))));
            ++v1;
        }
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zzf(int v, int v1) {
        this.a.zzd(v, v1);
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zzf(int v, List list0, boolean z) {
        int v1 = 0;
        x3 x30 = this.a;
        if(z) {
            x30.zzc(v, 2);
            int v3 = 0;
            for(int v2 = 0; v2 < list0.size(); ++v2) {
                v3 += x3.zza(((float)(((Float)list0.get(v2)))));
            }
            x30.zzc(v3);
            while(v1 < list0.size()) {
                x30.zzb(((float)(((Float)list0.get(v1)))));
                ++v1;
            }
            return;
        }
        while(v1 < list0.size()) {
            x30.zzb(v, ((float)(((Float)list0.get(v1)))));
            ++v1;
        }
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zzg(int v, List list0, boolean z) {
        int v1 = 0;
        x3 x30 = this.a;
        if(z) {
            x30.zzc(v, 2);
            int v3 = 0;
            for(int v2 = 0; v2 < list0.size(); ++v2) {
                v3 += x3.zzf(((int)(((Integer)list0.get(v2)))));
            }
            x30.zzc(v3);
            while(v1 < list0.size()) {
                x30.zzb(((int)(((Integer)list0.get(v1)))));
                ++v1;
            }
            return;
        }
        while(v1 < list0.size()) {
            x30.zzb(v, ((int)(((Integer)list0.get(v1)))));
            ++v1;
        }
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zzh(int v, List list0, boolean z) {
        int v1 = 0;
        x3 x30 = this.a;
        if(z) {
            x30.zzc(v, 2);
            int v3 = 0;
            for(int v2 = 0; v2 < list0.size(); ++v2) {
                v3 += x3.zzd(((long)(((Long)list0.get(v2)))));
            }
            x30.zzc(v3);
            while(v1 < list0.size()) {
                x30.zzb(((long)(((Long)list0.get(v1)))));
                ++v1;
            }
            return;
        }
        while(v1 < list0.size()) {
            x30.zzb(v, ((long)(((Long)list0.get(v1)))));
            ++v1;
        }
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zzi(int v, List list0, boolean z) {
        int v1 = 0;
        x3 x30 = this.a;
        if(z) {
            x30.zzc(v, 2);
            int v3 = 0;
            for(int v2 = 0; v2 < list0.size(); ++v2) {
                v3 += x3.zzg(((int)(((Integer)list0.get(v2)))));
            }
            x30.zzc(v3);
            while(v1 < list0.size()) {
                x30.zza(((int)(((Integer)list0.get(v1)))));
                ++v1;
            }
            return;
        }
        while(v1 < list0.size()) {
            x30.zza(v, ((int)(((Integer)list0.get(v1)))));
            ++v1;
        }
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zzj(int v, List list0, boolean z) {
        int v1 = 0;
        x3 x30 = this.a;
        if(z) {
            x30.zzc(v, 2);
            int v3 = 0;
            for(int v2 = 0; v2 < list0.size(); ++v2) {
                v3 += x3.zze(((long)(((Long)list0.get(v2)))));
            }
            x30.zzc(v3);
            while(v1 < list0.size()) {
                x30.zza(((long)(((Long)list0.get(v1)))));
                ++v1;
            }
            return;
        }
        while(v1 < list0.size()) {
            x30.zza(v, ((long)(((Long)list0.get(v1)))));
            ++v1;
        }
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zzk(int v, List list0, boolean z) {
        int v1 = 0;
        x3 x30 = this.a;
        if(z) {
            x30.zzc(v, 2);
            int v3 = 0;
            for(int v2 = 0; v2 < list0.size(); ++v2) {
                v3 += x3.zzh(((int)(((Integer)list0.get(v2)))));
            }
            x30.zzc(v3);
            while(v1 < list0.size()) {
                x30.zzk(((int)(((Integer)list0.get(v1)))));
                ++v1;
            }
            return;
        }
        while(v1 < list0.size()) {
            x30.zzk(v, ((int)(((Integer)list0.get(v1)))));
            ++v1;
        }
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zzl(int v, List list0, boolean z) {
        int v1 = 0;
        x3 x30 = this.a;
        if(z) {
            x30.zzc(v, 2);
            int v3 = 0;
            for(int v2 = 0; v2 < list0.size(); ++v2) {
                v3 += x3.zzf(((long)(((Long)list0.get(v2)))));
            }
            x30.zzc(v3);
            while(v1 < list0.size()) {
                x30.zzh(((long)(((Long)list0.get(v1)))));
                ++v1;
            }
            return;
        }
        while(v1 < list0.size()) {
            x30.zzh(v, ((long)(((Long)list0.get(v1)))));
            ++v1;
        }
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zzm(int v, List list0, boolean z) {
        int v1 = 0;
        x3 x30 = this.a;
        if(z) {
            x30.zzc(v, 2);
            int v3 = 0;
            for(int v2 = 0; v2 < list0.size(); ++v2) {
                v3 += x3.zzj(((int)(((Integer)list0.get(v2)))));
            }
            x30.zzc(v3);
            while(v1 < list0.size()) {
                x30.zzc(((int)(((Integer)list0.get(v1)))));
                ++v1;
            }
            return;
        }
        while(v1 < list0.size()) {
            x30.zzd(v, ((int)(((Integer)list0.get(v1)))));
            ++v1;
        }
    }

    @Override  // com.google.android.gms.internal.measurement.q5
    public final void zzn(int v, List list0, boolean z) {
        int v1 = 0;
        x3 x30 = this.a;
        if(z) {
            x30.zzc(v, 2);
            int v3 = 0;
            for(int v2 = 0; v2 < list0.size(); ++v2) {
                v3 += x3.zzg(((long)(((Long)list0.get(v2)))));
            }
            x30.zzc(v3);
            while(v1 < list0.size()) {
                x30.zzb(((long)(((Long)list0.get(v1)))));
                ++v1;
            }
            return;
        }
        while(v1 < list0.size()) {
            x30.zzb(v, ((long)(((Long)list0.get(v1)))));
            ++v1;
        }
    }
}

