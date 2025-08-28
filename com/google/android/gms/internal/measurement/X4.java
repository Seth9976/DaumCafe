package com.google.android.gms.internal.measurement;

import com.google.common.base.z;
import java.util.Iterator;
import java.util.Map.Entry;

public final class x4 implements I4 {
    public final r4 a;
    public final Z4 b;
    public final boolean c;
    public final D3 d;

    public x4(Z4 z40, D3 d30, r4 r40) {
        super();
        this.b = z40;
        d30.getClass();
        this.c = r40 instanceof N3;
        this.d = d30;
        this.a = r40;
    }

    @Override  // com.google.android.gms.internal.measurement.I4
    public final int zza(Object object0) {
        ((b5)this.b).getClass();
        int v = ((Q3)object0).zzb.zzb();
        if(this.c) {
            this.d.getClass();
            return v + ((N3)object0).zzc.zza();
        }
        return v;
    }

    @Override  // com.google.android.gms.internal.measurement.I4
    public final Object zza() {
        r4 r40 = this.a;
        return r40 instanceof Q3 ? ((Q3)((Q3)r40).h(O3.zzd)) : ((M3)((Q3)r40).zzcd()).zzai();
    }

    @Override  // com.google.android.gms.internal.measurement.I4
    public final void zza(Object object0, J4 j40, B3 b30) {
        boolean z;
        Z4 z40 = this.b;
        Y4 y40 = z40.d(object0);
        this.d.getClass();
        ((N3)object0).o();
        while(true) {
            try {
                if(((v3)j40).zzc() == 0x7FFFFFFF) {
                    break;
                }
                int v = ((v3)j40).zzd();
                r4 r40 = this.a;
                if(v == 11) {
                    int v1 = 0;
                    zzhu zzhu0 = null;
                    while(((v3)j40).zzc() != 0x7FFFFFFF) {
                        int v2 = ((v3)j40).zzd();
                        if(v2 == 16) {
                            v1 = ((v3)j40).zzj();
                            b30.zza(r40, v1);
                        }
                        else if(v2 == 26) {
                            zzhu0 = ((v3)j40).zzp();
                        }
                        else if(!((v3)j40).zzt()) {
                            break;
                        }
                    }
                    if(((v3)j40).zzd() != 12) {
                        throw zzjq.zzb();
                    }
                    if(zzhu0 != null) {
                        y40.b(v1 << 3 | 2, zzhu0);
                    }
                    z = true;
                }
                else if((v & 7) == 2) {
                    b30.zza(r40, v >>> 3);
                    z = z40.b(y40, ((v3)j40));
                }
                else {
                    z = ((v3)j40).zzt();
                }
            }
            catch(Throwable throwable0) {
                ((Q3)object0).zzb = y40;
                throw throwable0;
            }
            if(!z) {
                ((Q3)object0).zzb = y40;
                return;
            }
        }
        ((Q3)object0).zzb = y40;
    }

    @Override  // com.google.android.gms.internal.measurement.I4
    public final void zza(Object object0, q5 q50) {
        this.d.getClass();
        Iterator iterator0 = ((N3)object0).zzc.zzd();
        if(!iterator0.hasNext()) {
            ((b5)this.b).getClass();
            Y4 y40 = ((Q3)object0).zzb;
            y40.getClass();
            if(((z3)q50).zza() == s5.zzb) {
                for(int v = y40.a - 1; v >= 0; --v) {
                    ((z3)q50).zza(y40.b[v] >>> 3, y40.c[v]);
                }
                return;
            }
            for(int v1 = 0; v1 < y40.a; ++v1) {
                ((z3)q50).zza(y40.b[v1] >>> 3, y40.c[v1]);
            }
            return;
        }
        Object object1 = iterator0.next();
        z.y(((Map.Entry)object1).getKey());
        throw null;
    }

    @Override  // com.google.android.gms.internal.measurement.I4
    public final void zza(Object object0, Object object1) {
        K4.f(this.b, object0, object1);
        if(this.c) {
            this.d.getClass();
            F3 f30 = ((N3)object1).zzc;
            if(!f30.a.isEmpty()) {
                ((N3)object0).o().zza(f30);
            }
        }
    }

    @Override  // com.google.android.gms.internal.measurement.I4
    public final void zza(Object object0, byte[] arr_b, int v, int v1, j3 j30) {
        Y4 y40 = ((Q3)object0).zzb;
        if(y40 == Y4.zzc()) {
            y40 = Y4.d();
            ((Q3)object0).zzb = y40;
        }
        ((N3)object0).o();
        while(v < v1) {
            int v2 = n0.q(arr_b, v, j30);
            int v3 = j30.zza;
            r4 r40 = this.a;
            D3 d30 = this.d;
            if(v3 == 11) {
                int v4 = 0;
                Object object1 = null;
                while(v2 < v1) {
                    v2 = n0.q(arr_b, v2, j30);
                    int v5 = j30.zza;
                    int v6 = v5 & 7;
                    switch(v5 >>> 3) {
                        case 2: {
                            if(v6 == 0) {
                                v2 = n0.q(arr_b, v2, j30);
                                v4 = j30.zza;
                                d30.getClass();
                                j30.zzd.zza(r40, v4);
                                continue;
                            }
                            break;
                        }
                        case 3: {
                            if(v6 == 2) {
                                v2 = n0.j(arr_b, v2, j30);
                                object1 = (zzhu)j30.zzc;
                                continue;
                            }
                        }
                    }
                    if(v5 == 12) {
                        break;
                    }
                    v2 = n0.b(v5, arr_b, v2, v1, j30);
                }
                v = v2;
                if(object1 != null) {
                    y40.b(v4 << 3 | 2, object1);
                }
            }
            else if((v3 & 7) == 2) {
                d30.getClass();
                j30.zzd.zza(r40, v3 >>> 3);
                v = n0.d(v3, arr_b, v2, v1, y40, j30);
            }
            else {
                v = n0.b(v3, arr_b, v2, v1, j30);
            }
        }
        if(v != v1) {
            throw zzjq.zzg();
        }
    }

    @Override  // com.google.android.gms.internal.measurement.I4
    public final int zzb(Object object0) {
        ((b5)this.b).getClass();
        int v = ((Q3)object0).zzb.hashCode();
        if(this.c) {
            this.d.getClass();
            return v * 53 + ((N3)object0).zzc.hashCode();
        }
        return v;
    }

    @Override  // com.google.android.gms.internal.measurement.I4
    public final boolean zzb(Object object0, Object object1) {
        ((b5)this.b).getClass();
        Y4 y40 = ((Q3)object0).zzb;
        ((b5)this.b).getClass();
        if(!y40.equals(((Q3)object1).zzb)) {
            return false;
        }
        if(this.c) {
            this.d.getClass();
            F3 f30 = ((N3)object0).zzc;
            this.d.getClass();
            return f30.equals(((N3)object1).zzc);
        }
        return true;
    }

    @Override  // com.google.android.gms.internal.measurement.I4
    public final void zzc(Object object0) {
        this.b.f(object0);
        this.d.getClass();
        D3.e(object0);
    }

    @Override  // com.google.android.gms.internal.measurement.I4
    public final boolean zzd(Object object0) {
        this.d.getClass();
        return ((N3)object0).zzc.zzg();
    }
}

