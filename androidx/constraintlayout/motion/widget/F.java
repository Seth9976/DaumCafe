package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.a;
import androidx.constraintlayout.widget.x;
import java.util.HashMap;
import java.util.HashSet;
import m0.A;
import o0.s;

public final class f extends d {
    public static final int KEY_TYPE = 1;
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
    public float s;
    public float t;

    public f() {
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
        this.s = NaNf;
        this.t = NaNf;
        this.d = 1;
        this.e = new HashMap();
    }

    @Override  // androidx.constraintlayout.motion.widget.d
    public void addValues(HashMap hashMap0) {
        for(Object object0: hashMap0.keySet()) {
            String s = (String)object0;
            A a0 = (A)hashMap0.get(s);
            if(a0 == null) {
            }
            else if(s.startsWith("CUSTOM")) {
                a a1 = (a)this.e.get(s.substring(7));
                if(a1 == null) {
                    continue;
                }
                ((s)a0).setPoint(this.a, a1);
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
                        a0.setPoint(this.a, this.h);
                        continue;
                    }
                    case "progress": {
                        if(Float.isNaN(this.t)) {
                            continue;
                        }
                        a0.setPoint(this.a, this.t);
                        continue;
                    }
                    case "rotation": {
                        if(Float.isNaN(this.i)) {
                            continue;
                        }
                        a0.setPoint(this.a, this.i);
                        continue;
                    }
                    case "rotationX": {
                        if(Float.isNaN(this.j)) {
                            continue;
                        }
                        a0.setPoint(this.a, this.j);
                        continue;
                    }
                    case "rotationY": {
                        if(Float.isNaN(this.k)) {
                            continue;
                        }
                        a0.setPoint(this.a, this.k);
                        continue;
                    }
                    case "scaleX": {
                        if(Float.isNaN(this.o)) {
                            continue;
                        }
                        a0.setPoint(this.a, this.o);
                        continue;
                    }
                    case "scaleY": {
                        if(Float.isNaN(this.p)) {
                            continue;
                        }
                        a0.setPoint(this.a, this.p);
                        continue;
                    }
                    case "transformPivotX": {
                        if(Float.isNaN(this.j)) {
                            continue;
                        }
                        a0.setPoint(this.a, this.l);
                        continue;
                    }
                    case "transformPivotY": {
                        if(Float.isNaN(this.k)) {
                            continue;
                        }
                        a0.setPoint(this.a, this.m);
                        continue;
                    }
                    case "transitionPathRotate": {
                        if(Float.isNaN(this.n)) {
                            continue;
                        }
                        a0.setPoint(this.a, this.n);
                        continue;
                    }
                    case "translationX": {
                        if(Float.isNaN(this.q)) {
                            continue;
                        }
                        a0.setPoint(this.a, this.q);
                        continue;
                    }
                    case "translationY": {
                        if(Float.isNaN(this.r)) {
                            continue;
                        }
                        a0.setPoint(this.a, this.r);
                        continue;
                    }
                    case "translationZ": {
                        if(Float.isNaN(this.s)) {
                            continue;
                        }
                        a0.setPoint(this.a, this.s);
                        continue;
                    }
                    default: {
                        continue;
                    }
                }
                a0.setPoint(this.a, this.g);
            }
        }
    }

    @Override  // androidx.constraintlayout.motion.widget.d
    public d clone() {
        return new f().copy(this);
    }

    @Override  // androidx.constraintlayout.motion.widget.d
    public Object clone() {
        return this.clone();
    }

    @Override  // androidx.constraintlayout.motion.widget.d
    public d copy(d d0) {
        super.copy(d0);
        this.f = ((f)d0).f;
        this.g = ((f)d0).g;
        this.h = ((f)d0).h;
        this.i = ((f)d0).i;
        this.j = ((f)d0).j;
        this.k = ((f)d0).k;
        this.l = ((f)d0).l;
        this.m = ((f)d0).m;
        this.n = ((f)d0).n;
        this.o = ((f)d0).o;
        this.p = ((f)d0).p;
        this.q = ((f)d0).q;
        this.r = ((f)d0).r;
        this.s = ((f)d0).s;
        this.t = ((f)d0).t;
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
        if(!Float.isNaN(this.l)) {
            hashSet0.add("transformPivotX");
        }
        if(!Float.isNaN(this.m)) {
            hashSet0.add("transformPivotY");
        }
        if(!Float.isNaN(this.q)) {
            hashSet0.add("translationX");
        }
        if(!Float.isNaN(this.r)) {
            hashSet0.add("translationY");
        }
        if(!Float.isNaN(this.s)) {
            hashSet0.add("translationZ");
        }
        if(!Float.isNaN(this.n)) {
            hashSet0.add("transitionPathRotate");
        }
        if(!Float.isNaN(this.o)) {
            hashSet0.add("scaleX");
        }
        if(!Float.isNaN(this.p)) {
            hashSet0.add("scaleY");
        }
        if(!Float.isNaN(this.t)) {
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
        e.read(this, context0.obtainStyledAttributes(attributeSet0, x.KeyAttribute));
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
        if(!Float.isNaN(this.l)) {
            hashMap0.put("transformPivotX", this.f);
        }
        if(!Float.isNaN(this.m)) {
            hashMap0.put("transformPivotY", this.f);
        }
        if(!Float.isNaN(this.q)) {
            hashMap0.put("translationX", this.f);
        }
        if(!Float.isNaN(this.r)) {
            hashMap0.put("translationY", this.f);
        }
        if(!Float.isNaN(this.s)) {
            hashMap0.put("translationZ", this.f);
        }
        if(!Float.isNaN(this.n)) {
            hashMap0.put("transitionPathRotate", this.f);
        }
        if(!Float.isNaN(this.o)) {
            hashMap0.put("scaleX", this.f);
        }
        if(!Float.isNaN(this.p)) {
            hashMap0.put("scaleY", this.f);
        }
        if(!Float.isNaN(this.t)) {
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
                this.t = d.a(object0);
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
                this.o = d.a(object0);
                return;
            }
            case "scaleY": {
                this.p = d.a(object0);
                return;
            }
            case "transformPivotX": {
                this.l = d.a(object0);
                return;
            }
            case "transformPivotY": {
                this.m = d.a(object0);
                return;
            }
            case "transitionEasing": {
                object0.toString();
                return;
            }
            case "transitionPathRotate": {
                this.n = d.a(object0);
                return;
            }
            case "translationX": {
                this.q = d.a(object0);
                return;
            }
            case "translationY": {
                this.r = d.a(object0);
                return;
            }
            case "translationZ": {
                this.s = d.a(object0);
                return;
            }
            case "visibility": {
                if(object0 instanceof Boolean) {
                    ((Boolean)object0).booleanValue();
                    return;
                }
                object0.toString();
            }
        }
    }
}

