package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor.Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour;
import j0.h;
import java.util.ArrayList;
import n0.a;
import n0.d;
import n0.f;
import n0.g;
import n0.i;
import n0.m;

public final class k {
    public k() {
        super();
    }

    public static t findDependents(f f0, int v, ArrayList arrayList0, t t0) {
        int v1 = v == 0 ? f0.horizontalGroup : f0.verticalGroup;
        int v2 = 0;
        if(v1 != -1 && (t0 == null || v1 != t0.getId())) {
            for(int v3 = 0; v3 < arrayList0.size(); ++v3) {
                t t1 = (t)arrayList0.get(v3);
                if(t1.getId() == v1) {
                    if(t0 != null) {
                        t0.moveTo(v, t1);
                        arrayList0.remove(t0);
                    }
                    t0 = t1;
                    break;
                }
            }
        }
        else if(v1 != -1) {
            return t0;
        }
        if(t0 == null) {
            if(f0 instanceof m) {
                int v4 = ((m)f0).findGroupInDependents(v);
                if(v4 != -1) {
                    for(int v5 = 0; v5 < arrayList0.size(); ++v5) {
                        t t2 = (t)arrayList0.get(v5);
                        if(t2.getId() == v4) {
                            t0 = t2;
                            break;
                        }
                    }
                }
            }
            if(t0 == null) {
                t0 = new t(v);
            }
            arrayList0.add(t0);
        }
        if(t0.add(f0)) {
            if(f0 instanceof n0.k) {
                d d0 = ((n0.k)f0).getAnchor();
                if(((n0.k)f0).getOrientation() == 0) {
                    v2 = 1;
                }
                d0.findDependents(v2, arrayList0, t0);
            }
            if(v == 0) {
                f0.horizontalGroup = t0.getId();
                f0.mLeft.findDependents(0, arrayList0, t0);
                f0.mRight.findDependents(0, arrayList0, t0);
            }
            else {
                f0.verticalGroup = t0.getId();
                f0.mTop.findDependents(v, arrayList0, t0);
                f0.mBaseline.findDependents(v, arrayList0, t0);
                f0.mBottom.findDependents(v, arrayList0, t0);
            }
            f0.mCenter.findDependents(v, arrayList0, t0);
        }
        return t0;
    }

    public static boolean simpleSolvingPass(g g0, c c0) {
        t t6;
        t t4;
        t t2;
        ArrayList arrayList0 = g0.getChildren();
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            f f0 = (f)arrayList0.get(v1);
            if(!k.validInGroup(g0.getHorizontalDimensionBehaviour(), g0.getVerticalDimensionBehaviour(), f0.getHorizontalDimensionBehaviour(), f0.getVerticalDimensionBehaviour())) {
                return false;
            }
            if(f0 instanceof i) {
                return false;
            }
        }
        h h0 = g0.mMetrics;
        if(h0 != null) {
            ++h0.grouping;
        }
        ArrayList arrayList1 = null;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        ArrayList arrayList4 = null;
        ArrayList arrayList5 = null;
        ArrayList arrayList6 = null;
        for(int v2 = 0; v2 < v; ++v2) {
            f f1 = (f)arrayList0.get(v2);
            if(!k.validInGroup(g0.getHorizontalDimensionBehaviour(), g0.getVerticalDimensionBehaviour(), f1.getHorizontalDimensionBehaviour(), f1.getVerticalDimensionBehaviour())) {
                g.measure(0, f1, c0, g0.mMeasure, b.SELF_DIMENSIONS);
            }
            if(f1 instanceof n0.k) {
                if(((n0.k)f1).getOrientation() == 0) {
                    if(arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    arrayList3.add(((n0.k)f1));
                }
                if(((n0.k)f1).getOrientation() == 1) {
                    if(arrayList1 == null) {
                        arrayList1 = new ArrayList();
                    }
                    arrayList1.add(((n0.k)f1));
                }
            }
            if(f1 instanceof m) {
                if(f1 instanceof a) {
                    if(((a)f1).getOrientation() == 0) {
                        if(arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(((a)f1));
                    }
                    if(((a)f1).getOrientation() == 1) {
                        if(arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList4.add(((a)f1));
                    }
                }
                else {
                    if(arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(((m)f1));
                    if(arrayList4 == null) {
                        arrayList4 = new ArrayList();
                    }
                    arrayList4.add(((m)f1));
                }
            }
            if(f1.mLeft.mTarget == null && f1.mRight.mTarget == null && !(f1 instanceof n0.k) && !(f1 instanceof a)) {
                if(arrayList5 == null) {
                    arrayList5 = new ArrayList();
                }
                arrayList5.add(f1);
            }
            if(f1.mTop.mTarget == null && f1.mBottom.mTarget == null && f1.mBaseline.mTarget == null && !(f1 instanceof n0.k) && !(f1 instanceof a)) {
                if(arrayList6 == null) {
                    arrayList6 = new ArrayList();
                }
                arrayList6.add(f1);
            }
        }
        ArrayList arrayList7 = new ArrayList();
        if(arrayList1 != null) {
            for(Object object0: arrayList1) {
                k.findDependents(((n0.k)object0), 0, arrayList7, null);
            }
        }
        if(arrayList2 != null) {
            for(Object object1: arrayList2) {
                t t0 = k.findDependents(((m)object1), 0, arrayList7, null);
                ((m)object1).addDependents(arrayList7, 0, t0);
                t0.cleanup(arrayList7);
            }
        }
        d d0 = g0.getAnchor(ConstraintAnchor.Type.LEFT);
        if(d0.getDependents() != null) {
            for(Object object2: d0.getDependents()) {
                k.findDependents(((d)object2).mOwner, 0, arrayList7, null);
            }
        }
        d d1 = g0.getAnchor(ConstraintAnchor.Type.RIGHT);
        if(d1.getDependents() != null) {
            for(Object object3: d1.getDependents()) {
                k.findDependents(((d)object3).mOwner, 0, arrayList7, null);
            }
        }
        d d2 = g0.getAnchor(ConstraintAnchor.Type.CENTER);
        if(d2.getDependents() != null) {
            for(Object object4: d2.getDependents()) {
                k.findDependents(((d)object4).mOwner, 0, arrayList7, null);
            }
        }
        if(arrayList5 != null) {
            for(Object object5: arrayList5) {
                k.findDependents(((f)object5), 0, arrayList7, null);
            }
        }
        if(arrayList3 != null) {
            for(Object object6: arrayList3) {
                k.findDependents(((n0.k)object6), 1, arrayList7, null);
            }
        }
        if(arrayList4 != null) {
            for(Object object7: arrayList4) {
                t t1 = k.findDependents(((m)object7), 1, arrayList7, null);
                ((m)object7).addDependents(arrayList7, 1, t1);
                t1.cleanup(arrayList7);
            }
        }
        d d3 = g0.getAnchor(ConstraintAnchor.Type.TOP);
        if(d3.getDependents() != null) {
            for(Object object8: d3.getDependents()) {
                k.findDependents(((d)object8).mOwner, 1, arrayList7, null);
            }
        }
        d d4 = g0.getAnchor(ConstraintAnchor.Type.BASELINE);
        if(d4.getDependents() != null) {
            for(Object object9: d4.getDependents()) {
                k.findDependents(((d)object9).mOwner, 1, arrayList7, null);
            }
        }
        d d5 = g0.getAnchor(ConstraintAnchor.Type.BOTTOM);
        if(d5.getDependents() != null) {
            for(Object object10: d5.getDependents()) {
                k.findDependents(((d)object10).mOwner, 1, arrayList7, null);
            }
        }
        d d6 = g0.getAnchor(ConstraintAnchor.Type.CENTER);
        if(d6.getDependents() != null) {
            for(Object object11: d6.getDependents()) {
                k.findDependents(((d)object11).mOwner, 1, arrayList7, null);
            }
        }
        if(arrayList6 != null) {
            for(Object object12: arrayList6) {
                k.findDependents(((f)object12), 1, arrayList7, null);
            }
        }
        int v3 = 0;
        while(v3 < v) {
            f f2 = (f)arrayList0.get(v3);
            if(f2.oppositeDimensionsTied()) {
                int v4 = f2.horizontalGroup;
                int v5 = arrayList7.size();
                int v6 = 0;
                while(true) {
                    t2 = null;
                    if(v6 < v5) {
                        t t3 = (t)arrayList7.get(v6);
                        if(v4 == t3.getId()) {
                            t2 = t3;
                        }
                        else {
                            ++v6;
                            continue;
                        }
                    }
                    break;
                }
                int v7 = f2.verticalGroup;
                int v8 = arrayList7.size();
                int v9 = 0;
                while(true) {
                    t4 = null;
                    if(v9 < v8) {
                        t t5 = (t)arrayList7.get(v9);
                        if(v7 == t5.getId()) {
                            t4 = t5;
                        }
                        else {
                            ++v9;
                            continue;
                        }
                    }
                    break;
                }
                if(t2 != null && t4 != null) {
                    t2.moveTo(0, t4);
                    t4.setOrientation(2);
                    arrayList7.remove(t2);
                }
            }
            ++v3;
        }
        if(arrayList7.size() <= 1) {
            return false;
        }
        if(g0.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            t6 = null;
            int v10 = 0;
            for(Object object13: arrayList7) {
                t t7 = (t)object13;
                if(t7.getOrientation() != 1) {
                    t7.setAuthoritative(false);
                    int v11 = t7.measureWrap(g0.getSystem(), 0);
                    if(v11 > v10) {
                        t6 = t7;
                        v10 = v11;
                    }
                }
            }
            if(t6 == null) {
                t6 = null;
            }
            else {
                g0.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
                g0.setWidth(v10);
                t6.setAuthoritative(true);
            }
        }
        else {
            t6 = null;
        }
        if(g0.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            t t8 = null;
            int v12 = 0;
            for(Object object14: arrayList7) {
                t t9 = (t)object14;
                if(t9.getOrientation() != 0) {
                    t9.setAuthoritative(false);
                    int v13 = t9.measureWrap(g0.getSystem(), 1);
                    if(v13 > v12) {
                        t8 = t9;
                        v12 = v13;
                    }
                }
            }
            if(t8 != null) {
                g0.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
                g0.setHeight(v12);
                t8.setAuthoritative(true);
                return t6 != null || t8 != null;
            }
        }
        return t6 != null;
    }

    // 去混淆评级： 低(40)
    public static boolean validInGroup(ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0, ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour1, ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour2, ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour3) {
        return constraintWidget$DimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.FIXED || (constraintWidget$DimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || constraintWidget$DimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && constraintWidget$DimensionBehaviour0 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || (constraintWidget$DimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.FIXED || (constraintWidget$DimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || constraintWidget$DimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && constraintWidget$DimensionBehaviour1 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT));
    }
}

