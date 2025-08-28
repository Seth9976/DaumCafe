package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import n0.a;
import n0.k;
import n0.m;

public final class g {
    public final n0.g a;
    public boolean b;
    public boolean c;
    public final n0.g d;
    public final ArrayList e;
    public c f;
    public final b g;
    public final ArrayList h;

    public g(n0.g g0) {
        super();
        this.b = true;
        this.c = true;
        this.e = new ArrayList();
        new ArrayList();
        this.f = null;
        this.g = new b();
        this.h = new ArrayList();
        this.a = g0;
        this.d = g0;
    }

    public final void a(h h0, int v, h h1, ArrayList arrayList0, p p0) {
        v v1 = h0.a;
        if(v1.b == null && (v1 != this.a.mHorizontalRun && v1 != this.a.mVerticalRun)) {
            if(p0 == null) {
                p0 = new p();  // 初始化器: Ljava/lang/Object;-><init>()V
                p0.position = 0;
                p0.dual = false;
                p0.a = null;
                p0.b = new ArrayList();
                ++p.index;
                p0.a = v1;
                arrayList0.add(p0);
            }
            v1.b = p0;
            p0.add(v1);
            for(Object object0: v1.start.f) {
                f f0 = (f)object0;
                if(f0 instanceof h) {
                    this.a(((h)f0), v, h1, arrayList0, p0);
                }
            }
            for(Object object1: v1.end.f) {
                f f1 = (f)object1;
                if(f1 instanceof h) {
                    this.a(((h)f1), v, h1, arrayList0, p0);
                }
            }
            if(v == 1 && v1 instanceof r) {
                for(Object object2: ((r)v1).baseline.f) {
                    f f2 = (f)object2;
                    if(f2 instanceof h) {
                        this.a(((h)f2), 1, h1, arrayList0, p0);
                    }
                }
            }
            for(Object object3: v1.start.g) {
                if(((h)object3) == h1) {
                    p0.dual = true;
                }
                this.a(((h)object3), v, h1, arrayList0, p0);
            }
            for(Object object4: v1.end.g) {
                if(((h)object4) == h1) {
                    p0.dual = true;
                }
                this.a(((h)object4), v, h1, arrayList0, p0);
            }
            if(v == 1 && v1 instanceof r) {
                for(Object object5: ((r)v1).baseline.g) {
                    this.a(((h)object5), 1, h1, arrayList0, p0);
                }
            }
        }
    }

    public final void b(n0.g g0) {
        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour12;
        int v6;
        for(Object object0: g0.mChildren) {
            n0.f f0 = (n0.f)object0;
            ConstraintWidget.DimensionBehaviour[] arr_constraintWidget$DimensionBehaviour = f0.mListDimensionBehaviors;
            ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0 = arr_constraintWidget$DimensionBehaviour[0];
            ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour1 = arr_constraintWidget$DimensionBehaviour[1];
            if(f0.getVisibility() == 8) {
                f0.measured = true;
            }
            else {
                if(Float.compare(f0.mMatchConstraintPercentWidth, 1.0f) < 0 && constraintWidget$DimensionBehaviour0 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    f0.mMatchConstraintDefaultWidth = 2;
                }
                if(f0.mMatchConstraintPercentHeight < 1.0f && constraintWidget$DimensionBehaviour1 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    f0.mMatchConstraintDefaultHeight = 2;
                }
                if(Float.compare(f0.getDimensionRatio(), 0.0f) > 0) {
                    ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if(constraintWidget$DimensionBehaviour0 == constraintWidget$DimensionBehaviour2 && (constraintWidget$DimensionBehaviour1 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || constraintWidget$DimensionBehaviour1 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        f0.mMatchConstraintDefaultWidth = 3;
                    }
                    else if(constraintWidget$DimensionBehaviour1 == constraintWidget$DimensionBehaviour2 && (constraintWidget$DimensionBehaviour0 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || constraintWidget$DimensionBehaviour0 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        f0.mMatchConstraintDefaultHeight = 3;
                    }
                    else if(constraintWidget$DimensionBehaviour0 == constraintWidget$DimensionBehaviour2 && constraintWidget$DimensionBehaviour1 == constraintWidget$DimensionBehaviour2) {
                        if(f0.mMatchConstraintDefaultWidth == 0) {
                            f0.mMatchConstraintDefaultWidth = 3;
                        }
                        if(f0.mMatchConstraintDefaultHeight == 0) {
                            f0.mMatchConstraintDefaultHeight = 3;
                        }
                    }
                }
                ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if(constraintWidget$DimensionBehaviour0 == constraintWidget$DimensionBehaviour3 && f0.mMatchConstraintDefaultWidth == 1 && (f0.mLeft.mTarget == null || f0.mRight.mTarget == null)) {
                    constraintWidget$DimensionBehaviour0 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                }
                if(constraintWidget$DimensionBehaviour1 == constraintWidget$DimensionBehaviour3 && f0.mMatchConstraintDefaultHeight == 1 && (f0.mTop.mTarget == null || f0.mBottom.mTarget == null)) {
                    constraintWidget$DimensionBehaviour1 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                }
                f0.mHorizontalRun.c = constraintWidget$DimensionBehaviour0;
                int v = f0.mMatchConstraintDefaultWidth;
                f0.mHorizontalRun.matchConstraintsType = v;
                f0.mVerticalRun.c = constraintWidget$DimensionBehaviour1;
                int v1 = f0.mMatchConstraintDefaultHeight;
                f0.mVerticalRun.matchConstraintsType = v1;
                ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                if(constraintWidget$DimensionBehaviour0 != constraintWidget$DimensionBehaviour4 && constraintWidget$DimensionBehaviour0 != ConstraintWidget.DimensionBehaviour.FIXED && constraintWidget$DimensionBehaviour0 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || constraintWidget$DimensionBehaviour1 != constraintWidget$DimensionBehaviour4 && constraintWidget$DimensionBehaviour1 != ConstraintWidget.DimensionBehaviour.FIXED && constraintWidget$DimensionBehaviour1 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                    if(constraintWidget$DimensionBehaviour0 == constraintWidget$DimensionBehaviour3) {
                        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                        if(constraintWidget$DimensionBehaviour1 == constraintWidget$DimensionBehaviour5 || constraintWidget$DimensionBehaviour1 == ConstraintWidget.DimensionBehaviour.FIXED) {
                            if(v == 3) {
                                if(constraintWidget$DimensionBehaviour1 == constraintWidget$DimensionBehaviour5) {
                                    this.e(f0, constraintWidget$DimensionBehaviour5, 0, constraintWidget$DimensionBehaviour5, 0);
                                }
                                int v2 = f0.getHeight();
                                this.e(f0, ConstraintWidget.DimensionBehaviour.FIXED, ((int)(((float)v2) * f0.mDimensionRatio + 0.5f)), ConstraintWidget.DimensionBehaviour.FIXED, v2);
                                f0.mHorizontalRun.d.resolve(f0.getWidth());
                                f0.mVerticalRun.d.resolve(f0.getHeight());
                                f0.measured = true;
                                continue;
                            }
                            else if(v == 1) {
                                this.e(f0, constraintWidget$DimensionBehaviour5, 0, constraintWidget$DimensionBehaviour1, 0);
                                f0.mHorizontalRun.d.wrapValue = f0.getWidth();
                                continue;
                            }
                            else if(v == 2) {
                                ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour6 = g0.mListDimensionBehaviors[0];
                                ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour7 = ConstraintWidget.DimensionBehaviour.FIXED;
                                if(constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour7 || constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour4) {
                                    this.e(f0, constraintWidget$DimensionBehaviour7, ((int)(f0.mMatchConstraintPercentWidth * ((float)g0.getWidth()) + 0.5f)), constraintWidget$DimensionBehaviour1, f0.getHeight());
                                    f0.mHorizontalRun.d.resolve(f0.getWidth());
                                    f0.mVerticalRun.d.resolve(f0.getHeight());
                                    f0.measured = true;
                                    continue;
                                }
                            }
                            else if(f0.mListAnchors[0].mTarget == null || f0.mListAnchors[1].mTarget == null) {
                                this.e(f0, constraintWidget$DimensionBehaviour5, 0, constraintWidget$DimensionBehaviour1, 0);
                                f0.mHorizontalRun.d.resolve(f0.getWidth());
                                f0.mVerticalRun.d.resolve(f0.getHeight());
                                f0.measured = true;
                                continue;
                            }
                        }
                    }
                    if(constraintWidget$DimensionBehaviour1 == constraintWidget$DimensionBehaviour3) {
                        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour8 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                        if(constraintWidget$DimensionBehaviour0 == constraintWidget$DimensionBehaviour8 || constraintWidget$DimensionBehaviour0 == ConstraintWidget.DimensionBehaviour.FIXED) {
                            if(v1 == 3) {
                                if(constraintWidget$DimensionBehaviour0 == constraintWidget$DimensionBehaviour8) {
                                    this.e(f0, constraintWidget$DimensionBehaviour8, 0, constraintWidget$DimensionBehaviour8, 0);
                                }
                                int v3 = f0.getWidth();
                                this.e(f0, ConstraintWidget.DimensionBehaviour.FIXED, v3, ConstraintWidget.DimensionBehaviour.FIXED, ((int)(((float)v3) * (f0.getDimensionRatioSide() == -1 ? 1.0f / f0.mDimensionRatio : f0.mDimensionRatio) + 0.5f)));
                                f0.mHorizontalRun.d.resolve(f0.getWidth());
                                f0.mVerticalRun.d.resolve(f0.getHeight());
                                f0.measured = true;
                                continue;
                            }
                            else if(v1 == 1) {
                                this.e(f0, constraintWidget$DimensionBehaviour0, 0, constraintWidget$DimensionBehaviour8, 0);
                                f0.mVerticalRun.d.wrapValue = f0.getHeight();
                                continue;
                            }
                            else if(v1 == 2) {
                                ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour9 = g0.mListDimensionBehaviors[1];
                                ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour10 = ConstraintWidget.DimensionBehaviour.FIXED;
                                if(constraintWidget$DimensionBehaviour9 == constraintWidget$DimensionBehaviour10 || constraintWidget$DimensionBehaviour9 == constraintWidget$DimensionBehaviour4) {
                                    this.e(f0, constraintWidget$DimensionBehaviour0, f0.getWidth(), constraintWidget$DimensionBehaviour10, ((int)(f0.mMatchConstraintPercentHeight * ((float)g0.getHeight()) + 0.5f)));
                                    f0.mHorizontalRun.d.resolve(f0.getWidth());
                                    f0.mVerticalRun.d.resolve(f0.getHeight());
                                    f0.measured = true;
                                    continue;
                                }
                            }
                            else if(f0.mListAnchors[2].mTarget == null || f0.mListAnchors[3].mTarget == null) {
                                this.e(f0, constraintWidget$DimensionBehaviour8, 0, constraintWidget$DimensionBehaviour1, 0);
                                f0.mHorizontalRun.d.resolve(f0.getWidth());
                                f0.mVerticalRun.d.resolve(f0.getHeight());
                                f0.measured = true;
                                continue;
                            }
                        }
                    }
                    if(constraintWidget$DimensionBehaviour0 != constraintWidget$DimensionBehaviour3 || constraintWidget$DimensionBehaviour1 != constraintWidget$DimensionBehaviour3) {
                        continue;
                    }
                    if(v == 1 || v1 == 1) {
                        this.e(f0, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0);
                        f0.mHorizontalRun.d.wrapValue = f0.getWidth();
                        f0.mVerticalRun.d.wrapValue = f0.getHeight();
                    }
                    else {
                        if(v1 != 2 || v != 2) {
                            continue;
                        }
                        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour11 = ConstraintWidget.DimensionBehaviour.FIXED;
                        if(g0.mListDimensionBehaviors[0] != constraintWidget$DimensionBehaviour11 || g0.mListDimensionBehaviors[1] != constraintWidget$DimensionBehaviour11) {
                            continue;
                        }
                        this.e(f0, constraintWidget$DimensionBehaviour11, ((int)(f0.mMatchConstraintPercentWidth * ((float)g0.getWidth()) + 0.5f)), constraintWidget$DimensionBehaviour11, ((int)(f0.mMatchConstraintPercentHeight * ((float)g0.getHeight()) + 0.5f)));
                        f0.mHorizontalRun.d.resolve(f0.getWidth());
                        f0.mVerticalRun.d.resolve(f0.getHeight());
                        f0.measured = true;
                    }
                }
                else {
                    int v4 = f0.getWidth();
                    if(constraintWidget$DimensionBehaviour0 == constraintWidget$DimensionBehaviour4) {
                        v4 = g0.getWidth() - f0.mLeft.mMargin - f0.mRight.mMargin;
                        constraintWidget$DimensionBehaviour0 = ConstraintWidget.DimensionBehaviour.FIXED;
                    }
                    int v5 = f0.getHeight();
                    if(constraintWidget$DimensionBehaviour1 == constraintWidget$DimensionBehaviour4) {
                        v6 = g0.getHeight() - f0.mTop.mMargin - f0.mBottom.mMargin;
                        constraintWidget$DimensionBehaviour12 = ConstraintWidget.DimensionBehaviour.FIXED;
                    }
                    else {
                        v6 = v5;
                        constraintWidget$DimensionBehaviour12 = constraintWidget$DimensionBehaviour1;
                    }
                    this.e(f0, constraintWidget$DimensionBehaviour0, v4, constraintWidget$DimensionBehaviour12, v6);
                    f0.mHorizontalRun.d.resolve(f0.getWidth());
                    f0.mVerticalRun.d.resolve(f0.getHeight());
                    f0.measured = true;
                }
            }
        }
    }

    public void buildGraph() {
        this.buildGraph(this.e);
        this.h.clear();
        p.index = 0;
        this.d(this.a.mHorizontalRun, 0, this.h);
        this.d(this.a.mVerticalRun, 1, this.h);
        this.b = false;
    }

    public void buildGraph(ArrayList arrayList0) {
        arrayList0.clear();
        n0.g g0 = this.d;
        g0.mHorizontalRun.d();
        g0.mVerticalRun.d();
        arrayList0.add(g0.mHorizontalRun);
        arrayList0.add(g0.mVerticalRun);
        Collection collection0 = null;
        for(Object object0: g0.mChildren) {
            n0.f f0 = (n0.f)object0;
            if(f0 instanceof k) {
                l l0 = new l(((k)f0));  // 初始化器: Landroidx/constraintlayout/core/widgets/analyzer/v;-><init>(Ln0/f;)V
                ((k)f0).mHorizontalRun.d();
                ((k)f0).mVerticalRun.d();
                l0.orientation = ((k)f0).getOrientation();
                arrayList0.add(l0);
            }
            else {
                if(f0.isInHorizontalChain()) {
                    if(f0.horizontalChainRun == null) {
                        f0.horizontalChainRun = new e(f0, 0);
                    }
                    if(collection0 == null) {
                        collection0 = new HashSet();
                    }
                    ((HashSet)collection0).add(f0.horizontalChainRun);
                }
                else {
                    arrayList0.add(f0.mHorizontalRun);
                }
                if(f0.isInVerticalChain()) {
                    if(f0.verticalChainRun == null) {
                        f0.verticalChainRun = new e(f0, 1);
                    }
                    if(collection0 == null) {
                        collection0 = new HashSet();
                    }
                    ((HashSet)collection0).add(f0.verticalChainRun);
                }
                else {
                    arrayList0.add(f0.mVerticalRun);
                }
                if(f0 instanceof m) {
                    arrayList0.add(new androidx.constraintlayout.core.widgets.analyzer.m(f0));  // 初始化器: Landroidx/constraintlayout/core/widgets/analyzer/v;-><init>(Ln0/f;)V
                }
            }
        }
        if(collection0 != null) {
            arrayList0.addAll(collection0);
        }
        for(Object object1: arrayList0) {
            ((v)object1).d();
        }
        for(Object object2: arrayList0) {
            v v0 = (v)object2;
            if(v0.a != g0) {
                v0.c();
            }
        }
    }

    public final int c(n0.g g0, int v) {
        ArrayList arrayList0 = this.h;
        int v1 = arrayList0.size();
        long v2 = 0L;
        for(int v3 = 0; v3 < v1; ++v3) {
            v2 = Math.max(v2, ((p)arrayList0.get(v3)).computeWrapSize(g0, v));
        }
        return (int)v2;
    }

    public final void d(v v0, int v1, ArrayList arrayList0) {
        for(Object object0: v0.start.f) {
            f f0 = (f)object0;
            if(f0 instanceof h) {
                this.a(((h)f0), v1, v0.end, arrayList0, null);
            }
            else if(f0 instanceof v) {
                this.a(((v)f0).start, v1, v0.end, arrayList0, null);
            }
        }
        for(Object object1: v0.end.f) {
            f f1 = (f)object1;
            if(f1 instanceof h) {
                this.a(((h)f1), v1, v0.start, arrayList0, null);
            }
            else if(f1 instanceof v) {
                this.a(((v)f1).end, v1, v0.start, arrayList0, null);
            }
        }
        if(v1 == 1) {
            for(Object object2: ((r)v0).baseline.f) {
                f f2 = (f)object2;
                if(f2 instanceof h) {
                    this.a(((h)f2), 1, null, arrayList0, null);
                }
            }
        }
    }

    public void defineTerminalWidgets(ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0, ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour1) {
        if(this.b) {
            this.buildGraph();
            boolean z = false;
            for(Object object0: this.a.mChildren) {
                boolean[] arr_z = ((n0.f)object0).isTerminalWidget;
                arr_z[0] = true;
                arr_z[1] = true;
                if(((n0.f)object0) instanceof a) {
                    z = true;
                }
            }
            if(!z) {
                for(Object object1: this.h) {
                    ((p)object1).defineTerminalWidgets(constraintWidget$DimensionBehaviour0 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, constraintWidget$DimensionBehaviour1 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
                }
            }
        }
    }

    public boolean directMeasure(boolean z) {
        boolean z2;
        n0.g g0 = this.a;
        boolean z1 = false;
        if(this.b || this.c) {
            for(Object object0: g0.mChildren) {
                ((n0.f)object0).ensureWidgetRuns();
                ((n0.f)object0).measured = false;
                ((n0.f)object0).mHorizontalRun.k();
                ((n0.f)object0).mVerticalRun.j();
            }
            g0.ensureWidgetRuns();
            g0.measured = false;
            g0.mHorizontalRun.k();
            g0.mVerticalRun.j();
            this.c = false;
        }
        this.b(this.d);
        g0.setX(0);
        g0.setY(0);
        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0 = g0.getDimensionBehaviour(0);
        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour1 = g0.getDimensionBehaviour(1);
        if(this.b) {
            this.buildGraph();
        }
        int v = g0.getX();
        int v1 = g0.getY();
        g0.mHorizontalRun.start.resolve(v);
        g0.mVerticalRun.start.resolve(v1);
        this.measureWidgets();
        ArrayList arrayList0 = this.e;
        if(constraintWidget$DimensionBehaviour0 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || constraintWidget$DimensionBehaviour1 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            if(z) {
                for(Object object1: arrayList0) {
                    if(!((v)object1).h()) {
                        z = false;
                        break;
                    }
                    if(false) {
                        break;
                    }
                }
            }
            if(z && constraintWidget$DimensionBehaviour0 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                g0.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
                g0.setWidth(this.c(g0, 0));
                g0.mHorizontalRun.d.resolve(g0.getWidth());
            }
            if(z && constraintWidget$DimensionBehaviour1 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                g0.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
                g0.setHeight(this.c(g0, 1));
                g0.mVerticalRun.d.resolve(g0.getHeight());
            }
        }
        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour2 = g0.mListDimensionBehaviors[0];
        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.FIXED;
        if(constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3 || constraintWidget$DimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int v2 = g0.getWidth() + v;
            g0.mHorizontalRun.end.resolve(v2);
            g0.mHorizontalRun.d.resolve(v2 - v);
            this.measureWidgets();
            ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour4 = g0.mListDimensionBehaviors[1];
            if(constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour3 || constraintWidget$DimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int v3 = g0.getHeight() + v1;
                g0.mVerticalRun.end.resolve(v3);
                g0.mVerticalRun.d.resolve(v3 - v1);
            }
            this.measureWidgets();
            z2 = true;
        }
        else {
            z2 = false;
        }
        for(Object object2: arrayList0) {
            v v4 = (v)object2;
            if(v4.a != g0 || v4.e) {
                v4.applyToWidget();
            }
        }
        for(Object object3: arrayList0) {
            v v5 = (v)object3;
            if(!z2 && v5.a == g0 || v5.start.resolved && (v5.end.resolved || v5 instanceof l) && (v5.d.resolved || v5 instanceof e || v5 instanceof l)) {
                continue;
            }
            g0.setHorizontalDimensionBehaviour(constraintWidget$DimensionBehaviour0);
            g0.setVerticalDimensionBehaviour(constraintWidget$DimensionBehaviour1);
            return z1;
        }
        g0.setHorizontalDimensionBehaviour(constraintWidget$DimensionBehaviour0);
        g0.setVerticalDimensionBehaviour(constraintWidget$DimensionBehaviour1);
        return true;
    }

    public boolean directMeasureSetup(boolean z) {
        n0.g g0 = this.a;
        if(this.b) {
            for(Object object0: g0.mChildren) {
                ((n0.f)object0).ensureWidgetRuns();
                ((n0.f)object0).measured = false;
                ((n0.f)object0).mHorizontalRun.d.resolved = false;
                ((n0.f)object0).mHorizontalRun.e = false;
                ((n0.f)object0).mHorizontalRun.k();
                ((n0.f)object0).mVerticalRun.d.resolved = false;
                ((n0.f)object0).mVerticalRun.e = false;
                ((n0.f)object0).mVerticalRun.j();
            }
            g0.ensureWidgetRuns();
            g0.measured = false;
            g0.mHorizontalRun.d.resolved = false;
            g0.mHorizontalRun.e = false;
            g0.mHorizontalRun.k();
            g0.mVerticalRun.d.resolved = false;
            g0.mVerticalRun.e = false;
            g0.mVerticalRun.j();
            this.buildGraph();
        }
        this.b(this.d);
        g0.setX(0);
        g0.setY(0);
        g0.mHorizontalRun.start.resolve(0);
        g0.mVerticalRun.start.resolve(0);
        return true;
    }

    public boolean directMeasureWithOrientation(boolean z, int v) {
        boolean z2;
        n0.g g0 = this.a;
        boolean z1 = false;
        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0 = g0.getDimensionBehaviour(0);
        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour1 = g0.getDimensionBehaviour(1);
        int v1 = g0.getX();
        int v2 = g0.getY();
        ArrayList arrayList0 = this.e;
        if(z && (constraintWidget$DimensionBehaviour0 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || constraintWidget$DimensionBehaviour1 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT)) {
            for(Object object0: arrayList0) {
                if(((v)object0).orientation == v && !((v)object0).h()) {
                    z = false;
                    break;
                }
                if(false) {
                    break;
                }
            }
            if(v != 0) {
                if(z && constraintWidget$DimensionBehaviour1 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                    g0.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
                    g0.setHeight(this.c(g0, 1));
                    g0.mVerticalRun.d.resolve(g0.getHeight());
                }
            }
            else if(z && constraintWidget$DimensionBehaviour0 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                g0.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
                g0.setWidth(this.c(g0, 0));
                g0.mHorizontalRun.d.resolve(g0.getWidth());
            }
        }
        if(v == 0) {
            ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour2 = g0.mListDimensionBehaviors[0];
            if(constraintWidget$DimensionBehaviour2 != ConstraintWidget.DimensionBehaviour.FIXED && constraintWidget$DimensionBehaviour2 != ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                z2 = false;
            }
            else {
                int v3 = g0.getWidth() + v1;
                g0.mHorizontalRun.end.resolve(v3);
                g0.mHorizontalRun.d.resolve(v3 - v1);
                z2 = true;
            }
        }
        else {
            ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour3 = g0.mListDimensionBehaviors[1];
            if(constraintWidget$DimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.FIXED || constraintWidget$DimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int v4 = g0.getHeight() + v2;
                g0.mVerticalRun.end.resolve(v4);
                g0.mVerticalRun.d.resolve(v4 - v2);
                z2 = true;
            }
            else {
                z2 = false;
            }
        }
        this.measureWidgets();
        for(Object object1: arrayList0) {
            v v5 = (v)object1;
            if(v5.orientation == v && (v5.a != g0 || v5.e)) {
                v5.applyToWidget();
            }
        }
        for(Object object2: arrayList0) {
            v v6 = (v)object2;
            if(v6.orientation != v || !z2 && v6.a == g0 || v6.start.resolved && v6.end.resolved && (v6 instanceof e || v6.d.resolved)) {
                continue;
            }
            g0.setHorizontalDimensionBehaviour(constraintWidget$DimensionBehaviour0);
            g0.setVerticalDimensionBehaviour(constraintWidget$DimensionBehaviour1);
            return z1;
        }
        g0.setHorizontalDimensionBehaviour(constraintWidget$DimensionBehaviour0);
        g0.setVerticalDimensionBehaviour(constraintWidget$DimensionBehaviour1);
        return true;
    }

    public final void e(n0.f f0, ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0, int v, ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour1, int v1) {
        this.g.horizontalBehavior = constraintWidget$DimensionBehaviour0;
        this.g.verticalBehavior = constraintWidget$DimensionBehaviour1;
        this.g.horizontalDimension = v;
        this.g.verticalDimension = v1;
        ((androidx.constraintlayout.widget.f)this.f).measure(f0, this.g);
        f0.setWidth(this.g.measuredWidth);
        f0.setHeight(this.g.measuredHeight);
        f0.setHasBaseline(this.g.measuredHasBaseline);
        f0.setBaselineDistance(this.g.measuredBaseline);
    }

    public void invalidateGraph() {
        this.b = true;
    }

    public void invalidateMeasures() {
        this.c = true;
    }

    public void measureWidgets() {
        for(Object object0: this.a.mChildren) {
            n0.f f0 = (n0.f)object0;
            if(!f0.measured) {
                ConstraintWidget.DimensionBehaviour[] arr_constraintWidget$DimensionBehaviour = f0.mListDimensionBehaviors;
                boolean z = false;
                ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0 = arr_constraintWidget$DimensionBehaviour[0];
                ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour1 = arr_constraintWidget$DimensionBehaviour[1];
                ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                boolean z1 = constraintWidget$DimensionBehaviour0 == constraintWidget$DimensionBehaviour2 || constraintWidget$DimensionBehaviour0 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && f0.mMatchConstraintDefaultWidth == 1;
                if(constraintWidget$DimensionBehaviour1 == constraintWidget$DimensionBehaviour2 || constraintWidget$DimensionBehaviour1 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && f0.mMatchConstraintDefaultHeight == 1) {
                    z = true;
                }
                i i0 = f0.mHorizontalRun.d;
                boolean z2 = i0.resolved;
                i i1 = f0.mVerticalRun.d;
                boolean z3 = i1.resolved;
                if(z2 && z3) {
                    this.e(f0, ConstraintWidget.DimensionBehaviour.FIXED, i0.value, ConstraintWidget.DimensionBehaviour.FIXED, i1.value);
                    f0.measured = true;
                }
                else if(z2 && z) {
                    this.e(f0, ConstraintWidget.DimensionBehaviour.FIXED, i0.value, constraintWidget$DimensionBehaviour2, i1.value);
                    if(constraintWidget$DimensionBehaviour1 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        f0.mVerticalRun.d.wrapValue = f0.getHeight();
                    }
                    else {
                        f0.mVerticalRun.d.resolve(f0.getHeight());
                        f0.measured = true;
                    }
                }
                else if(z3 && z1) {
                    this.e(f0, constraintWidget$DimensionBehaviour2, i0.value, ConstraintWidget.DimensionBehaviour.FIXED, i1.value);
                    if(constraintWidget$DimensionBehaviour0 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        f0.mHorizontalRun.d.wrapValue = f0.getWidth();
                    }
                    else {
                        f0.mHorizontalRun.d.resolve(f0.getWidth());
                        f0.measured = true;
                    }
                }
                if(f0.measured) {
                    androidx.constraintlayout.core.widgets.analyzer.a a0 = f0.mVerticalRun.g;
                    if(a0 != null) {
                        a0.resolve(f0.getBaselineDistance());
                    }
                }
            }
        }
    }

    public void setMeasurer(c c0) {
        this.f = c0;
    }
}

