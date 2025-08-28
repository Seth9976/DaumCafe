package P4;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.Property;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.collection.z0;
import java.util.ArrayList;

public final class h {
    public final z0 a;
    public final z0 b;

    public h() {
        super();
        this.a = new z0();
        this.b = new z0();
    }

    public static h a(ArrayList arrayList0) {
        h h0 = new h();
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            Animator animator0 = (Animator)arrayList0.get(v1);
            if(!(animator0 instanceof ObjectAnimator)) {
                throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator0);
            }
            h0.setPropertyValues(((ObjectAnimator)animator0).getPropertyName(), ((ObjectAnimator)animator0).getValues());
            String s = ((ObjectAnimator)animator0).getPropertyName();
            long v2 = ((ObjectAnimator)animator0).getStartDelay();
            long v3 = ((ObjectAnimator)animator0).getDuration();
            TimeInterpolator timeInterpolator0 = ((ObjectAnimator)animator0).getInterpolator();
            if(timeInterpolator0 instanceof AccelerateDecelerateInterpolator || timeInterpolator0 == null) {
                timeInterpolator0 = a.FAST_OUT_SLOW_IN_INTERPOLATOR;
            }
            else if(timeInterpolator0 instanceof AccelerateInterpolator) {
                timeInterpolator0 = a.FAST_OUT_LINEAR_IN_INTERPOLATOR;
            }
            else if(timeInterpolator0 instanceof DecelerateInterpolator) {
                timeInterpolator0 = a.LINEAR_OUT_SLOW_IN_INTERPOLATOR;
            }
            i i0 = new i(v2, v3, timeInterpolator0);
            i0.d = ((ObjectAnimator)animator0).getRepeatCount();
            i0.e = ((ObjectAnimator)animator0).getRepeatMode();
            h0.setTiming(s, i0);
        }
        return h0;
    }

    public static h createFromAttribute(Context context0, TypedArray typedArray0, int v) {
        if(typedArray0.hasValue(v)) {
            int v1 = typedArray0.getResourceId(v, 0);
            return v1 == 0 ? null : h.createFromResource(context0, v1);
        }
        return null;
    }

    public static h createFromResource(Context context0, int v) {
        try {
            Animator animator0 = AnimatorInflater.loadAnimator(context0, v);
            if(animator0 instanceof AnimatorSet) {
                return h.a(((AnimatorSet)animator0).getChildAnimations());
            }
            if(animator0 != null) {
                ArrayList arrayList0 = new ArrayList();
                arrayList0.add(animator0);
                return h.a(arrayList0);
            }
            return null;
        }
        catch(Exception exception0) {
        }
        Log.w("MotionSpec", "Can\'t load animation resource ID #0x" + Integer.toHexString(v), exception0);
        return null;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof h ? this.a.equals(((h)object0).a) : false;
    }

    public ObjectAnimator getAnimator(String s, Object object0, Property property0) {
        ObjectAnimator objectAnimator0 = ObjectAnimator.ofPropertyValuesHolder(object0, this.getPropertyValues(s));
        objectAnimator0.setProperty(property0);
        this.getTiming(s).apply(objectAnimator0);
        return objectAnimator0;
    }

    public PropertyValuesHolder[] getPropertyValues(String s) {
        if(!this.hasPropertyValues(s)) {
            throw new IllegalArgumentException();
        }
        PropertyValuesHolder[] arr_propertyValuesHolder = (PropertyValuesHolder[])this.b.get(s);
        PropertyValuesHolder[] arr_propertyValuesHolder1 = new PropertyValuesHolder[arr_propertyValuesHolder.length];
        for(int v = 0; v < arr_propertyValuesHolder.length; ++v) {
            arr_propertyValuesHolder1[v] = arr_propertyValuesHolder[v].clone();
        }
        return arr_propertyValuesHolder1;
    }

    public i getTiming(String s) {
        if(!this.hasTiming(s)) {
            throw new IllegalArgumentException();
        }
        return (i)this.a.get(s);
    }

    public long getTotalDuration() {
        z0 z00 = this.a;
        int v = z00.size();
        long v1 = 0L;
        for(int v2 = 0; v2 < v; ++v2) {
            i i0 = (i)z00.valueAt(v2);
            v1 = Math.max(v1, i0.getDuration() + i0.getDelay());
        }
        return v1;
    }

    public boolean hasPropertyValues(String s) {
        return this.b.get(s) != null;
    }

    public boolean hasTiming(String s) {
        return this.a.get(s) != null;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    public void setPropertyValues(String s, PropertyValuesHolder[] arr_propertyValuesHolder) {
        this.b.put(s, arr_propertyValuesHolder);
    }

    public void setTiming(String s, i i0) {
        this.a.put(s, i0);
    }

    @Override
    public String toString() {
        return "\n" + h.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.a + "}\n";
    }
}

