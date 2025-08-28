package androidx.constraintlayout.core.widgets.analyzer;

import java.util.ArrayList;
import n0.g;

public final class p {
    public static final int BASELINE = 2;
    public static final int END = 1;
    public static final int START;
    public v a;
    public ArrayList b;
    public boolean dual;
    public static int index;
    public int position;

    public static void a(v v0, int v1) {
        if(!v0.a.isTerminalWidget[v1]) {
            return;
        }
        for(Object object0: v0.start.f) {
            f f0 = (f)object0;
            if(f0 instanceof h) {
                v v2 = ((h)f0).a;
                if(v2 != v0 && ((h)f0) == v2.start) {
                    if(v0 instanceof e) {
                        for(Object object1: ((e)v0).g) {
                            p.a(((v)object1), v1);
                        }
                    }
                    else if(!(v0 instanceof m)) {
                        v0.a.isTerminalWidget[v1] = false;
                    }
                    p.a(((h)f0).a, v1);
                }
            }
        }
        for(Object object2: v0.end.f) {
            f f1 = (f)object2;
            if(f1 instanceof h) {
                v v3 = ((h)f1).a;
                if(v3 != v0 && ((h)f1) == v3.start) {
                    if(v0 instanceof e) {
                        for(Object object3: ((e)v0).g) {
                            p.a(((v)object3), v1);
                        }
                    }
                    else if(!(v0 instanceof m)) {
                        v0.a.isTerminalWidget[v1] = false;
                    }
                    p.a(((h)f1).a, v1);
                }
            }
        }
    }

    public void add(v v0) {
        this.b.add(v0);
    }

    public static long b(h h0, long v) {
        v v1 = h0.a;
        if(v1 instanceof m) {
            return v;
        }
        ArrayList arrayList0 = h0.f;
        int v2 = arrayList0.size();
        long v4 = v;
        for(int v3 = 0; v3 < v2; ++v3) {
            f f0 = (f)arrayList0.get(v3);
            if(f0 instanceof h && ((h)f0).a != v1) {
                v4 = Math.min(v4, p.b(((h)f0), ((long)((h)f0).c) + v));
            }
        }
        if(h0 == v1.end) {
            long v5 = v - v1.getWrapDimension();
            return Math.min(Math.min(v4, p.b(v1.start, v5)), v5 - ((long)v1.start.c));
        }
        return v4;
    }

    public static long c(h h0, long v) {
        v v1 = h0.a;
        if(v1 instanceof m) {
            return v;
        }
        ArrayList arrayList0 = h0.f;
        int v2 = arrayList0.size();
        long v4 = v;
        for(int v3 = 0; v3 < v2; ++v3) {
            f f0 = (f)arrayList0.get(v3);
            if(f0 instanceof h && ((h)f0).a != v1) {
                v4 = Math.max(v4, p.c(((h)f0), ((long)((h)f0).c) + v));
            }
        }
        if(h0 == v1.start) {
            long v5 = v + v1.getWrapDimension();
            return Math.max(Math.max(v4, p.c(v1.end, v5)), v5 - ((long)v1.end.c));
        }
        return v4;
    }

    public long computeWrapSize(g g0, int v) {
        v v1 = this.a;
        long v2 = 0L;
        if(v1 instanceof e) {
            if(((e)v1).orientation != v) {
                return 0L;
            }
        }
        else if(v == 0) {
            if(!(v1 instanceof o)) {
                return 0L;
            }
        }
        else if(!(v1 instanceof r)) {
            return 0L;
        }
        o o0 = v == 0 ? g0.mHorizontalRun : g0.mVerticalRun;
        h h0 = o0.start;
        o o1 = v == 0 ? g0.mHorizontalRun : g0.mVerticalRun;
        h h1 = o1.end;
        boolean z = v1.start.g.contains(h0);
        boolean z1 = v1.end.g.contains(h1);
        long v3 = v1.getWrapDimension();
        if(z && z1) {
            long v4 = p.c(v1.start, 0L);
            long v5 = p.b(v1.end, 0L);
            long v6 = v4 - v3;
            int v7 = v1.end.c;
            if(v6 >= ((long)(-v7))) {
                v6 += (long)v7;
            }
            long v8 = (long)v1.start.c;
            long v9 = -v5 - v3 - v8;
            float f = v1.a.getBiasPercent(v);
            if(Float.compare(f, 0.0f) > 0) {
                v2 = (long)(((float)v6) / (1.0f - f) + ((float)(v9 < v8 ? -v5 - v3 - v8 : v9 - v8)) / f);
            }
            return ((long)v1.start.c) + (((long)(((float)v2) * f + 0.5f)) + v3 + ((long)((1.0f - f) * ((float)v2) + 0.5f))) - ((long)v1.end.c);
        }
        if(z) {
            return Math.max(p.c(v1.start, ((long)v1.start.c)), ((long)v1.start.c) + v3);
        }
        if(z1) {
            return Math.max(-p.b(v1.end, ((long)v1.end.c)), ((long)(-v1.end.c)) + v3);
        }
        long v10 = (long)v1.start.c;
        return v1.getWrapDimension() + v10 - ((long)v1.end.c);
    }

    public void defineTerminalWidgets(boolean z, boolean z1) {
        v v0 = this.a;
        if(z && v0 instanceof o) {
            p.a(v0, 0);
        }
        if(z1 && v0 instanceof r) {
            p.a(v0, 1);
        }
    }
}

