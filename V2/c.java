package v2;

import android.graphics.PointF;
import com.airbnb.lottie.j;
import com.airbnb.lottie.parser.moshi.JsonReader.Token;
import com.airbnb.lottie.parser.moshi.a;
import com.airbnb.lottie.parser.moshi.b;
import r2.d;
import r2.e;
import r2.g;
import r2.i;
import r2.n;
import r2.o;

public abstract class c {
    public static final a a;
    public static final a b;

    static {
        c.a = a.of(new String[]{"a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa"});
        c.b = a.of(new String[]{"k"});
    }

    public static n parse(b b0, j j0) {
        boolean z = b0.peek() == JsonReader.Token.BEGIN_OBJECT;
        if(z) {
            b0.beginObject();
        }
        r2.b b1 = null;
        e e0 = null;
        o o0 = null;
        g g0 = null;
        r2.b b2 = null;
        r2.b b3 = null;
        d d0 = null;
        r2.b b4 = null;
        r2.b b5 = null;
        while(b0.hasNext()) {
            switch(b0.selectName(c.a)) {
                case 0: {
                    b0.beginObject();
                    while(b0.hasNext()) {
                        if(b0.selectName(c.b) == 0) {
                            e0 = v2.a.parse(b0, j0);
                        }
                        else {
                            b0.skipName();
                            b0.skipValue();
                        }
                    }
                    b0.endObject();
                    break;
                }
                case 1: {
                    o0 = v2.a.a(b0, j0);
                    break;
                }
                case 2: {
                    g0 = new g(v.a(b0, j0, 1.0f, G.INSTANCE, false));
                    break;
                }
                case 3: {
                    j0.addWarning("Lottie doesn\'t support 3D layers.");
                    goto label_32;
                }
                case 4: {
                label_32:
                    r2.b b6 = v2.d.parseFloat(b0, j0, false);
                    if(b6.getKeyframes().isEmpty()) {
                        b6.getKeyframes().add(new x2.a(j0, 0.0f, 0.0f, null, 0.0f, j0.getEndFrame()));
                    }
                    else if(((x2.a)b6.getKeyframes().get(0)).startValue == null) {
                        b6.getKeyframes().set(0, new x2.a(j0, 0.0f, 0.0f, null, 0.0f, j0.getEndFrame()));
                    }
                    b1 = b6;
                    break;
                }
                case 5: {
                    d0 = v2.d.b(b0, j0);
                    break;
                }
                case 6: {
                    b4 = v2.d.parseFloat(b0, j0, false);
                    break;
                }
                case 7: {
                    b5 = v2.d.parseFloat(b0, j0, false);
                    break;
                }
                case 8: {
                    b2 = v2.d.parseFloat(b0, j0, false);
                    break;
                }
                case 9: {
                    b3 = v2.d.parseFloat(b0, j0, false);
                    break;
                }
                default: {
                    b0.skipName();
                    b0.skipValue();
                }
            }
        }
        if(z) {
            b0.endObject();
        }
        e e1 = e0 == null || e0.isStatic() && ((PointF)((x2.a)e0.getKeyframes().get(0)).startValue).equals(0.0f, 0.0f) ? null : e0;
        if(o0 == null || !(o0 instanceof i) && o0.isStatic() && ((PointF)((x2.a)o0.getKeyframes().get(0)).startValue).equals(0.0f, 0.0f)) {
            o0 = null;
        }
        r2.b b7 = b1 == null || b1.isStatic() && ((float)(((Float)((x2.a)b1.getKeyframes().get(0)).startValue))) == 0.0f ? null : b1;
        if(g0 == null || g0.isStatic() && ((x2.d)((x2.a)g0.getKeyframes().get(0)).startValue).equals(1.0f, 1.0f)) {
            g0 = null;
        }
        r2.b b8 = b2 == null || b2.isStatic() && ((float)(((Float)((x2.a)b2.getKeyframes().get(0)).startValue))) == 0.0f ? null : b2;
        return b3 == null || b3.isStatic() && ((float)(((Float)((x2.a)b3.getKeyframes().get(0)).startValue))) == 0.0f ? new n(e1, o0, g0, b7, d0, b4, b5, b8, null) : new n(e1, o0, g0, b7, d0, b4, b5, b8, b3);
    }
}

