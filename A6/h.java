package a6;

import android.content.Context;
import android.content.SharedPreferences.Editor;
import android.content.SharedPreferences;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

public final class h {
    public final SharedPreferences a;

    public h(Context context0, String s) {
        super();
        this.a = context0.getSharedPreferences("FirebaseHeartBeat" + s, 0);
    }

    public final void a() {
        __monitor_enter(this);
        try {
            long v = this.a.getLong("fire-count", 0L);
            String s = "";
            Object object0 = null;
            for(Object object1: this.a.getAll().entrySet()) {
                Map.Entry map$Entry0 = (Map.Entry)object1;
                if(map$Entry0.getValue() instanceof Set) {
                    for(Object object2: ((Set)map$Entry0.getValue())) {
                        String s1 = (String)object2;
                        if(object0 == null || ((String)object0).compareTo(s1) > 0) {
                            s = (String)map$Entry0.getKey();
                            object0 = s1;
                        }
                    }
                }
            }
            HashSet hashSet0 = new HashSet();
            HashSet hashSet1 = new HashSet(this.a.getStringSet(s, hashSet0));
            hashSet1.remove(object0);
            this.a.edit().putStringSet(s, hashSet1).putLong("fire-count", v - 1L).commit();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final void b() {
        __monitor_enter(this);
        try {
            SharedPreferences.Editor sharedPreferences$Editor0 = this.a.edit();
            int v = 0;
            for(Object object0: this.a.getAll().entrySet()) {
                Map.Entry map$Entry0 = (Map.Entry)object0;
                if(map$Entry0.getValue() instanceof Set) {
                    Set set0 = (Set)map$Entry0.getValue();
                    String s = this.d(System.currentTimeMillis());
                    String s1 = (String)map$Entry0.getKey();
                    if(set0.contains(s)) {
                        HashSet hashSet0 = new HashSet();
                        hashSet0.add(s);
                        ++v;
                        sharedPreferences$Editor0.putStringSet(s1, hashSet0);
                    }
                    else {
                        sharedPreferences$Editor0.remove(s1);
                    }
                }
            }
            if(v == 0) {
                sharedPreferences$Editor0.remove("fire-count");
            }
            else {
                sharedPreferences$Editor0.putLong("fire-count", ((long)v));
            }
            sharedPreferences$Editor0.commit();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final ArrayList c() {
        ArrayList arrayList0;
        __monitor_enter(this);
        try {
            arrayList0 = new ArrayList();
            for(Object object0: this.a.getAll().entrySet()) {
                Map.Entry map$Entry0 = (Map.Entry)object0;
                if(map$Entry0.getValue() instanceof Set) {
                    HashSet hashSet0 = new HashSet(((Set)map$Entry0.getValue()));
                    hashSet0.remove(this.d(System.currentTimeMillis()));
                    if(!hashSet0.isEmpty()) {
                        arrayList0.add(i.create(((String)map$Entry0.getKey()), new ArrayList(hashSet0)));
                    }
                }
            }
            __monitor_enter(this);
            try {
                this.a.edit().putLong("fire-global", System.currentTimeMillis()).commit();
            }
            catch(Throwable throwable1) {
                __monitor_exit(this);
                throw throwable1;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        __monitor_exit(this);
        return arrayList0;
    }

    public final String d(long v) {
        String s;
        __monitor_enter(this);
        try {
            s = new Date(v).toInstant().atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return s;
    }

    public final String e(String s) {
        String s1;
        __monitor_enter(this);
        try {
            Iterator iterator0 = this.a.getAll().entrySet().iterator();
        alab1:
            while(true) {
                if(!iterator0.hasNext()) {
                    goto label_19;
                }
                Object object0 = iterator0.next();
                Map.Entry map$Entry0 = (Map.Entry)object0;
                if(map$Entry0.getValue() instanceof Set) {
                    for(Object object1: ((Set)map$Entry0.getValue())) {
                        if(s.equals(((String)object1))) {
                            s1 = (String)map$Entry0.getKey();
                            break alab1;
                        }
                    }
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return s1;
    label_19:
        __monitor_exit(this);
        return null;
    }

    public final void f(String s) {
        __monitor_enter(this);
        try {
            String s1 = this.e(s);
            if(s1 != null) {
                HashSet hashSet0 = new HashSet();
                HashSet hashSet1 = new HashSet(this.a.getStringSet(s1, hashSet0));
                hashSet1.remove(s);
                if(hashSet1.isEmpty()) {
                    this.a.edit().remove(s1).commit();
                }
                else {
                    this.a.edit().putStringSet(s1, hashSet1).commit();
                }
                goto label_14;
            }
            goto label_16;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_14:
        __monitor_exit(this);
        return;
    label_16:
        __monitor_exit(this);
    }

    public final boolean g(long v) {
        long v1;
        __monitor_enter(this);
        try {
            if(this.a.contains("fire-global")) {
                v1 = this.a.getLong("fire-global", -1L);
                __monitor_enter(this);
                goto label_4;
            }
            goto label_16;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        try {
        label_4:
            boolean z = this.d(v1).equals(this.d(v));
        }
        catch(Throwable throwable1) {
            try {
                __monitor_exit(this);
                throw throwable1;
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
        }
        __monitor_exit(this);
        if(!z) {
            try {
                this.a.edit().putLong("fire-global", v).commit();
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
            __monitor_exit(this);
            return true;
        }
        __monitor_exit(this);
        return false;
        try {
        label_16:
            this.a.edit().putLong("fire-global", v).commit();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return true;
    }

    public final void h(long v, String s) {
        String s1;
        __monitor_enter(this);
        try {
            s1 = this.d(v);
            if(!this.a.getString("last-used-date", "").equals(s1)) {
                long v1 = this.a.getLong("fire-count", 0L);
                if(v1 + 1L == 30L) {
                    this.a();
                    v1 = this.a.getLong("fire-count", 0L);
                }
                HashSet hashSet0 = new HashSet();
                HashSet hashSet1 = new HashSet(this.a.getStringSet(s, hashSet0));
                hashSet1.add(s1);
                this.a.edit().putStringSet(s, hashSet1).putLong("fire-count", v1 + 1L).putString("last-used-date", s1).commit();
                goto label_11;
            }
            goto label_13;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_11:
        __monitor_exit(this);
        return;
        try {
        label_13:
            String s2 = this.e(s1);
            if(s2 != null) {
                if(!s2.equals(s)) {
                    this.i(s, s1);
                    goto label_21;
                }
                goto label_23;
            }
            goto label_25;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_21:
        __monitor_exit(this);
        return;
    label_23:
        __monitor_exit(this);
        return;
    label_25:
        __monitor_exit(this);
    }

    public final void i(String s, String s1) {
        __monitor_enter(this);
        try {
            this.f(s1);
            HashSet hashSet0 = new HashSet();
            HashSet hashSet1 = new HashSet(this.a.getStringSet(s, hashSet0));
            hashSet1.add(s1);
            this.a.edit().putStringSet(s, hashSet1).commit();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }
}

