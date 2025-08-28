package kotlin.text;

import kotlin.collections.g;

public final class y extends g {
    public final A b;

    public y(A a0) {
        this.b = a0;
        super();
    }

    @Override  // kotlin.collections.a
    public final boolean contains(Object object0) {
        return object0 instanceof String ? this.contains(((String)object0)) : false;
    }

    public boolean contains(String s) {
        return super.contains(s);
    }

    @Override  // kotlin.collections.g
    public Object get(int v) {
        return this.get(v);
    }

    public String get(int v) {
        String s = A.access$getMatchResult(this.b).group(v);
        return s == null ? "" : s;
    }

    @Override  // kotlin.collections.g
    public int getSize() {
        return A.access$getMatchResult(this.b).groupCount() + 1;
    }

    @Override  // kotlin.collections.g
    public final int indexOf(Object object0) {
        return object0 instanceof String ? this.indexOf(((String)object0)) : -1;
    }

    public int indexOf(String s) {
        return super.indexOf(s);
    }

    @Override  // kotlin.collections.g
    public final int lastIndexOf(Object object0) {
        return object0 instanceof String ? this.lastIndexOf(((String)object0)) : -1;
    }

    public int lastIndexOf(String s) {
        return super.lastIndexOf(s);
    }
}

