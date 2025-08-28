package com.google.common.collect;

import com.google.common.base.c0;
import com.google.common.base.j0;
import java.util.Comparator;
import java.util.Objects;

public final class q7 {
    public final Object a;
    public int b;
    public int c;
    public long d;
    public int e;
    public q7 f;
    public q7 g;
    public q7 h;
    public q7 i;

    public q7() {
        super();
        this.a = null;
        this.b = 1;
    }

    public q7(Object object0, int v) {
        super();
        j0.checkArgument(v > 0);
        this.a = object0;
        this.b = v;
        this.d = (long)v;
        this.c = 1;
        this.e = 1;
        this.f = null;
        this.g = null;
    }

    public final q7 a(Comparator comparator0, Object object0, int v, int[] arr_v) {
        int v1 = comparator0.compare(object0, this.a);
        boolean z = true;
        if(v1 < 0) {
            q7 q70 = this.f;
            if(q70 == null) {
                arr_v[0] = 0;
                this.b(v, object0);
                return this;
            }
            int v2 = q70.e;
            q7 q71 = q70.a(comparator0, object0, v, arr_v);
            this.f = q71;
            if(arr_v[0] == 0) {
                ++this.c;
            }
            this.d += (long)v;
            return q71.e == v2 ? this : this.h();
        }
        if(v1 > 0) {
            q7 q72 = this.g;
            if(q72 == null) {
                arr_v[0] = 0;
                this.c(v, object0);
                return this;
            }
            int v3 = q72.e;
            q7 q73 = q72.a(comparator0, object0, v, arr_v);
            this.g = q73;
            if(arr_v[0] == 0) {
                ++this.c;
            }
            this.d += (long)v;
            return q73.e == v3 ? this : this.h();
        }
        int v4 = this.b;
        arr_v[0] = v4;
        if(((long)v4) + ((long)v) > 0x7FFFFFFFL) {
            z = false;
        }
        j0.checkArgument(z);
        this.b += v;
        this.d += (long)v;
        return this;
    }

    public final void b(int v, Object object0) {
        this.f = new q7(object0, v);
        q7 q70 = this.h;
        Objects.requireNonNull(q70);
        TreeMultiset.successor(q70, this.f, this);
        this.e = Math.max(2, this.e);
        ++this.c;
        this.d += (long)v;
    }

    public final void c(int v, Object object0) {
        q7 q70 = new q7(object0, v);
        this.g = q70;
        q7 q71 = this.i;
        Objects.requireNonNull(q71);
        TreeMultiset.successor(this, q70, q71);
        this.e = Math.max(2, this.e);
        ++this.c;
        this.d += (long)v;
    }

    public final q7 d(Comparator comparator0, Object object0) {
        int v = comparator0.compare(object0, this.a);
        if(v < 0) {
            return this.f == null ? this : ((q7)c0.firstNonNull(this.f.d(comparator0, object0), this));
        }
        if(v == 0) {
            return this;
        }
        return this.g == null ? null : this.g.d(comparator0, object0);
    }

    public final int e(Comparator comparator0, Object object0) {
        int v = comparator0.compare(object0, this.a);
        if(v < 0) {
            return this.f == null ? 0 : this.f.e(comparator0, object0);
        }
        if(v > 0) {
            return this.g == null ? 0 : this.g.e(comparator0, object0);
        }
        return this.b;
    }

    public final q7 f() {
        int v = this.b;
        this.b = 0;
        q7 q70 = this.h;
        Objects.requireNonNull(q70);
        q7 q71 = this.i;
        Objects.requireNonNull(q71);
        TreeMultiset.successor(q70, q71);
        q7 q72 = this.f;
        if(q72 == null) {
            return this.g;
        }
        q7 q73 = this.g;
        if(q73 == null) {
            return q72;
        }
        if(q72.e >= q73.e) {
            q7 q74 = this.h;
            Objects.requireNonNull(q74);
            q74.f = this.f.l(q74);
            q74.g = this.g;
            q74.c = this.c - 1;
            q74.d = this.d - ((long)v);
            return q74.h();
        }
        q7 q75 = this.i;
        Objects.requireNonNull(q75);
        q75.g = this.g.m(q75);
        q75.f = this.f;
        q75.c = this.c - 1;
        q75.d = this.d - ((long)v);
        return q75.h();
    }

    public final q7 g(Comparator comparator0, Object object0) {
        int v = comparator0.compare(object0, this.a);
        if(v > 0) {
            return this.g == null ? this : ((q7)c0.firstNonNull(this.g.g(comparator0, object0), this));
        }
        if(v == 0) {
            return this;
        }
        return this.f == null ? null : this.f.g(comparator0, object0);
    }

    public final q7 h() {
        q7 q70 = this.f;
        int v = 0;
        q7 q71 = this.g;
        switch((q70 == null ? 0 : q70.e) - (q71 == null ? 0 : q71.e)) {
            case -2: {
                Objects.requireNonNull(q71);
                q7 q72 = this.g;
                int v1 = q72.f == null ? 0 : q72.f.e;
                q7 q73 = q72.g;
                if(q73 != null) {
                    v = q73.e;
                }
                if(v1 - v > 0) {
                    this.g = q72.o();
                }
                return this.n();
            }
            case 2: {
                Objects.requireNonNull(q70);
                q7 q74 = this.f;
                int v2 = q74.f == null ? 0 : q74.f.e;
                q7 q75 = q74.g;
                if(q75 != null) {
                    v = q75.e;
                }
                if(v2 - v < 0) {
                    this.f = q74.n();
                }
                return this.o();
            }
            default: {
                this.j();
                return this;
            }
        }
    }

    public final void i() {
        int v = TreeMultiset.distinctElements(this.f);
        this.c = TreeMultiset.distinctElements(this.g) + (v + 1);
        long v1 = (long)this.b;
        long v2 = 0L;
        long v3 = this.f == null ? 0L : this.f.d;
        q7 q70 = this.g;
        if(q70 != null) {
            v2 = q70.d;
        }
        this.d = v2 + (v3 + v1);
        this.j();
    }

    public final void j() {
        int v = 0;
        int v1 = this.f == null ? 0 : this.f.e;
        q7 q70 = this.g;
        if(q70 != null) {
            v = q70.e;
        }
        this.e = Math.max(v1, v) + 1;
    }

    public final q7 k(Comparator comparator0, Object object0, int v, int[] arr_v) {
        int v1 = comparator0.compare(object0, this.a);
        if(v1 < 0) {
            q7 q70 = this.f;
            if(q70 == null) {
                arr_v[0] = 0;
                return this;
            }
            this.f = q70.k(comparator0, object0, v, arr_v);
            int v2 = arr_v[0];
            if(v2 > 0) {
                if(v >= v2) {
                    --this.c;
                    this.d -= (long)v2;
                    return v2 == 0 ? this : this.h();
                }
                this.d -= (long)v;
            }
            return v2 == 0 ? this : this.h();
        }
        if(v1 > 0) {
            q7 q71 = this.g;
            if(q71 == null) {
                arr_v[0] = 0;
                return this;
            }
            this.g = q71.k(comparator0, object0, v, arr_v);
            int v3 = arr_v[0];
            if(v3 > 0) {
                if(v >= v3) {
                    --this.c;
                    this.d -= (long)v3;
                    return this.h();
                }
                this.d -= (long)v;
            }
            return this.h();
        }
        int v4 = this.b;
        arr_v[0] = v4;
        if(v >= v4) {
            return this.f();
        }
        this.b = v4 - v;
        this.d -= (long)v;
        return this;
    }

    public final q7 l(q7 q70) {
        q7 q71 = this.g;
        if(q71 == null) {
            return this.f;
        }
        this.g = q71.l(q70);
        --this.c;
        this.d -= (long)q70.b;
        return this.h();
    }

    public final q7 m(q7 q70) {
        q7 q71 = this.f;
        if(q71 == null) {
            return this.g;
        }
        this.f = q71.m(q70);
        --this.c;
        this.d -= (long)q70.b;
        return this.h();
    }

    public final q7 n() {
        j0.checkState(this.g != null);
        q7 q70 = this.g;
        this.g = q70.f;
        q70.f = this;
        q70.d = this.d;
        q70.c = this.c;
        this.i();
        q70.j();
        return q70;
    }

    public final q7 o() {
        j0.checkState(this.f != null);
        q7 q70 = this.f;
        this.f = q70.g;
        q70.g = this;
        q70.d = this.d;
        q70.c = this.c;
        this.i();
        q70.j();
        return q70;
    }

    public final q7 p(Comparator comparator0, Object object0, int v, int v1, int[] arr_v) {
        int v2 = comparator0.compare(object0, this.a);
        if(v2 < 0) {
            q7 q70 = this.f;
            if(q70 == null) {
                arr_v[0] = 0;
                if(v == 0 && v1 > 0) {
                    this.b(v1, object0);
                }
                return this;
            }
            this.f = q70.p(comparator0, object0, v, v1, arr_v);
            int v3 = arr_v[0];
            if(v3 == v) {
                if(v1 == 0 && v3 != 0) {
                    --this.c;
                }
                else if(v1 > 0 && v3 == 0) {
                    ++this.c;
                }
                this.d += (long)(v1 - v3);
            }
            return this.h();
        }
        if(v2 > 0) {
            q7 q71 = this.g;
            if(q71 == null) {
                arr_v[0] = 0;
                if(v == 0 && v1 > 0) {
                    this.c(v1, object0);
                }
                return this;
            }
            this.g = q71.p(comparator0, object0, v, v1, arr_v);
            int v4 = arr_v[0];
            if(v4 == v) {
                if(v1 == 0 && v4 != 0) {
                    --this.c;
                }
                else if(v1 > 0 && v4 == 0) {
                    ++this.c;
                }
                this.d += (long)(v1 - v4);
            }
            return this.h();
        }
        int v5 = this.b;
        arr_v[0] = v5;
        if(v == v5) {
            if(v1 == 0) {
                return this.f();
            }
            this.d += (long)(v1 - v5);
            this.b = v1;
        }
        return this;
    }

    public final q7 q(Comparator comparator0, Object object0, int v, int[] arr_v) {
        int v1 = comparator0.compare(object0, this.a);
        if(v1 < 0) {
            q7 q70 = this.f;
            if(q70 == null) {
                arr_v[0] = 0;
                if(v > 0) {
                    this.b(v, object0);
                }
                return this;
            }
            this.f = q70.q(comparator0, object0, v, arr_v);
            if(v == 0 && arr_v[0] != 0) {
                --this.c;
            }
            else if(v > 0 && arr_v[0] == 0) {
                ++this.c;
            }
            this.d += (long)(v - arr_v[0]);
            return this.h();
        }
        if(v1 > 0) {
            q7 q71 = this.g;
            if(q71 == null) {
                arr_v[0] = 0;
                if(v > 0) {
                    this.c(v, object0);
                }
                return this;
            }
            this.g = q71.q(comparator0, object0, v, arr_v);
            if(v == 0 && arr_v[0] != 0) {
                --this.c;
            }
            else if(v > 0 && arr_v[0] == 0) {
                ++this.c;
            }
            this.d += (long)(v - arr_v[0]);
            return this.h();
        }
        int v2 = this.b;
        arr_v[0] = v2;
        if(v == 0) {
            return this.f();
        }
        this.d += (long)(v - v2);
        this.b = v;
        return this;
    }

    @Override
    public String toString() {
        return y5.immutableEntry(this.a, this.b).toString();
    }
}

