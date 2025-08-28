package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.a;
import androidx.constraintlayout.widget.l;
import androidx.constraintlayout.widget.r;
import java.util.HashMap;
import java.util.LinkedHashMap;
import m0.g;
import o0.G;
import o0.s;

public final class q implements Comparable {
    public static final boolean DEBUG = false;
    public static final String TAG = "MotionPaths";
    public int b;
    public int c;
    public final LinkedHashMap d;
    public float e;
    public float f;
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
    public float rotationY;

    public q() {
        super();
        this.rotationY = 0.0f;
        this.b = 0;
        this.d = new LinkedHashMap();
        this.e = 1.0f;
        this.f = 0.0f;
        this.g = 0.0f;
        this.h = 0.0f;
        this.i = 1.0f;
        this.j = 1.0f;
        this.k = NaNf;
        this.l = NaNf;
        this.m = 0.0f;
        this.n = 0.0f;
        this.o = 0.0f;
        this.p = NaNf;
        this.q = NaNf;
    }

    // 去混淆评级： 低(20)
    public static boolean a(float f, float f1) {
        return Float.isNaN(f) || Float.isNaN(f1) ? Float.isNaN(f) != Float.isNaN(f1) : Math.abs(f - f1) > 0.000001f;
    }

    public void addValues(HashMap hashMap0, int v) {
        for(Object object0: hashMap0.keySet()) {
            String s = (String)object0;
            G g0 = (G)hashMap0.get(s);
            if(g0 != null) {
                s.getClass();
                float f = 1.0f;
                float f1 = 0.0f;
                switch(s) {
                    case "alpha": {
                        if(!Float.isNaN(this.e)) {
                            f = this.e;
                        }
                        break;
                    }
                    case "elevation": {
                        if(!Float.isNaN(this.f)) {
                            f1 = this.f;
                        }
                        g0.setPoint(v, f1);
                        continue;
                    }
                    case "progress": {
                        if(!Float.isNaN(this.q)) {
                            f1 = this.q;
                        }
                        g0.setPoint(v, f1);
                        continue;
                    }
                    case "rotation": {
                        if(!Float.isNaN(this.g)) {
                            f1 = this.g;
                        }
                        g0.setPoint(v, f1);
                        continue;
                    }
                    case "rotationX": {
                        if(!Float.isNaN(this.h)) {
                            f1 = this.h;
                        }
                        g0.setPoint(v, f1);
                        continue;
                    }
                    case "rotationY": {
                        if(!Float.isNaN(this.rotationY)) {
                            f1 = this.rotationY;
                        }
                        g0.setPoint(v, f1);
                        continue;
                    }
                    case "scaleX": {
                        if(!Float.isNaN(this.i)) {
                            f = this.i;
                        }
                        g0.setPoint(v, f);
                        continue;
                    }
                    case "scaleY": {
                        if(!Float.isNaN(this.j)) {
                            f = this.j;
                        }
                        g0.setPoint(v, f);
                        continue;
                    }
                    case "transformPivotX": {
                        if(!Float.isNaN(this.k)) {
                            f1 = this.k;
                        }
                        g0.setPoint(v, f1);
                        continue;
                    }
                    case "transformPivotY": {
                        if(!Float.isNaN(this.l)) {
                            f1 = this.l;
                        }
                        g0.setPoint(v, f1);
                        continue;
                    }
                    case "transitionPathRotate": {
                        if(!Float.isNaN(this.p)) {
                            f1 = this.p;
                        }
                        g0.setPoint(v, f1);
                        continue;
                    }
                    case "translationX": {
                        if(!Float.isNaN(this.m)) {
                            f1 = this.m;
                        }
                        g0.setPoint(v, f1);
                        continue;
                    }
                    case "translationY": {
                        if(!Float.isNaN(this.n)) {
                            f1 = this.n;
                        }
                        g0.setPoint(v, f1);
                        continue;
                    }
                    case "translationZ": {
                        if(!Float.isNaN(this.o)) {
                            f1 = this.o;
                        }
                        g0.setPoint(v, f1);
                        continue;
                    }
                    default: {
                        if(s.startsWith("CUSTOM")) {
                            String s1 = s.split(",")[1];
                            LinkedHashMap linkedHashMap0 = this.d;
                            if(!linkedHashMap0.containsKey(s1)) {
                                continue;
                            }
                            a a0 = (a)linkedHashMap0.get(s1);
                            if(g0 instanceof s) {
                                ((s)g0).setPoint(v, a0);
                            }
                            else {
                                Log.e("MotionPaths", s + " ViewSpline not a CustomSet frame = " + v + ", value" + a0.getValueToInterpolate() + g0);
                            }
                        }
                        else {
                            Log.e("MotionPaths", "UNKNOWN spline " + s);
                        }
                        continue;
                    }
                }
                g0.setPoint(v, f);
            }
        }
    }

    public void applyParameters(View view0) {
        this.c = view0.getVisibility();
        this.e = view0.getVisibility() == 0 ? view0.getAlpha() : 0.0f;
        this.f = view0.getElevation();
        this.g = view0.getRotation();
        this.h = view0.getRotationX();
        this.rotationY = view0.getRotationY();
        this.i = view0.getScaleX();
        this.j = view0.getScaleY();
        this.k = view0.getPivotX();
        this.l = view0.getPivotY();
        this.m = view0.getTranslationX();
        this.n = view0.getTranslationY();
        this.o = view0.getTranslationZ();
    }

    public void applyParameters(l l0) {
        this.b = l0.propertySet.mVisibilityMode;
        this.c = l0.propertySet.visibility;
        this.e = l0.propertySet.visibility == 0 || l0.propertySet.mVisibilityMode != 0 ? l0.propertySet.alpha : 0.0f;
        this.f = l0.transform.elevation;
        this.g = l0.transform.rotation;
        this.h = l0.transform.rotationX;
        this.rotationY = l0.transform.rotationY;
        this.i = l0.transform.scaleX;
        this.j = l0.transform.scaleY;
        this.k = l0.transform.transformPivotX;
        this.l = l0.transform.transformPivotY;
        this.m = l0.transform.translationX;
        this.n = l0.transform.translationY;
        this.o = l0.transform.translationZ;
        g.getInterpolator(l0.motion.mTransitionEasing);
        this.p = l0.motion.mPathRotate;
        this.q = l0.propertySet.mProgress;
        for(Object object0: l0.mCustomConstraints.keySet()) {
            String s = (String)object0;
            a a0 = (a)l0.mCustomConstraints.get(s);
            if(a0.isContinuous()) {
                this.d.put(s, a0);
            }
        }
    }

    public int compareTo(q q0) {
        q0.getClass();
        return 0;
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((q)object0));
    }

    public void setState(Rect rect0, View view0, int v, float f) {
        rect0.width();
        rect0.height();
        this.applyParameters(view0);
        this.k = NaNf;
        this.l = NaNf;
        switch(v) {
            case 1: {
                this.g = f - 90.0f;
                return;
            }
            case 2: {
                this.g = f + 90.0f;
            }
        }
    }

    public void setState(Rect rect0, r r0, int v, int v1) {
        rect0.width();
        rect0.height();
        this.applyParameters(r0.getParameters(v1));
        switch(v) {
            case 1: 
            case 3: {
                this.g -= 90.0f;
                return;
            }
            case 2: 
            case 4: {
                float f = this.g + 90.0f;
                this.g = f;
                if(f > 180.0f) {
                    this.g = f - 360.0f;
                }
            }
        }
    }

    public void setState(View view0) {
        view0.getX();
        view0.getY();
        view0.getWidth();
        view0.getHeight();
        this.applyParameters(view0);
    }
}

