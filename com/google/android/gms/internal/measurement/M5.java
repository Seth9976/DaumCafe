package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Map;

public final class m5 extends q {
    public final d c;

    public m5(d d0) {
        super();
        this.c = d0;
    }

    @Override  // com.google.android.gms.internal.measurement.q
    public final r zza(String s, V2 v20, List list0) {
        s.getClass();
        d d0 = this.c;
        switch(s) {
            case "getEventName": {
                w2.zza("getEventName", 0, list0);
                return new t(d0.zzb().zzb());
            }
            case "getParamValue": {
                w2.zza("getParamValue", 1, list0);
                return G3.zza(d0.zzb().zza(v20.zza(((r)list0.get(0))).zzf()));
            }
            case "getParams": {
                w2.zza("getParams", 0, list0);
                Map map0 = d0.zzb().zzc();
                r r0 = new q();
                for(Object object0: map0.keySet()) {
                    ((q)r0).zza(((String)object0), G3.zza(map0.get(((String)object0))));
                }
                return r0;
            }
            case "getTimestamp": {
                w2.zza("getTimestamp", 0, list0);
                return new j(((double)d0.zzb().zza()));
            }
            case "setEventName": {
                w2.zza("setEventName", 1, list0);
                r r2 = v20.zza(((r)list0.get(0)));
                if(r.zzc.equals(r2) || r.zzd.equals(r2)) {
                    throw new IllegalArgumentException("Illegal event name");
                }
                d0.zzb().zzb(r2.zzf());
                return new t(r2.zzf());
            }
            case "setParamValue": {
                w2.zza("setParamValue", 2, list0);
                String s1 = v20.zza(((r)list0.get(0))).zzf();
                r r1 = v20.zza(((r)list0.get(1)));
                d0.zzb().zza(s1, w2.zza(r1));
                return r1;
            }
            default: {
                return super.zza(s, v20, list0);
            }
        }
    }
}

