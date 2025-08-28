package b0;

public final class l {
    public final E a;
    public int b;
    public float c;

    public l(E e0) {
        super();
        this.a = e0;
        this.b = -1;
    }

    public final float a(boolean z, boolean z1, boolean z2, int v) {
        boolean z3;
        int v1 = 1;
        E e0 = this.a;
        if(z) {
            int v2 = n.getLineForOffset(e0.getLayout(), v, true);
            z3 = v != e0.getLineStart(v2) && v != e0.getLineEnd(v2) ? false : true;
        }
        else {
            z3 = false;
        }
        if(!z2) {
            v1 = z3 ? 2 : 3;
        }
        else if(z3) {
            v1 = 0;
        }
        int v3 = v * 4 + v1;
        if(this.b == v3) {
            return this.c;
        }
        float f = z2 ? e0.getPrimaryHorizontal(v, z) : e0.getSecondaryHorizontal(v, z);
        if(z1) {
            this.b = v3;
            this.c = f;
        }
        return f;
    }

    public final E getLayout() {
        return this.a;
    }

    public final float getPrimaryDownstream(int v) {
        return this.a(false, false, true, v);
    }

    public final float getPrimaryUpstream(int v) {
        return this.a(true, true, true, v);
    }

    public final float getSecondaryDownstream(int v) {
        return this.a(false, false, false, v);
    }

    public final float getSecondaryUpstream(int v) {
        return this.a(true, true, false, v);
    }
}

