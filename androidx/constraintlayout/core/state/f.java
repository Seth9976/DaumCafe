package androidx.constraintlayout.core.state;

import androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import k0.b;
import m0.H;
import m0.M;
import m0.g;

public final class f implements M {
    public static final int END = 1;
    public static final int INTERPOLATED = 2;
    public static final int START;
    public final HashMap a;
    public final HashMap b;
    public final H c;
    public String d;
    public g e;
    public float f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public boolean m;

    public f(a a0) {
        super();
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new H();
        this.d = null;
        this.e = null;
        this.f = 0.0f;
    }

    public void addCustomColor(int v, String s, String s1, int v1) {
        this.getWidgetState(s, null, v).getFrame(v).addCustomColor(s1, v1);
    }

    public void addCustomFloat(int v, String s, String s1, float f) {
        this.getWidgetState(s, null, v).getFrame(v).addCustomFloat(s1, f);
    }

    public void addKeyAttribute(String s, H h0) {
        this.getWidgetState(s, null, 0).setKeyAttribute(h0);
    }

    public void addKeyAttribute(String s, H h0, b[] arr_b) {
        this.getWidgetState(s, null, 0).setKeyAttribute(h0, arr_b);
    }

    public void addKeyCycle(String s, H h0) {
        this.getWidgetState(s, null, 0).setKeyCycle(h0);
    }

    public void addKeyPosition(String s, int v, int v1, float f, float f1) {
        H h0 = new H();
        h0.add(510, 2);
        h0.add(100, v);
        h0.add(506, f);
        h0.add(507, f1);
        this.getWidgetState(s, null, 0).setKeyPosition(h0);
        d d0 = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
        d0.a = v;
        d0.b = f;
        d0.c = f1;
        HashMap hashMap0 = this.a;
        HashMap hashMap1 = (HashMap)hashMap0.get(v);
        if(hashMap1 == null) {
            hashMap1 = new HashMap();
            hashMap0.put(v, hashMap1);
        }
        hashMap1.put(s, d0);
    }

    public void addKeyPosition(String s, H h0) {
        this.getWidgetState(s, null, 0).setKeyPosition(h0);
    }

    public void calcStagger() {
        float f3;
        float f2;
        float f = this.f;
        if(f == 0.0f) {
            return;
        }
        float f1 = Math.abs(f);
        HashMap hashMap0 = this.b;
        Iterator iterator0 = hashMap0.keySet().iterator();
        while(true) {
            f2 = 3.402823E+38f;
            f3 = -3.402823E+38f;
            if(!iterator0.hasNext()) {
                break;
            }
            Object object0 = iterator0.next();
            if(Float.isNaN(((e)hashMap0.get(((String)object0))).d.getMotionStagger())) {
                continue;
            }
            for(Object object1: hashMap0.keySet()) {
                float f4 = ((e)hashMap0.get(((String)object1))).d.getMotionStagger();
                if(!Float.isNaN(f4)) {
                    f2 = Math.min(f2, f4);
                    f3 = Math.max(f3, f4);
                }
            }
            for(Object object2: hashMap0.keySet()) {
                k0.d d0 = ((e)hashMap0.get(((String)object2))).d;
                float f5 = d0.getMotionStagger();
                if(!Float.isNaN(f5)) {
                    float f6 = f3 - f2;
                    float f7 = f1 - (f5 - f2) * f1 / f6;
                    if(((double)f) < 0.0) {
                        f7 = f1 - (f3 - f5) / f6 * f1;
                    }
                    d0.setStaggerScale(1.0f / (1.0f - f1));
                    d0.setStaggerOffset(f7);
                }
            }
            return;
        }
        for(Object object3: hashMap0.keySet()) {
            k0.d d1 = ((e)hashMap0.get(((String)object3))).d;
            float f8 = d1.getFinalY() + d1.getFinalX();
            f2 = Math.min(f2, f8);
            f3 = Math.max(f3, f8);
        }
        for(Object object4: hashMap0.keySet()) {
            k0.d d2 = ((e)hashMap0.get(((String)object4))).d;
            float f9 = d2.getFinalY() + d2.getFinalX();
            float f10 = f3 - f2;
            float f11 = f1 - (f9 - f2) * f1 / f10;
            if(((double)f) < 0.0) {
                f11 = f1 - (f3 - f9) / f10 * f1;
            }
            d2.setStaggerScale(1.0f / (1.0f - f1));
            d2.setStaggerOffset(f11);
        }
    }

    public void clear() {
        this.b.clear();
    }

    public boolean contains(String s) {
        return this.b.containsKey(s);
    }

    public float dragToProgress(float f, int v, int v1, float f1, float f2) {
        Iterator iterator0 = this.b.values().iterator();
        if(!iterator0.hasNext()) {
            throw new NullPointerException();
        }
        Object object0 = iterator0.next();
        e e0 = (e)object0;
        return e0 == null ? 1.0f : -f2 / ((float)e0.j);
    }

    public void fillKeyPositions(androidx.constraintlayout.core.state.g g0, float[] arr_f, float[] arr_f1, float[] arr_f2) {
        int v = 0;
        for(int v1 = 0; v1 <= 100; ++v1) {
            HashMap hashMap0 = (HashMap)this.a.get(v1);
            if(hashMap0 != null) {
                d d0 = (d)hashMap0.get(g0.widget.stringId);
                if(d0 != null) {
                    arr_f[v] = d0.b;
                    arr_f1[v] = d0.c;
                    arr_f2[v] = (float)d0.a;
                    ++v;
                }
            }
        }
    }

    public d findNextPosition(String s, int v) {
        while(v <= 100) {
            HashMap hashMap0 = (HashMap)this.a.get(v);
            if(hashMap0 != null) {
                d d0 = (d)hashMap0.get(s);
                if(d0 != null) {
                    return d0;
                }
            }
            ++v;
        }
        return null;
    }

    public d findPreviousPosition(String s, int v) {
        while(v >= 0) {
            HashMap hashMap0 = (HashMap)this.a.get(v);
            if(hashMap0 != null) {
                d d0 = (d)hashMap0.get(s);
                if(d0 != null) {
                    return d0;
                }
            }
            --v;
        }
        return null;
    }

    public int getAutoTransition() {
        return 0;
    }

    public androidx.constraintlayout.core.state.g getEnd(String s) {
        e e0 = (e)this.b.get(s);
        return e0 == null ? null : e0.b;
    }

    public androidx.constraintlayout.core.state.g getEnd(n0.f f0) {
        return this.getWidgetState(f0.stringId, null, 1).b;
    }

    @Override  // m0.M
    public int getId(String s) {
        return 0;
    }

    public androidx.constraintlayout.core.state.g getInterpolated(String s) {
        e e0 = (e)this.b.get(s);
        return e0 == null ? null : e0.c;
    }

    public androidx.constraintlayout.core.state.g getInterpolated(n0.f f0) {
        return this.getWidgetState(f0.stringId, null, 2).c;
    }

    public int getInterpolatedHeight() {
        return this.l;
    }

    public int getInterpolatedWidth() {
        return this.k;
    }

    public static androidx.constraintlayout.core.state.b getInterpolator(int v, String s) {
        switch(v) {
            case -1: {
                return new c(s, 0);
            }
            case 0: {
                return new N5.a(19);
            }
            case 1: {
                return new N5.a(20);
            }
            case 2: {
                return new N5.a(21);
            }
            case 3: {
                return new N5.a(22);
            }
            case 4: {
                return new N5.a(25);
            }
            case 5: {
                return new N5.a(24);
            }
            case 6: {
                return new N5.a(23);
            }
            default: {
                return null;
            }
        }
    }

    public androidx.constraintlayout.core.state.b getInterpolator() {
        return f.getInterpolator(0, this.d);
    }

    public int getKeyFrames(String s, float[] arr_f, int[] arr_v, int[] arr_v1) {
        return ((e)this.b.get(s)).d.buildKeyFrames(arr_f, arr_v, arr_v1);
    }

    public k0.d getMotion(String s) {
        return this.getWidgetState(s, null, 0).d;
    }

    public int getNumberKeyPositions(androidx.constraintlayout.core.state.g g0) {
        int v = 0;
        for(int v1 = 0; v1 <= 100; ++v1) {
            HashMap hashMap0 = (HashMap)this.a.get(v1);
            if(hashMap0 != null && ((d)hashMap0.get(g0.widget.stringId)) != null) {
                ++v;
            }
        }
        return v;
    }

    public float[] getPath(String s) {
        e e0 = (e)this.b.get(s);
        float[] arr_f = new float[0x7C];
        e0.d.buildPath(arr_f, 62);
        return arr_f;
    }

    public androidx.constraintlayout.core.state.g getStart(String s) {
        e e0 = (e)this.b.get(s);
        return e0 == null ? null : e0.a;
    }

    public androidx.constraintlayout.core.state.g getStart(n0.f f0) {
        return this.getWidgetState(f0.stringId, null, 0).a;
    }

    public float getTouchUpProgress(long v) {
        return 0.0f;
    }

    public e getWidgetState(String s, n0.f f0, int v) {
        HashMap hashMap0 = this.b;
        e e0 = (e)hashMap0.get(s);
        if(e0 == null) {
            e0 = new e();
            this.c.applyDelta(e0.d);
            e0.f.updateMotion(e0.d);
            hashMap0.put(s, e0);
            if(f0 != null) {
                e0.update(f0, v);
            }
        }
        return e0;
    }

    public boolean hasOnSwipe() {
        return false;
    }

    public boolean hasPositionKeyframes() {
        return this.a.size() > 0;
    }

    public void interpolate(int v, int v1, float f) {
        if(this.m) {
            this.k = (int)(((float)(this.i - this.g)) * f + (((float)this.g) + 0.5f));
            this.l = (int)(((float)(this.j - this.h)) * f + (((float)this.h) + 0.5f));
        }
        g g0 = this.e;
        if(g0 != null) {
            f = (float)g0.get(((double)f));
        }
        HashMap hashMap0 = this.b;
        for(Object object0: hashMap0.keySet()) {
            ((e)hashMap0.get(((String)object0))).interpolate(v, v1, f, this);
        }
    }

    public boolean isEmpty() {
        return this.b.isEmpty();
    }

    public boolean isFirstDownAccepted(float f, float f1) {
        return false;
    }

    public boolean isTouchNotDone(float f) {
        throw null;
    }

    public void setTouchUp(float f, long v, float f1, float f2) {
    }

    public void setTransitionProperties(H h0) {
        h0.applyDelta(this.c);
        h0.applyDelta(this);
    }

    @Override  // m0.M
    public boolean setValue(int v, float f) {
        if(v == 706) {
            this.f = f;
        }
        return false;
    }

    @Override  // m0.M
    public boolean setValue(int v, int v1) {
        return false;
    }

    @Override  // m0.M
    public boolean setValue(int v, String s) {
        if(v == 705) {
            this.d = s;
            this.e = g.getInterpolator(s);
        }
        return false;
    }

    @Override  // m0.M
    public boolean setValue(int v, boolean z) {
        return false;
    }

    public void updateFrom(n0.g g0, int v) {
        ConstraintWidget.DimensionBehaviour[] arr_constraintWidget$DimensionBehaviour = g0.mListDimensionBehaviors;
        boolean z = true;
        boolean z1 = arr_constraintWidget$DimensionBehaviour[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        this.m = z1;
        if(arr_constraintWidget$DimensionBehaviour[1] != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            z = false;
        }
        this.m = z1 | z;
        if(v == 0) {
            int v2 = g0.getWidth();
            this.g = v2;
            this.k = v2;
            int v3 = g0.getHeight();
            this.h = v3;
            this.l = v3;
        }
        else {
            this.i = g0.getWidth();
            this.j = g0.getHeight();
        }
        ArrayList arrayList0 = g0.getChildren();
        int v4 = arrayList0.size();
        e[] arr_e = new e[v4];
        for(int v1 = 0; v1 < v4; ++v1) {
            n0.f f0 = (n0.f)arrayList0.get(v1);
            e e0 = this.getWidgetState(f0.stringId, null, v);
            arr_e[v1] = e0;
            e0.update(f0, v);
            String s = e0.d.getAnimateRelativeTo();
            if(s != null) {
                e0.setPathRelative(this.getWidgetState(s, null, v));
            }
        }
        this.calcStagger();
    }
}

