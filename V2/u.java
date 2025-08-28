package v2;

import H0.b;
import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.collection.A0;
import com.airbnb.lottie.c;
import com.airbnb.lottie.parser.moshi.JsonReader.Token;
import com.airbnb.lottie.parser.moshi.a;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import w2.i;
import w2.j;

public abstract class u {
    public static final LinearInterpolator a;
    public static A0 b;
    public static final a c;
    public static final a d;

    static {
        u.a = new LinearInterpolator();
        u.c = a.of(new String[]{"t", "s", "e", "o", "i", "h", "to", "ti"});
        u.d = a.of(new String[]{"x", "y"});
    }

    public static Interpolator a(PointF pointF0, PointF pointF1) {
        Interpolator interpolator1;
        Reference reference0;
        pointF0.x = i.clamp(pointF0.x, -1.0f, 1.0f);
        pointF0.y = i.clamp(pointF0.y, -100.0f, 100.0f);
        pointF1.x = i.clamp(pointF1.x, -1.0f, 1.0f);
        float f = i.clamp(pointF1.y, -100.0f, 100.0f);
        pointF1.y = f;
        int v = j.hashFor(pointF0.x, pointF0.y, pointF1.x, f);
        Interpolator interpolator0 = null;
        if(c.getDisablePathInterpolatorCache()) {
            reference0 = null;
        }
        else {
            Class class0 = u.class;
            __monitor_enter(class0);
            try {
                if(u.b == null) {
                    u.b = new A0();
                }
                reference0 = (WeakReference)u.b.get(v);
            }
            catch(Throwable throwable0) {
                __monitor_exit(class0);
                throw throwable0;
            }
            __monitor_exit(class0);
        }
        if(reference0 != null) {
            interpolator0 = (Interpolator)reference0.get();
        }
        if(reference0 == null || interpolator0 == null) {
            try {
                interpolator1 = b.create(pointF0.x, pointF0.y, pointF1.x, pointF1.y);
            }
            catch(IllegalArgumentException illegalArgumentException0) {
                interpolator1 = "The Path cannot loop back on itself.".equals(illegalArgumentException0.getMessage()) ? b.create(Math.min(pointF0.x, 1.0f), pointF0.y, Math.max(pointF1.x, 0.0f), pointF1.y) : new LinearInterpolator();
            }
            interpolator0 = interpolator1;
            if(!c.getDisablePathInterpolatorCache()) {
                try {
                    WeakReference weakReference0 = new WeakReference(interpolator0);
                    Class class1 = u.class;
                    __monitor_enter(class1);
                    try {
                        u.b.put(v, weakReference0);
                    }
                    catch(Throwable throwable1) {
                        __monitor_exit(class1);
                        throw throwable1;
                    }
                    __monitor_exit(class1);
                    return interpolator0;
                }
                catch(ArrayIndexOutOfBoundsException unused_ex) {
                }
            }
        }
        return interpolator0;
    }

    public static x2.a b(com.airbnb.lottie.parser.moshi.b b0, com.airbnb.lottie.j j0, float f, N n0, boolean z, boolean z1) {
        Interpolator interpolator3;
        Object object6;
        Interpolator interpolator2;
        Interpolator interpolator1;
        Object object3;
        PointF pointF10;
        PointF pointF9;
        Object object2;
        PointF pointF8;
        LinearInterpolator linearInterpolator0 = u.a;
        a a0 = u.c;
        if(z && z1) {
            b0.beginObject();
            PointF pointF0 = null;
            PointF pointF1 = null;
            PointF pointF2 = null;
            boolean z2 = false;
            PointF pointF3 = null;
            PointF pointF4 = null;
            PointF pointF5 = null;
            Object object0 = null;
            PointF pointF6 = null;
            PointF pointF7 = null;
            float f1 = 0.0f;
            Object object1 = null;
            while(b0.hasNext()) {
                int v = b0.selectName(a0);
                a a1 = u.d;
                switch(v) {
                    case 0: {
                        f1 = (float)b0.nextDouble();
                        break;
                    }
                    case 1: {
                        object0 = n0.parse(b0, f);
                        break;
                    }
                    case 2: {
                        object1 = n0.parse(b0, f);
                        break;
                    }
                    case 3: {
                        if(b0.peek() == JsonReader.Token.BEGIN_OBJECT) {
                            b0.beginObject();
                            float f2 = 0.0f;
                            float f3 = 0.0f;
                            float f4 = 0.0f;
                            float f5 = 0.0f;
                            while(b0.hasNext()) {
                                switch(b0.selectName(a1)) {
                                    case 0: {
                                        JsonReader.Token jsonReader$Token0 = b0.peek();
                                        JsonReader.Token jsonReader$Token1 = JsonReader.Token.NUMBER;
                                        if(jsonReader$Token0 == jsonReader$Token1) {
                                            f4 = (float)b0.nextDouble();
                                            f2 = f4;
                                            continue;
                                        }
                                        else {
                                            b0.beginArray();
                                            f2 = (float)b0.nextDouble();
                                            f4 = b0.peek() == jsonReader$Token1 ? ((float)b0.nextDouble()) : f2;
                                            break;
                                        }
                                        goto label_51;
                                    }
                                    case 1: {
                                    label_51:
                                        JsonReader.Token jsonReader$Token2 = b0.peek();
                                        JsonReader.Token jsonReader$Token3 = JsonReader.Token.NUMBER;
                                        if(jsonReader$Token2 == jsonReader$Token3) {
                                            f5 = (float)b0.nextDouble();
                                            f3 = f5;
                                            continue;
                                        }
                                        else {
                                            b0.beginArray();
                                            f3 = (float)b0.nextDouble();
                                            f5 = b0.peek() == jsonReader$Token3 ? ((float)b0.nextDouble()) : f3;
                                        }
                                        break;
                                    }
                                    default: {
                                        b0.skipValue();
                                        continue;
                                    }
                                }
                                b0.endArray();
                            }
                            pointF5 = new PointF(f2, f3);
                            pointF6 = new PointF(f4, f5);
                            b0.endObject();
                        }
                        else {
                            pointF3 = t.b(b0, f);
                        }
                        break;
                    }
                    case 4: {
                        if(b0.peek() == JsonReader.Token.BEGIN_OBJECT) {
                            b0.beginObject();
                            float f6 = 0.0f;
                            float f7 = 0.0f;
                            float f8 = 0.0f;
                            float f9 = 0.0f;
                            while(b0.hasNext()) {
                                int v1 = b0.selectName(a1);
                                if(v1 == 0) {
                                label_95:
                                    pointF8 = pointF1;
                                    object2 = object0;
                                    pointF9 = pointF6;
                                    JsonReader.Token jsonReader$Token6 = b0.peek();
                                    JsonReader.Token jsonReader$Token7 = JsonReader.Token.NUMBER;
                                    if(jsonReader$Token6 == jsonReader$Token7) {
                                        f8 = (float)b0.nextDouble();
                                        pointF1 = pointF8;
                                        object0 = object2;
                                        f6 = f8;
                                        goto label_112;
                                    }
                                    else {
                                        b0.beginArray();
                                        f6 = (float)b0.nextDouble();
                                        f8 = b0.peek() == jsonReader$Token7 ? ((float)b0.nextDouble()) : f6;
                                    }
                                }
                                else {
                                    pointF8 = pointF1;
                                    if(v1 == 1) {
                                        JsonReader.Token jsonReader$Token4 = b0.peek();
                                        JsonReader.Token jsonReader$Token5 = JsonReader.Token.NUMBER;
                                        if(jsonReader$Token4 == jsonReader$Token5) {
                                            f9 = (float)b0.nextDouble();
                                            pointF1 = pointF8;
                                            f7 = f9;
                                            continue;
                                        }
                                        else {
                                            b0.beginArray();
                                            object2 = object0;
                                            pointF9 = pointF6;
                                            f7 = (float)b0.nextDouble();
                                            f9 = b0.peek() == jsonReader$Token5 ? ((float)b0.nextDouble()) : f7;
                                            goto label_109;
                                        }
                                    }
                                    else {
                                        b0.skipValue();
                                        pointF1 = pointF8;
                                        continue;
                                    }
                                    goto label_95;
                                }
                            label_109:
                                b0.endArray();
                                pointF1 = pointF8;
                                object0 = object2;
                            label_112:
                                pointF6 = pointF9;
                            }
                            pointF10 = pointF2;
                            PointF pointF11 = new PointF(f6, f7);
                            PointF pointF12 = new PointF(f8, f9);
                            b0.endObject();
                            pointF0 = pointF12;
                            pointF7 = pointF11;
                        }
                        else {
                            pointF10 = pointF2;
                            pointF4 = t.b(b0, f);
                        }
                        pointF2 = pointF10;
                        break;
                    }
                    case 5: {
                        if(b0.nextInt() == 1) {
                            z2 = true;
                            continue;
                        }
                        else {
                            z2 = false;
                            break;
                        }
                        pointF1 = t.b(b0, f);
                        break;
                    }
                    case 6: {
                        pointF1 = t.b(b0, f);
                        break;
                    }
                    case 7: {
                        pointF2 = t.b(b0, f);
                        break;
                    }
                    default: {
                        b0.skipValue();
                    }
                }
            }
            Interpolator interpolator0 = linearInterpolator0;
            b0.endObject();
            if(z2) {
                object3 = object0;
                interpolator1 = null;
                interpolator2 = null;
            }
            else if(pointF3 != null && pointF4 != null) {
                interpolator0 = u.a(pointF3, pointF4);
                object3 = object1;
                interpolator1 = null;
                interpolator2 = null;
            }
            else if(pointF5 == null || pointF6 == null || pointF7 == null || pointF0 == null) {
                object3 = object1;
                interpolator1 = null;
                interpolator2 = null;
            }
            else {
                interpolator1 = u.a(pointF5, pointF7);
                interpolator2 = u.a(pointF6, pointF0);
                object3 = object1;
                interpolator0 = null;
            }
            x2.a a2 = interpolator1 == null || interpolator2 == null ? new x2.a(j0, object0, object3, interpolator0, f1, null) : new x2.a(j0, object0, object3, interpolator1, interpolator2, f1, null);
            a2.pathCp1 = pointF1;
            a2.pathCp2 = pointF2;
            return a2;
        }
        if(z) {
            b0.beginObject();
            Object object4 = null;
            PointF pointF13 = null;
            boolean z3 = false;
            float f10 = 0.0f;
            PointF pointF14 = null;
            PointF pointF15 = null;
            PointF pointF16 = null;
            Object object5 = null;
            while(b0.hasNext()) {
                switch(b0.selectName(a0)) {
                    case 0: {
                        f10 = (float)b0.nextDouble();
                        break;
                    }
                    case 1: {
                        object4 = n0.parse(b0, f);
                        break;
                    }
                    case 2: {
                        object5 = n0.parse(b0, f);
                        break;
                    }
                    case 3: {
                        pointF14 = t.b(b0, 1.0f);
                        break;
                    }
                    case 4: {
                        pointF13 = t.b(b0, 1.0f);
                        break;
                    }
                    case 5: {
                        if(b0.nextInt() == 1) {
                            z3 = true;
                            continue;
                        }
                        else {
                            z3 = false;
                            break;
                        }
                        pointF15 = t.b(b0, f);
                        break;
                    }
                    case 6: {
                        pointF15 = t.b(b0, f);
                        break;
                    }
                    case 7: {
                        pointF16 = t.b(b0, f);
                        break;
                    }
                    default: {
                        b0.skipValue();
                    }
                }
            }
            b0.endObject();
            if(z3) {
                object6 = object4;
                interpolator3 = linearInterpolator0;
            }
            else if(pointF14 == null || pointF13 == null) {
                object6 = object5;
                interpolator3 = linearInterpolator0;
            }
            else {
                interpolator3 = u.a(pointF14, pointF13);
                object6 = object5;
            }
            x2.a a3 = new x2.a(j0, object4, object6, interpolator3, f10, null);
            a3.pathCp1 = pointF15;
            a3.pathCp2 = pointF16;
            return a3;
        }
        return new x2.a(n0.parse(b0, f));
    }
}

