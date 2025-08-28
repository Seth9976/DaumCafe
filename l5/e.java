package L5;

import I5.g;
import com.google.firebase.crashlytics.internal.common.i;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Map;

public final class e {
    public final HashMap a;
    public final int b;
    public final int c;

    public e(int v, int v1) {
        super();
        this.a = new HashMap();
        this.b = v;
        this.c = v1;
    }

    public Map getKeys() {
        Map map0;
        __monitor_enter(this);
        try {
            map0 = Collections.unmodifiableMap(new HashMap(this.a));
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return map0;
    }

    public static String sanitizeString(String s, int v) {
        if(s != null) {
            s = s.trim();
            return s.length() <= v ? s : s.substring(0, v);
        }
        return null;
    }

    public boolean setKey(String s, String s1) {
        String s2;
        __monitor_enter(this);
        try {
            if(s == null) {
                throw new IllegalArgumentException("Custom attribute key must not be null.");
            }
            s2 = e.sanitizeString(s, this.c);
            if(this.a.size() >= this.b && !this.a.containsKey(s2)) {
                g.getLogger().w("Ignored entry \"" + s + "\" when adding custom keys. Maximum allowable: " + this.b);
                goto label_6;
            }
            goto label_8;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_6:
        __monitor_exit(this);
        return false;
        try {
        label_8:
            String s3 = e.sanitizeString(s1, this.c);
            if(!i.nullSafeEquals(((String)this.a.get(s2)), s3)) {
                HashMap hashMap0 = this.a;
                if(s1 == null) {
                    s3 = "";
                }
                hashMap0.put(s2, s3);
                goto label_18;
            }
            goto label_20;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_18:
        __monitor_exit(this);
        return true;
    label_20:
        __monitor_exit(this);
        return false;
    }

    public void setKeys(Map map0) {
        __monitor_enter(this);
        try {
            int v = 0;
            for(Object object0: map0.entrySet()) {
                Map.Entry map$Entry0 = (Map.Entry)object0;
                String s = (String)map$Entry0.getKey();
                if(s == null) {
                    throw new IllegalArgumentException("Custom attribute key must not be null.");
                }
                String s1 = e.sanitizeString(s, this.c);
                if(this.a.size() >= this.b && !this.a.containsKey(s1)) {
                    ++v;
                }
                else {
                    String s2 = (String)map$Entry0.getValue();
                    this.a.put(s1, (s2 == null ? "" : e.sanitizeString(s2, this.c)));
                }
            }
            if(v > 0) {
                g.getLogger().w("Ignored " + v + " entries when adding custom keys. Maximum allowable: " + this.b);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }
}

