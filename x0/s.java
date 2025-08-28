package x0;

import D0.p;

public final class s implements v {
    public int getWeight(p p0) {
        return p0.getWeight();
    }

    @Override  // x0.v
    public int getWeight(Object object0) {
        return this.getWeight(((p)object0));
    }

    public boolean isItalic(p p0) {
        return p0.isItalic();
    }

    @Override  // x0.v
    public boolean isItalic(Object object0) {
        return this.isItalic(((p)object0));
    }
}

