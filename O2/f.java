package o2;

import java.util.ArrayList;
import java.util.List;
import x2.a;

public abstract class f {
    public final ArrayList a;
    public boolean b;
    public final c c;
    public float d;
    public x2.c e;
    public Object f;
    public float g;
    public float h;

    public f(List list0) {
        super();
        b b0;
        this.a = new ArrayList(1);
        this.b = false;
        this.d = 0.0f;
        this.f = null;
        this.g = -1.0f;
        this.h = -1.0f;
        if(list0.isEmpty()) {
            b0 = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
        }
        else {
            e e0 = list0.size() == 1 ? new e(list0) : new d(list0);
            b0 = e0;
        }
        this.c = b0;
    }

    public final a a() {
        if(com.airbnb.lottie.c.isTraceEnabled()) {
            com.airbnb.lottie.c.beginSection("BaseKeyframeAnimation#getCurrentKeyframe");
        }
        a a0 = this.c.getCurrentKeyframe();
        if(com.airbnb.lottie.c.isTraceEnabled()) {
            com.airbnb.lottie.c.endSection("BaseKeyframeAnimation#getCurrentKeyframe");
        }
        return a0;
    }

    public void addUpdateListener(o2.a a0) {
        this.a.add(a0);
    }

    public float b() {
        if(this.h == -1.0f) {
            this.h = this.c.getEndProgress();
        }
        return this.h;
    }

    public final float c() {
        a a0 = this.a();
        if(a0 != null && !a0.isStatic()) {
            return a0.interpolator == null ? 0.0f : a0.interpolator.getInterpolation(this.d());
        }
        return 0.0f;
    }

    public final float d() {
        if(this.b) {
            return 0.0f;
        }
        a a0 = this.a();
        return a0.isStatic() ? 0.0f : (this.d - a0.getStartProgress()) / (a0.getEndProgress() - a0.getStartProgress());
    }

    public Object e(a a0, float f, float f1, float f2) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public float getProgress() {
        return this.d;
    }

    public Object getValue() {
        float f = this.d();
        if(this.e == null && this.c.isCachedValueEnabled(f)) {
            return this.f;
        }
        a a0 = this.a();
        Object object0 = a0.xInterpolator == null || a0.yInterpolator == null ? this.getValue(a0, this.c()) : this.e(a0, f, a0.xInterpolator.getInterpolation(f), a0.yInterpolator.getInterpolation(f));
        this.f = object0;
        return object0;
    }

    public abstract Object getValue(a arg1, float arg2);

    public boolean hasValueCallback() {
        return this.e != null;
    }

    public void notifyListeners() {
        if(com.airbnb.lottie.c.isTraceEnabled()) {
            com.airbnb.lottie.c.beginSection("BaseKeyframeAnimation#notifyListeners");
        }
        for(int v = 0; true; ++v) {
            ArrayList arrayList0 = this.a;
            if(v >= arrayList0.size()) {
                break;
            }
            ((o2.a)arrayList0.get(v)).onValueChanged();
        }
        if(com.airbnb.lottie.c.isTraceEnabled()) {
            com.airbnb.lottie.c.endSection("BaseKeyframeAnimation#notifyListeners");
        }
    }

    public void setIsDiscrete() {
        this.b = true;
    }

    public void setProgress(float f) {
        if(com.airbnb.lottie.c.isTraceEnabled()) {
            com.airbnb.lottie.c.beginSection("BaseKeyframeAnimation#setProgress");
        }
        c c0 = this.c;
        if(c0.isEmpty()) {
            if(com.airbnb.lottie.c.isTraceEnabled()) {
                com.airbnb.lottie.c.endSection("BaseKeyframeAnimation#setProgress");
            }
            return;
        }
        if(this.g == -1.0f) {
            this.g = c0.getStartDelayProgress();
        }
        float f1 = this.g;
        if(f < f1) {
            if(f1 == -1.0f) {
                this.g = c0.getStartDelayProgress();
            }
            f = this.g;
        }
        else if(f > this.b()) {
            f = this.b();
        }
        if(f == this.d) {
            if(com.airbnb.lottie.c.isTraceEnabled()) {
                com.airbnb.lottie.c.endSection("BaseKeyframeAnimation#setProgress");
            }
            return;
        }
        this.d = f;
        if(c0.isValueChanged(f)) {
            this.notifyListeners();
        }
        if(com.airbnb.lottie.c.isTraceEnabled()) {
            com.airbnb.lottie.c.endSection("BaseKeyframeAnimation#setProgress");
        }
    }

    public void setValueCallback(x2.c c0) {
        x2.c c1 = this.e;
        if(c1 != null) {
            c1.setAnimation(null);
        }
        this.e = c0;
        if(c0 != null) {
            c0.setAnimation(this);
        }
    }
}

