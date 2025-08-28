package x0;

import D0.p;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build.VERSION;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.collection.K;
import androidx.core.util.l;
import w0.f;
import w0.g;
import w0.i;

public abstract class n {
    public static final w a;
    public static final K b;

    static {
        n.a = Build.VERSION.SDK_INT >= 29 ? new r() : new q();
        n.b = new K(16);
    }

    public static String a(Resources resources0, int v, String s, int v1, int v2) {
        return resources0.getResourcePackageName(v) + '-' + s + '-' + v1 + '-' + v + '-' + v2;
    }

    public static void clearCache() {
        n.b.evictAll();
    }

    public static Typeface create(Context context0, Typeface typeface0, int v) {
        if(context0 == null) {
            throw new IllegalArgumentException("Context cannot be null");
        }
        return Typeface.create(typeface0, v);
    }

    public static Typeface create(Context context0, Typeface typeface0, int v, boolean z) {
        if(context0 == null) {
            throw new IllegalArgumentException("Context cannot be null");
        }
        l.checkArgumentInRange(v, 1, 1000, "weight");
        if(typeface0 == null) {
            typeface0 = Typeface.DEFAULT;
        }
        return n.a.b(context0, typeface0, v, z);
    }

    public static Typeface createFromFontInfo(Context context0, CancellationSignal cancellationSignal0, p[] arr_p, int v) {
        return n.a.createFromFontInfo(context0, cancellationSignal0, arr_p, v);
    }

    @Deprecated
    public static Typeface createFromResourcesFamilyXml(Context context0, f f0, Resources resources0, int v, int v1, w0.q q0, Handler handler0, boolean z) {
        return n.createFromResourcesFamilyXml(context0, f0, resources0, v, null, 0, v1, q0, handler0, z);
    }

    public static Typeface createFromResourcesFamilyXml(Context context0, f f0, Resources resources0, int v, String s, int v1, int v2, w0.q q0, Handler handler0, boolean z) {
        Typeface typeface2;
        boolean z1;
        if(f0 instanceof i) {
            String s1 = ((i)f0).getSystemFontFamilyName();
            Typeface typeface0 = null;
            if(s1 != null && !s1.isEmpty()) {
                Typeface typeface1 = Typeface.create(s1, 0);
                if(typeface1 != null && !typeface1.equals(Typeface.create(Typeface.DEFAULT, 0))) {
                    typeface0 = typeface1;
                }
            }
            if(typeface0 != null) {
                if(q0 != null) {
                    q0.callbackSuccessAsync(typeface0, handler0);
                }
                return typeface0;
            }
            if(!z) {
                z1 = q0 == null;
            }
            else if(((i)f0).getFetchStrategy() == 0) {
                z1 = true;
            }
            else {
                z1 = false;
            }
            typeface2 = D0.r.requestFont(context0, ((i)f0).getRequest(), v2, z1, (z ? ((i)f0).getTimeout() : -1), w0.q.getHandler(handler0), new m(q0));
        }
        else {
            typeface2 = n.a.createFromFontFamilyFilesResourceEntry(context0, ((g)f0), resources0, v2);
            if(q0 != null) {
                if(typeface2 == null) {
                    q0.callbackFailAsync(-3, handler0);
                }
                else {
                    q0.callbackSuccessAsync(typeface2, handler0);
                }
            }
        }
        if(typeface2 != null) {
            String s2 = n.a(resources0, v, s, v1, v2);
            n.b.put(s2, typeface2);
        }
        return typeface2;
    }

    @Deprecated
    public static Typeface createFromResourcesFontFile(Context context0, Resources resources0, int v, String s, int v1) {
        return n.createFromResourcesFontFile(context0, resources0, v, s, 0, v1);
    }

    public static Typeface createFromResourcesFontFile(Context context0, Resources resources0, int v, String s, int v1, int v2) {
        Typeface typeface0 = n.a.createFromResourcesFontFile(context0, resources0, v, s, v2);
        if(typeface0 != null) {
            String s1 = n.a(resources0, v, s, v1, v2);
            n.b.put(s1, typeface0);
        }
        return typeface0;
    }

    @Deprecated
    public static Typeface findFromCache(Resources resources0, int v, int v1) {
        return n.findFromCache(resources0, v, null, 0, v1);
    }

    public static Typeface findFromCache(Resources resources0, int v, String s, int v1, int v2) {
        String s1 = n.a(resources0, v, s, v1, v2);
        return (Typeface)n.b.get(s1);
    }
}

