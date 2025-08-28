package y6;

import B.e;
import android.view.View;

public final class d extends z {
    public final View a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public d(View view0, int v, int v1, int v2, int v3) {
        super();
        if(view0 == null) {
            throw new NullPointerException("Null view");
        }
        this.a = view0;
        this.b = v;
        this.c = v1;
        this.d = v2;
        this.e = v3;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof z) {
            View view0 = ((z)object0).view();
            if(this.a.equals(view0)) {
                int v = ((z)object0).scrollX();
                if(this.b == v) {
                    int v1 = ((z)object0).scrollY();
                    if(this.c == v1) {
                        int v2 = ((z)object0).oldScrollX();
                        if(this.d == v2) {
                            int v3 = ((z)object0).oldScrollY();
                            return this.e == v3;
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
        return ((((this.a.hashCode() ^ 1000003) * 1000003 ^ this.b) * 1000003 ^ this.c) * 1000003 ^ this.d) * 1000003 ^ this.e;
    }

    @Override  // y6.z
    public int oldScrollX() {
        return this.d;
    }

    @Override  // y6.z
    public int oldScrollY() {
        return this.e;
    }

    @Override  // y6.z
    public int scrollX() {
        return this.b;
    }

    @Override  // y6.z
    public int scrollY() {
        return this.c;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ViewScrollChangeEvent{view=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", scrollX=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", scrollY=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", oldScrollX=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", oldScrollY=");
        return e.l(this.e, "}", stringBuilder0);
    }

    @Override  // y6.z
    public View view() {
        return this.a;
    }
}

