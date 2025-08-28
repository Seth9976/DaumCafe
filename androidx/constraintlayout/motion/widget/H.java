package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.ConstraintAttribute.AttributeType;
import androidx.constraintlayout.widget.a;
import androidx.constraintlayout.widget.x;
import java.util.HashMap;
import java.util.HashSet;
import m0.A;
import o0.q;

public final class h extends d {
    public static final int KEY_TYPE = 4;
    public static final int SHAPE_BOUNCE = 6;
    public static final int SHAPE_COS_WAVE = 5;
    public static final int SHAPE_REVERSE_SAW_WAVE = 4;
    public static final int SHAPE_SAW_WAVE = 3;
    public static final int SHAPE_SIN_WAVE = 0;
    public static final int SHAPE_SQUARE_WAVE = 1;
    public static final int SHAPE_TRIANGLE_WAVE = 2;
    public static final String WAVE_OFFSET = "waveOffset";
    public static final String WAVE_PERIOD = "wavePeriod";
    public static final String WAVE_PHASE = "wavePhase";
    public static final String WAVE_SHAPE = "waveShape";
    public int f;
    public int g;
    public String h;
    public float i;
    public float j;
    public float k;
    public float l;
    public int m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;
    public float w;
    public float x;

    public h() {
        super();
        this.f = 0;
        this.g = -1;
        this.h = null;
        this.i = NaNf;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = NaNf;
        this.m = -1;
        this.n = NaNf;
        this.o = NaNf;
        this.p = NaNf;
        this.q = NaNf;
        this.r = NaNf;
        this.s = NaNf;
        this.t = NaNf;
        this.u = NaNf;
        this.v = NaNf;
        this.w = NaNf;
        this.x = NaNf;
        this.d = 4;
        this.e = new HashMap();
    }

    public void addCycleValues(HashMap hashMap0) {
        for(Object object0: hashMap0.keySet()) {
            String s = (String)object0;
            if(s.startsWith("CUSTOM")) {
                a a0 = (a)this.e.get(s.substring(7));
                if(a0 == null || a0.getType() != ConstraintAttribute.AttributeType.FLOAT_TYPE) {
                    continue;
                }
                q q0 = (q)hashMap0.get(s);
                if(q0 == null) {
                    continue;
                }
                q0.setPoint(this.a, this.g, this.h, this.m, this.i, this.j, this.k, a0.getValueToInterpolate(), a0);
            }
            else {
                float f = this.getValue(s);
                if(!Float.isNaN(f)) {
                    q q1 = (q)hashMap0.get(s);
                    if(q1 != null) {
                        q1.setPoint(this.a, this.g, this.h, this.m, this.i, this.j, this.k, f);
                    }
                }
            }
        }
    }

    @Override  // androidx.constraintlayout.motion.widget.d
    public void addValues(HashMap hashMap0) {
        b.logStack("KeyCycle", "add " + hashMap0.size() + " values", 2);
        for(Object object0: hashMap0.keySet()) {
            String s = (String)object0;
            A a0 = (A)hashMap0.get(s);
            if(a0 != null) {
                s.getClass();
                switch(s) {
                    case "alpha": {
                        a0.setPoint(this.a, this.n);
                        break;
                    }
                    case "elevation": {
                        a0.setPoint(this.a, this.o);
                        break;
                    }
                    case "progress": {
                        a0.setPoint(this.a, this.l);
                        break;
                    }
                    case "rotation": {
                        a0.setPoint(this.a, this.p);
                        break;
                    }
                    case "rotationX": {
                        a0.setPoint(this.a, this.r);
                        break;
                    }
                    case "rotationY": {
                        a0.setPoint(this.a, this.s);
                        break;
                    }
                    case "scaleX": {
                        a0.setPoint(this.a, this.t);
                        break;
                    }
                    case "scaleY": {
                        a0.setPoint(this.a, this.u);
                        break;
                    }
                    case "transitionPathRotate": {
                        a0.setPoint(this.a, this.q);
                        break;
                    }
                    case "translationX": {
                        a0.setPoint(this.a, this.v);
                        break;
                    }
                    case "translationY": {
                        a0.setPoint(this.a, this.w);
                        break;
                    }
                    case "translationZ": {
                        a0.setPoint(this.a, this.x);
                        break;
                    }
                    case "waveOffset": {
                        a0.setPoint(this.a, this.j);
                        break;
                    }
                    case "wavePhase": {
                        a0.setPoint(this.a, this.k);
                        break;
                    }
                    default: {
                        if(s.startsWith("CUSTOM")) {
                            continue;
                        }
                        Log.v("WARNING KeyCycle", "  UNKNOWN  " + s);
                    }
                }
            }
        }
    }

    @Override  // androidx.constraintlayout.motion.widget.d
    public d clone() {
        return new h().copy(this);
    }

    @Override  // androidx.constraintlayout.motion.widget.d
    public Object clone() {
        return this.clone();
    }

    @Override  // androidx.constraintlayout.motion.widget.d
    public d copy(d d0) {
        super.copy(d0);
        h h0 = (h)d0;
        h0.getClass();
        this.f = h0.f;
        this.g = h0.g;
        this.h = h0.h;
        this.i = h0.i;
        this.j = h0.j;
        this.k = h0.k;
        this.l = h0.l;
        this.m = h0.m;
        this.n = h0.n;
        this.o = h0.o;
        this.p = h0.p;
        this.q = h0.q;
        this.r = h0.r;
        this.s = h0.s;
        this.t = h0.t;
        this.u = h0.u;
        this.v = h0.v;
        this.w = h0.w;
        this.x = h0.x;
        return this;
    }

    @Override  // androidx.constraintlayout.motion.widget.d
    public void getAttributeNames(HashSet hashSet0) {
        if(!Float.isNaN(this.n)) {
            hashSet0.add("alpha");
        }
        if(!Float.isNaN(this.o)) {
            hashSet0.add("elevation");
        }
        if(!Float.isNaN(this.p)) {
            hashSet0.add("rotation");
        }
        if(!Float.isNaN(this.r)) {
            hashSet0.add("rotationX");
        }
        if(!Float.isNaN(this.s)) {
            hashSet0.add("rotationY");
        }
        if(!Float.isNaN(this.t)) {
            hashSet0.add("scaleX");
        }
        if(!Float.isNaN(this.u)) {
            hashSet0.add("scaleY");
        }
        if(!Float.isNaN(this.q)) {
            hashSet0.add("transitionPathRotate");
        }
        if(!Float.isNaN(this.v)) {
            hashSet0.add("translationX");
        }
        if(!Float.isNaN(this.w)) {
            hashSet0.add("translationY");
        }
        if(!Float.isNaN(this.x)) {
            hashSet0.add("translationZ");
        }
        if(this.e.size() > 0) {
            for(Object object0: this.e.keySet()) {
                hashSet0.add("CUSTOM," + ((String)object0));
            }
        }
    }

    public float getValue(String s) {
        s.getClass();
        switch(s) {
            case "alpha": {
                return this.n;
            }
            case "elevation": {
                return this.o;
            }
            case "progress": {
                return this.l;
            }
            case "rotation": {
                return this.p;
            }
            case "rotationX": {
                return this.r;
            }
            case "rotationY": {
                return this.s;
            }
            case "scaleX": {
                return this.t;
            }
            case "scaleY": {
                return this.u;
            }
            case "transitionPathRotate": {
                return this.q;
            }
            case "translationX": {
                return this.v;
            }
            case "translationY": {
                return this.w;
            }
            case "translationZ": {
                return this.x;
            }
            case "waveOffset": {
                return this.j;
            }
            case "wavePhase": {
                return this.k;
            }
            default: {
                if(!s.startsWith("CUSTOM")) {
                    Log.v("WARNING! KeyCycle", "  UNKNOWN  " + s);
                }
                return NaNf;
            }
        }
    }

    @Override  // androidx.constraintlayout.motion.widget.d
    public void load(Context context0, AttributeSet attributeSet0) {
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, x.KeyCycle);
        int v = typedArray0.getIndexCount();
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = typedArray0.getIndex(v1);
            SparseIntArray sparseIntArray0 = g.a;
            switch(sparseIntArray0.get(v2)) {
                case 1: {
                    if(H.IS_IN_EDIT_MODE) {
                        int v3 = typedArray0.getResourceId(v2, this.b);
                        this.b = v3;
                        if(v3 == -1) {
                            this.c = typedArray0.getString(v2);
                        }
                    }
                    else if(typedArray0.peekValue(v2).type == 3) {
                        this.c = typedArray0.getString(v2);
                    }
                    else {
                        this.b = typedArray0.getResourceId(v2, this.b);
                    }
                    break;
                }
                case 2: {
                    this.a = typedArray0.getInt(v2, this.a);
                    break;
                }
                case 3: {
                    typedArray0.getString(v2);
                    break;
                }
                case 4: {
                    this.f = typedArray0.getInteger(v2, this.f);
                    break;
                }
                case 5: {
                    if(typedArray0.peekValue(v2).type == 3) {
                        this.h = typedArray0.getString(v2);
                        this.g = 7;
                    }
                    else {
                        this.g = typedArray0.getInt(v2, this.g);
                    }
                    break;
                }
                case 6: {
                    this.i = typedArray0.getFloat(v2, this.i);
                    break;
                }
                case 7: {
                    this.j = typedArray0.peekValue(v2).type == 5 ? typedArray0.getDimension(v2, this.j) : typedArray0.getFloat(v2, this.j);
                    break;
                }
                case 8: {
                    this.m = typedArray0.getInt(v2, this.m);
                    break;
                }
                case 9: {
                    this.n = typedArray0.getFloat(v2, this.n);
                    break;
                }
                case 10: {
                    this.o = typedArray0.getDimension(v2, this.o);
                    break;
                }
                case 11: {
                    this.p = typedArray0.getFloat(v2, this.p);
                    break;
                }
                case 12: {
                    this.r = typedArray0.getFloat(v2, this.r);
                    break;
                }
                case 13: {
                    this.s = typedArray0.getFloat(v2, this.s);
                    break;
                }
                case 14: {
                    this.q = typedArray0.getFloat(v2, this.q);
                    break;
                }
                case 15: {
                    this.t = typedArray0.getFloat(v2, this.t);
                    break;
                }
                case 16: {
                    this.u = typedArray0.getFloat(v2, this.u);
                    break;
                }
                case 17: {
                    this.v = typedArray0.getDimension(v2, this.v);
                    break;
                }
                case 18: {
                    this.w = typedArray0.getDimension(v2, this.w);
                    break;
                }
                case 19: {
                    this.x = typedArray0.getDimension(v2, this.x);
                    break;
                }
                case 20: {
                    this.l = typedArray0.getFloat(v2, this.l);
                    break;
                }
                case 21: {
                    this.k = typedArray0.getFloat(v2, this.k) / 360.0f;
                    break;
                }
                default: {
                    Log.e("KeyCycle", "unused attribute 0x" + Integer.toHexString(v2) + "   " + sparseIntArray0.get(v2));
                }
            }
        }
    }

    @Override  // androidx.constraintlayout.motion.widget.d
    public void setValue(String s, Object object0) {
        s.getClass();
        switch(s) {
            case "alpha": {
                this.n = d.a(object0);
                return;
            }
            case "curveFit": {
                this.f = d.b(object0);
                return;
            }
            case "elevation": {
                this.o = d.a(object0);
                return;
            }
            case "motionProgress": {
                this.l = d.a(object0);
                return;
            }
            case "rotation": {
                this.p = d.a(object0);
                return;
            }
            case "rotationX": {
                this.r = d.a(object0);
                return;
            }
            case "rotationY": {
                this.s = d.a(object0);
                return;
            }
            case "scaleX": {
                this.t = d.a(object0);
                return;
            }
            case "scaleY": {
                this.u = d.a(object0);
                return;
            }
            case "transitionEasing": {
                object0.toString();
                return;
            }
            case "transitionPathRotate": {
                this.q = d.a(object0);
                return;
            }
            case "translationX": {
                this.v = d.a(object0);
                return;
            }
            case "translationY": {
                this.w = d.a(object0);
                return;
            }
            case "translationZ": {
                this.x = d.a(object0);
                return;
            }
            case "waveOffset": {
                this.j = d.a(object0);
                return;
            }
            case "wavePeriod": {
                this.i = d.a(object0);
                return;
            }
            case "wavePhase": {
                this.k = d.a(object0);
                return;
            }
            case "waveShape": {
                if(object0 instanceof Integer) {
                    this.g = d.b(object0);
                    return;
                }
                this.g = 7;
                this.h = object0.toString();
            }
        }
    }
}

