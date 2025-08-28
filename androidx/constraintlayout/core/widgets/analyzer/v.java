package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour;
import n0.d;

public abstract class v implements f {
    public n0.f a;
    public p b;
    public ConstraintWidget.DimensionBehaviour c;
    public final i d;
    public boolean e;
    public h end;
    public WidgetRun.RunType f;
    public int matchConstraintsType;
    public int orientation;
    public h start;

    public v(n0.f f0) {
        super();
        this.d = new i(this);
        this.orientation = 0;
        this.e = false;
        this.start = new h(this);
        this.end = new h(this);
        this.f = WidgetRun.RunType.NONE;
        this.a = f0;
    }

    public static void a(h h0, h h1, int v) {
        h0.g.add(h1);
        h0.c = v;
        h1.f.add(h0);
    }

    public abstract void applyToWidget();

    public final void b(h h0, h h1, int v, i i0) {
        h0.g.add(h1);
        h0.g.add(this.d);
        h0.d = v;
        h0.e = i0;
        h1.f.add(h0);
        i0.f.add(h0);
    }

    public abstract void c();

    public abstract void d();

    public final int e(int v, int v1) {
        int v3;
        if(v1 == 0) {
            int v2 = this.a.mMatchConstraintMaxWidth;
            v3 = v2 <= 0 ? Math.max(this.a.mMatchConstraintMinWidth, v) : Math.min(v2, v);
            return v3 == v ? v : v3;
        }
        int v4 = this.a.mMatchConstraintMaxHeight;
        v3 = v4 <= 0 ? Math.max(this.a.mMatchConstraintMinHeight, v) : Math.min(v4, v);
        return v3 == v ? v : v3;
    }

    public static h f(d d0) {
        d d1 = d0.mTarget;
        if(d1 == null) {
            return null;
        }
        n0.f f0 = d1.mOwner;
        switch(u.a[d1.mType.ordinal()]) {
            case 1: {
                return f0.mHorizontalRun.start;
            }
            case 2: {
                return f0.mHorizontalRun.end;
            }
            case 3: {
                return f0.mVerticalRun.start;
            }
            case 4: {
                return f0.mVerticalRun.baseline;
            }
            case 5: {
                return f0.mVerticalRun.end;
            }
            default: {
                return null;
            }
        }
    }

    public static h g(d d0, int v) {
        d d1 = d0.mTarget;
        if(d1 == null) {
            return null;
        }
        n0.f f0 = d1.mOwner;
        o o0 = v == 0 ? f0.mHorizontalRun : f0.mVerticalRun;
        switch(u.a[d1.mType.ordinal()]) {
            case 1: 
            case 3: {
                return o0.start;
            }
            case 2: 
            case 5: {
                return o0.end;
            }
            default: {
                return null;
            }
        }
    }

    // 去混淆评级： 低(20)
    public long getWrapDimension() {
        return this.d.resolved ? ((long)this.d.value) : 0L;
    }

    public abstract boolean h();

    public final void i(d d0, d d1, int v) {
        h h0 = v.f(d0);
        h h1 = v.f(d1);
        if(h0.resolved && h1.resolved) {
            int v1 = d0.getMargin() + h0.value;
            int v2 = h1.value - d1.getMargin();
            int v3 = v2 - v1;
            i i0 = this.d;
            if(!i0.resolved) {
                ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if(this.c == constraintWidget$DimensionBehaviour0) {
                    switch(this.matchConstraintsType) {
                        case 0: {
                            i0.resolve(this.e(v3, v));
                            break;
                        }
                        case 1: {
                            i0.resolve(Math.min(this.e(i0.wrapValue, v), v3));
                            break;
                        }
                        case 2: {
                            n0.f f0 = this.a.getParent();
                            if(f0 != null) {
                                o o0 = v == 0 ? f0.mHorizontalRun : f0.mVerticalRun;
                                i i1 = o0.d;
                                if(i1.resolved) {
                                    i0.resolve(this.e(((int)(((float)i1.value) * (v == 0 ? this.a.mMatchConstraintPercentWidth : this.a.mMatchConstraintPercentHeight) + 0.5f)), v));
                                }
                            }
                            break;
                        }
                        case 3: {
                            n0.f f1 = this.a;
                            o o1 = f1.mHorizontalRun;
                            if(o1.c != constraintWidget$DimensionBehaviour0 || o1.matchConstraintsType != 3 || (f1.mVerticalRun.c != constraintWidget$DimensionBehaviour0 || f1.mVerticalRun.matchConstraintsType != 3)) {
                                if(v == 0) {
                                    o1 = f1.mVerticalRun;
                                }
                                if(o1.d.resolved) {
                                    float f2 = f1.getDimensionRatio();
                                    i0.resolve((v == 1 ? ((int)(((float)o1.d.value) / f2 + 0.5f)) : ((int)(f2 * ((float)o1.d.value) + 0.5f))));
                                }
                            }
                        }
                    }
                }
            }
            if(!i0.resolved) {
                return;
            }
            if(i0.value == v3) {
                this.start.resolve(v1);
                this.end.resolve(v2);
                return;
            }
            float f3 = v == 0 ? this.a.getHorizontalBiasPercent() : this.a.getVerticalBiasPercent();
            if(h0 == h1) {
                v1 = h0.value;
                v2 = h1.value;
                f3 = 0.5f;
            }
            this.start.resolve(((int)(((float)(v2 - v1 - i0.value)) * f3 + (((float)v1) + 0.5f))));
            this.end.resolve(this.start.value + i0.value);
        }
    }

    public boolean isCenterConnection() {
        int v = this.start.g.size();
        int v2 = 0;
        for(int v1 = 0; v1 < v; ++v1) {
            if(((h)this.start.g.get(v1)).a != this) {
                ++v2;
            }
        }
        int v3 = this.end.g.size();
        for(int v4 = 0; v4 < v3; ++v4) {
            if(((h)this.end.g.get(v4)).a != this) {
                ++v2;
            }
        }
        return v2 >= 2;
    }

    public boolean isDimensionResolved() {
        return this.d.resolved;
    }

    public boolean isResolved() {
        return this.e;
    }

    @Override  // androidx.constraintlayout.core.widgets.analyzer.f
    public void update(f f0) {
    }

    public long wrapSize(int v) {
        i i0 = this.d;
        if(i0.resolved) {
            long v1 = (long)i0.value;
            if(this.isCenterConnection()) {
                return v1 + ((long)(this.start.c - this.end.c));
            }
            return v == 0 ? v1 + ((long)this.start.c) : v1 - ((long)this.end.c);
        }
        return 0L;
    }
}

