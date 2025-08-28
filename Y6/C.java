package y6;

import B.e;
import android.view.View;

public final class c extends u {
    public final View a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;

    public c(View view0, int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7) {
        super();
        if(view0 == null) {
            throw new NullPointerException("Null view");
        }
        this.a = view0;
        this.b = v;
        this.c = v1;
        this.d = v2;
        this.e = v3;
        this.f = v4;
        this.g = v5;
        this.h = v6;
        this.i = v7;
    }

    @Override  // y6.u
    public int bottom() {
        return this.e;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof u) {
            View view0 = ((u)object0).view();
            if(this.a.equals(view0)) {
                int v = ((u)object0).left();
                if(this.b == v) {
                    int v1 = ((u)object0).top();
                    if(this.c == v1) {
                        int v2 = ((u)object0).right();
                        if(this.d == v2) {
                            int v3 = ((u)object0).bottom();
                            if(this.e == v3) {
                                int v4 = ((u)object0).oldLeft();
                                if(this.f == v4) {
                                    int v5 = ((u)object0).oldTop();
                                    if(this.g == v5) {
                                        int v6 = ((u)object0).oldRight();
                                        if(this.h == v6) {
                                            int v7 = ((u)object0).oldBottom();
                                            return this.i == v7;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return ((((((((this.a.hashCode() ^ 1000003) * 1000003 ^ this.b) * 1000003 ^ this.c) * 1000003 ^ this.d) * 1000003 ^ this.e) * 1000003 ^ this.f) * 1000003 ^ this.g) * 1000003 ^ this.h) * 1000003 ^ this.i;
    }

    @Override  // y6.u
    public int left() {
        return this.b;
    }

    @Override  // y6.u
    public int oldBottom() {
        return this.i;
    }

    @Override  // y6.u
    public int oldLeft() {
        return this.f;
    }

    @Override  // y6.u
    public int oldRight() {
        return this.h;
    }

    @Override  // y6.u
    public int oldTop() {
        return this.g;
    }

    @Override  // y6.u
    public int right() {
        return this.d;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ViewLayoutChangeEvent{view=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", left=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", top=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", right=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", bottom=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", oldLeft=");
        stringBuilder0.append(this.f);
        stringBuilder0.append(", oldTop=");
        stringBuilder0.append(this.g);
        stringBuilder0.append(", oldRight=");
        stringBuilder0.append(this.h);
        stringBuilder0.append(", oldBottom=");
        return e.l(this.i, "}", stringBuilder0);
    }

    @Override  // y6.u
    public int top() {
        return this.c;
    }

    @Override  // y6.u
    public View view() {
        return this.a;
    }
}

