package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour;
import java.util.ArrayList;
import n0.f;
import n0.g;
import net.daum.android.cafe.widget.errorlayout.d;

public final class e extends v {
    public final ArrayList g;
    public int h;

    public e(f f0, int v) {
        super(f0);
        f f3;
        this.g = new ArrayList();
        this.orientation = v;
        f f1 = this.a;
        for(f f2 = f1.getPreviousChainMember(v); true; f2 = f1.getPreviousChainMember(this.orientation)) {
            f3 = f1;
            f1 = f2;
            if(f1 == null) {
                break;
            }
        }
        this.a = f3;
        ArrayList arrayList0 = this.g;
        arrayList0.add(f3.getRun(this.orientation));
        for(f f4 = f3.getNextChainMember(this.orientation); f4 != null; f4 = f4.getNextChainMember(this.orientation)) {
            arrayList0.add(f4.getRun(this.orientation));
        }
        for(Object object0: arrayList0) {
            v v1 = (v)object0;
            int v2 = this.orientation;
            if(v2 == 0) {
                v1.a.horizontalChainRun = this;
            }
            else if(v2 == 1) {
                v1.a.verticalChainRun = this;
            }
        }
        if(this.orientation == 0 && ((g)this.a.getParent()).isRtl() && arrayList0.size() > 1) {
            this.a = ((v)d.b(arrayList0, 1)).a;
        }
        this.h = this.orientation == 0 ? this.a.getHorizontalChainStyle() : this.a.getVerticalChainStyle();
    }

    @Override  // androidx.constraintlayout.core.widgets.analyzer.v
    public void applyToWidget() {
        for(int v = 0; true; ++v) {
            ArrayList arrayList0 = this.g;
            if(v >= arrayList0.size()) {
                break;
            }
            ((v)arrayList0.get(v)).applyToWidget();
        }
    }

    @Override  // androidx.constraintlayout.core.widgets.analyzer.v
    public final void c() {
        ArrayList arrayList0 = this.g;
        for(Object object0: arrayList0) {
            ((v)object0).c();
        }
        int v = arrayList0.size();
        if(v < 1) {
            return;
        }
        f f0 = ((v)arrayList0.get(0)).a;
        f f1 = ((v)arrayList0.get(v - 1)).a;
        if(this.orientation == 0) {
            n0.d d0 = f0.mLeft;
            n0.d d1 = f1.mRight;
            h h0 = v.g(d0, 0);
            int v1 = d0.getMargin();
            f f2 = this.j();
            if(f2 != null) {
                v1 = f2.mLeft.getMargin();
            }
            if(h0 != null) {
                v.a(this.start, h0, v1);
            }
            h h1 = v.g(d1, 0);
            int v2 = d1.getMargin();
            f f3 = this.k();
            if(f3 != null) {
                v2 = f3.mRight.getMargin();
            }
            if(h1 != null) {
                v.a(this.end, h1, -v2);
            }
        }
        else {
            n0.d d2 = f0.mTop;
            n0.d d3 = f1.mBottom;
            h h2 = v.g(d2, 1);
            int v3 = d2.getMargin();
            f f4 = this.j();
            if(f4 != null) {
                v3 = f4.mTop.getMargin();
            }
            if(h2 != null) {
                v.a(this.start, h2, v3);
            }
            h h3 = v.g(d3, 1);
            int v4 = d3.getMargin();
            f f5 = this.k();
            if(f5 != null) {
                v4 = f5.mBottom.getMargin();
            }
            if(h3 != null) {
                v.a(this.end, h3, -v4);
            }
        }
        this.start.updateDelegate = this;
        this.end.updateDelegate = this;
    }

    @Override  // androidx.constraintlayout.core.widgets.analyzer.v
    public final void d() {
        this.b = null;
        for(Object object0: this.g) {
            ((v)object0).d();
        }
    }

    @Override  // androidx.constraintlayout.core.widgets.analyzer.v
    public long getWrapDimension() {
        ArrayList arrayList0 = this.g;
        int v = arrayList0.size();
        long v1 = 0L;
        for(int v2 = 0; v2 < v; ++v2) {
            v v3 = (v)arrayList0.get(v2);
            long v4 = v1 + ((long)v3.start.c);
            long v5 = v3.getWrapDimension();
            v1 = ((long)v3.end.c) + (v5 + v4);
        }
        return v1;
    }

    @Override  // androidx.constraintlayout.core.widgets.analyzer.v
    public final boolean h() {
        ArrayList arrayList0 = this.g;
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            if(!((v)arrayList0.get(v1)).h()) {
                return false;
            }
        }
        return true;
    }

    public final f j() {
        for(int v = 0; true; ++v) {
            ArrayList arrayList0 = this.g;
            if(v >= arrayList0.size()) {
                break;
            }
            v v1 = (v)arrayList0.get(v);
            if(v1.a.getVisibility() != 8) {
                return v1.a;
            }
        }
        return null;
    }

    public final f k() {
        ArrayList arrayList0 = this.g;
        for(int v = arrayList0.size() - 1; v >= 0; --v) {
            v v1 = (v)arrayList0.get(v);
            if(v1.a.getVisibility() != 8) {
                return v1.a;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ChainRun ");
        stringBuilder0.append((this.orientation == 0 ? "horizontal : " : "vertical : "));
        for(Object object0: this.g) {
            stringBuilder0.append("<");
            stringBuilder0.append(((v)object0));
            stringBuilder0.append("> ");
        }
        return stringBuilder0.toString();
    }

    @Override  // androidx.constraintlayout.core.widgets.analyzer.v
    public void update(androidx.constraintlayout.core.widgets.analyzer.f f0) {
        int v32;
        int v28;
        boolean z3;
        boolean z2;
        int v25;
        int v24;
        float f5;
        int v23;
        int v22;
        int v16;
        int v15;
        int v14;
        float f2;
        int v8;
        int v3;
        if(this.start.resolved && this.end.resolved) {
            f f1 = this.a.getParent();
            boolean z = f1 instanceof g ? ((g)f1).isRtl() : false;
            int v = this.end.value - this.start.value;
            ArrayList arrayList0 = this.g;
            int v1 = arrayList0.size();
            int v2;
            for(v2 = 0; true; ++v2) {
                v3 = -1;
                if(v2 >= v1) {
                    v2 = -1;
                    break;
                }
                if(((v)arrayList0.get(v2)).a.getVisibility() != 8) {
                    break;
                }
            }
            int v4 = v1 - 1;
            while(v4 >= 0) {
                if(((v)arrayList0.get(v4)).a.getVisibility() == 8) {
                    --v4;
                }
                else {
                    v3 = v4;
                    if(true) {
                        break;
                    }
                }
            }
            int v5 = 0;
            int v6 = 0;
            while(v6 < 2) {
                int v7 = 0;
                v8 = 0;
                int v9 = 0;
                int v10 = 0;
                f2 = 0.0f;
                while(v7 < v1) {
                    v v11 = (v)arrayList0.get(v7);
                    if(v11.a.getVisibility() != 8) {
                        ++v10;
                        if(v7 > 0 && v7 >= v2) {
                            v8 += v11.start.c;
                        }
                        i i0 = v11.d;
                        int v12 = i0.value;
                        boolean z1 = v11.c != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                        if(z1) {
                            int v13 = this.orientation;
                            if(v13 == 0 && !v11.a.mHorizontalRun.d.resolved) {
                                return;
                            }
                            if(v13 == 1 && !v11.a.mVerticalRun.d.resolved) {
                                return;
                            }
                            v14 = v12;
                        }
                        else {
                            v14 = v12;
                            if(v11.matchConstraintsType == 1 && v6 == 0) {
                                v15 = i0.wrapValue;
                                ++v9;
                                z1 = true;
                                goto label_57;
                            }
                            else if(i0.resolved) {
                                v15 = v14;
                                z1 = true;
                                goto label_57;
                            }
                        }
                        v15 = v14;
                    label_57:
                        if(z1) {
                            v8 += v15;
                        }
                        else {
                            ++v9;
                            float f3 = v11.a.mWeight[this.orientation];
                            if(f3 >= 0.0f) {
                                f2 += f3;
                            }
                        }
                        if(v7 < v1 - 1 && v7 < v3) {
                            v8 -= v11.end.c;
                        }
                    }
                    ++v7;
                }
                if(v8 < v || v9 == 0) {
                    v5 = v9;
                    v16 = v10;
                }
                else {
                    ++v6;
                    continue;
                }
                goto label_77;
            }
            v16 = 0;
            v8 = 0;
            f2 = 0.0f;
        label_77:
            int v17 = z ? this.end.value : this.start.value;
            if(v8 > v) {
                v17 = z ? v17 + ((int)(((float)(v8 - v)) / 2.0f + 0.5f)) : v17 - ((int)(((float)(v8 - v)) / 2.0f + 0.5f));
            }
            if(v5 > 0) {
                float f4 = (float)(v - v8);
                int v18 = (int)(f4 / ((float)v5) + 0.5f);
                int v19 = 0;
                int v20 = 0;
                while(v19 < v1) {
                    v v21 = (v)arrayList0.get(v19);
                    if(v21.a.getVisibility() == 8 || v21.c != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        z2 = z;
                        v22 = v17;
                        f5 = f4;
                    }
                    else {
                        i i1 = v21.d;
                        if(!i1.resolved) {
                            if(f2 > 0.0f) {
                                v22 = v17;
                                v23 = (int)(v21.a.mWeight[this.orientation] * f4 / f2 + 0.5f);
                            }
                            else {
                                v22 = v17;
                                v23 = v18;
                            }
                            if(this.orientation == 0) {
                                f5 = f4;
                                v24 = v21.a.mMatchConstraintMaxWidth;
                                v25 = v21.a.mMatchConstraintMinWidth;
                            }
                            else {
                                f5 = f4;
                                v25 = v21.a.mMatchConstraintMinHeight;
                                v24 = v21.a.mMatchConstraintMaxHeight;
                            }
                            z2 = z;
                            int v26 = v21.matchConstraintsType == 1 ? Math.min(v23, i1.wrapValue) : v23;
                            int v27 = v24 <= 0 ? Math.max(v25, v26) : Math.min(v24, Math.max(v25, v26));
                            if(v27 != v23) {
                                ++v20;
                                v23 = v27;
                            }
                            i1.resolve(v23);
                        }
                    }
                    ++v19;
                    v17 = v22;
                    f4 = f5;
                    z = z2;
                }
                z3 = z;
                v28 = v17;
                if(v20 > 0) {
                    v5 -= v20;
                    v8 = 0;
                    for(int v29 = 0; v29 < v1; ++v29) {
                        v v30 = (v)arrayList0.get(v29);
                        if(v30.a.getVisibility() != 8) {
                            if(v29 > 0 && v29 >= v2) {
                                v8 += v30.start.c;
                            }
                            v8 += v30.d.value;
                            if(v29 < v1 - 1 && v29 < v3) {
                                v8 -= v30.end.c;
                            }
                        }
                    }
                }
                if(this.h == 2 && v20 == 0) {
                    this.h = 0;
                }
            }
            else {
                z3 = z;
                v28 = v17;
            }
            if(v8 > v) {
                this.h = 2;
            }
            if(v16 > 0 && v5 == 0 && v2 == v3) {
                this.h = 2;
            }
            int v31 = this.h;
            if(v31 == 1) {
                if(v16 > 1) {
                    v32 = (v - v8) / (v16 - 1);
                }
                else {
                    v32 = v16 == 1 ? (v - v8) / 2 : 0;
                }
                if(v5 > 0) {
                    v32 = 0;
                }
                int v34 = v28;
                for(int v33 = 0; v33 < v1; ++v33) {
                    v v35 = (v)arrayList0.get((z3 ? v1 - (v33 + 1) : v33));
                    if(v35.a.getVisibility() == 8) {
                        v35.start.resolve(v34);
                        v35.end.resolve(v34);
                    }
                    else {
                        if(v33 > 0) {
                            v34 = z3 ? v34 - v32 : v34 + v32;
                        }
                        if(v33 > 0 && v33 >= v2) {
                            v34 = z3 ? v34 - v35.start.c : v34 + v35.start.c;
                        }
                        if(z3) {
                            v35.end.resolve(v34);
                        }
                        else {
                            v35.start.resolve(v34);
                        }
                        int v36 = v35.c != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || v35.matchConstraintsType != 1 ? v35.d.value : v35.d.wrapValue;
                        v34 = z3 ? v34 - v36 : v34 + v36;
                        if(z3) {
                            v35.start.resolve(v34);
                        }
                        else {
                            v35.end.resolve(v34);
                        }
                        v35.e = true;
                        if(v33 < v1 - 1 && v33 < v3) {
                            v34 = z3 ? v34 - -v35.end.c : v34 - v35.end.c;
                        }
                    }
                }
                return;
            }
            if(v31 == 0) {
                int v37 = (v - v8) / (v16 + 1);
                if(v5 > 0) {
                    v37 = 0;
                }
                int v39 = v28;
                for(int v38 = 0; v38 < v1; ++v38) {
                    v v40 = (v)arrayList0.get((z3 ? v1 - (v38 + 1) : v38));
                    if(v40.a.getVisibility() == 8) {
                        v40.start.resolve(v39);
                        v40.end.resolve(v39);
                    }
                    else {
                        int v41 = z3 ? v39 - v37 : v39 + v37;
                        if(v38 > 0 && v38 >= v2) {
                            v41 = z3 ? v41 - v40.start.c : v41 + v40.start.c;
                        }
                        if(z3) {
                            v40.end.resolve(v41);
                        }
                        else {
                            v40.start.resolve(v41);
                        }
                        int v42 = v40.c != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || v40.matchConstraintsType != 1 ? v40.d.value : Math.min(v40.d.value, v40.d.wrapValue);
                        v39 = z3 ? v41 - v42 : v41 + v42;
                        if(z3) {
                            v40.start.resolve(v39);
                        }
                        else {
                            v40.end.resolve(v39);
                        }
                        if(v38 < v1 - 1 && v38 < v3) {
                            v39 = z3 ? v39 - -v40.end.c : v39 - v40.end.c;
                        }
                    }
                }
                return;
            }
            if(v31 == 2) {
                float f6 = this.orientation == 0 ? this.a.getHorizontalBiasPercent() : this.a.getVerticalBiasPercent();
                if(z3) {
                    f6 = 1.0f - f6;
                }
                int v43 = ((int)(((float)(v - v8)) * f6 + 0.5f)) >= 0 && v5 <= 0 ? ((int)(((float)(v - v8)) * f6 + 0.5f)) : 0;
                int v44 = z3 ? v28 - v43 : v28 + v43;
                for(int v45 = 0; v45 < v1; ++v45) {
                    v v46 = (v)arrayList0.get((z3 ? v1 - (v45 + 1) : v45));
                    if(v46.a.getVisibility() == 8) {
                        v46.start.resolve(v44);
                        v46.end.resolve(v44);
                    }
                    else {
                        if(v45 > 0 && v45 >= v2) {
                            v44 = z3 ? v44 - v46.start.c : v44 + v46.start.c;
                        }
                        if(z3) {
                            v46.end.resolve(v44);
                        }
                        else {
                            v46.start.resolve(v44);
                        }
                        int v47 = v46.c != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || v46.matchConstraintsType != 1 ? v46.d.value : v46.d.wrapValue;
                        v44 = z3 ? v44 - v47 : v44 + v47;
                        if(z3) {
                            v46.start.resolve(v44);
                        }
                        else {
                            v46.end.resolve(v44);
                        }
                        if(v45 < v1 - 1 && v45 < v3) {
                            v44 = z3 ? v44 - -v46.end.c : v44 - v46.end.c;
                        }
                    }
                }
            }
        }
    }
}

