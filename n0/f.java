package n0;

import androidx.compose.animation.j0;
import androidx.constraintlayout.core.state.g;
import androidx.constraintlayout.core.widgets.ConstraintAnchor.Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour;
import androidx.constraintlayout.core.widgets.analyzer.e;
import androidx.constraintlayout.core.widgets.analyzer.o;
import androidx.constraintlayout.core.widgets.analyzer.r;
import androidx.constraintlayout.core.widgets.analyzer.v;
import com.google.common.base.z;
import j0.h;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class f {
    public int A;
    public static final int ANCHOR_BASELINE = 4;
    public static final int ANCHOR_BOTTOM = 3;
    public static final int ANCHOR_LEFT = 0;
    public static final int ANCHOR_RIGHT = 1;
    public static final int ANCHOR_TOP = 2;
    public int B;
    public static final int BOTH = 2;
    public int C;
    public static final int CHAIN_PACKED = 2;
    public static final int CHAIN_SPREAD = 0;
    public static final int CHAIN_SPREAD_INSIDE = 1;
    public int D;
    public static float DEFAULT_BIAS = 0.5f;
    public int E;
    public float F;
    public float G;
    public static final int GONE = 8;
    public Object H;
    public static final int HORIZONTAL = 0;
    public int I;
    public static final int INVISIBLE = 4;
    public int J;
    public boolean K;
    public String L;
    public String M;
    public static final int MATCH_CONSTRAINT_PERCENT = 2;
    public static final int MATCH_CONSTRAINT_RATIO = 3;
    public static final int MATCH_CONSTRAINT_RATIO_RESOLVED = 4;
    public static final int MATCH_CONSTRAINT_SPREAD = 0;
    public static final int MATCH_CONSTRAINT_WRAP = 1;
    public int N;
    public int O;
    public final f[] P;
    public final f[] Q;
    public f R;
    public f S;
    public static final int UNKNOWN = -1;
    public static final int VERTICAL = 1;
    public static final int VISIBLE = 0;
    public static final int WRAP_BEHAVIOR_HORIZONTAL_ONLY = 1;
    public static final int WRAP_BEHAVIOR_INCLUDED = 0;
    public static final int WRAP_BEHAVIOR_SKIPPED = 3;
    public static final int WRAP_BEHAVIOR_VERTICAL_ONLY = 2;
    public boolean a;
    public final boolean b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public g frame;
    public boolean g;
    public boolean h;
    public e horizontalChainRun;
    public int horizontalGroup;
    public int i;
    public boolean[] isTerminalWidget;
    public int j;
    public float k;
    public int[] l;
    public boolean m;
    public d mBaseline;
    public d mBottom;
    public d mCenter;
    public float mCircleConstraintAngle;
    public float mDimensionRatio;
    public int mHorizontalResolution;
    public o mHorizontalRun;
    public boolean mIsHeightWrapContent;
    public boolean mIsWidthWrapContent;
    public d mLeft;
    public d[] mListAnchors;
    public ConstraintWidget.DimensionBehaviour[] mListDimensionBehaviors;
    public int mMatchConstraintDefaultHeight;
    public int mMatchConstraintDefaultWidth;
    public int mMatchConstraintMaxHeight;
    public int mMatchConstraintMaxWidth;
    public int mMatchConstraintMinHeight;
    public int mMatchConstraintMinWidth;
    public float mMatchConstraintPercentHeight;
    public float mMatchConstraintPercentWidth;
    public f mParent;
    public int[] mResolvedMatchConstraintDefault;
    public d mRight;
    public d mTop;
    public int mVerticalResolution;
    public r mVerticalRun;
    public float[] mWeight;
    public boolean measured;
    public boolean n;
    public boolean o;
    public int p;
    public int q;
    public final d r;
    public v[] run;
    public final d s;
    public String stringId;
    public final ArrayList t;
    public final boolean[] u;
    public int v;
    public e verticalChainRun;
    public int verticalGroup;
    public int w;
    public int x;
    public int y;
    public int z;

    public f() {
        super();
        this.measured = false;
        this.run = new v[2];
        this.mHorizontalRun = null;
        this.mVerticalRun = null;
        this.isTerminalWidget = new boolean[]{true, true};
        this.a = true;
        this.b = true;
        this.c = -1;
        this.d = -1;
        this.frame = new g(this);
        this.e = false;
        this.f = false;
        this.g = false;
        this.h = false;
        this.mHorizontalResolution = -1;
        this.mVerticalResolution = -1;
        this.i = 0;
        this.mMatchConstraintDefaultWidth = 0;
        this.mMatchConstraintDefaultHeight = 0;
        this.mResolvedMatchConstraintDefault = new int[2];
        this.mMatchConstraintMinWidth = 0;
        this.mMatchConstraintMaxWidth = 0;
        this.mMatchConstraintPercentWidth = 1.0f;
        this.mMatchConstraintMinHeight = 0;
        this.mMatchConstraintMaxHeight = 0;
        this.mMatchConstraintPercentHeight = 1.0f;
        this.j = -1;
        this.k = 1.0f;
        this.l = new int[]{0x7FFFFFFF, 0x7FFFFFFF};
        this.mCircleConstraintAngle = NaNf;
        this.m = false;
        this.o = false;
        this.p = 0;
        this.q = 0;
        this.mLeft = new d(this, ConstraintAnchor.Type.LEFT);
        this.mTop = new d(this, ConstraintAnchor.Type.TOP);
        this.mRight = new d(this, ConstraintAnchor.Type.RIGHT);
        this.mBottom = new d(this, ConstraintAnchor.Type.BOTTOM);
        this.mBaseline = new d(this, ConstraintAnchor.Type.BASELINE);
        this.r = new d(this, ConstraintAnchor.Type.CENTER_X);
        this.s = new d(this, ConstraintAnchor.Type.CENTER_Y);
        d d0 = new d(this, ConstraintAnchor.Type.CENTER);
        this.mCenter = d0;
        this.mListAnchors = new d[]{this.mLeft, this.mRight, this.mTop, this.mBottom, this.mBaseline, d0};
        this.t = new ArrayList();
        this.u = new boolean[2];
        this.mListDimensionBehaviors = new ConstraintWidget.DimensionBehaviour[]{ConstraintWidget.DimensionBehaviour.FIXED, ConstraintWidget.DimensionBehaviour.FIXED};
        this.mParent = null;
        this.v = 0;
        this.w = 0;
        this.mDimensionRatio = 0.0f;
        this.x = -1;
        this.y = 0;
        this.z = 0;
        this.A = 0;
        this.B = 0;
        this.C = 0;
        this.F = f.DEFAULT_BIAS;
        this.G = f.DEFAULT_BIAS;
        this.I = 0;
        this.J = 0;
        this.K = false;
        this.L = null;
        this.M = null;
        this.N = 0;
        this.O = 0;
        this.mWeight = new float[]{-1.0f, -1.0f};
        this.P = new f[]{0, 0};
        this.Q = new f[]{0, 0};
        this.R = null;
        this.S = null;
        this.horizontalGroup = -1;
        this.verticalGroup = -1;
        this.a();
    }

    public f(int v, int v1) {
        this(0, 0, v, v1);
    }

    public f(int v, int v1, int v2, int v3) {
        super();
        this.measured = false;
        this.run = new v[2];
        this.mHorizontalRun = null;
        this.mVerticalRun = null;
        this.isTerminalWidget = new boolean[]{true, true};
        this.a = true;
        this.b = true;
        this.c = -1;
        this.d = -1;
        this.frame = new g(this);
        this.e = false;
        this.f = false;
        this.g = false;
        this.h = false;
        this.mHorizontalResolution = -1;
        this.mVerticalResolution = -1;
        this.i = 0;
        this.mMatchConstraintDefaultWidth = 0;
        this.mMatchConstraintDefaultHeight = 0;
        this.mResolvedMatchConstraintDefault = new int[2];
        this.mMatchConstraintMinWidth = 0;
        this.mMatchConstraintMaxWidth = 0;
        this.mMatchConstraintPercentWidth = 1.0f;
        this.mMatchConstraintMinHeight = 0;
        this.mMatchConstraintMaxHeight = 0;
        this.mMatchConstraintPercentHeight = 1.0f;
        this.j = -1;
        this.k = 1.0f;
        this.l = new int[]{0x7FFFFFFF, 0x7FFFFFFF};
        this.mCircleConstraintAngle = NaNf;
        this.m = false;
        this.o = false;
        this.p = 0;
        this.q = 0;
        this.mLeft = new d(this, ConstraintAnchor.Type.LEFT);
        this.mTop = new d(this, ConstraintAnchor.Type.TOP);
        this.mRight = new d(this, ConstraintAnchor.Type.RIGHT);
        this.mBottom = new d(this, ConstraintAnchor.Type.BOTTOM);
        this.mBaseline = new d(this, ConstraintAnchor.Type.BASELINE);
        this.r = new d(this, ConstraintAnchor.Type.CENTER_X);
        this.s = new d(this, ConstraintAnchor.Type.CENTER_Y);
        d d0 = new d(this, ConstraintAnchor.Type.CENTER);
        this.mCenter = d0;
        this.mListAnchors = new d[]{this.mLeft, this.mRight, this.mTop, this.mBottom, this.mBaseline, d0};
        this.t = new ArrayList();
        this.u = new boolean[2];
        this.mListDimensionBehaviors = new ConstraintWidget.DimensionBehaviour[]{ConstraintWidget.DimensionBehaviour.FIXED, ConstraintWidget.DimensionBehaviour.FIXED};
        this.mParent = null;
        this.mDimensionRatio = 0.0f;
        this.x = -1;
        this.A = 0;
        this.B = 0;
        this.C = 0;
        this.F = f.DEFAULT_BIAS;
        this.G = f.DEFAULT_BIAS;
        this.I = 0;
        this.J = 0;
        this.K = false;
        this.L = null;
        this.M = null;
        this.N = 0;
        this.O = 0;
        this.mWeight = new float[]{-1.0f, -1.0f};
        this.P = new f[]{0, 0};
        this.Q = new f[]{0, 0};
        this.R = null;
        this.S = null;
        this.horizontalGroup = -1;
        this.verticalGroup = -1;
        this.y = v;
        this.z = v1;
        this.v = v2;
        this.w = v3;
        this.a();
    }

    public f(String s) {
        super();
        this.measured = false;
        this.run = new v[2];
        this.mHorizontalRun = null;
        this.mVerticalRun = null;
        this.isTerminalWidget = new boolean[]{true, true};
        this.a = true;
        this.b = true;
        this.c = -1;
        this.d = -1;
        this.frame = new g(this);
        this.e = false;
        this.f = false;
        this.g = false;
        this.h = false;
        this.mHorizontalResolution = -1;
        this.mVerticalResolution = -1;
        this.i = 0;
        this.mMatchConstraintDefaultWidth = 0;
        this.mMatchConstraintDefaultHeight = 0;
        this.mResolvedMatchConstraintDefault = new int[2];
        this.mMatchConstraintMinWidth = 0;
        this.mMatchConstraintMaxWidth = 0;
        this.mMatchConstraintPercentWidth = 1.0f;
        this.mMatchConstraintMinHeight = 0;
        this.mMatchConstraintMaxHeight = 0;
        this.mMatchConstraintPercentHeight = 1.0f;
        this.j = -1;
        this.k = 1.0f;
        this.l = new int[]{0x7FFFFFFF, 0x7FFFFFFF};
        this.mCircleConstraintAngle = NaNf;
        this.m = false;
        this.o = false;
        this.p = 0;
        this.q = 0;
        this.mLeft = new d(this, ConstraintAnchor.Type.LEFT);
        this.mTop = new d(this, ConstraintAnchor.Type.TOP);
        this.mRight = new d(this, ConstraintAnchor.Type.RIGHT);
        this.mBottom = new d(this, ConstraintAnchor.Type.BOTTOM);
        this.mBaseline = new d(this, ConstraintAnchor.Type.BASELINE);
        this.r = new d(this, ConstraintAnchor.Type.CENTER_X);
        this.s = new d(this, ConstraintAnchor.Type.CENTER_Y);
        d d0 = new d(this, ConstraintAnchor.Type.CENTER);
        this.mCenter = d0;
        this.mListAnchors = new d[]{this.mLeft, this.mRight, this.mTop, this.mBottom, this.mBaseline, d0};
        this.t = new ArrayList();
        this.u = new boolean[2];
        this.mListDimensionBehaviors = new ConstraintWidget.DimensionBehaviour[]{ConstraintWidget.DimensionBehaviour.FIXED, ConstraintWidget.DimensionBehaviour.FIXED};
        this.mParent = null;
        this.v = 0;
        this.w = 0;
        this.mDimensionRatio = 0.0f;
        this.x = -1;
        this.y = 0;
        this.z = 0;
        this.A = 0;
        this.B = 0;
        this.C = 0;
        this.F = f.DEFAULT_BIAS;
        this.G = f.DEFAULT_BIAS;
        this.I = 0;
        this.J = 0;
        this.K = false;
        this.L = null;
        this.M = null;
        this.N = 0;
        this.O = 0;
        this.mWeight = new float[]{-1.0f, -1.0f};
        this.P = new f[]{0, 0};
        this.Q = new f[]{0, 0};
        this.R = null;
        this.S = null;
        this.horizontalGroup = -1;
        this.verticalGroup = -1;
        this.a();
        this.setDebugName(s);
    }

    public f(String s, int v, int v1) {
        this(v, v1);
        this.setDebugName(s);
    }

    public f(String s, int v, int v1, int v2, int v3) {
        this(v, v1, v2, v3);
        this.setDebugName(s);
    }

    public final void a() {
        this.t.add(this.mLeft);
        this.t.add(this.mTop);
        this.t.add(this.mRight);
        this.t.add(this.mBottom);
        this.t.add(this.r);
        this.t.add(this.s);
        this.t.add(this.mCenter);
        this.t.add(this.mBaseline);
    }

    public void addChildrenToSolverByDependency(n0.g g0, j0.g g1, HashSet hashSet0, int v, boolean z) {
        if(z) {
            if(!hashSet0.contains(this)) {
                return;
            }
            n.a(g0, g1, this);
            hashSet0.remove(this);
            this.addToSolver(g1, g0.optimizeFor(0x40));
        }
        if(v == 0) {
            HashSet hashSet1 = this.mLeft.getDependents();
            if(hashSet1 != null) {
                for(Object object0: hashSet1) {
                    ((d)object0).mOwner.addChildrenToSolverByDependency(g0, g1, hashSet0, 0, true);
                }
            }
            HashSet hashSet2 = this.mRight.getDependents();
            if(hashSet2 != null) {
                for(Object object1: hashSet2) {
                    ((d)object1).mOwner.addChildrenToSolverByDependency(g0, g1, hashSet0, 0, true);
                }
            }
        }
        else {
            HashSet hashSet3 = this.mTop.getDependents();
            if(hashSet3 != null) {
                for(Object object2: hashSet3) {
                    ((d)object2).mOwner.addChildrenToSolverByDependency(g0, g1, hashSet0, v, true);
                }
            }
            HashSet hashSet4 = this.mBottom.getDependents();
            if(hashSet4 != null) {
                for(Object object3: hashSet4) {
                    ((d)object3).mOwner.addChildrenToSolverByDependency(g0, g1, hashSet0, v, true);
                }
            }
            HashSet hashSet5 = this.mBaseline.getDependents();
            if(hashSet5 != null) {
                for(Object object4: hashSet5) {
                    ((d)object4).mOwner.addChildrenToSolverByDependency(g0, g1, hashSet0, v, true);
                }
            }
        }
    }

    public void addToSolver(j0.g g0, boolean z) {
        int v14;
        int v13;
        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour5;
        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour4;
        boolean z19;
        boolean z18;
        int v11;
        boolean z11;
        int v10;
        int v9;
        int v8;
        boolean[] arr_z1;
        boolean z10;
        boolean z9;
        boolean z8;
        boolean z7;
        boolean z4;
        boolean z3;
        j0.n n0 = g0.createObjectVariable(this.mLeft);
        j0.n n1 = g0.createObjectVariable(this.mRight);
        j0.n n2 = g0.createObjectVariable(this.mTop);
        j0.n n3 = g0.createObjectVariable(this.mBottom);
        j0.n n4 = g0.createObjectVariable(this.mBaseline);
        f f0 = this.mParent;
        if(f0 == null) {
            z4 = false;
            z3 = false;
        }
        else {
            ConstraintWidget.DimensionBehaviour[] arr_constraintWidget$DimensionBehaviour = f0.mListDimensionBehaviors;
            boolean z1 = arr_constraintWidget$DimensionBehaviour[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            boolean z2 = arr_constraintWidget$DimensionBehaviour[1] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            switch(this.i) {
                case 1: {
                    z4 = z1;
                    z3 = false;
                    break;
                }
                case 2: {
                    z3 = z2;
                    z4 = false;
                    break;
                }
                case 3: {
                    z4 = false;
                    z3 = false;
                    break;
                }
                default: {
                    z3 = z2;
                    z4 = z1;
                }
            }
        }
        boolean[] arr_z = this.u;
        if(this.J == 8 && !this.K && !this.hasDependencies() && !arr_z[0] && !arr_z[1]) {
            return;
        }
        boolean z5 = this.e;
        if(z5 || this.f) {
            boolean z6 = this.b;
            if(z5) {
                g0.addEquality(n0, this.y);
                g0.addEquality(n1, this.y + this.v);
                if(z4) {
                    f f1 = this.mParent;
                    if(f1 != null) {
                        if(z6) {
                            ((n0.g)f1).addHorizontalWrapMinVariable(this.mLeft);
                            ((n0.g)f1).addHorizontalWrapMaxVariable(this.mRight);
                        }
                        else {
                            g0.addGreaterThan(g0.createObjectVariable(f1.mRight), n1, 0, 5);
                        }
                    }
                }
            }
            if(this.f) {
                g0.addEquality(n2, this.z);
                g0.addEquality(n3, this.z + this.w);
                if(this.mBaseline.hasDependents()) {
                    g0.addEquality(n4, this.z + this.C);
                }
                if(z3) {
                    f f2 = this.mParent;
                    if(f2 != null) {
                        if(z6) {
                            d d0 = this.mTop;
                            WeakReference weakReference0 = ((n0.g)f2).f0;
                            if(weakReference0 == null || weakReference0.get() == null || d0.getFinalValue() > ((d)((n0.g)f2).f0.get()).getFinalValue()) {
                                ((n0.g)f2).f0 = new WeakReference(d0);
                            }
                            d d1 = this.mBottom;
                            WeakReference weakReference1 = ((n0.g)f2).h0;
                            if(weakReference1 == null || weakReference1.get() == null || d1.getFinalValue() > ((d)((n0.g)f2).h0.get()).getFinalValue()) {
                                ((n0.g)f2).h0 = new WeakReference(d1);
                            }
                        }
                        else {
                            g0.addGreaterThan(g0.createObjectVariable(f2.mBottom), n3, 0, 5);
                        }
                    }
                }
            }
            if(this.e && this.f) {
                this.e = false;
                this.f = false;
                return;
            }
        }
        h h0 = j0.g.sMetrics;
        if(h0 != null) {
            ++h0.widgets;
        }
        if(z) {
            o o0 = this.mHorizontalRun;
            if(o0 != null) {
                r r0 = this.mVerticalRun;
                if(r0 != null) {
                    androidx.constraintlayout.core.widgets.analyzer.h h1 = o0.start;
                    if(h1.resolved && o0.end.resolved && r0.start.resolved && r0.end.resolved) {
                        if(h0 != null) {
                            ++h0.graphSolved;
                        }
                        g0.addEquality(n0, h1.value);
                        g0.addEquality(n1, this.mHorizontalRun.end.value);
                        g0.addEquality(n2, this.mVerticalRun.start.value);
                        g0.addEquality(n3, this.mVerticalRun.end.value);
                        g0.addEquality(n4, this.mVerticalRun.baseline.value);
                        if(this.mParent != null) {
                            if(z4 && this.isTerminalWidget[0] && !this.isInHorizontalChain()) {
                                g0.addGreaterThan(g0.createObjectVariable(this.mParent.mRight), n1, 0, 8);
                            }
                            if(z3 && this.isTerminalWidget[1] && !this.isInVerticalChain()) {
                                g0.addGreaterThan(g0.createObjectVariable(this.mParent.mBottom), n3, 0, 8);
                            }
                        }
                        this.e = false;
                        this.f = false;
                        return;
                    }
                }
            }
        }
        if(h0 != null) {
            ++h0.linearSolved;
        }
        if(this.mParent == null) {
            z10 = false;
            z9 = false;
        }
        else {
            if(this.e(0)) {
                ((n0.g)this.mParent).k(this, 0);
                z7 = true;
            }
            else {
                z7 = this.isInHorizontalChain();
            }
            if(this.e(1)) {
                ((n0.g)this.mParent).k(this, 1);
                z8 = true;
            }
            else {
                z8 = this.isInVerticalChain();
            }
            if(!z7 && z4 && this.J != 8 && this.mLeft.mTarget == null && this.mRight.mTarget == null) {
                g0.addGreaterThan(g0.createObjectVariable(this.mParent.mRight), n1, 0, 1);
            }
            if(!z8 && z3 && this.J != 8 && this.mTop.mTarget == null && this.mBottom.mTarget == null && this.mBaseline == null) {
                g0.addGreaterThan(g0.createObjectVariable(this.mParent.mBottom), n3, 0, 1);
            }
            z9 = z7;
            z10 = z8;
        }
        int v = this.v;
        int v1 = v < this.D ? this.D : v;
        int v2 = this.w;
        int v3 = v2 < this.E ? this.E : v2;
        ConstraintWidget.DimensionBehaviour[] arr_constraintWidget$DimensionBehaviour1 = this.mListDimensionBehaviors;
        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0 = arr_constraintWidget$DimensionBehaviour1[0];
        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour1 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour2 = arr_constraintWidget$DimensionBehaviour1[1];
        int v4 = this.x;
        this.j = v4;
        float f3 = this.mDimensionRatio;
        this.k = f3;
        int v5 = this.mMatchConstraintDefaultWidth;
        int v6 = this.mMatchConstraintDefaultHeight;
        if(f3 > 0.0f) {
            arr_z1 = arr_z;
            if(this.J == 8) {
                goto label_173;
            }
            else {
                if(constraintWidget$DimensionBehaviour0 == constraintWidget$DimensionBehaviour1 && v5 == 0) {
                    v5 = 3;
                }
                if(constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour1 && v6 == 0) {
                    v6 = 3;
                }
                if(constraintWidget$DimensionBehaviour0 == constraintWidget$DimensionBehaviour1 && constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour1 && v5 == 3 && v6 == 3) {
                    this.setupDimensionRatio(z4, z3, constraintWidget$DimensionBehaviour0 != constraintWidget$DimensionBehaviour1, constraintWidget$DimensionBehaviour2 != constraintWidget$DimensionBehaviour1);
                    goto label_166;
                }
                else if(constraintWidget$DimensionBehaviour0 == constraintWidget$DimensionBehaviour1 && v5 == 3) {
                    this.j = 0;
                    int v7 = (int)(f3 * ((float)v2));
                    if(constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour1) {
                        v11 = v7;
                        v8 = 3;
                        v9 = v6;
                        v10 = v3;
                        z11 = true;
                    }
                    else {
                        v8 = 4;
                        v9 = v6;
                        v10 = v3;
                        z11 = false;
                        v11 = v7;
                    }
                }
                else if(constraintWidget$DimensionBehaviour2 != constraintWidget$DimensionBehaviour1 || v6 != 3) {
                label_166:
                    v8 = v5;
                    v9 = v6;
                    v11 = v1;
                    v10 = v3;
                    z11 = true;
                }
                else {
                    this.j = 1;
                    if(v4 == -1) {
                        this.k = 1.0f / f3;
                    }
                    int v12 = (int)(this.k * ((float)v));
                    if(constraintWidget$DimensionBehaviour0 == constraintWidget$DimensionBehaviour1) {
                        v10 = v12;
                        v8 = v5;
                        v9 = 3;
                        v11 = v1;
                        z11 = true;
                    }
                    else {
                        v9 = 4;
                        v10 = v12;
                        v8 = v5;
                        v11 = v1;
                        z11 = false;
                    }
                }
            }
        }
        else {
            arr_z1 = arr_z;
        label_173:
            v8 = v5;
            v9 = v6;
            v11 = v1;
            v10 = v3;
            z11 = false;
        }
        int[] arr_v = this.mResolvedMatchConstraintDefault;
        arr_v[0] = v8;
        arr_v[1] = v9;
        boolean z12 = z11 && (this.j == -1 || this.j == 0);
        boolean z13 = z11 && (this.j == -1 || this.j == 1);
        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        boolean z14 = this.mListDimensionBehaviors[0] == constraintWidget$DimensionBehaviour3 && this instanceof n0.g;
        boolean z15 = this.mCenter.isConnected();
        boolean z16 = arr_z1[0];
        boolean z17 = arr_z1[1];
        if(this.mHorizontalResolution == 2 || this.e) {
            z18 = z4;
            z19 = z3;
            constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviour1;
            constraintWidget$DimensionBehaviour5 = constraintWidget$DimensionBehaviour3;
        }
        else if(z) {
            o o1 = this.mHorizontalRun;
            if(o1 != null) {
                androidx.constraintlayout.core.widgets.analyzer.h h2 = o1.start;
                if(h2.resolved && o1.end.resolved) {
                    g0.addEquality(n0, h2.value);
                    g0.addEquality(n1, this.mHorizontalRun.end.value);
                    if(this.mParent != null && z4 && this.isTerminalWidget[0] && !this.isInHorizontalChain()) {
                        g0.addGreaterThan(g0.createObjectVariable(this.mParent.mRight), n1, 0, 8);
                    }
                    z18 = z4;
                    z19 = z3;
                    constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviour1;
                    constraintWidget$DimensionBehaviour5 = constraintWidget$DimensionBehaviour3;
                    goto label_215;
                }
            }
            goto label_203;
        }
        else {
        label_203:
            j0.n n5 = this.mParent == null ? null : g0.createObjectVariable(this.mParent.mRight);
            j0.n n6 = this.mParent == null ? null : g0.createObjectVariable(this.mParent.mLeft);
            z18 = z4;
            z19 = z3;
            constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviour1;
            constraintWidget$DimensionBehaviour5 = constraintWidget$DimensionBehaviour3;
            this.b(g0, true, z4, z3, this.isTerminalWidget[0], n6, n5, this.mListDimensionBehaviors[0], z14, this.mLeft, this.mRight, this.y, (z14 ? 0 : v11), this.D, this.l[0], this.F, z12, this.mListDimensionBehaviors[1] == constraintWidget$DimensionBehaviour1, z9, z10, z16, v8, v9, this.mMatchConstraintMinWidth, this.mMatchConstraintMaxWidth, this.mMatchConstraintPercentWidth, !z15);
        }
    label_215:
        if(z) {
            r r1 = this.mVerticalRun;
            if(r1 == null) {
                v13 = 1;
            }
            else {
                androidx.constraintlayout.core.widgets.analyzer.h h3 = r1.start;
                if(!h3.resolved || !r1.end.resolved) {
                    v13 = 1;
                }
                else {
                    g0.addEquality(n2, h3.value);
                    g0.addEquality(n3, this.mVerticalRun.end.value);
                    g0.addEquality(n4, this.mVerticalRun.baseline.value);
                    f f4 = this.mParent;
                    if(f4 != null && !z10 && z19 && this.isTerminalWidget[1]) {
                        g0.addGreaterThan(g0.createObjectVariable(f4.mBottom), n3, 0, 8);
                    }
                    v13 = 0;
                }
            }
        }
        else {
            v13 = 1;
        }
        if((this.mVerticalResolution == 2 ? 0 : v13) != 0 && !this.f) {
            boolean z20 = this.mListDimensionBehaviors[1] == constraintWidget$DimensionBehaviour5 && this instanceof n0.g;
            if(z20) {
                v10 = 0;
            }
            j0.n n7 = this.mParent == null ? null : g0.createObjectVariable(this.mParent.mBottom);
            j0.n n8 = this.mParent == null ? null : g0.createObjectVariable(this.mParent.mTop);
            if(this.C <= 0 && this.J != 8) {
            label_250:
                v14 = !z15;
            }
            else {
                d d2 = this.mBaseline;
                if(d2.mTarget == null) {
                    if(this.J == 8) {
                        g0.addEquality(n4, n2, d2.getMargin(), 8);
                    }
                    else {
                        g0.addEquality(n4, n2, this.getBaselineDistance(), 8);
                    }
                    goto label_250;
                }
                else {
                    g0.addEquality(n4, n2, this.getBaselineDistance(), 8);
                    g0.addEquality(n4, g0.createObjectVariable(this.mBaseline.mTarget), this.mBaseline.getMargin(), 8);
                    if(z19) {
                        g0.addGreaterThan(n7, g0.createObjectVariable(this.mBottom), 0, 5);
                    }
                    v14 = 0;
                }
            }
            this.b(g0, false, z19, z18, this.isTerminalWidget[1], n8, n7, this.mListDimensionBehaviors[1], z20, this.mTop, this.mBottom, this.z, v10, this.E, this.l[1], this.G, z13, this.mListDimensionBehaviors[0] == constraintWidget$DimensionBehaviour4, z10, z9, z17, v9, v8, this.mMatchConstraintMinHeight, this.mMatchConstraintMaxHeight, this.mMatchConstraintPercentHeight, ((boolean)v14));
        }
        if(z11) {
            if(this.j == 1) {
                g0.addRatio(n3, n2, n1, n0, this.k, 8);
            }
            else {
                g0.addRatio(n1, n0, n3, n2, this.k, 8);
            }
        }
        if(this.mCenter.isConnected()) {
            g0.addCenterPoint(this, this.mCenter.getTarget().getOwner(), ((float)Math.toRadians(this.mCircleConstraintAngle + 90.0f)), this.mCenter.getMargin());
        }
        this.e = false;
        this.f = false;
        h h4 = j0.g.sMetrics;
        if(h4 != null) {
            h4.mEquations = (long)g0.getNumEquations();
            j0.g.sMetrics.mVariables = (long)g0.getNumVariables();
        }
    }

    public boolean allowedInBarrier() {
        return this.J != 8;
    }

    public final void b(j0.g g0, boolean z, boolean z1, boolean z2, boolean z3, j0.n n0, j0.n n1, ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0, boolean z4, d d0, d d1, int v, int v1, int v2, int v3, float f, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, int v4, int v5, int v6, int v7, float f1, boolean z10) {
        int v47;
        f f7;
        int v46;
        f f6;
        f f5;
        int v45;
        int v44;
        int v43;
        int v42;
        int v41;
        int v40;
        int v38;
        int v37;
        int v36;
        int v35;
        int v34;
        int v33;
        int v32;
        int v31;
        int v30;
        int v29;
        int v28;
        int v27;
        int v25;
        boolean z15;
        int v24;
        j0.n n7;
        j0.n n6;
        boolean z14;
        int v21;
        int v20;
        int v19;
        int v18;
        boolean z13;
        int v17;
        int v16;
        int v15;
        int v13;
        int v11;
        j0.n n2 = g0.createObjectVariable(d0);
        j0.n n3 = g0.createObjectVariable(d1);
        j0.n n4 = g0.createObjectVariable(d0.getTarget());
        j0.n n5 = g0.createObjectVariable(d1.getTarget());
        if(j0.g.getMetrics() != null) {
            h h0 = j0.g.getMetrics();
            ++h0.nonresolvedWidgets;
        }
        int v8 = d0.isConnected();
        boolean z11 = d1.isConnected();
        boolean z12 = this.mCenter.isConnected();
        int v9 = z11 ? v8 + 1 : v8;
        if(z12) {
            ++v9;
        }
        int v10 = z5 ? 3 : v4;
        if(constraintWidget$DimensionBehaviour0.ordinal() != 2) {
            v11 = 0;
        }
        else if(v10 != 4) {
            v11 = 1;
        }
        else {
            v11 = 0;
        }
        int v12 = this.c;
        if(v12 == -1 || !z) {
            v12 = v1;
            v13 = v11;
        }
        else {
            this.c = -1;
            v13 = 0;
        }
        int v14 = this.d;
        if(v14 == -1 || z) {
            v15 = v13;
        }
        else {
            this.d = -1;
            v12 = v14;
            v15 = 0;
        }
        if(this.J == 8) {
            v16 = 0;
            v17 = 0;
        }
        else {
            v17 = v15;
            v16 = v12;
        }
        if(!z10) {
            z13 = z11;
        }
        else if(v8 == 0 && !z11 && !z12) {
            g0.addEquality(n2, v);
            z13 = z11;
        }
        else if(v8 == 0 || z11) {
            z13 = z11;
        }
        else {
            z13 = false;
            g0.addEquality(n2, n4, d0.getMargin(), 8);
        }
        if(v17 == 0) {
            if(z4) {
                g0.addEquality(n3, n2, 0, 3);
                if(v2 > 0) {
                    g0.addGreaterThan(n3, n2, v2, 8);
                }
                if(v3 < 0x7FFFFFFF) {
                    g0.addLowerThan(n3, n2, v3, 8);
                }
            }
            else {
                g0.addEquality(n3, n2, v16, 8);
            }
            v18 = v6;
            v19 = v7;
            v20 = v9;
            v21 = 0;
            z14 = z3;
        }
        else if(v9 == 2 || z5 || v10 != 0 && v10 != 1) {
            int v22 = v6 == -2 ? v16 : v6;
            v19 = v7 == -2 ? v16 : v7;
            if(v16 > 0 && v10 != 1) {
                v16 = 0;
            }
            if(v22 > 0) {
                g0.addGreaterThan(n3, n2, v22, 8);
                v16 = Math.max(v16, v22);
            }
            if(v19 > 0) {
                if(!z1 || v10 != 1) {
                    g0.addLowerThan(n3, n2, v19, 8);
                }
                v16 = Math.min(v16, v19);
            }
            if(v10 == 1) {
                if(z1) {
                    g0.addEquality(n3, n2, v16, 8);
                }
                else {
                    if(!z7) {
                    }
                    g0.addEquality(n3, n2, v16, 5);
                    g0.addLowerThan(n3, n2, v16, 8);
                }
                v20 = v9;
                v18 = v22;
                v21 = v17;
                z14 = z3;
            }
            else if(v10 == 2) {
                ConstraintAnchor.Type constraintAnchor$Type0 = ConstraintAnchor.Type.TOP;
                if(d0.getType() == constraintAnchor$Type0 || d0.getType() == ConstraintAnchor.Type.BOTTOM) {
                    n6 = g0.createObjectVariable(this.mParent.getAnchor(constraintAnchor$Type0));
                    n7 = g0.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.BOTTOM));
                }
                else {
                    n6 = g0.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.LEFT));
                    n7 = g0.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.RIGHT));
                }
                int v23 = v17;
                v20 = v9;
                g0.addConstraint(g0.createRow().createRowDimensionRatio(n3, n2, n7, n6, f1));
                if(z1) {
                    v23 = 0;
                }
                v18 = v22;
                v21 = v23;
                z14 = z3;
            }
            else {
                v20 = v9;
                v18 = v22;
                v21 = v17;
                z14 = true;
            }
        }
        else {
            g0.addEquality(n3, n2, (v7 <= 0 ? Math.max(v6, v16) : Math.min(v7, Math.max(v6, v16))), 8);
            v18 = v6;
            v19 = v7;
            v20 = v9;
            v21 = 0;
            z14 = z3;
        }
        if(z10) {
            if(z7) {
                v24 = v20;
                goto label_349;
            }
            if(v8 == 0 && !z13 && !z12) {
            label_341:
                z15 = z1;
                v25 = 5;
            }
            else if(v8 != 0 && !z13) {
                z15 = z1;
                v25 = !z1 || !(d0.mTarget.mOwner instanceof a) ? 5 : 8;
            }
            else {
                if(v8 == 0 && z13) {
                    g0.addEquality(n3, n5, -d1.getMargin(), 8);
                    if(z1) {
                        g0.addGreaterThan(n2, n0, 0, 5);
                    }
                    goto label_341;
                }
                else if(v8 == 0 || !z13) {
                    goto label_341;
                }
                else {
                    f f2 = d0.mTarget.mOwner;
                    f f3 = d1.mTarget.mOwner;
                    f f4 = this.getParent();
                    int v26 = 6;
                    if(v21 == 0) {
                        v35 = v10;
                        if(n4.isFinalValue && n5.isFinalValue) {
                            g0.addCentering(n2, n4, d0.getMargin(), f, n5, n3, d1.getMargin(), 8);
                            if(z1 && z14) {
                                int v39 = d1.mTarget == null ? 0 : d1.getMargin();
                                if(n5 != n1) {
                                    g0.addGreaterThan(n1, n3, v39, 5);
                                }
                            }
                            return;
                        }
                        v31 = 1;
                        v32 = 1;
                        v36 = 6;
                        v29 = 4;
                        v34 = 5;
                        v33 = 0;
                    }
                    else if(v10 == 0) {
                        if(v19 != 0 || v18 != 0) {
                            v30 = 1;
                            v31 = 1;
                            v28 = 5;
                            v29 = 5;
                            v27 = 0;
                        }
                        else {
                            if(n4.isFinalValue && n5.isFinalValue) {
                                g0.addEquality(n2, n4, d0.getMargin(), 8);
                                g0.addEquality(n3, n5, -d1.getMargin(), 8);
                                return;
                            }
                            v27 = 1;
                            v28 = 8;
                            v29 = 8;
                            v30 = 0;
                            v31 = 0;
                        }
                        if(f2 instanceof a || f3 instanceof a) {
                            v32 = v30;
                            v33 = v27;
                            v29 = 4;
                        }
                        else {
                            v32 = v30;
                            v33 = v27;
                        }
                        v34 = v28;
                        v35 = 0;
                        v36 = 6;
                    }
                    else {
                        v35 = 3;
                        switch(v10) {
                            case 1: {
                                v35 = 1;
                                v36 = 6;
                                v29 = 4;
                                v34 = 8;
                                v31 = 1;
                                v32 = 1;
                                v33 = 0;
                                break;
                            }
                            case 2: {
                                if(f2 instanceof a || f3 instanceof a) {
                                    v35 = 2;
                                    v36 = 6;
                                    v29 = 4;
                                }
                                else {
                                    v35 = 2;
                                    v36 = 6;
                                    v29 = 5;
                                }
                                v34 = 5;
                                v31 = 1;
                                v32 = 1;
                                v33 = 0;
                                break;
                            }
                            case 3: {
                                if(this.j == -1) {
                                    if(!z8) {
                                        v36 = 8;
                                    }
                                    else if(z1) {
                                        v36 = 5;
                                    }
                                    else {
                                        v36 = 4;
                                    }
                                    v29 = 5;
                                    v34 = 8;
                                    v31 = 1;
                                    v32 = 1;
                                    v33 = 1;
                                }
                                else if(z5) {
                                    if(v5 == 1 || v5 == 2) {
                                        v37 = 5;
                                        v38 = 4;
                                    }
                                    else {
                                        v37 = 8;
                                        v38 = 5;
                                    }
                                    v34 = v37;
                                    v29 = v38;
                                    v31 = 1;
                                    v32 = 1;
                                    v33 = 1;
                                    v36 = 6;
                                }
                                else if(v19 > 0) {
                                    v31 = 1;
                                    v32 = 1;
                                    v33 = 1;
                                    v36 = 6;
                                    v29 = 5;
                                    v34 = 5;
                                    break;
                                }
                                else if(v19 != 0 || v18 != 0) {
                                    v31 = 1;
                                    v32 = 1;
                                    v33 = 1;
                                    v36 = 6;
                                    v29 = 4;
                                    v34 = 5;
                                }
                                else if(!z8) {
                                    v31 = 1;
                                    v32 = 1;
                                    v33 = 1;
                                    v36 = 6;
                                    v29 = 8;
                                    v34 = 5;
                                }
                                else {
                                    v34 = f2 == f4 || f3 == f4 ? 5 : 4;
                                    v31 = 1;
                                    v32 = 1;
                                    v33 = 1;
                                    v36 = 6;
                                    v29 = 4;
                                }
                                break;
                            }
                            default: {
                                v35 = v10;
                                v36 = 6;
                                v29 = 4;
                                v34 = 5;
                                v31 = 0;
                                v32 = 0;
                                v33 = 0;
                            }
                        }
                    }
                    if(v31 == 0 || n4 != n5 || f2 == f4) {
                        v41 = v31;
                        v40 = 1;
                    }
                    else {
                        v40 = 0;
                        v41 = 0;
                    }
                    if(v32 == 0) {
                        f6 = f3;
                        v45 = v35;
                        f5 = f4;
                        v46 = v34;
                        z15 = z1;
                    }
                    else {
                        if(v21 != 0 || z6 || z8 || n4 != n0 || n5 != n1) {
                            v43 = v36;
                            v44 = v40;
                            v42 = v34;
                            z15 = z1;
                        }
                        else {
                            z15 = false;
                            v42 = 8;
                            v43 = 8;
                            v44 = 0;
                        }
                        v45 = v35;
                        f5 = f4;
                        f6 = f3;
                        g0.addCentering(n2, n4, d0.getMargin(), f, n5, n3, d1.getMargin(), v43);
                        v46 = v42;
                        v40 = v44;
                    }
                    if(this.J == 8 && !d1.hasDependents()) {
                        return;
                    }
                    if(v41 != 0) {
                        if(z15 && n4 != n5 && v21 == 0 && (f2 instanceof a || f6 instanceof a)) {
                            v46 = 6;
                        }
                        g0.addGreaterThan(n2, n4, d0.getMargin(), v46);
                        g0.addLowerThan(n3, n5, -d1.getMargin(), v46);
                    }
                    if(!z15 || !z9 || f2 instanceof a || f6 instanceof a) {
                        f7 = f5;
                        v47 = v29;
                    }
                    else {
                        f7 = f5;
                        if(f6 == f7) {
                            v47 = v29;
                        }
                        else {
                            v46 = 6;
                            v47 = 6;
                            v40 = 1;
                        }
                    }
                    if(v40 != 0) {
                        if(v33 != 0 && (!z8 || z2)) {
                            if(f2 != f7 && f6 != f7) {
                                v26 = v47;
                            }
                            if(f2 instanceof k || f6 instanceof k) {
                                v26 = 5;
                            }
                            if(f2 instanceof a || f6 instanceof a) {
                                v26 = 5;
                            }
                            v47 = Math.max((z8 ? 5 : v26), v47);
                        }
                        if(z15) {
                            v47 = !z5 || z8 || f2 != f7 && f6 != f7 ? Math.min(v46, v47) : 4;
                        }
                        g0.addEquality(n2, n4, d0.getMargin(), v47);
                        g0.addEquality(n3, n5, -d1.getMargin(), v47);
                    }
                    if(z15) {
                        int v48 = n0 == n4 ? d0.getMargin() : 0;
                        if(n4 != n0) {
                            g0.addGreaterThan(n2, n0, v48, 5);
                        }
                    }
                    if(z15 && v21 != 0 && v2 == 0 && v18 == 0) {
                        if(v21 == 0 || v45 != 3) {
                            g0.addGreaterThan(n3, n2, 0, 5);
                        }
                        else {
                            g0.addGreaterThan(n3, n2, 0, 8);
                        }
                    }
                }
                v25 = 5;
            }
            if(z15 && z14) {
                int v49 = d1.mTarget == null ? 0 : d1.getMargin();
                if(n5 != n1) {
                    g0.addGreaterThan(n1, n3, v49, v25);
                }
            }
            return;
        }
        else {
            v24 = v20;
        }
    label_349:
        if(v24 < 2 && z1 && z14) {
            g0.addGreaterThan(n2, n0, 0, 8);
            boolean z16 = z || this.mBaseline.mTarget == null;
            if(!z) {
                d d2 = this.mBaseline.mTarget;
                if(d2 != null) {
                    z16 = d2.mOwner.mDimensionRatio != 0.0f && (d2.mOwner.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && d2.mOwner.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
                }
            }
            if(z16) {
                g0.addGreaterThan(n1, n3, 0, 8);
            }
        }
    }

    public static void c(StringBuilder stringBuilder0, String s, int v, int v1, int v2, int v3, int v4, float f, ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0) {
        stringBuilder0.append(s);
        stringBuilder0.append(" :  {\n");
        String s1 = constraintWidget$DimensionBehaviour0.toString();
        if(!ConstraintWidget.DimensionBehaviour.FIXED.toString().equals(s1)) {
            z.z(stringBuilder0, "      behavior", " :   ", s1, ",\n");
        }
        f.g(v, 0, "      size", stringBuilder0);
        f.g(v1, 0, "      min", stringBuilder0);
        f.g(v2, 0x7FFFFFFF, "      max", stringBuilder0);
        f.g(v3, 0, "      matchMin", stringBuilder0);
        f.g(v4, 0, "      matchDef", stringBuilder0);
        f.h(stringBuilder0, "      matchPercent", f, 1.0f);
        stringBuilder0.append("    },\n");
    }

    public void connect(ConstraintAnchor.Type constraintAnchor$Type0, f f0, ConstraintAnchor.Type constraintAnchor$Type1) {
        this.connect(constraintAnchor$Type0, f0, constraintAnchor$Type1, 0);
    }

    public void connect(ConstraintAnchor.Type constraintAnchor$Type0, f f0, ConstraintAnchor.Type constraintAnchor$Type1, int v) {
        boolean z1;
        ConstraintAnchor.Type constraintAnchor$Type2 = ConstraintAnchor.Type.CENTER;
        if(constraintAnchor$Type0 != constraintAnchor$Type2) {
            ConstraintAnchor.Type constraintAnchor$Type9 = ConstraintAnchor.Type.CENTER_X;
            if(constraintAnchor$Type0 == constraintAnchor$Type9) {
                ConstraintAnchor.Type constraintAnchor$Type10 = ConstraintAnchor.Type.LEFT;
                if(constraintAnchor$Type1 == constraintAnchor$Type10 || constraintAnchor$Type1 == ConstraintAnchor.Type.RIGHT) {
                    d d4 = this.getAnchor(constraintAnchor$Type10);
                    d d5 = f0.getAnchor(constraintAnchor$Type1);
                    d d6 = this.getAnchor(ConstraintAnchor.Type.RIGHT);
                    d4.connect(d5, 0);
                    d6.connect(d5, 0);
                    this.getAnchor(constraintAnchor$Type9).connect(d5, 0);
                    return;
                }
            }
            ConstraintAnchor.Type constraintAnchor$Type11 = ConstraintAnchor.Type.CENTER_Y;
            if(constraintAnchor$Type0 == constraintAnchor$Type11) {
                ConstraintAnchor.Type constraintAnchor$Type12 = ConstraintAnchor.Type.TOP;
                if(constraintAnchor$Type1 == constraintAnchor$Type12 || constraintAnchor$Type1 == ConstraintAnchor.Type.BOTTOM) {
                    d d7 = f0.getAnchor(constraintAnchor$Type1);
                    this.getAnchor(constraintAnchor$Type12).connect(d7, 0);
                    this.getAnchor(ConstraintAnchor.Type.BOTTOM).connect(d7, 0);
                    this.getAnchor(constraintAnchor$Type11).connect(d7, 0);
                    return;
                }
            }
            if(constraintAnchor$Type0 == constraintAnchor$Type9 && constraintAnchor$Type1 == constraintAnchor$Type9) {
                this.getAnchor(ConstraintAnchor.Type.LEFT).connect(f0.getAnchor(ConstraintAnchor.Type.LEFT), 0);
                this.getAnchor(ConstraintAnchor.Type.RIGHT).connect(f0.getAnchor(ConstraintAnchor.Type.RIGHT), 0);
                this.getAnchor(constraintAnchor$Type9).connect(f0.getAnchor(constraintAnchor$Type1), 0);
                return;
            }
            if(constraintAnchor$Type0 == constraintAnchor$Type11 && constraintAnchor$Type1 == constraintAnchor$Type11) {
                this.getAnchor(ConstraintAnchor.Type.TOP).connect(f0.getAnchor(ConstraintAnchor.Type.TOP), 0);
                this.getAnchor(ConstraintAnchor.Type.BOTTOM).connect(f0.getAnchor(ConstraintAnchor.Type.BOTTOM), 0);
                this.getAnchor(constraintAnchor$Type11).connect(f0.getAnchor(constraintAnchor$Type1), 0);
                return;
            }
            d d8 = this.getAnchor(constraintAnchor$Type0);
            d d9 = f0.getAnchor(constraintAnchor$Type1);
            if(d8.isValidConnection(d9)) {
                ConstraintAnchor.Type constraintAnchor$Type13 = ConstraintAnchor.Type.BASELINE;
                if(constraintAnchor$Type0 == constraintAnchor$Type13) {
                    d d10 = this.getAnchor(ConstraintAnchor.Type.TOP);
                    d d11 = this.getAnchor(ConstraintAnchor.Type.BOTTOM);
                    if(d10 != null) {
                        d10.reset();
                    }
                    if(d11 != null) {
                        d11.reset();
                    }
                }
                else if(constraintAnchor$Type0 == ConstraintAnchor.Type.TOP || constraintAnchor$Type0 == ConstraintAnchor.Type.BOTTOM) {
                    d d15 = this.getAnchor(constraintAnchor$Type13);
                    if(d15 != null) {
                        d15.reset();
                    }
                    d d16 = this.getAnchor(constraintAnchor$Type2);
                    if(d16.getTarget() != d9) {
                        d16.reset();
                    }
                    d d17 = this.getAnchor(constraintAnchor$Type0).getOpposite();
                    d d18 = this.getAnchor(constraintAnchor$Type11);
                    if(d18.isConnected()) {
                        d17.reset();
                        d18.reset();
                    }
                }
                else if(constraintAnchor$Type0 == ConstraintAnchor.Type.LEFT || constraintAnchor$Type0 == ConstraintAnchor.Type.RIGHT) {
                    d d12 = this.getAnchor(constraintAnchor$Type2);
                    if(d12.getTarget() != d9) {
                        d12.reset();
                    }
                    d d13 = this.getAnchor(constraintAnchor$Type0).getOpposite();
                    d d14 = this.getAnchor(constraintAnchor$Type9);
                    if(d14.isConnected()) {
                        d13.reset();
                        d14.reset();
                    }
                }
                d8.connect(d9, v);
            }
        }
        else if(constraintAnchor$Type1 == constraintAnchor$Type2) {
            ConstraintAnchor.Type constraintAnchor$Type3 = ConstraintAnchor.Type.LEFT;
            d d0 = this.getAnchor(constraintAnchor$Type3);
            ConstraintAnchor.Type constraintAnchor$Type4 = ConstraintAnchor.Type.RIGHT;
            d d1 = this.getAnchor(constraintAnchor$Type4);
            ConstraintAnchor.Type constraintAnchor$Type5 = ConstraintAnchor.Type.TOP;
            d d2 = this.getAnchor(constraintAnchor$Type5);
            ConstraintAnchor.Type constraintAnchor$Type6 = ConstraintAnchor.Type.BOTTOM;
            d d3 = this.getAnchor(constraintAnchor$Type6);
            boolean z = true;
            if((d0 == null || !d0.isConnected()) && (d1 == null || !d1.isConnected())) {
                this.connect(constraintAnchor$Type3, f0, constraintAnchor$Type3, 0);
                this.connect(constraintAnchor$Type4, f0, constraintAnchor$Type4, 0);
                z1 = true;
            }
            else {
                z1 = false;
            }
            if((d2 == null || !d2.isConnected()) && (d3 == null || !d3.isConnected())) {
                this.connect(constraintAnchor$Type5, f0, constraintAnchor$Type5, 0);
                this.connect(constraintAnchor$Type6, f0, constraintAnchor$Type6, 0);
            }
            else {
                z = false;
            }
            if(z1 && z) {
                this.getAnchor(constraintAnchor$Type2).connect(f0.getAnchor(constraintAnchor$Type2), 0);
                return;
            }
            if(z1) {
                this.getAnchor(ConstraintAnchor.Type.CENTER_X).connect(f0.getAnchor(ConstraintAnchor.Type.CENTER_X), 0);
                return;
            }
            if(z) {
                this.getAnchor(ConstraintAnchor.Type.CENTER_Y).connect(f0.getAnchor(ConstraintAnchor.Type.CENTER_Y), 0);
            }
        }
        else {
            ConstraintAnchor.Type constraintAnchor$Type7 = ConstraintAnchor.Type.LEFT;
            if(constraintAnchor$Type1 == constraintAnchor$Type7 || constraintAnchor$Type1 == ConstraintAnchor.Type.RIGHT) {
                this.connect(constraintAnchor$Type7, f0, constraintAnchor$Type1, 0);
                this.connect(ConstraintAnchor.Type.RIGHT, f0, constraintAnchor$Type1, 0);
                this.getAnchor(constraintAnchor$Type2).connect(f0.getAnchor(constraintAnchor$Type1), 0);
                return;
            }
            ConstraintAnchor.Type constraintAnchor$Type8 = ConstraintAnchor.Type.TOP;
            if(constraintAnchor$Type1 == constraintAnchor$Type8 || constraintAnchor$Type1 == ConstraintAnchor.Type.BOTTOM) {
                this.connect(constraintAnchor$Type8, f0, constraintAnchor$Type1, 0);
                this.connect(ConstraintAnchor.Type.BOTTOM, f0, constraintAnchor$Type1, 0);
                this.getAnchor(constraintAnchor$Type2).connect(f0.getAnchor(constraintAnchor$Type1), 0);
            }
        }
    }

    public void connect(d d0, d d1, int v) {
        if(d0.getOwner() == this) {
            this.connect(d0.getType(), d1.getOwner(), d1.getType(), v);
        }
    }

    public void connectCircularConstraint(f f0, float f1, int v) {
        this.immediateConnect(ConstraintAnchor.Type.CENTER, f0, ConstraintAnchor.Type.CENTER, v, 0);
        this.mCircleConstraintAngle = f1;
    }

    public void copy(f f0, HashMap hashMap0) {
        this.mHorizontalResolution = f0.mHorizontalResolution;
        this.mVerticalResolution = f0.mVerticalResolution;
        this.mMatchConstraintDefaultWidth = f0.mMatchConstraintDefaultWidth;
        this.mMatchConstraintDefaultHeight = f0.mMatchConstraintDefaultHeight;
        int[] arr_v = this.mResolvedMatchConstraintDefault;
        int[] arr_v1 = f0.mResolvedMatchConstraintDefault;
        arr_v[0] = arr_v1[0];
        arr_v[1] = arr_v1[1];
        this.mMatchConstraintMinWidth = f0.mMatchConstraintMinWidth;
        this.mMatchConstraintMaxWidth = f0.mMatchConstraintMaxWidth;
        this.mMatchConstraintMinHeight = f0.mMatchConstraintMinHeight;
        this.mMatchConstraintMaxHeight = f0.mMatchConstraintMaxHeight;
        this.mMatchConstraintPercentHeight = f0.mMatchConstraintPercentHeight;
        this.mIsWidthWrapContent = f0.mIsWidthWrapContent;
        this.mIsHeightWrapContent = f0.mIsHeightWrapContent;
        this.j = f0.j;
        this.k = f0.k;
        this.l = Arrays.copyOf(f0.l, f0.l.length);
        this.mCircleConstraintAngle = f0.mCircleConstraintAngle;
        this.m = f0.m;
        this.n = f0.n;
        this.mLeft.reset();
        this.mTop.reset();
        this.mRight.reset();
        this.mBottom.reset();
        this.mBaseline.reset();
        this.r.reset();
        this.s.reset();
        this.mCenter.reset();
        this.mListDimensionBehaviors = (ConstraintWidget.DimensionBehaviour[])Arrays.copyOf(this.mListDimensionBehaviors, 2);
        f f1 = null;
        this.mParent = this.mParent == null ? null : ((f)hashMap0.get(f0.mParent));
        this.v = f0.v;
        this.w = f0.w;
        this.mDimensionRatio = f0.mDimensionRatio;
        this.x = f0.x;
        this.y = f0.y;
        this.z = f0.z;
        this.A = f0.A;
        this.B = f0.B;
        this.C = f0.C;
        this.D = f0.D;
        this.E = f0.E;
        this.F = f0.F;
        this.G = f0.G;
        this.H = f0.H;
        this.I = f0.I;
        this.J = f0.J;
        this.K = f0.K;
        this.L = f0.L;
        this.M = f0.M;
        this.N = f0.N;
        this.O = f0.O;
        float[] arr_f = this.mWeight;
        float[] arr_f1 = f0.mWeight;
        arr_f[0] = arr_f1[0];
        arr_f[1] = arr_f1[1];
        this.P[0] = f0.P[0];
        this.P[1] = f0.P[1];
        this.Q[0] = f0.Q[0];
        this.Q[1] = f0.Q[1];
        this.R = f0.R == null ? null : ((f)hashMap0.get(f0.R));
        f f2 = f0.S;
        if(f2 != null) {
            f1 = (f)hashMap0.get(f2);
        }
        this.S = f1;
    }

    public void createObjectVariables(j0.g g0) {
        g0.createObjectVariable(this.mLeft);
        g0.createObjectVariable(this.mTop);
        g0.createObjectVariable(this.mRight);
        g0.createObjectVariable(this.mBottom);
        if(this.C > 0) {
            g0.createObjectVariable(this.mBaseline);
        }
    }

    public static void d(StringBuilder stringBuilder0, String s, d d0) {
        if(d0.mTarget == null) {
            return;
        }
        stringBuilder0.append("    ");
        stringBuilder0.append(s);
        stringBuilder0.append(" : [ \'");
        stringBuilder0.append(d0.mTarget);
        stringBuilder0.append("\'");
        if(d0.d != 0x80000000 || d0.mMargin != 0) {
            stringBuilder0.append(",");
            stringBuilder0.append(d0.mMargin);
            if(d0.d != 0x80000000) {
                stringBuilder0.append(",");
                stringBuilder0.append(d0.d);
                stringBuilder0.append(",");
            }
        }
        stringBuilder0.append(" ] ,\n");
    }

    public final boolean e(int v) {
        d[] arr_d = this.mListAnchors;
        d d0 = arr_d[v * 2];
        if(d0.mTarget != null && d0.mTarget.mTarget != d0) {
            d d1 = arr_d[v * 2 + 1];
            return d1.mTarget != null && d1.mTarget.mTarget == d1;
        }
        return false;
    }

    public void ensureMeasureRequested() {
        this.a = true;
    }

    public void ensureWidgetRuns() {
        if(this.mHorizontalRun == null) {
            this.mHorizontalRun = new o(this);
        }
        if(this.mVerticalRun == null) {
            this.mVerticalRun = new r(this);
        }
    }

    public static void f(StringBuilder stringBuilder0, String s, d d0) {
        if(d0.mTarget == null) {
            return;
        }
        stringBuilder0.append(s);
        stringBuilder0.append(" : [ \'");
        stringBuilder0.append(d0.mTarget);
        stringBuilder0.append("\',");
        stringBuilder0.append(d0.mMargin);
        stringBuilder0.append(",");
        stringBuilder0.append(d0.d);
        stringBuilder0.append(",");
        stringBuilder0.append(" ] ,\n");
    }

    public static void g(int v, int v1, String s, StringBuilder stringBuilder0) {
        if(v == v1) {
            return;
        }
        androidx.compose.ui.contentcapture.a.A(v, s, " :   ", ",\n", stringBuilder0);
    }

    public d getAnchor(ConstraintAnchor.Type constraintAnchor$Type0) {
        switch(n0.e.a[constraintAnchor$Type0.ordinal()]) {
            case 1: {
                return this.mLeft;
            }
            case 2: {
                return this.mTop;
            }
            case 3: {
                return this.mRight;
            }
            case 4: {
                return this.mBottom;
            }
            case 5: {
                return this.mBaseline;
            }
            case 6: {
                return this.mCenter;
            }
            case 7: {
                return this.r;
            }
            case 8: {
                return this.s;
            }
            case 9: {
                return null;
            }
            default: {
                throw new AssertionError(constraintAnchor$Type0.name());
            }
        }
    }

    public ArrayList getAnchors() {
        return this.t;
    }

    public int getBaselineDistance() {
        return this.C;
    }

    public float getBiasPercent(int v) {
        if(v == 0) {
            return this.F;
        }
        return v == 1 ? this.G : -1.0f;
    }

    public int getBottom() {
        return this.getY() + this.w;
    }

    public Object getCompanionWidget() {
        return this.H;
    }

    public int getContainerItemSkip() {
        return this.I;
    }

    public String getDebugName() {
        return this.L;
    }

    public ConstraintWidget.DimensionBehaviour getDimensionBehaviour(int v) {
        if(v == 0) {
            return this.getHorizontalDimensionBehaviour();
        }
        return v == 1 ? this.getVerticalDimensionBehaviour() : null;
    }

    public float getDimensionRatio() {
        return this.mDimensionRatio;
    }

    public int getDimensionRatioSide() {
        return this.x;
    }

    public boolean getHasBaseline() {
        return this.m;
    }

    public int getHeight() {
        return this.J == 8 ? 0 : this.w;
    }

    public float getHorizontalBiasPercent() {
        return this.F;
    }

    public f getHorizontalChainControlWidget() {
        if(this.isInHorizontalChain()) {
            f f0 = this;
            f f1 = null;
            while(f1 == null && f0 != null) {
                d d0 = f0.getAnchor(ConstraintAnchor.Type.LEFT);
                d d1 = d0 == null ? null : d0.getTarget();
                f f2 = d1 == null ? null : d1.getOwner();
                if(f2 == this.getParent()) {
                    return f0;
                }
                d d2 = f2 == null ? null : f2.getAnchor(ConstraintAnchor.Type.RIGHT).getTarget();
                if(d2 != null && d2.getOwner() != f0) {
                    f1 = f0;
                }
                else {
                    f0 = f2;
                }
            }
            return f1;
        }
        return null;
    }

    public int getHorizontalChainStyle() {
        return this.N;
    }

    public ConstraintWidget.DimensionBehaviour getHorizontalDimensionBehaviour() {
        return this.mListDimensionBehaviors[0];
    }

    public int getHorizontalMargin() {
        int v = this.mLeft == null ? 0 : this.mLeft.mMargin;
        return this.mRight == null ? v : v + this.mRight.mMargin;
    }

    public int getLastHorizontalMeasureSpec() {
        return this.p;
    }

    public int getLastVerticalMeasureSpec() {
        return this.q;
    }

    public int getLeft() {
        return this.getX();
    }

    public int getLength(int v) {
        if(v == 0) {
            return this.getWidth();
        }
        return v == 1 ? this.getHeight() : 0;
    }

    public int getMaxHeight() {
        return this.l[1];
    }

    public int getMaxWidth() {
        return this.l[0];
    }

    public int getMinHeight() {
        return this.E;
    }

    public int getMinWidth() {
        return this.D;
    }

    public f getNextChainMember(int v) {
        if(v == 0) {
            d d0 = this.mRight.mTarget;
            return d0 == null || d0.mTarget != this.mRight ? null : d0.mOwner;
        }
        if(v == 1) {
            d d1 = this.mBottom.mTarget;
            return d1 == null || d1.mTarget != this.mBottom ? null : d1.mOwner;
        }
        return null;
    }

    public int getOptimizerWrapHeight() {
        int v = this.w;
        if(this.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            if(this.mMatchConstraintDefaultHeight == 1) {
                v = Math.max(this.mMatchConstraintMinHeight, v);
                return this.mMatchConstraintMaxHeight <= 0 || this.mMatchConstraintMaxHeight >= v ? v : this.mMatchConstraintMaxHeight;
            }
            v = this.mMatchConstraintMinHeight;
            if(v > 0) {
                this.w = v;
                return this.mMatchConstraintMaxHeight <= 0 || this.mMatchConstraintMaxHeight >= v ? v : this.mMatchConstraintMaxHeight;
            }
            return this.mMatchConstraintMaxHeight <= 0 || this.mMatchConstraintMaxHeight >= 0 ? 0 : this.mMatchConstraintMaxHeight;
        }
        return v;
    }

    public int getOptimizerWrapWidth() {
        int v = this.v;
        if(this.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            if(this.mMatchConstraintDefaultWidth == 1) {
                v = Math.max(this.mMatchConstraintMinWidth, v);
                return this.mMatchConstraintMaxWidth <= 0 || this.mMatchConstraintMaxWidth >= v ? v : this.mMatchConstraintMaxWidth;
            }
            v = this.mMatchConstraintMinWidth;
            if(v > 0) {
                this.v = v;
                return this.mMatchConstraintMaxWidth <= 0 || this.mMatchConstraintMaxWidth >= v ? v : this.mMatchConstraintMaxWidth;
            }
            return this.mMatchConstraintMaxWidth <= 0 || this.mMatchConstraintMaxWidth >= 0 ? 0 : this.mMatchConstraintMaxWidth;
        }
        return v;
    }

    public f getParent() {
        return this.mParent;
    }

    public f getPreviousChainMember(int v) {
        if(v == 0) {
            d d0 = this.mLeft.mTarget;
            return d0 == null || d0.mTarget != this.mLeft ? null : d0.mOwner;
        }
        if(v == 1) {
            d d1 = this.mTop.mTarget;
            return d1 == null || d1.mTarget != this.mTop ? null : d1.mOwner;
        }
        return null;
    }

    public int getRight() {
        return this.getX() + this.v;
    }

    public v getRun(int v) {
        if(v == 0) {
            return this.mHorizontalRun;
        }
        return v == 1 ? this.mVerticalRun : null;
    }

    public void getSceneString(StringBuilder stringBuilder0) {
        stringBuilder0.append("  " + this.stringId + ":{\n");
        stringBuilder0.append("    actualWidth:" + this.v);
        stringBuilder0.append("\n");
        stringBuilder0.append("    actualHeight:" + this.w);
        stringBuilder0.append("\n");
        stringBuilder0.append("    actualLeft:" + this.y);
        stringBuilder0.append("\n");
        stringBuilder0.append("    actualTop:" + this.z);
        stringBuilder0.append("\n");
        f.d(stringBuilder0, "left", this.mLeft);
        f.d(stringBuilder0, "top", this.mTop);
        f.d(stringBuilder0, "right", this.mRight);
        f.d(stringBuilder0, "bottom", this.mBottom);
        f.d(stringBuilder0, "baseline", this.mBaseline);
        f.d(stringBuilder0, "centerX", this.r);
        f.d(stringBuilder0, "centerY", this.s);
        int v = this.v;
        int v1 = this.D;
        int v2 = this.l[0];
        int v3 = this.mMatchConstraintMinWidth;
        int v4 = this.mMatchConstraintDefaultWidth;
        float f = this.mMatchConstraintPercentWidth;
        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0 = this.mListDimensionBehaviors[0];
        float f1 = this.mWeight[0];
        f.c(stringBuilder0, "    width", v, v1, v2, v3, v4, f, constraintWidget$DimensionBehaviour0);
        int v5 = this.w;
        int v6 = this.E;
        int v7 = this.l[1];
        int v8 = this.mMatchConstraintMinHeight;
        int v9 = this.mMatchConstraintDefaultHeight;
        float f2 = this.mMatchConstraintPercentHeight;
        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour1 = this.mListDimensionBehaviors[1];
        float f3 = this.mWeight[1];
        f.c(stringBuilder0, "    height", v5, v6, v7, v8, v9, f2, constraintWidget$DimensionBehaviour1);
        f.i(stringBuilder0, "    dimensionRatio", this.mDimensionRatio, this.x);
        f.h(stringBuilder0, "    horizontalBias", this.F, f.DEFAULT_BIAS);
        f.h(stringBuilder0, "    verticalBias", this.G, f.DEFAULT_BIAS);
        f.g(this.N, 0, "    horizontalChainStyle", stringBuilder0);
        f.g(this.O, 0, "    verticalChainStyle", stringBuilder0);
        stringBuilder0.append("  }");
    }

    public int getTop() {
        return this.getY();
    }

    public String getType() {
        return this.M;
    }

    public float getVerticalBiasPercent() {
        return this.G;
    }

    public f getVerticalChainControlWidget() {
        if(this.isInVerticalChain()) {
            f f0 = this;
            f f1 = null;
            while(f1 == null && f0 != null) {
                d d0 = f0.getAnchor(ConstraintAnchor.Type.TOP);
                d d1 = d0 == null ? null : d0.getTarget();
                f f2 = d1 == null ? null : d1.getOwner();
                if(f2 == this.getParent()) {
                    return f0;
                }
                d d2 = f2 == null ? null : f2.getAnchor(ConstraintAnchor.Type.BOTTOM).getTarget();
                if(d2 != null && d2.getOwner() != f0) {
                    f1 = f0;
                }
                else {
                    f0 = f2;
                }
            }
            return f1;
        }
        return null;
    }

    public int getVerticalChainStyle() {
        return this.O;
    }

    public ConstraintWidget.DimensionBehaviour getVerticalDimensionBehaviour() {
        return this.mListDimensionBehaviors[1];
    }

    public int getVerticalMargin() {
        int v = this.mLeft == null ? 0 : this.mTop.mMargin;
        return this.mRight == null ? v : v + this.mBottom.mMargin;
    }

    public int getVisibility() {
        return this.J;
    }

    public int getWidth() {
        return this.J == 8 ? 0 : this.v;
    }

    public int getWrapBehaviorInParent() {
        return this.i;
    }

    public int getX() {
        return this.mParent == null || !(this.mParent instanceof n0.g) ? this.y : ((n0.g)this.mParent).Y + this.y;
    }

    public int getY() {
        return this.mParent == null || !(this.mParent instanceof n0.g) ? this.z : ((n0.g)this.mParent).Z + this.z;
    }

    public static void h(StringBuilder stringBuilder0, String s, float f, float f1) {
        if(f == f1) {
            return;
        }
        stringBuilder0.append(s);
        stringBuilder0.append(" :   ");
        stringBuilder0.append(f);
        stringBuilder0.append(",\n");
    }

    public boolean hasBaseline() {
        return this.m;
    }

    public boolean hasDanglingDimension(int v) {
        return v == 0 ? (this.mLeft.mTarget == null ? 0 : 1) + (this.mRight.mTarget == null ? 0 : 1) < 2 : (this.mTop.mTarget == null ? 0 : 1) + (this.mBottom.mTarget == null ? 0 : 1) + (this.mBaseline.mTarget == null ? 0 : 1) < 2;
    }

    public boolean hasDependencies() {
        ArrayList arrayList0 = this.t;
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            if(((d)arrayList0.get(v1)).hasDependents()) {
                return true;
            }
        }
        return false;
    }

    public boolean hasDimensionOverride() {
        return this.c != -1 || this.d != -1;
    }

    public boolean hasResolvedTargets(int v, int v1) {
        if(v == 0) {
            d d0 = this.mLeft.mTarget;
            if(d0 != null && d0.hasFinalValue()) {
                d d1 = this.mRight.mTarget;
                if(d1 != null && d1.hasFinalValue()) {
                    int v2 = this.mRight.mTarget.getFinalValue();
                    int v3 = this.mRight.getMargin();
                    int v4 = this.mLeft.mTarget.getFinalValue();
                    return v2 - v3 - (this.mLeft.getMargin() + v4) >= v1;
                }
            }
        }
        else {
            d d2 = this.mTop.mTarget;
            if(d2 != null && d2.hasFinalValue()) {
                d d3 = this.mBottom.mTarget;
                if(d3 != null && d3.hasFinalValue()) {
                    int v5 = this.mBottom.mTarget.getFinalValue();
                    int v6 = this.mBottom.getMargin();
                    int v7 = this.mTop.mTarget.getFinalValue();
                    return v5 - v6 - (this.mTop.getMargin() + v7) >= v1;
                }
            }
        }
        return false;
    }

    public static void i(StringBuilder stringBuilder0, String s, float f, int v) {
        if(f == 0.0f) {
            return;
        }
        stringBuilder0.append(s);
        stringBuilder0.append(" :  [");
        stringBuilder0.append(f);
        stringBuilder0.append(",");
        stringBuilder0.append(v);
        stringBuilder0.append("");
        stringBuilder0.append("],\n");
    }

    public void immediateConnect(ConstraintAnchor.Type constraintAnchor$Type0, f f0, ConstraintAnchor.Type constraintAnchor$Type1, int v, int v1) {
        this.getAnchor(constraintAnchor$Type0).connect(f0.getAnchor(constraintAnchor$Type1), v, v1, true);
    }

    public boolean isAnimated() {
        return this.K;
    }

    public boolean isHeightWrapContent() {
        return this.mIsHeightWrapContent;
    }

    public boolean isHorizontalSolvingPassDone() {
        return this.g;
    }

    public boolean isInBarrier(int v) {
        return this.u[v];
    }

    public boolean isInHorizontalChain() {
        d d0 = this.mLeft.mTarget;
        if(d0 == null || d0.mTarget != this.mLeft) {
            d d1 = this.mRight.mTarget;
            return d1 != null && d1.mTarget == this.mRight;
        }
        return true;
    }

    public boolean isInPlaceholder() {
        return this.n;
    }

    public boolean isInVerticalChain() {
        d d0 = this.mTop.mTarget;
        if(d0 == null || d0.mTarget != this.mTop) {
            d d1 = this.mBottom.mTarget;
            return d1 != null && d1.mTarget == this.mBottom;
        }
        return true;
    }

    public boolean isInVirtualLayout() {
        return this.o;
    }

    public boolean isMeasureRequested() {
        return this.a && this.J != 8;
    }

    // 去混淆评级： 低(30)
    public boolean isResolvedHorizontally() {
        return this.e || this.mLeft.hasFinalValue() && this.mRight.hasFinalValue();
    }

    // 去混淆评级： 低(30)
    public boolean isResolvedVertically() {
        return this.f || this.mTop.hasFinalValue() && this.mBottom.hasFinalValue();
    }

    public boolean isRoot() {
        return this.mParent == null;
    }

    public boolean isSpreadHeight() {
        return this.mMatchConstraintDefaultHeight == 0 && this.mDimensionRatio == 0.0f && this.mMatchConstraintMinHeight == 0 && this.mMatchConstraintMaxHeight == 0 && this.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
    }

    public boolean isSpreadWidth() {
        return this.mMatchConstraintDefaultWidth == 0 && this.mDimensionRatio == 0.0f && this.mMatchConstraintMinWidth == 0 && this.mMatchConstraintMaxWidth == 0 && this.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
    }

    public boolean isVerticalSolvingPassDone() {
        return this.h;
    }

    public boolean isWidthWrapContent() {
        return this.mIsWidthWrapContent;
    }

    public static void j(StringBuilder stringBuilder0, String s, int v, int v1, int v2, int v3, int v4, int v5, float f, float f1) {
        stringBuilder0.append(s);
        stringBuilder0.append(" :  {\n");
        f.g(v, 0x80000000, "size", stringBuilder0);
        f.g(v1, 0, "min", stringBuilder0);
        f.g(v2, 0x7FFFFFFF, "max", stringBuilder0);
        f.g(v4, 0, "matchMin", stringBuilder0);
        f.g(v5, 0, "matchDef", stringBuilder0);
        f.g(v5, 1, "matchPercent", stringBuilder0);
        f.h(stringBuilder0, "matchConstraintPercent", f, 1.0f);
        f.h(stringBuilder0, "weight", f1, 1.0f);
        f.g(v3, 1, "override", stringBuilder0);
        stringBuilder0.append("},\n");
    }

    public void markHorizontalSolvingPassDone() {
        this.g = true;
    }

    public void markVerticalSolvingPassDone() {
        this.h = true;
    }

    public boolean oppositeDimensionDependsOn(int v) {
        return this.mListDimensionBehaviors[v] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.mListDimensionBehaviors[(v == 0 ? 1 : 0)] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
    }

    public boolean oppositeDimensionsTied() {
        return this.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
    }

    public void reset() {
        this.mLeft.reset();
        this.mTop.reset();
        this.mRight.reset();
        this.mBottom.reset();
        this.mBaseline.reset();
        this.r.reset();
        this.s.reset();
        this.mCenter.reset();
        this.mParent = null;
        this.mCircleConstraintAngle = NaNf;
        this.v = 0;
        this.w = 0;
        this.mDimensionRatio = 0.0f;
        this.x = -1;
        this.y = 0;
        this.z = 0;
        this.A = 0;
        this.B = 0;
        this.C = 0;
        this.D = 0;
        this.E = 0;
        this.F = f.DEFAULT_BIAS;
        this.G = f.DEFAULT_BIAS;
        ConstraintWidget.DimensionBehaviour[] arr_constraintWidget$DimensionBehaviour = this.mListDimensionBehaviors;
        arr_constraintWidget$DimensionBehaviour[0] = ConstraintWidget.DimensionBehaviour.FIXED;
        arr_constraintWidget$DimensionBehaviour[1] = ConstraintWidget.DimensionBehaviour.FIXED;
        this.H = null;
        this.I = 0;
        this.J = 0;
        this.M = null;
        this.N = 0;
        this.O = 0;
        float[] arr_f = this.mWeight;
        arr_f[0] = -1.0f;
        arr_f[1] = -1.0f;
        this.mHorizontalResolution = -1;
        this.mVerticalResolution = -1;
        int[] arr_v = this.l;
        arr_v[0] = 0x7FFFFFFF;
        arr_v[1] = 0x7FFFFFFF;
        this.mMatchConstraintDefaultWidth = 0;
        this.mMatchConstraintDefaultHeight = 0;
        this.mMatchConstraintPercentWidth = 1.0f;
        this.mMatchConstraintPercentHeight = 1.0f;
        this.mMatchConstraintMaxWidth = 0x7FFFFFFF;
        this.mMatchConstraintMaxHeight = 0x7FFFFFFF;
        this.mMatchConstraintMinWidth = 0;
        this.mMatchConstraintMinHeight = 0;
        this.j = -1;
        this.k = 1.0f;
        boolean[] arr_z = this.isTerminalWidget;
        arr_z[0] = true;
        arr_z[1] = true;
        this.o = false;
        this.u[0] = false;
        this.u[1] = false;
        this.a = true;
        int[] arr_v1 = this.mResolvedMatchConstraintDefault;
        arr_v1[0] = 0;
        arr_v1[1] = 0;
        this.c = -1;
        this.d = -1;
    }

    public void resetAllConstraints() {
        this.resetAnchors();
        this.setVerticalBiasPercent(f.DEFAULT_BIAS);
        this.setHorizontalBiasPercent(f.DEFAULT_BIAS);
    }

    public void resetAnchor(d d0) {
        if(this.getParent() != null && this.getParent() instanceof n0.g && ((n0.g)this.getParent()).handlesInternalConstraints()) {
            return;
        }
        d d1 = this.getAnchor(ConstraintAnchor.Type.LEFT);
        d d2 = this.getAnchor(ConstraintAnchor.Type.RIGHT);
        d d3 = this.getAnchor(ConstraintAnchor.Type.TOP);
        d d4 = this.getAnchor(ConstraintAnchor.Type.BOTTOM);
        d d5 = this.getAnchor(ConstraintAnchor.Type.CENTER);
        d d6 = this.getAnchor(ConstraintAnchor.Type.CENTER_X);
        d d7 = this.getAnchor(ConstraintAnchor.Type.CENTER_Y);
        if(d0 == d5) {
            if(d1.isConnected() && d2.isConnected() && d1.getTarget() == d2.getTarget()) {
                d1.reset();
                d2.reset();
            }
            if(d3.isConnected() && d4.isConnected() && d3.getTarget() == d4.getTarget()) {
                d3.reset();
                d4.reset();
            }
            this.F = 0.5f;
            this.G = 0.5f;
        }
        else if(d0 == d6) {
            if(d1.isConnected() && d2.isConnected() && d1.getTarget().getOwner() == d2.getTarget().getOwner()) {
                d1.reset();
                d2.reset();
            }
            this.F = 0.5f;
        }
        else if(d0 == d7) {
            if(d3.isConnected() && d4.isConnected() && d3.getTarget().getOwner() == d4.getTarget().getOwner()) {
                d3.reset();
                d4.reset();
            }
            this.G = 0.5f;
        }
        else if(d0 == d1 || d0 == d2) {
            if(d1.isConnected() && d1.getTarget() == d2.getTarget()) {
                d5.reset();
            }
        }
        else if((d0 == d3 || d0 == d4) && d3.isConnected() && d3.getTarget() == d4.getTarget()) {
            d5.reset();
        }
        d0.reset();
    }

    public void resetAnchors() {
        f f0 = this.getParent();
        if(f0 != null && f0 instanceof n0.g && ((n0.g)this.getParent()).handlesInternalConstraints()) {
            return;
        }
        ArrayList arrayList0 = this.t;
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ((d)arrayList0.get(v1)).reset();
        }
    }

    public void resetFinalResolution() {
        this.e = false;
        this.f = false;
        this.g = false;
        this.h = false;
        ArrayList arrayList0 = this.t;
        int v1 = arrayList0.size();
        for(int v = 0; v < v1; ++v) {
            ((d)arrayList0.get(v)).resetFinalResolution();
        }
    }

    public void resetSolverVariables(j0.d d0) {
        this.mLeft.resetSolverVariable(d0);
        this.mTop.resetSolverVariable(d0);
        this.mRight.resetSolverVariable(d0);
        this.mBottom.resetSolverVariable(d0);
        this.mBaseline.resetSolverVariable(d0);
        this.mCenter.resetSolverVariable(d0);
        this.r.resetSolverVariable(d0);
        this.s.resetSolverVariable(d0);
    }

    public void resetSolvingPassFlag() {
        this.g = false;
        this.h = false;
    }

    public StringBuilder serialize(StringBuilder stringBuilder0) {
        stringBuilder0.append("{\n");
        f.f(stringBuilder0, "left", this.mLeft);
        f.f(stringBuilder0, "top", this.mTop);
        f.f(stringBuilder0, "right", this.mRight);
        f.f(stringBuilder0, "bottom", this.mBottom);
        f.f(stringBuilder0, "baseline", this.mBaseline);
        f.f(stringBuilder0, "centerX", this.r);
        f.f(stringBuilder0, "centerY", this.s);
        d d0 = this.mCenter;
        float f = this.mCircleConstraintAngle;
        if(d0.mTarget != null && !Float.isNaN(f)) {
            stringBuilder0.append("circle : [ \'");
            stringBuilder0.append(d0.mTarget);
            stringBuilder0.append("\',");
            stringBuilder0.append(d0.mMargin);
            stringBuilder0.append(",");
            stringBuilder0.append(f);
            stringBuilder0.append(",");
            stringBuilder0.append(" ] ,\n");
        }
        f.j(stringBuilder0, "width", this.v, this.D, this.l[0], this.c, this.mMatchConstraintMinWidth, this.mMatchConstraintDefaultWidth, this.mMatchConstraintPercentWidth, this.mWeight[0]);
        f.j(stringBuilder0, "height", this.w, this.E, this.l[1], this.d, this.mMatchConstraintMinHeight, this.mMatchConstraintDefaultHeight, this.mMatchConstraintPercentHeight, this.mWeight[1]);
        f.i(stringBuilder0, "dimensionRatio", this.mDimensionRatio, this.x);
        f.h(stringBuilder0, "horizontalBias", this.F, f.DEFAULT_BIAS);
        f.h(stringBuilder0, "verticalBias", this.G, f.DEFAULT_BIAS);
        stringBuilder0.append("}\n");
        return stringBuilder0;
    }

    public void setAnimated(boolean z) {
        this.K = z;
    }

    public void setBaselineDistance(int v) {
        this.C = v;
        this.m = v > 0;
    }

    public void setCompanionWidget(Object object0) {
        this.H = object0;
    }

    public void setContainerItemSkip(int v) {
        if(v >= 0) {
            this.I = v;
            return;
        }
        this.I = 0;
    }

    public void setDebugName(String s) {
        this.L = s;
    }

    public void setDebugSolverName(j0.g g0, String s) {
        this.L = s;
        j0.n n0 = g0.createObjectVariable(this.mLeft);
        j0.n n1 = g0.createObjectVariable(this.mTop);
        j0.n n2 = g0.createObjectVariable(this.mRight);
        j0.n n3 = g0.createObjectVariable(this.mBottom);
        n0.setName(s + ".left");
        n1.setName(s + ".top");
        n2.setName(s + ".right");
        n3.setName(s + ".bottom");
        g0.createObjectVariable(this.mBaseline).setName(s + ".baseline");
    }

    public void setDimension(int v, int v1) {
        this.v = v;
        int v2 = this.D;
        if(v < v2) {
            this.v = v2;
        }
        this.w = v1;
        int v3 = this.E;
        if(v1 < v3) {
            this.w = v3;
        }
    }

    public void setDimensionRatio(float f, int v) {
        this.mDimensionRatio = f;
        this.x = v;
    }

    public void setDimensionRatio(String s) {
        float f2;
        if(s != null && s.length() != 0) {
            int v = s.length();
            int v1 = s.indexOf(44);
            int v2 = 0;
            int v3 = -1;
            if(v1 > 0 && v1 < v - 1) {
                String s1 = s.substring(0, v1);
                if(!s1.equalsIgnoreCase("W")) {
                    v2 = s1.equalsIgnoreCase("H") ? 1 : -1;
                }
                v3 = v2;
                v2 = v1 + 1;
            }
            int v4 = s.indexOf(58);
            if(v4 < 0 || v4 >= v - 1) {
                String s4 = s.substring(v2);
                if(s4.length() > 0) {
                    try {
                        f2 = Float.parseFloat(s4);
                        goto label_29;
                    label_28:
                        f2 = 0.0f;
                    }
                    catch(NumberFormatException unused_ex) {
                        goto label_28;
                    }
                }
                else {
                    goto label_28;
                }
            }
            else {
                String s2 = s.substring(v2, v4);
                String s3 = s.substring(v4 + 1);
                if(s2.length() <= 0 || s3.length() <= 0) {
                    goto label_28;
                }
                else {
                    try {
                        float f = Float.parseFloat(s2);
                        float f1 = Float.parseFloat(s3);
                        if(f <= 0.0f || f1 <= 0.0f) {
                            goto label_28;
                        }
                        else if(v3 == 1) {
                            f2 = Math.abs(f1 / f);
                        }
                        else {
                            f2 = Math.abs(f / f1);
                        }
                    }
                    catch(NumberFormatException unused_ex) {
                        goto label_28;
                    }
                }
            }
        label_29:
            if(f2 > 0.0f) {
                this.mDimensionRatio = f2;
                this.x = v3;
            }
            return;
        }
        this.mDimensionRatio = 0.0f;
    }

    public void setFinalBaseline(int v) {
        if(!this.m) {
            return;
        }
        int v1 = v - this.C;
        int v2 = this.w + v1;
        this.z = v1;
        this.mTop.setFinalValue(v1);
        this.mBottom.setFinalValue(v2);
        this.mBaseline.setFinalValue(v);
        this.f = true;
    }

    public void setFinalFrame(int v, int v1, int v2, int v3, int v4, int v5) {
        this.setFrame(v, v1, v2, v3);
        this.setBaselineDistance(v4);
        if(v5 == 0) {
            this.e = true;
            this.f = false;
            return;
        }
        if(v5 == 1) {
            this.e = false;
            this.f = true;
            return;
        }
        if(v5 == 2) {
            this.e = true;
            this.f = true;
            return;
        }
        this.e = false;
        this.f = false;
    }

    public void setFinalHorizontal(int v, int v1) {
        if(this.e) {
            return;
        }
        this.mLeft.setFinalValue(v);
        this.mRight.setFinalValue(v1);
        this.y = v;
        this.v = v1 - v;
        this.e = true;
    }

    public void setFinalLeft(int v) {
        this.mLeft.setFinalValue(v);
        this.y = v;
    }

    public void setFinalTop(int v) {
        this.mTop.setFinalValue(v);
        this.z = v;
    }

    public void setFinalVertical(int v, int v1) {
        if(this.f) {
            return;
        }
        this.mTop.setFinalValue(v);
        this.mBottom.setFinalValue(v1);
        this.z = v;
        this.w = v1 - v;
        if(this.m) {
            this.mBaseline.setFinalValue(v + this.C);
        }
        this.f = true;
    }

    public void setFrame(int v, int v1, int v2) {
        if(v2 == 0) {
            this.setHorizontalDimension(v, v1);
            return;
        }
        if(v2 == 1) {
            this.setVerticalDimension(v, v1);
        }
    }

    public void setFrame(int v, int v1, int v2, int v3) {
        int v4 = v2 - v;
        int v5 = v3 - v1;
        this.y = v;
        this.z = v1;
        if(this.J == 8) {
            this.v = 0;
            this.w = 0;
            return;
        }
        ConstraintWidget.DimensionBehaviour[] arr_constraintWidget$DimensionBehaviour = this.mListDimensionBehaviors;
        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0 = arr_constraintWidget$DimensionBehaviour[0];
        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour1 = ConstraintWidget.DimensionBehaviour.FIXED;
        if(constraintWidget$DimensionBehaviour0 == constraintWidget$DimensionBehaviour1) {
            int v6 = this.v;
            if(v4 < v6) {
                v4 = v6;
            }
        }
        if(arr_constraintWidget$DimensionBehaviour[1] == constraintWidget$DimensionBehaviour1) {
            int v7 = this.w;
            if(v5 < v7) {
                v5 = v7;
            }
        }
        this.v = v4;
        this.w = v5;
        int v8 = this.E;
        if(v5 < v8) {
            this.w = v8;
        }
        int v9 = this.D;
        if(v4 < v9) {
            this.v = v9;
        }
        int v10 = this.mMatchConstraintMaxWidth;
        if(v10 > 0 && constraintWidget$DimensionBehaviour0 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            this.v = Math.min(this.v, v10);
        }
        int v11 = this.mMatchConstraintMaxHeight;
        if(v11 > 0 && this.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            this.w = Math.min(this.w, v11);
        }
        int v12 = this.v;
        if(v4 != v12) {
            this.c = v12;
        }
        int v13 = this.w;
        if(v5 != v13) {
            this.d = v13;
        }
    }

    public void setGoneMargin(ConstraintAnchor.Type constraintAnchor$Type0, int v) {
        switch(n0.e.a[constraintAnchor$Type0.ordinal()]) {
            case 1: {
                this.mLeft.d = v;
                return;
            }
            case 2: {
                this.mTop.d = v;
                return;
            }
            case 3: {
                this.mRight.d = v;
                return;
            }
            case 4: {
                this.mBottom.d = v;
                return;
            }
            case 5: {
                this.mBaseline.d = v;
            }
        }
    }

    public void setHasBaseline(boolean z) {
        this.m = z;
    }

    public void setHeight(int v) {
        this.w = v;
        int v1 = this.E;
        if(v < v1) {
            this.w = v1;
        }
    }

    public void setHeightWrapContent(boolean z) {
        this.mIsHeightWrapContent = z;
    }

    public void setHorizontalBiasPercent(float f) {
        this.F = f;
    }

    public void setHorizontalChainStyle(int v) {
        this.N = v;
    }

    public void setHorizontalDimension(int v, int v1) {
        this.y = v;
        int v2 = v1 - v;
        this.v = v2;
        int v3 = this.D;
        if(v2 < v3) {
            this.v = v3;
        }
    }

    public void setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0) {
        this.mListDimensionBehaviors[0] = constraintWidget$DimensionBehaviour0;
    }

    public void setHorizontalMatchStyle(int v, int v1, int v2, float f) {
        this.mMatchConstraintDefaultWidth = v;
        this.mMatchConstraintMinWidth = v1;
        if(v2 == 0x7FFFFFFF) {
            v2 = 0;
        }
        this.mMatchConstraintMaxWidth = v2;
        this.mMatchConstraintPercentWidth = f;
        if(f > 0.0f && f < 1.0f && v == 0) {
            this.mMatchConstraintDefaultWidth = 2;
        }
    }

    public void setHorizontalWeight(float f) {
        this.mWeight[0] = f;
    }

    public void setInPlaceholder(boolean z) {
        this.n = z;
    }

    public void setInVirtualLayout(boolean z) {
        this.o = z;
    }

    public void setLastMeasureSpec(int v, int v1) {
        this.p = v;
        this.q = v1;
        this.setMeasureRequested(false);
    }

    public void setLength(int v, int v1) {
        if(v1 == 0) {
            this.setWidth(v);
            return;
        }
        if(v1 == 1) {
            this.setHeight(v);
        }
    }

    public void setMaxHeight(int v) {
        this.l[1] = v;
    }

    public void setMaxWidth(int v) {
        this.l[0] = v;
    }

    public void setMeasureRequested(boolean z) {
        this.a = z;
    }

    public void setMinHeight(int v) {
        if(v < 0) {
            this.E = 0;
            return;
        }
        this.E = v;
    }

    public void setMinWidth(int v) {
        if(v < 0) {
            this.D = 0;
            return;
        }
        this.D = v;
    }

    public void setOffset(int v, int v1) {
        this.A = v;
        this.B = v1;
    }

    public void setOrigin(int v, int v1) {
        this.y = v;
        this.z = v1;
    }

    public void setParent(f f0) {
        this.mParent = f0;
    }

    public void setType(String s) {
        this.M = s;
    }

    public void setVerticalBiasPercent(float f) {
        this.G = f;
    }

    public void setVerticalChainStyle(int v) {
        this.O = v;
    }

    public void setVerticalDimension(int v, int v1) {
        this.z = v;
        int v2 = v1 - v;
        this.w = v2;
        int v3 = this.E;
        if(v2 < v3) {
            this.w = v3;
        }
    }

    public void setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0) {
        this.mListDimensionBehaviors[1] = constraintWidget$DimensionBehaviour0;
    }

    public void setVerticalMatchStyle(int v, int v1, int v2, float f) {
        this.mMatchConstraintDefaultHeight = v;
        this.mMatchConstraintMinHeight = v1;
        if(v2 == 0x7FFFFFFF) {
            v2 = 0;
        }
        this.mMatchConstraintMaxHeight = v2;
        this.mMatchConstraintPercentHeight = f;
        if(f > 0.0f && f < 1.0f && v == 0) {
            this.mMatchConstraintDefaultHeight = 2;
        }
    }

    public void setVerticalWeight(float f) {
        this.mWeight[1] = f;
    }

    public void setVisibility(int v) {
        this.J = v;
    }

    public void setWidth(int v) {
        this.v = v;
        int v1 = this.D;
        if(v < v1) {
            this.v = v1;
        }
    }

    public void setWidthWrapContent(boolean z) {
        this.mIsWidthWrapContent = z;
    }

    public void setWrapBehaviorInParent(int v) {
        if(v >= 0 && v <= 3) {
            this.i = v;
        }
    }

    public void setX(int v) {
        this.y = v;
    }

    public void setY(int v) {
        this.z = v;
    }

    public void setupDimensionRatio(boolean z, boolean z1, boolean z2, boolean z3) {
        if(this.j == -1) {
            if(z2 && !z3) {
                this.j = 0;
            }
            else if(!z2 && z3) {
                this.j = 1;
                if(this.x == -1) {
                    this.k = 1.0f / this.k;
                }
            }
        }
        if(this.j == 0 && (!this.mTop.isConnected() || !this.mBottom.isConnected())) {
            this.j = 1;
        }
        else if(this.j == 1 && (!this.mLeft.isConnected() || !this.mRight.isConnected())) {
            this.j = 0;
        }
        if(this.j == -1 && (!this.mTop.isConnected() || !this.mBottom.isConnected() || !this.mLeft.isConnected() || !this.mRight.isConnected())) {
            if(this.mTop.isConnected() && this.mBottom.isConnected()) {
                this.j = 0;
            }
            else if(this.mLeft.isConnected() && this.mRight.isConnected()) {
                this.k = 1.0f / this.k;
                this.j = 1;
            }
        }
        if(this.j == -1) {
            int v = this.mMatchConstraintMinWidth;
            if(v > 0 && this.mMatchConstraintMinHeight == 0) {
                this.j = 0;
                return;
            }
            if(v == 0 && this.mMatchConstraintMinHeight > 0) {
                this.k = 1.0f / this.k;
                this.j = 1;
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        String s = "";
        stringBuilder0.append((this.M == null ? "" : j0.r(new StringBuilder("type: "), this.M, " ")));
        if(this.L != null) {
            s = j0.r(new StringBuilder("id: "), this.L, " ");
        }
        stringBuilder0.append(s);
        stringBuilder0.append("(");
        stringBuilder0.append(this.y);
        stringBuilder0.append(", ");
        stringBuilder0.append(this.z);
        stringBuilder0.append(") - (");
        stringBuilder0.append(this.v);
        stringBuilder0.append(" x ");
        return B.e.l(this.w, ")", stringBuilder0);
    }

    public void updateFromRuns(boolean z, boolean z1) {
        int v = z & this.mHorizontalRun.isResolved();
        int v1 = z1 & this.mVerticalRun.isResolved();
        int v2 = this.mHorizontalRun.start.value;
        int v3 = this.mVerticalRun.start.value;
        int v4 = this.mHorizontalRun.end.value;
        int v5 = this.mVerticalRun.end.value;
        if(v4 - v2 < 0 || v5 - v3 < 0 || (v2 == 0x80000000 || v2 == 0x7FFFFFFF) || (v3 == 0x80000000 || v3 == 0x7FFFFFFF) || (v4 == 0x80000000 || v4 == 0x7FFFFFFF) || (v5 == 0x80000000 || v5 == 0x7FFFFFFF)) {
            v4 = 0;
            v2 = 0;
            v5 = 0;
            v3 = 0;
        }
        int v6 = v4 - v2;
        int v7 = v5 - v3;
        if(v != 0) {
            this.y = v2;
        }
        if(v1 != 0) {
            this.z = v3;
        }
        if(this.J == 8) {
            this.v = 0;
            this.w = 0;
            return;
        }
        if(v != 0) {
            if(this.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.FIXED) {
                int v8 = this.v;
                if(v6 < v8) {
                    v6 = v8;
                }
            }
            this.v = v6;
            int v9 = this.D;
            if(v6 < v9) {
                this.v = v9;
            }
        }
        if(v1 != 0) {
            if(this.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.FIXED) {
                int v10 = this.w;
                if(v7 < v10) {
                    v7 = v10;
                }
            }
            this.w = v7;
            int v11 = this.E;
            if(v7 < v11) {
                this.w = v11;
            }
        }
    }

    public void updateFromSolver(j0.g g0, boolean z) {
        int v = g0.getObjectVariableValue(this.mLeft);
        int v1 = g0.getObjectVariableValue(this.mTop);
        int v2 = g0.getObjectVariableValue(this.mRight);
        int v3 = g0.getObjectVariableValue(this.mBottom);
        if(z) {
            o o0 = this.mHorizontalRun;
            if(o0 != null) {
                androidx.constraintlayout.core.widgets.analyzer.h h0 = o0.start;
                if(h0.resolved) {
                    androidx.constraintlayout.core.widgets.analyzer.h h1 = o0.end;
                    if(h1.resolved) {
                        v = h0.value;
                        v2 = h1.value;
                    }
                }
            }
        }
        if(z) {
            r r0 = this.mVerticalRun;
            if(r0 != null) {
                androidx.constraintlayout.core.widgets.analyzer.h h2 = r0.start;
                if(h2.resolved) {
                    androidx.constraintlayout.core.widgets.analyzer.h h3 = r0.end;
                    if(h3.resolved) {
                        v1 = h2.value;
                        v3 = h3.value;
                    }
                }
            }
        }
        if(v2 - v < 0 || v3 - v1 < 0 || (v == 0x80000000 || v == 0x7FFFFFFF) || (v1 == 0x80000000 || v1 == 0x7FFFFFFF) || (v2 == 0x80000000 || v2 == 0x7FFFFFFF) || (v3 == 0x80000000 || v3 == 0x7FFFFFFF)) {
            v = 0;
            v3 = 0;
            v1 = 0;
            v2 = 0;
        }
        this.setFrame(v, v1, v2, v3);
    }
}

