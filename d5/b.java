package D5;

import C5.c;
import android.os.Bundle;
import com.google.android.gms.measurement.internal.d3;
import com.google.android.gms.measurement.internal.g3;
import com.google.android.gms.measurement.internal.h3;
import com.google.android.gms.measurement.internal.h4;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.R1;
import u4.s;

public abstract class b {
    public static final ImmutableSet a;
    public static final ImmutableList b;
    public static final ImmutableList c;
    public static final ImmutableList d;
    public static final ImmutableList e;
    public static final ImmutableList f;

    static {
        b.a = ImmutableSet.of("_in", "_xa", "_xu", "_aq", "_aa", "_ai", new String[]{"_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire"});
        b.b = ImmutableList.of("_e", "_f", "_iap", "_s", "_au", "_ui", "_cd");
        b.c = ImmutableList.of("auto", "app", "am");
        b.d = ImmutableList.of("_r", "_dbg");
        b.e = new R1().add(h3.zza).add(h3.zzb).build();
        b.f = ImmutableList.of("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");
    }

    public static c zza(Bundle bundle0) {
        s.checkNotNull(bundle0);
        c c0 = new c();
        c0.origin = (String)s.checkNotNull(((String)d3.zza(bundle0, "origin", String.class, null)));
        c0.name = (String)s.checkNotNull(((String)d3.zza(bundle0, "name", String.class, null)));
        c0.value = d3.zza(bundle0, "value", Object.class, null);
        c0.triggerEventName = (String)d3.zza(bundle0, "trigger_event_name", String.class, null);
        c0.triggerTimeout = (long)(((Long)d3.zza(bundle0, "trigger_timeout", Long.class, 0L)));
        c0.timedOutEventName = (String)d3.zza(bundle0, "timed_out_event_name", String.class, null);
        c0.timedOutEventParams = (Bundle)d3.zza(bundle0, "timed_out_event_params", Bundle.class, null);
        c0.triggeredEventName = (String)d3.zza(bundle0, "triggered_event_name", String.class, null);
        c0.triggeredEventParams = (Bundle)d3.zza(bundle0, "triggered_event_params", Bundle.class, null);
        c0.timeToLive = (long)(((Long)d3.zza(bundle0, "time_to_live", Long.class, 0L)));
        c0.expiredEventName = (String)d3.zza(bundle0, "expired_event_name", String.class, null);
        c0.expiredEventParams = (Bundle)d3.zza(bundle0, "expired_event_params", Bundle.class, null);
        c0.active = ((Boolean)d3.zza(bundle0, "active", Boolean.class, Boolean.FALSE)).booleanValue();
        c0.creationTimestamp = (long)(((Long)d3.zza(bundle0, "creation_timestamp", Long.class, 0L)));
        c0.triggeredTimestamp = (long)(((Long)d3.zza(bundle0, "triggered_timestamp", Long.class, 0L)));
        return c0;
    }

    public static Bundle zza(c c0) {
        Bundle bundle0 = new Bundle();
        String s = c0.origin;
        if(s != null) {
            bundle0.putString("origin", s);
        }
        String s1 = c0.name;
        if(s1 != null) {
            bundle0.putString("name", s1);
        }
        Object object0 = c0.value;
        if(object0 != null) {
            d3.zza(bundle0, object0);
        }
        String s2 = c0.triggerEventName;
        if(s2 != null) {
            bundle0.putString("trigger_event_name", s2);
        }
        bundle0.putLong("trigger_timeout", c0.triggerTimeout);
        String s3 = c0.timedOutEventName;
        if(s3 != null) {
            bundle0.putString("timed_out_event_name", s3);
        }
        Bundle bundle1 = c0.timedOutEventParams;
        if(bundle1 != null) {
            bundle0.putBundle("timed_out_event_params", bundle1);
        }
        String s4 = c0.triggeredEventName;
        if(s4 != null) {
            bundle0.putString("triggered_event_name", s4);
        }
        Bundle bundle2 = c0.triggeredEventParams;
        if(bundle2 != null) {
            bundle0.putBundle("triggered_event_params", bundle2);
        }
        bundle0.putLong("time_to_live", c0.timeToLive);
        String s5 = c0.expiredEventName;
        if(s5 != null) {
            bundle0.putString("expired_event_name", s5);
        }
        Bundle bundle3 = c0.expiredEventParams;
        if(bundle3 != null) {
            bundle0.putBundle("expired_event_params", bundle3);
        }
        bundle0.putLong("creation_timestamp", c0.creationTimestamp);
        bundle0.putBoolean("active", c0.active);
        bundle0.putLong("triggered_timestamp", c0.triggeredTimestamp);
        return bundle0;
    }

    public static String zza(String s) {
        String s1 = g3.zza(s);
        return s1 == null ? s : s1;
    }

    public static void zza(String s, String s1, Bundle bundle0) {
        if("clx".equals(s) && "_ae".equals(s1)) {
            bundle0.putLong("_r", 1L);
        }
    }

    public static boolean zza(String s, Bundle bundle0) {
        if(b.b.contains(s)) {
            return false;
        }
        if(bundle0 != null) {
            ImmutableList immutableList0 = b.d;
            int v = immutableList0.size();
            int v1 = 0;
            while(v1 < v) {
                Object object0 = immutableList0.get(v1);
                ++v1;
                if(bundle0.containsKey(((String)object0))) {
                    return false;
                }
                if(false) {
                    break;
                }
            }
        }
        return true;
    }

    public static boolean zza(String s, String s1) {
        if(!"_ce1".equals(s1) && !"_ce2".equals(s1)) {
            if("_ln".equals(s1)) {
                return s.equals("fcm") || s.equals("fiam");
            }
            if(b.e.contains(s1)) {
                return false;
            }
            ImmutableList immutableList0 = b.f;
            int v = immutableList0.size();
            int v1 = 0;
            while(v1 < v) {
                Object object0 = immutableList0.get(v1);
                ++v1;
                if(s1.matches(((String)object0))) {
                    return false;
                }
                if(false) {
                    break;
                }
            }
            return true;
        }
        return s.equals("fcm") || s.equals("frc");
    }

    public static String zzb(String s) {
        String s1 = g3.zzb(s);
        return s1 == null ? s : s1;
    }

    public static boolean zzb(c c0) {
        if(c0 == null) {
            return false;
        }
        String s = c0.origin;
        if(s == null || s.isEmpty() || c0.value != null && h4.zza(c0.value) == null) {
            return false;
        }
        if(!b.zzf(s)) {
            return false;
        }
        if(!b.zza(s, c0.name)) {
            return false;
        }
        String s1 = c0.expiredEventName;
        if(s1 != null) {
            if(!b.zza(s1, c0.expiredEventParams)) {
                return false;
            }
            if(!b.zzb(s, c0.expiredEventName, c0.expiredEventParams)) {
                return false;
            }
        }
        String s2 = c0.triggeredEventName;
        if(s2 != null) {
            if(!b.zza(s2, c0.triggeredEventParams)) {
                return false;
            }
            if(!b.zzb(s, c0.triggeredEventName, c0.triggeredEventParams)) {
                return false;
            }
        }
        String s3 = c0.timedOutEventName;
        if(s3 != null) {
            return b.zza(s3, c0.timedOutEventParams) ? b.zzb(s, c0.timedOutEventName, c0.timedOutEventParams) : false;
        }
        return true;
    }

    public static boolean zzb(String s, String s1, Bundle bundle0) {
        if(!"_cmp".equals(s1)) {
            return true;
        }
        if(!b.zzf(s)) {
            return false;
        }
        if(bundle0 == null) {
            return false;
        }
        ImmutableList immutableList0 = b.d;
        int v = immutableList0.size();
        int v1 = 0;
        while(v1 < v) {
            Object object0 = immutableList0.get(v1);
            ++v1;
            if(bundle0.containsKey(((String)object0))) {
                return false;
            }
            if(false) {
                break;
            }
        }
        s.getClass();
        switch(s) {
            case "fcm": {
                bundle0.putString("_cis", "fcm_integration");
                return true;
            }
            case "fdl": {
                bundle0.putString("_cis", "fdl_integration");
                return true;
            }
            case "fiam": {
                bundle0.putString("_cis", "fiam_integration");
                return true;
            }
            default: {
                return false;
            }
        }
    }

    public static boolean zzc(String s) {
        if(s == null) {
            return false;
        }
        if(s.length() == 0) {
            return false;
        }
        int v = s.codePointAt(0);
        if(!Character.isLetter(v) && v != 0x5F) {
            return false;
        }
        int v1 = s.length();
        for(int v2 = Character.charCount(v); v2 < v1; v2 += Character.charCount(v3)) {
            int v3 = s.codePointAt(v2);
            if(v3 != 0x5F && !Character.isLetterOrDigit(v3)) {
                return false;
            }
        }
        return true;
    }

    public static boolean zzd(String s) {
        if(s == null) {
            return false;
        }
        if(s.length() == 0) {
            return false;
        }
        int v = s.codePointAt(0);
        if(!Character.isLetter(v)) {
            return false;
        }
        int v1 = s.length();
        for(int v2 = Character.charCount(v); v2 < v1; v2 += Character.charCount(v3)) {
            int v3 = s.codePointAt(v2);
            if(v3 != 0x5F && !Character.isLetterOrDigit(v3)) {
                return false;
            }
        }
        return true;
    }

    public static boolean zze(String s) {
        return !b.a.contains(s);
    }

    public static boolean zzf(String s) {
        return !b.c.contains(s);
    }
}

