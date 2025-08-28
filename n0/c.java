package n0;

import androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour;
import java.util.ArrayList;

public final class c {
    public final f a;
    public f b;
    public f c;
    public f d;
    public f e;
    public f f;
    public f g;
    public ArrayList h;
    public int i;
    public int j;
    public float k;
    public final int l;
    public final boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;

    public c(f f0, int v, boolean z) {
        super();
        this.k = 0.0f;
        this.a = f0;
        this.l = v;
        this.m = z;
    }

    public void define() {
        if(!this.q) {
            int v = this.l;
            f f0 = this.a;
            boolean z = false;
            f f1 = f0;
            f f2 = f1;
            boolean z1 = false;
            while(!z1) {
                ++this.i;
                f f3 = null;
                f1.Q[v] = null;
                f1.P[v] = null;
                if(f1.getVisibility() != 8) {
                    ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if(f1.getDimensionBehaviour(v) != constraintWidget$DimensionBehaviour0) {
                        f1.getLength(v);
                    }
                    f1.mListAnchors[v * 2].getMargin();
                    int v1 = v * 2 + 1;
                    f1.mListAnchors[v1].getMargin();
                    f1.mListAnchors[v * 2].getMargin();
                    f1.mListAnchors[v1].getMargin();
                    if(this.b == null) {
                        this.b = f1;
                    }
                    this.d = f1;
                    if(f1.mListDimensionBehaviors[v] == constraintWidget$DimensionBehaviour0) {
                        int v2 = f1.mResolvedMatchConstraintDefault[v];
                        if(v2 == 0 || v2 == 3 || v2 == 2) {
                            ++this.j;
                            float f4 = f1.mWeight[v];
                            if(f4 > 0.0f) {
                                this.k += f4;
                            }
                            if(f1.getVisibility() != 8 && f1.mListDimensionBehaviors[v] == constraintWidget$DimensionBehaviour0) {
                                switch(f1.mResolvedMatchConstraintDefault[v]) {
                                    case 0: 
                                    case 3: {
                                        if(f4 < 0.0f) {
                                            this.n = true;
                                        }
                                        else {
                                            this.o = true;
                                        }
                                        if(this.h == null) {
                                            this.h = new ArrayList();
                                        }
                                        this.h.add(f1);
                                    }
                                }
                            }
                            if(this.f == null) {
                                this.f = f1;
                            }
                            f f5 = this.g;
                            if(f5 != null) {
                                f5.P[v] = f1;
                            }
                            this.g = f1;
                        }
                    }
                }
                if(f2 != f1) {
                    f2.Q[v] = f1;
                }
                d d0 = f1.mListAnchors[v * 2 + 1].mTarget;
                if(d0 != null) {
                    f f6 = d0.mOwner;
                    d d1 = f6.mListAnchors[v * 2].mTarget;
                    if(d1 != null && d1.mOwner == f1) {
                        f3 = f6;
                    }
                }
                if(f3 == null) {
                    z1 = true;
                    f3 = f1;
                }
                f2 = f1;
                f1 = f3;
            }
            f f7 = this.b;
            if(f7 != null) {
                f7.mListAnchors[v * 2].getMargin();
            }
            f f8 = this.d;
            if(f8 != null) {
                f8.mListAnchors[v * 2 + 1].getMargin();
            }
            this.c = f1;
            this.e = v != 0 || !this.m ? f0 : f1;
            if(this.o && this.n) {
                z = true;
            }
            this.p = z;
        }
        this.q = true;
    }

    public f getFirst() {
        return this.a;
    }

    public f getFirstMatchConstraintWidget() {
        return this.f;
    }

    public f getFirstVisibleWidget() {
        return this.b;
    }

    public f getHead() {
        return this.e;
    }

    public f getLast() {
        return this.c;
    }

    public f getLastMatchConstraintWidget() {
        return this.g;
    }

    public f getLastVisibleWidget() {
        return this.d;
    }

    public float getTotalWeight() {
        return this.k;
    }
}

