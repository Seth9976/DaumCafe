package h4;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class x {
    public final HashMap a;
    public Map b;

    public x() {
        super();
        this.a = new HashMap();
    }

    public void clear() {
        __monitor_enter(this);
        try {
            this.b = null;
            this.a.clear();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public void clearAndSet(Map map0) {
        __monitor_enter(this);
        try {
            this.b = null;
            this.a.clear();
            this.a.putAll(map0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public Map getSnapshot() {
        __monitor_enter(this);
        try {
            if(this.b == null) {
                this.b = Collections.unmodifiableMap(new HashMap(this.a));
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return this.b;
    }

    public void remove(String s) {
        __monitor_enter(this);
        try {
            this.b = null;
            this.a.remove(s);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public void set(String s, String s1) {
        __monitor_enter(this);
        try {
            this.b = null;
            this.a.put(s, s1);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public void set(Map map0) {
        __monitor_enter(this);
        try {
            this.b = null;
            this.a.putAll(map0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }
}

