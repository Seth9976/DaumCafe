package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import androidx.constraintlayout.widget.a;
import androidx.constraintlayout.widget.x;
import java.util.HashMap;
import java.util.HashSet;
import o0.J;
import o0.W;

public final class n extends d {
    public static final int KEY_TYPE = 3;
    public static final int SHAPE_BOUNCE = 6;
    public static final int SHAPE_COS_WAVE = 5;
    public static final int SHAPE_REVERSE_SAW_WAVE = 4;
    public static final int SHAPE_SAW_WAVE = 3;
    public static final int SHAPE_SIN_WAVE = 0;
    public static final int SHAPE_SQUARE_WAVE = 1;
    public static final int SHAPE_TRIANGLE_WAVE = 2;
    public static final String WAVE_OFFSET = "waveOffset";
    public static final String WAVE_PERIOD = "wavePeriod";
    public static final String WAVE_SHAPE = "waveShape";
    public int f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public int s;
    public float t;
    public float u;

    public n() {
        super();
        this.f = -1;
        this.g = NaNf;
        this.h = NaNf;
        this.i = NaNf;
        this.j = NaNf;
        this.k = NaNf;
        this.l = NaNf;
        this.m = NaNf;
        this.n = NaNf;
        this.o = NaNf;
        this.p = NaNf;
        this.q = NaNf;
        this.r = NaNf;
        this.s = 0;
        this.t = NaNf;
        this.u = 0.0f;
        this.d = 3;
        this.e = new HashMap();
    }

    public void addTimeValues(HashMap hashMap0) {
        for(Object object0: hashMap0.keySet()) {
            String s = (String)object0;
            W w0 = (W)hashMap0.get(s);
            if(w0 == null) {
            }
            else if(s.startsWith("CUSTOM")) {
                a a0 = (a)this.e.get(s.substring(7));
                if(a0 == null) {
                    continue;
                }
                ((J)w0).setPoint(this.a, a0, this.t, this.s, this.u);
            }
            else {
                switch(s) {
                    case "alpha": {
                        if(!Float.isNaN(this.g)) {
                            break;
                        }
                        continue;
                    }
                    case "elevation": {
                        if(Float.isNaN(this.h)) {
                            continue;
                        }
                        w0.setPoint(this.a, this.h, this.t, this.s, this.u);
                        continue;
                    }
                    case "progress": {
                        if(Float.isNaN(this.r)) {
                            continue;
                        }
                        w0.setPoint(this.a, this.r, this.t, this.s, this.u);
                        continue;
                    }
                    case "rotation": {
                        if(Float.isNaN(this.i)) {
                            continue;
                        }
                        w0.setPoint(this.a, this.i, this.t, this.s, this.u);
                        continue;
                    }
                    case "rotationX": {
                        if(Float.isNaN(this.j)) {
                            continue;
                        }
                        w0.setPoint(this.a, this.j, this.t, this.s, this.u);
                        continue;
                    }
                    case "rotationY": {
                        if(Float.isNaN(this.k)) {
                            continue;
                        }
                        w0.setPoint(this.a, this.k, this.t, this.s, this.u);
                        continue;
                    }
                    case "scaleX": {
                        if(Float.isNaN(this.m)) {
                            continue;
                        }
                        w0.setPoint(this.a, this.m, this.t, this.s, this.u);
                        continue;
                    }
                    case "scaleY": {
                        if(Float.isNaN(this.n)) {
                            continue;
                        }
                        w0.setPoint(this.a, this.n, this.t, this.s, this.u);
                        continue;
                    }
                    case "transitionPathRotate": {
                        if(Float.isNaN(this.l)) {
                            continue;
                        }
                        w0.setPoint(this.a, this.l, this.t, this.s, this.u);
                        continue;
                    }
                    case "translationX": {
                        if(Float.isNaN(this.o)) {
                            continue;
                        }
                        w0.setPoint(this.a, this.o, this.t, this.s, this.u);
                        continue;
                    }
                    case "translationY": {
                        if(Float.isNaN(this.p)) {
                            continue;
                        }
                        w0.setPoint(this.a, this.p, this.t, this.s, this.u);
                        continue;
                    }
                    case "translationZ": {
                        if(Float.isNaN(this.q)) {
                            continue;
                        }
                        w0.setPoint(this.a, this.q, this.t, this.s, this.u);
                        continue;
                    }
                    default: {
                        Log.e("KeyTimeCycles", "UNKNOWN addValues \"" + s + "\"");
                        continue;
                    }
                }
                w0.setPoint(this.a, this.g, this.t, this.s, this.u);
            }
        }
    }

    @Override  // androidx.constraintlayout.motion.widget.d
    public void addValues(HashMap hashMap0) {
        throw new IllegalArgumentException(" KeyTimeCycles do not support SplineSet");
    }

    @Override  // androidx.constraintlayout.motion.widget.d
    public d clone() {
        return new n().copy(this);
    }

    @Override  // androidx.constraintlayout.motion.widget.d
    public Object clone() {
        return this.clone();
    }

    @Override  // androidx.constraintlayout.motion.widget.d
    public d copy(d d0) {
        super.copy(d0);
        ((n)d0).getClass();
        this.f = ((n)d0).f;
        this.s = ((n)d0).s;
        this.t = ((n)d0).t;
        this.u = ((n)d0).u;
        this.r = ((n)d0).r;
        this.g = ((n)d0).g;
        this.h = ((n)d0).h;
        this.i = ((n)d0).i;
        this.l = ((n)d0).l;
        this.j = ((n)d0).j;
        this.k = ((n)d0).k;
        this.m = ((n)d0).m;
        this.n = ((n)d0).n;
        this.o = ((n)d0).o;
        this.p = ((n)d0).p;
        this.q = ((n)d0).q;
        return this;
    }

    @Override  // androidx.constraintlayout.motion.widget.d
    public void getAttributeNames(HashSet hashSet0) {
        if(!Float.isNaN(this.g)) {
            hashSet0.add("alpha");
        }
        if(!Float.isNaN(this.h)) {
            hashSet0.add("elevation");
        }
        if(!Float.isNaN(this.i)) {
            hashSet0.add("rotation");
        }
        if(!Float.isNaN(this.j)) {
            hashSet0.add("rotationX");
        }
        if(!Float.isNaN(this.k)) {
            hashSet0.add("rotationY");
        }
        if(!Float.isNaN(this.o)) {
            hashSet0.add("translationX");
        }
        if(!Float.isNaN(this.p)) {
            hashSet0.add("translationY");
        }
        if(!Float.isNaN(this.q)) {
            hashSet0.add("translationZ");
        }
        if(!Float.isNaN(this.l)) {
            hashSet0.add("transitionPathRotate");
        }
        if(!Float.isNaN(this.m)) {
            hashSet0.add("scaleX");
        }
        if(!Float.isNaN(this.n)) {
            hashSet0.add("scaleY");
        }
        if(!Float.isNaN(this.r)) {
            hashSet0.add("progress");
        }
        if(this.e.size() > 0) {
            for(Object object0: this.e.keySet()) {
                hashSet0.add("CUSTOM," + ((String)object0));
            }
        }
    }

    @Override  // androidx.constraintlayout.motion.widget.d
    public void load(Context context0, AttributeSet attributeSet0) {
        m.read(this, context0.obtainStyledAttributes(attributeSet0, x.KeyTimeCycle));
    }

    @Override  // androidx.constraintlayout.motion.widget.d
    public void setInterpolation(HashMap hashMap0) {
        if(this.f == -1) {
            return;
        }
        if(!Float.isNaN(this.g)) {
            hashMap0.put("alpha", this.f);
        }
        if(!Float.isNaN(this.h)) {
            hashMap0.put("elevation", this.f);
        }
        if(!Float.isNaN(this.i)) {
            hashMap0.put("rotation", this.f);
        }
        if(!Float.isNaN(this.j)) {
            hashMap0.put("rotationX", this.f);
        }
        if(!Float.isNaN(this.k)) {
            hashMap0.put("rotationY", this.f);
        }
        if(!Float.isNaN(this.o)) {
            hashMap0.put("translationX", this.f);
        }
        if(!Float.isNaN(this.p)) {
            hashMap0.put("translationY", this.f);
        }
        if(!Float.isNaN(this.q)) {
            hashMap0.put("translationZ", this.f);
        }
        if(!Float.isNaN(this.l)) {
            hashMap0.put("transitionPathRotate", this.f);
        }
        if(!Float.isNaN(this.m)) {
            hashMap0.put("scaleX", this.f);
        }
        if(!Float.isNaN(this.m)) {
            hashMap0.put("scaleY", this.f);
        }
        if(!Float.isNaN(this.r)) {
            hashMap0.put("progress", this.f);
        }
        if(this.e.size() > 0) {
            for(Object object0: this.e.keySet()) {
                hashMap0.put(androidx.compose.ui.contentcapture.a.D("CUSTOM,", ((String)object0)), this.f);
            }
        }
    }

    @Override  // androidx.constraintlayout.motion.widget.d
    public void setValue(String s, Object object0) {
        s.getClass();
        switch(s) {
            case "alpha": {
                this.g = d.a(object0);
                return;
            }
            case "curveFit": {
                this.f = d.b(object0);
                return;
            }
            case "elevation": {
                this.h = d.a(object0);
                return;
            }
            case "motionProgress": {
                this.r = d.a(object0);
                return;
            }
            case "rotation": {
                this.i = d.a(object0);
                return;
            }
            case "rotationX": {
                this.j = d.a(object0);
                return;
            }
            case "rotationY": {
                this.k = d.a(object0);
                return;
            }
            case "scaleX": {
                this.m = d.a(object0);
                return;
            }
            case "scaleY": {
                this.n = d.a(object0);
                return;
            }
            case "transitionEasing": {
                object0.toString();
                return;
            }
            case "transitionPathRotate": {
                this.l = d.a(object0);
                return;
            }
            case "translationX": {
                this.o = d.a(object0);
                return;
            }
            case "translationY": {
                this.p = d.a(object0);
                return;
            }
            case "translationZ": {
                this.q = d.a(object0);
                return;
            }
            case "waveOffset": {
                this.u = d.a(object0);
                return;
            }
            case "wavePeriod": {
                this.t = d.a(object0);
                return;
            }
            case "waveShape": {
                if(object0 instanceof Integer) {
                    this.s = d.b(object0);
                    return;
                }
                this.s = 7;
                object0.toString();
            }
        }
    }
}

