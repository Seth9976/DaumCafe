package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.a;
import androidx.constraintlayout.widget.x;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;

public final class p extends d {
    public static final String CROSS = "CROSS";
    public static final int KEY_TYPE = 5;
    public static final String NEGATIVE_CROSS = "negativeCross";
    public static final String POSITIVE_CROSS = "positiveCross";
    public static final String POST_LAYOUT = "postLayout";
    public static final String TRIGGER_COLLISION_ID = "triggerCollisionId";
    public static final String TRIGGER_COLLISION_VIEW = "triggerCollisionView";
    public static final String TRIGGER_ID = "triggerID";
    public static final String TRIGGER_RECEIVER = "triggerReceiver";
    public static final String TRIGGER_SLACK = "triggerSlack";
    public static final String VIEW_TRANSITION_ON_CROSS = "viewTransitionOnCross";
    public static final String VIEW_TRANSITION_ON_NEGATIVE_CROSS = "viewTransitionOnNegativeCross";
    public static final String VIEW_TRANSITION_ON_POSITIVE_CROSS = "viewTransitionOnPositiveCross";
    public float f;
    public int g;
    public int h;
    public int i;
    public RectF j;
    public RectF k;
    public HashMap l;
    public String m;
    public int n;
    public String o;
    public String p;
    public int q;
    public int r;
    public View s;
    public boolean t;
    public boolean u;
    public boolean v;
    public float w;
    public float x;
    public boolean y;

    public p() {
        super();
        this.f = 0.1f;
        this.g = d.UNSET;
        this.h = d.UNSET;
        this.i = d.UNSET;
        this.j = new RectF();
        this.k = new RectF();
        this.l = new HashMap();
        this.m = null;
        this.n = d.UNSET;
        this.o = null;
        this.p = null;
        this.q = d.UNSET;
        this.r = d.UNSET;
        this.s = null;
        this.t = true;
        this.u = true;
        this.v = true;
        this.w = NaNf;
        this.y = false;
        this.d = 5;
        this.e = new HashMap();
    }

    @Override  // androidx.constraintlayout.motion.widget.d
    public void addValues(HashMap hashMap0) {
    }

    public final void c(String s, View view0) {
        Method method0;
        if(s == null) {
            return;
        }
        if(s.startsWith(".")) {
            boolean z = s.length() == 1;
            if(!z) {
                s = s.substring(1).toLowerCase(Locale.ROOT);
            }
            for(Object object0: this.e.keySet()) {
                String s1 = (String)object0;
                if(z || s1.toLowerCase(Locale.ROOT).matches(s)) {
                    a a0 = (a)this.e.get(s1);
                    if(a0 != null) {
                        a0.applyCustom(view0);
                    }
                }
            }
            return;
        }
        if(this.l.containsKey(s)) {
            method0 = (Method)this.l.get(s);
            if(method0 == null) {
                return;
            }
        }
        else {
            method0 = null;
        }
        if(method0 == null) {
            try {
                method0 = view0.getClass().getMethod(s, null);
                this.l.put(s, method0);
            }
            catch(NoSuchMethodException unused_ex) {
                this.l.put(s, null);
                Log.e("KeyTrigger", "Could not find method \"" + s + "\"on class " + view0.getClass().getSimpleName() + " " + b.getName(view0));
                return;
            }
        }
        try {
            method0.invoke(view0, null);
        }
        catch(Exception unused_ex) {
            Log.e("KeyTrigger", "Exception in call \"" + this.m + "\"on class " + view0.getClass().getSimpleName() + " " + b.getName(view0));
        }
    }

    @Override  // androidx.constraintlayout.motion.widget.d
    public d clone() {
        return new p().copy(this);
    }

    @Override  // androidx.constraintlayout.motion.widget.d
    public Object clone() {
        return this.clone();
    }

    public void conditionallyFire(float f, View view0) {
        int v1;
        boolean z2;
        boolean z1;
        int v2;
        boolean z = true;
        int v = 0;
        if(this.r == d.UNSET) {
            if(!this.t) {
                if(Math.abs(f - this.w) > this.f) {
                    this.t = true;
                }
                z1 = false;
            }
            else if((this.x - this.w) * (f - this.w) < 0.0f) {
                this.t = false;
                z1 = true;
            }
            else {
                z1 = false;
            }
            if(this.u) {
                float f1 = f - this.w;
                if((this.x - this.w) * f1 >= 0.0f || f1 >= 0.0f) {
                    v2 = 0;
                }
                else {
                    this.u = false;
                    v2 = 1;
                }
            }
            else {
                if(Math.abs(f - this.w) > this.f) {
                    this.u = true;
                }
                v2 = 0;
            }
            if(this.v) {
                float f2 = f - this.w;
                if((this.x - this.w) * f2 >= 0.0f || f2 <= 0.0f) {
                    z = false;
                }
                else {
                    this.v = false;
                }
                z2 = z;
            }
            else {
                if(Math.abs(f - this.w) > this.f) {
                    this.v = true;
                }
                z2 = false;
            }
            v = v2;
        }
        else {
            if(this.s == null) {
                this.s = ((ViewGroup)view0.getParent()).findViewById(this.r);
            }
            p.d(this.j, this.s, this.y);
            p.d(this.k, view0, this.y);
            if(this.j.intersect(this.k)) {
                if(this.t) {
                    this.t = false;
                    z1 = true;
                }
                else {
                    z1 = false;
                }
                if(this.v) {
                    this.v = false;
                    z2 = true;
                }
                else {
                    z2 = false;
                }
                this.u = true;
            }
            else {
                if(this.t) {
                    z1 = false;
                }
                else {
                    this.t = true;
                    z1 = true;
                }
                if(this.u) {
                    this.u = false;
                    v1 = 1;
                }
                else {
                    v1 = 0;
                }
                this.v = true;
                v = v1;
                z2 = false;
            }
        }
        this.x = f;
        if(v != 0 || z1 || z2) {
            ((H)view0.getParent()).fireTrigger(this.q, z2, f);
        }
        View view1 = this.n == d.UNSET ? view0 : ((H)view0.getParent()).findViewById(this.n);
        if(v != 0) {
            String s = this.o;
            if(s != null) {
                this.c(s, view1);
            }
            if(this.g != d.UNSET) {
                ((H)view0.getParent()).viewTransition(this.g, new View[]{view1});
            }
        }
        if(z2) {
            String s1 = this.p;
            if(s1 != null) {
                this.c(s1, view1);
            }
            if(this.h != d.UNSET) {
                ((H)view0.getParent()).viewTransition(this.h, new View[]{view1});
            }
        }
        if(z1) {
            String s2 = this.m;
            if(s2 != null) {
                this.c(s2, view1);
            }
            if(this.i != d.UNSET) {
                ((H)view0.getParent()).viewTransition(this.i, new View[]{view1});
            }
        }
    }

    @Override  // androidx.constraintlayout.motion.widget.d
    public d copy(d d0) {
        super.copy(d0);
        ((p)d0).getClass();
        this.m = ((p)d0).m;
        this.n = ((p)d0).n;
        this.o = ((p)d0).o;
        this.p = ((p)d0).p;
        this.q = ((p)d0).q;
        this.r = ((p)d0).r;
        this.s = ((p)d0).s;
        this.f = ((p)d0).f;
        this.t = ((p)d0).t;
        this.u = ((p)d0).u;
        this.v = ((p)d0).v;
        this.w = ((p)d0).w;
        this.x = ((p)d0).x;
        this.y = ((p)d0).y;
        this.j = ((p)d0).j;
        this.k = ((p)d0).k;
        this.l = ((p)d0).l;
        return this;
    }

    public static void d(RectF rectF0, View view0, boolean z) {
        rectF0.top = (float)view0.getTop();
        rectF0.bottom = (float)view0.getBottom();
        rectF0.left = (float)view0.getLeft();
        rectF0.right = (float)view0.getRight();
        if(z) {
            view0.getMatrix().mapRect(rectF0);
        }
    }

    @Override  // androidx.constraintlayout.motion.widget.d
    public void getAttributeNames(HashSet hashSet0) {
    }

    @Override  // androidx.constraintlayout.motion.widget.d
    public void load(Context context0, AttributeSet attributeSet0) {
        o.read(this, context0.obtainStyledAttributes(attributeSet0, x.KeyTrigger), context0);
    }

    @Override  // androidx.constraintlayout.motion.widget.d
    public void setValue(String s, Object object0) {
        s.getClass();
        switch(s) {
            case "CROSS": {
                this.m = object0.toString();
                return;
            }
            case "negativeCross": {
                this.o = object0.toString();
                return;
            }
            case "positiveCross": {
                this.p = object0.toString();
                return;
            }
            case "postLayout": {
                this.y = object0 instanceof Boolean ? ((Boolean)object0).booleanValue() : Boolean.parseBoolean(object0.toString());
                return;
            }
            case "triggerCollisionId": {
                this.r = d.b(object0);
                return;
            }
            case "triggerCollisionView": {
                this.s = (View)object0;
                return;
            }
            case "triggerID": {
                this.q = d.b(object0);
                return;
            }
            case "triggerReceiver": {
                this.n = d.b(object0);
                return;
            }
            case "triggerSlack": {
                this.f = d.a(object0);
                return;
            }
            case "viewTransitionOnCross": {
                this.i = d.b(object0);
                return;
            }
            case "viewTransitionOnNegativeCross": {
                this.g = d.b(object0);
                return;
            }
            case "viewTransitionOnPositiveCross": {
                this.h = d.b(object0);
            }
        }
    }
}

