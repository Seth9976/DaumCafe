package n0;

import androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour;
import androidx.constraintlayout.core.widgets.analyzer.b;
import androidx.constraintlayout.core.widgets.analyzer.c;
import androidx.constraintlayout.core.widgets.analyzer.d;
import androidx.constraintlayout.core.widgets.analyzer.j;
import j0.h;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public final class g extends q {
    public final d T;
    public int U;
    public c V;
    public boolean W;
    public final j0.g X;
    public int Y;
    public int Z;
    public n0.c[] a0;
    public n0.c[] b0;
    public int c0;
    public boolean d0;
    public boolean e0;
    public WeakReference f0;
    public WeakReference g0;
    public WeakReference h0;
    public WeakReference i0;
    public final HashSet j0;
    public androidx.constraintlayout.core.widgets.analyzer.g mDependencyGraph;
    public boolean mGroupsWrapOptimized;
    public int mHorizontalChainsSize;
    public boolean mHorizontalWrapOptimized;
    public b mMeasure;
    public h mMetrics;
    public boolean mSkipSolver;
    public int mVerticalChainsSize;
    public boolean mVerticalWrapOptimized;
    public int mWrapFixedHeight;
    public int mWrapFixedWidth;

    public g() {
        super();
        this.T = new d(this);
        this.mDependencyGraph = new androidx.constraintlayout.core.widgets.analyzer.g(this);
        this.V = null;
        this.W = false;
        this.X = new j0.g();
        this.mHorizontalChainsSize = 0;
        this.mVerticalChainsSize = 0;
        this.a0 = new n0.c[4];
        this.b0 = new n0.c[4];
        this.mGroupsWrapOptimized = false;
        this.mHorizontalWrapOptimized = false;
        this.mVerticalWrapOptimized = false;
        this.mWrapFixedWidth = 0;
        this.mWrapFixedHeight = 0;
        this.c0 = 0x101;
        this.mSkipSolver = false;
        this.d0 = false;
        this.e0 = false;
        this.f0 = null;
        this.g0 = null;
        this.h0 = null;
        this.i0 = null;
        this.j0 = new HashSet();
        this.mMeasure = new b();
    }

    public g(int v, int v1) {
        super(v, v1);
        this.T = new d(this);
        this.mDependencyGraph = new androidx.constraintlayout.core.widgets.analyzer.g(this);
        this.V = null;
        this.W = false;
        this.X = new j0.g();
        this.mHorizontalChainsSize = 0;
        this.mVerticalChainsSize = 0;
        this.a0 = new n0.c[4];
        this.b0 = new n0.c[4];
        this.mGroupsWrapOptimized = false;
        this.mHorizontalWrapOptimized = false;
        this.mVerticalWrapOptimized = false;
        this.mWrapFixedWidth = 0;
        this.mWrapFixedHeight = 0;
        this.c0 = 0x101;
        this.mSkipSolver = false;
        this.d0 = false;
        this.e0 = false;
        this.f0 = null;
        this.g0 = null;
        this.h0 = null;
        this.i0 = null;
        this.j0 = new HashSet();
        this.mMeasure = new b();
    }

    public g(int v, int v1, int v2, int v3) {
        super(v, v1, v2, v3);
        this.T = new d(this);
        this.mDependencyGraph = new androidx.constraintlayout.core.widgets.analyzer.g(this);
        this.V = null;
        this.W = false;
        this.X = new j0.g();
        this.mHorizontalChainsSize = 0;
        this.mVerticalChainsSize = 0;
        this.a0 = new n0.c[4];
        this.b0 = new n0.c[4];
        this.mGroupsWrapOptimized = false;
        this.mHorizontalWrapOptimized = false;
        this.mVerticalWrapOptimized = false;
        this.mWrapFixedWidth = 0;
        this.mWrapFixedHeight = 0;
        this.c0 = 0x101;
        this.mSkipSolver = false;
        this.d0 = false;
        this.e0 = false;
        this.f0 = null;
        this.g0 = null;
        this.h0 = null;
        this.i0 = null;
        this.j0 = new HashSet();
        this.mMeasure = new b();
    }

    public g(String s, int v, int v1) {
        super(v, v1);
        this.T = new d(this);
        this.mDependencyGraph = new androidx.constraintlayout.core.widgets.analyzer.g(this);
        this.V = null;
        this.W = false;
        this.X = new j0.g();
        this.mHorizontalChainsSize = 0;
        this.mVerticalChainsSize = 0;
        this.a0 = new n0.c[4];
        this.b0 = new n0.c[4];
        this.mGroupsWrapOptimized = false;
        this.mHorizontalWrapOptimized = false;
        this.mVerticalWrapOptimized = false;
        this.mWrapFixedWidth = 0;
        this.mWrapFixedHeight = 0;
        this.c0 = 0x101;
        this.mSkipSolver = false;
        this.d0 = false;
        this.e0 = false;
        this.f0 = null;
        this.g0 = null;
        this.h0 = null;
        this.i0 = null;
        this.j0 = new HashSet();
        this.mMeasure = new b();
        this.setDebugName(s);
    }

    public boolean addChildrenToSolver(j0.g g0) {
        boolean z = this.optimizeFor(0x40);
        this.addToSolver(g0, z);
        int v = this.mChildren.size();
        boolean z1 = false;
        for(int v1 = 0; v1 < v; ++v1) {
            f f0 = (f)this.mChildren.get(v1);
            f0.u[0] = false;
            f0.u[1] = false;
            if(f0 instanceof a) {
                z1 = true;
            }
        }
        if(z1) {
            for(int v2 = 0; v2 < v; ++v2) {
                f f1 = (f)this.mChildren.get(v2);
                if(f1 instanceof a) {
                    a a0 = (a)f1;
                    for(int v3 = 0; v3 < a0.mWidgetsCount; ++v3) {
                        f f2 = a0.mWidgets[v3];
                        if(a0.U || f2.allowedInBarrier()) {
                            int v4 = a0.T;
                            if(v4 == 0 || v4 == 1) {
                                f2.u[0] = true;
                            }
                            else if(v4 == 2 || v4 == 3) {
                                f2.u[1] = true;
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet0 = this.j0;
        hashSet0.clear();
        for(int v5 = 0; v5 < v; ++v5) {
            f f3 = (f)this.mChildren.get(v5);
            f3.getClass();
            boolean z2 = f3 instanceof p;
            if(z2 || f3 instanceof k) {
                if(z2) {
                    hashSet0.add(f3);
                }
                else {
                    f3.addToSolver(g0, z);
                }
            }
        }
        while(hashSet0.size() > 0) {
            int v6 = hashSet0.size();
            for(Object object0: hashSet0) {
                p p0 = (p)(((f)object0));
                if(p0.contains(hashSet0)) {
                    p0.addToSolver(g0, z);
                    hashSet0.remove(p0);
                    break;
                }
                if(false) {
                    break;
                }
            }
            if(v6 == hashSet0.size()) {
                for(Object object1: hashSet0) {
                    ((f)object1).addToSolver(g0, z);
                }
                hashSet0.clear();
            }
        }
        if(j0.g.USE_DEPENDENCY_ORDERING) {
            HashSet hashSet1 = new HashSet();
            for(int v7 = 0; v7 < v; ++v7) {
                f f4 = (f)this.mChildren.get(v7);
                f4.getClass();
                if(!(f4 instanceof p) && !(f4 instanceof k)) {
                    hashSet1.add(f4);
                }
            }
            this.addChildrenToSolverByDependency(this, g0, hashSet1, (this.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT ? 0 : 1), false);
            for(Object object2: hashSet1) {
                n.a(this, g0, ((f)object2));
                ((f)object2).addToSolver(g0, z);
            }
        }
        else {
            for(int v8 = 0; v8 < v; ++v8) {
                f f5 = (f)this.mChildren.get(v8);
                if(f5 instanceof g) {
                    ConstraintWidget.DimensionBehaviour[] arr_constraintWidget$DimensionBehaviour = f5.mListDimensionBehaviors;
                    ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0 = arr_constraintWidget$DimensionBehaviour[0];
                    ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour1 = arr_constraintWidget$DimensionBehaviour[1];
                    ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    if(constraintWidget$DimensionBehaviour0 == constraintWidget$DimensionBehaviour2) {
                        f5.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
                    }
                    if(constraintWidget$DimensionBehaviour1 == constraintWidget$DimensionBehaviour2) {
                        f5.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
                    }
                    f5.addToSolver(g0, z);
                    if(constraintWidget$DimensionBehaviour0 == constraintWidget$DimensionBehaviour2) {
                        f5.setHorizontalDimensionBehaviour(constraintWidget$DimensionBehaviour0);
                    }
                    if(constraintWidget$DimensionBehaviour1 == constraintWidget$DimensionBehaviour2) {
                        f5.setVerticalDimensionBehaviour(constraintWidget$DimensionBehaviour1);
                    }
                }
                else {
                    n.a(this, g0, f5);
                    if(!(f5 instanceof p) && !(f5 instanceof k)) {
                        f5.addToSolver(g0, z);
                    }
                }
            }
        }
        if(this.mHorizontalChainsSize > 0) {
            n0.b.applyChainConstraints(this, g0, null, 0);
        }
        if(this.mVerticalChainsSize > 0) {
            n0.b.applyChainConstraints(this, g0, null, 1);
        }
        return true;
    }

    public void addHorizontalWrapMaxVariable(n0.d d0) {
        if(this.i0 == null || this.i0.get() == null || d0.getFinalValue() > ((n0.d)this.i0.get()).getFinalValue()) {
            this.i0 = new WeakReference(d0);
        }
    }

    public void addHorizontalWrapMinVariable(n0.d d0) {
        if(this.g0 == null || this.g0.get() == null || d0.getFinalValue() > ((n0.d)this.g0.get()).getFinalValue()) {
            this.g0 = new WeakReference(d0);
        }
    }

    public void defineTerminalWidgets() {
        this.mDependencyGraph.defineTerminalWidgets(this.getHorizontalDimensionBehaviour(), this.getVerticalDimensionBehaviour());
    }

    public boolean directMeasure(boolean z) {
        return this.mDependencyGraph.directMeasure(z);
    }

    public boolean directMeasureSetup(boolean z) {
        return this.mDependencyGraph.directMeasureSetup(z);
    }

    public boolean directMeasureWithOrientation(boolean z, int v) {
        return this.mDependencyGraph.directMeasureWithOrientation(z, v);
    }

    public void fillMetrics(h h0) {
        this.mMetrics = h0;
        this.X.fillMetrics(h0);
    }

    public ArrayList getHorizontalGuidelines() {
        ArrayList arrayList0 = new ArrayList();
        int v = this.mChildren.size();
        for(int v1 = 0; v1 < v; ++v1) {
            f f0 = (f)this.mChildren.get(v1);
            if(f0 instanceof k && ((k)f0).getOrientation() == 0) {
                arrayList0.add(((k)f0));
            }
        }
        return arrayList0;
    }

    public c getMeasurer() {
        return this.V;
    }

    public int getOptimizationLevel() {
        return this.c0;
    }

    @Override  // n0.f
    public void getSceneString(StringBuilder stringBuilder0) {
        stringBuilder0.append(this.stringId + ":{\n");
        stringBuilder0.append("  actualWidth:" + this.v);
        stringBuilder0.append("\n");
        stringBuilder0.append("  actualHeight:" + this.w);
        stringBuilder0.append("\n");
        for(Object object0: this.getChildren()) {
            ((f)object0).getSceneString(stringBuilder0);
            stringBuilder0.append(",\n");
        }
        stringBuilder0.append("}");
    }

    public j0.g getSystem() {
        return this.X;
    }

    @Override  // n0.f
    public String getType() {
        return "ConstraintLayout";
    }

    public ArrayList getVerticalGuidelines() {
        ArrayList arrayList0 = new ArrayList();
        int v = this.mChildren.size();
        for(int v1 = 0; v1 < v; ++v1) {
            f f0 = (f)this.mChildren.get(v1);
            if(f0 instanceof k && ((k)f0).getOrientation() == 1) {
                arrayList0.add(((k)f0));
            }
        }
        return arrayList0;
    }

    public boolean handlesInternalConstraints() {
        return false;
    }

    public void invalidateGraph() {
        this.mDependencyGraph.invalidateGraph();
    }

    public void invalidateMeasures() {
        this.mDependencyGraph.invalidateMeasures();
    }

    public boolean isHeightMeasuredTooSmall() {
        return this.e0;
    }

    public boolean isRtl() {
        return this.W;
    }

    public boolean isWidthMeasuredTooSmall() {
        return this.d0;
    }

    public final void k(f f0, int v) {
        switch(v) {
            case 0: {
                n0.c[] arr_c = this.b0;
                if(this.mHorizontalChainsSize + 1 >= arr_c.length) {
                    this.b0 = (n0.c[])Arrays.copyOf(arr_c, arr_c.length * 2);
                }
                n0.c[] arr_c1 = this.b0;
                int v1 = this.mHorizontalChainsSize;
                arr_c1[v1] = new n0.c(f0, 0, this.isRtl());
                ++this.mHorizontalChainsSize;
                return;
            }
            case 1: {
                n0.c[] arr_c2 = this.a0;
                if(this.mVerticalChainsSize + 1 >= arr_c2.length) {
                    this.a0 = (n0.c[])Arrays.copyOf(arr_c2, arr_c2.length * 2);
                }
                n0.c[] arr_c3 = this.a0;
                int v2 = this.mVerticalChainsSize;
                arr_c3[v2] = new n0.c(f0, 1, this.isRtl());
                ++this.mVerticalChainsSize;
            }
        }
    }

    @Override  // n0.q
    public void layout() {
        boolean z6;
        int v21;
        boolean z5;
        int v18;
        boolean z4;
        ArrayList arrayList1;
        int v11;
        j0.n n1;
        j0.n n0;
        int v6;
        int v5;
        int v4;
        this.y = 0;
        this.z = 0;
        this.d0 = false;
        this.e0 = false;
        int v = this.mChildren.size();
        int v1 = Math.max(0, this.getWidth());
        int v2 = Math.max(0, this.getHeight());
        ConstraintWidget.DimensionBehaviour[] arr_constraintWidget$DimensionBehaviour = this.mListDimensionBehaviors;
        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0 = arr_constraintWidget$DimensionBehaviour[1];
        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour1 = arr_constraintWidget$DimensionBehaviour[0];
        h h0 = this.mMetrics;
        if(h0 != null) {
            ++h0.layouts;
        }
        if(this.U == 0 && n.enabled(this.c0, 1)) {
            j.solvingPass(this, this.getMeasurer());
            for(int v3 = 0; v3 < v; ++v3) {
                f f0 = (f)this.mChildren.get(v3);
                if(f0.isMeasureRequested() && !(f0 instanceof k) && !(f0 instanceof a) && !(f0 instanceof p) && !f0.isInVirtualLayout()) {
                    ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour2 = f0.getDimensionBehaviour(0);
                    ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour3 = f0.getDimensionBehaviour(1);
                    if(constraintWidget$DimensionBehaviour2 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || f0.mMatchConstraintDefaultWidth == 1 || constraintWidget$DimensionBehaviour3 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || f0.mMatchConstraintDefaultHeight == 1) {
                        b b0 = new b();
                        g.measure(0, f0, this.V, b0, b.SELF_DIMENSIONS);
                    }
                }
            }
        }
        if(v > 2) {
            ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if((constraintWidget$DimensionBehaviour1 == constraintWidget$DimensionBehaviour4 || constraintWidget$DimensionBehaviour0 == constraintWidget$DimensionBehaviour4) && n.enabled(this.c0, 0x400) && androidx.constraintlayout.core.widgets.analyzer.k.simpleSolvingPass(this, this.getMeasurer())) {
                if(constraintWidget$DimensionBehaviour1 == constraintWidget$DimensionBehaviour4) {
                    if(v1 >= this.getWidth() || v1 <= 0) {
                        v1 = this.getWidth();
                    }
                    else {
                        this.setWidth(v1);
                        this.d0 = true;
                    }
                }
                if(constraintWidget$DimensionBehaviour0 == constraintWidget$DimensionBehaviour4) {
                    if(v2 >= this.getHeight() || v2 <= 0) {
                        v2 = this.getHeight();
                    }
                    else {
                        this.setHeight(v2);
                        this.e0 = true;
                    }
                }
                v4 = v2;
                v5 = v1;
                v6 = 1;
                goto label_48;
            }
            goto label_45;
        }
        else {
        label_45:
            v4 = v2;
            v5 = v1;
            v6 = 0;
        }
    label_48:
        boolean z = this.optimizeFor(0x40) || this.optimizeFor(0x80);
        j0.g g0 = this.X;
        g0.graphOptimizer = false;
        g0.newgraphOptimizer = false;
        if(this.c0 != 0 && z) {
            g0.newgraphOptimizer = true;
        }
        ArrayList arrayList0 = this.mChildren;
        boolean z1 = this.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || this.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        this.mHorizontalChainsSize = 0;
        this.mVerticalChainsSize = 0;
        for(int v7 = 0; v7 < v; ++v7) {
            f f1 = (f)this.mChildren.get(v7);
            if(f1 instanceof q) {
                ((q)f1).layout();
            }
        }
        boolean z2 = this.optimizeFor(0x40);
        int v8 = v6;
        int v9 = 0;
        boolean z3 = true;
        while(z3) {
            try {
                g0.reset();
                this.mHorizontalChainsSize = 0;
                this.mVerticalChainsSize = 0;
                this.createObjectVariables(g0);
                for(int v10 = 0; v10 < v; ++v10) {
                    ((f)this.mChildren.get(v10)).createObjectVariables(g0);
                }
                z3 = this.addChildrenToSolver(g0);
                if(this.f0 == null || this.f0.get() == null) {
                    goto label_94;
                }
                else {
                    n0.d d0 = (n0.d)this.f0.get();
                    n0 = g0.createObjectVariable(this.mTop);
                    n1 = this.X.createObjectVariable(d0);
                    v11 = v8;
                    arrayList1 = arrayList0;
                    goto label_91;
                }
                goto label_96;
            }
            catch(Exception exception0) {
                v11 = v8;
                arrayList1 = arrayList0;
                goto label_118;
            }
            try {
            label_91:
                this.X.addGreaterThan(n1, n0, 0, 5);
                this.f0 = null;
                goto label_96;
            label_94:
                v11 = v8;
                arrayList1 = arrayList0;
            label_96:
                if(this.h0 != null && this.h0.get() != null) {
                    n0.d d1 = (n0.d)this.h0.get();
                    j0.n n2 = g0.createObjectVariable(this.mBottom);
                    j0.n n3 = this.X.createObjectVariable(d1);
                    this.X.addGreaterThan(n2, n3, 0, 5);
                    this.h0 = null;
                }
                if(this.g0 != null && this.g0.get() != null) {
                    n0.d d2 = (n0.d)this.g0.get();
                    j0.n n4 = g0.createObjectVariable(this.mLeft);
                    j0.n n5 = this.X.createObjectVariable(d2);
                    this.X.addGreaterThan(n5, n4, 0, 5);
                    this.g0 = null;
                }
                if(this.i0 != null && this.i0.get() != null) {
                    n0.d d3 = (n0.d)this.i0.get();
                    j0.n n6 = g0.createObjectVariable(this.mRight);
                    j0.n n7 = this.X.createObjectVariable(d3);
                    this.X.addGreaterThan(n6, n7, 0, 5);
                    this.i0 = null;
                }
                if(z3) {
                    g0.minimize();
                }
                goto label_120;
            }
            catch(Exception exception0) {
            }
        label_118:
            exception0.printStackTrace();
            System.out.println("EXCEPTION : " + exception0);
        label_120:
            boolean[] arr_z = n.a;
            if(z3) {
                z4 = this.updateChildrenFromSolver(g0, arr_z);
            }
            else {
                this.updateFromSolver(g0, z2);
                for(int v12 = 0; v12 < v; ++v12) {
                    ((f)this.mChildren.get(v12)).updateFromSolver(g0, z2);
                }
                z4 = false;
            }
            if(!z1 || v9 + 1 >= 8 || !arr_z[2]) {
                v18 = v11;
            }
            else {
                int v14 = 0;
                int v15 = 0;
                for(int v13 = 0; v13 < v; ++v13) {
                    f f2 = (f)this.mChildren.get(v13);
                    v14 = Math.max(v14, f2.getWidth() + f2.y);
                    v15 = Math.max(v15, f2.getHeight() + f2.z);
                }
                int v16 = Math.max(this.D, v14);
                int v17 = Math.max(this.E, v15);
                ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if(constraintWidget$DimensionBehaviour1 == constraintWidget$DimensionBehaviour5 && this.getWidth() < v16) {
                    this.setWidth(v16);
                    this.mListDimensionBehaviors[0] = constraintWidget$DimensionBehaviour5;
                    z4 = true;
                    v11 = 1;
                }
                if(constraintWidget$DimensionBehaviour0 == constraintWidget$DimensionBehaviour5 && this.getHeight() < v17) {
                    this.setHeight(v17);
                    this.mListDimensionBehaviors[1] = constraintWidget$DimensionBehaviour5;
                    z4 = true;
                    v18 = 1;
                }
            }
            int v19 = Math.max(this.D, this.getWidth());
            if(v19 > this.getWidth()) {
                this.setWidth(v19);
                this.mListDimensionBehaviors[0] = ConstraintWidget.DimensionBehaviour.FIXED;
                z4 = true;
                v18 = 1;
            }
            int v20 = Math.max(this.E, this.getHeight());
            if(v20 > this.getHeight()) {
                this.setHeight(v20);
                this.mListDimensionBehaviors[1] = ConstraintWidget.DimensionBehaviour.FIXED;
                z5 = true;
                v21 = 1;
            }
            else {
                z5 = z4;
                v21 = v18;
            }
            if(v21 == 0) {
                ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if(this.mListDimensionBehaviors[0] == constraintWidget$DimensionBehaviour6 && v5 > 0 && this.getWidth() > v5) {
                    this.d0 = true;
                    this.mListDimensionBehaviors[0] = ConstraintWidget.DimensionBehaviour.FIXED;
                    this.setWidth(v5);
                    z5 = true;
                    v21 = 1;
                }
                if(this.mListDimensionBehaviors[1] == constraintWidget$DimensionBehaviour6 && v4 > 0 && this.getHeight() > v4) {
                    this.e0 = true;
                    this.mListDimensionBehaviors[1] = ConstraintWidget.DimensionBehaviour.FIXED;
                    this.setHeight(v4);
                    z6 = true;
                    v8 = 1;
                }
            }
            else {
                v8 = v21;
                z6 = z5;
            }
            z3 = v9 + 1 <= 8 ? z6 : false;
            ++v9;
            arrayList0 = arrayList1;
        }
        this.mChildren = arrayList0;
        if(v8 != 0) {
            ConstraintWidget.DimensionBehaviour[] arr_constraintWidget$DimensionBehaviour1 = this.mListDimensionBehaviors;
            arr_constraintWidget$DimensionBehaviour1[0] = constraintWidget$DimensionBehaviour1;
            arr_constraintWidget$DimensionBehaviour1[1] = constraintWidget$DimensionBehaviour0;
        }
        this.resetSolverVariables(g0.getCache());
    }

    public static boolean measure(int v, f f0, c c0, b b0, int v1) {
        int v3;
        int v2;
        if(c0 == null) {
            return false;
        }
        if(f0.getVisibility() != 8 && !(f0 instanceof k) && !(f0 instanceof a)) {
            b0.horizontalBehavior = f0.getHorizontalDimensionBehaviour();
            b0.verticalBehavior = f0.getVerticalDimensionBehaviour();
            b0.horizontalDimension = f0.getWidth();
            b0.verticalDimension = f0.getHeight();
            b0.measuredNeedsSolverPass = false;
            b0.measureStrategy = v1;
            boolean z = b0.horizontalBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            boolean z1 = b0.verticalBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            boolean z2 = z && f0.mDimensionRatio > 0.0f;
            boolean z3 = z1 && f0.mDimensionRatio > 0.0f;
            if(z && f0.hasDanglingDimension(0) && f0.mMatchConstraintDefaultWidth == 0 && !z2) {
                b0.horizontalBehavior = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if(z1 && f0.mMatchConstraintDefaultHeight == 0) {
                    b0.horizontalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
                }
                z = false;
            }
            if(z1 && f0.hasDanglingDimension(1) && f0.mMatchConstraintDefaultHeight == 0 && !z3) {
                b0.verticalBehavior = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if(z && f0.mMatchConstraintDefaultWidth == 0) {
                    b0.verticalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
                }
                z1 = false;
            }
            if(f0.isResolvedHorizontally()) {
                b0.horizontalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
                z = false;
            }
            if(f0.isResolvedVertically()) {
                b0.verticalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
                z1 = false;
            }
            if(z2) {
                if(f0.mResolvedMatchConstraintDefault[0] == 4) {
                    b0.horizontalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
                }
                else if(!z1) {
                    ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0 = ConstraintWidget.DimensionBehaviour.FIXED;
                    if(b0.verticalBehavior == constraintWidget$DimensionBehaviour0) {
                        v2 = b0.verticalDimension;
                    }
                    else {
                        b0.horizontalBehavior = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                        ((androidx.constraintlayout.widget.f)c0).measure(f0, b0);
                        v2 = b0.measuredHeight;
                    }
                    b0.horizontalBehavior = constraintWidget$DimensionBehaviour0;
                    b0.horizontalDimension = (int)(f0.getDimensionRatio() * ((float)v2));
                }
            }
            if(z3) {
                if(f0.mResolvedMatchConstraintDefault[1] == 4) {
                    b0.verticalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
                }
                else if(!z) {
                    ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour1 = ConstraintWidget.DimensionBehaviour.FIXED;
                    if(b0.horizontalBehavior == constraintWidget$DimensionBehaviour1) {
                        v3 = b0.horizontalDimension;
                    }
                    else {
                        b0.verticalBehavior = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                        ((androidx.constraintlayout.widget.f)c0).measure(f0, b0);
                        v3 = b0.measuredWidth;
                    }
                    b0.verticalBehavior = constraintWidget$DimensionBehaviour1;
                    b0.verticalDimension = f0.getDimensionRatioSide() == -1 ? ((int)(((float)v3) / f0.getDimensionRatio())) : ((int)(f0.getDimensionRatio() * ((float)v3)));
                }
            }
            ((androidx.constraintlayout.widget.f)c0).measure(f0, b0);
            f0.setWidth(b0.measuredWidth);
            f0.setHeight(b0.measuredHeight);
            f0.setHasBaseline(b0.measuredHasBaseline);
            f0.setBaselineDistance(b0.measuredBaseline);
            b0.measureStrategy = b.SELF_DIMENSIONS;
            return b0.measuredNeedsSolverPass;
        }
        b0.measuredWidth = 0;
        b0.measuredHeight = 0;
        return false;
    }

    public long measure(int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7, int v8) {
        this.Y = v7;
        this.Z = v8;
        return this.T.solverMeasure(this, v, v7, v8, v1, v2, v3, v4, v5, v6);
    }

    public boolean optimizeFor(int v) {
        return (this.c0 & v) == v;
    }

    @Override  // n0.q
    public void reset() {
        this.X.reset();
        this.Y = 0;
        this.Z = 0;
        this.mSkipSolver = false;
        super.reset();
    }

    public void setMeasurer(c c0) {
        this.V = c0;
        this.mDependencyGraph.setMeasurer(c0);
    }

    public void setOptimizationLevel(int v) {
        this.c0 = v;
        j0.g.USE_DEPENDENCY_ORDERING = this.optimizeFor(0x200);
    }

    public void setPadding(int v, int v1, int v2, int v3) {
        this.Y = v;
        this.Z = v1;
    }

    public void setPass(int v) {
        this.U = v;
    }

    public void setRtl(boolean z) {
        this.W = z;
    }

    public boolean updateChildrenFromSolver(j0.g g0, boolean[] arr_z) {
        arr_z[2] = false;
        boolean z = this.optimizeFor(0x40);
        this.updateFromSolver(g0, z);
        int v1 = this.mChildren.size();
        boolean z1 = false;
        for(int v = 0; v < v1; ++v) {
            f f0 = (f)this.mChildren.get(v);
            f0.updateFromSolver(g0, z);
            if(f0.hasDimensionOverride()) {
                z1 = true;
            }
        }
        return z1;
    }

    @Override  // n0.f
    public void updateFromRuns(boolean z, boolean z1) {
        super.updateFromRuns(z, z1);
        int v = this.mChildren.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ((f)this.mChildren.get(v1)).updateFromRuns(z, z1);
        }
    }

    public void updateHierarchy() {
        this.T.updateHierarchy(this);
    }
}

