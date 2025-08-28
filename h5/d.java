package H5;

import java.util.HashMap;

public final class d {
    public final HashMap a;

    public d() {
        super();
        this.a = new HashMap();
    }

    public e build() {
        return new e(this);
    }

    public d putBoolean(String s, boolean z) {
        this.a.put(s, Boolean.toString(z));
        return this;
    }

    public d putDouble(String s, double f) {
        this.a.put(s, Double.toString(f));
        return this;
    }

    public d putFloat(String s, float f) {
        this.a.put(s, Float.toString(f));
        return this;
    }

    public d putInt(String s, int v) {
        this.a.put(s, Integer.toString(v));
        return this;
    }

    public d putLong(String s, long v) {
        this.a.put(s, Long.toString(v));
        return this;
    }

    public d putString(String s, String s1) {
        this.a.put(s, s1);
        return this;
    }
}

