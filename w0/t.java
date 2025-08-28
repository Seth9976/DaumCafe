package w0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources.NotFoundException;
import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.os.Handler;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import java.io.IOException;
import java.util.Iterator;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;
import x0.n;

public abstract class t {
    public static final int ID_NULL;
    public static final ThreadLocal a;
    public static final WeakHashMap b;
    public static final Object c;

    static {
        t.a = new ThreadLocal();
        t.b = new WeakHashMap(0);
        t.c = new Object();
    }

    public static Typeface a(Context context0, int v, TypedValue typedValue0, int v1, q q0, Handler handler0, boolean z, boolean z1) {
        Resources resources0 = context0.getResources();
        resources0.getValue(v, typedValue0, true);
        CharSequence charSequence0 = typedValue0.string;
        if(charSequence0 == null) {
            throw new Resources.NotFoundException("Resource \"" + resources0.getResourceName(v) + "\" (" + Integer.toHexString(v) + ") is not a Font: " + typedValue0);
        }
        String s = charSequence0.toString();
        Typeface typeface0 = null;
        if(s.startsWith("res/")) {
            Typeface typeface1 = n.findFromCache(resources0, v, s, typedValue0.assetCookie, v1);
            if(typeface1 != null) {
                if(q0 != null) {
                    q0.callbackSuccessAsync(typeface1, handler0);
                }
                typeface0 = typeface1;
            }
            else if(!z1) {
                try {
                    if(s.toLowerCase().endsWith(".xml")) {
                        f f0 = j.parse(resources0.getXml(v), resources0);
                        if(f0 == null) {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            if(q0 != null) {
                                q0.callbackFailAsync(-3, handler0);
                            }
                        }
                        else {
                            typeface0 = n.createFromResourcesFamilyXml(context0, f0, resources0, v, s, typedValue0.assetCookie, v1, q0, handler0, z);
                        }
                    }
                    else {
                        Typeface typeface2 = n.createFromResourcesFontFile(context0, resources0, v, s, typedValue0.assetCookie, v1);
                        if(q0 != null) {
                            if(typeface2 == null) {
                                q0.callbackFailAsync(-3, handler0);
                            }
                            else {
                                q0.callbackSuccessAsync(typeface2, handler0);
                            }
                        }
                        typeface0 = typeface2;
                    }
                    goto label_42;
                }
                catch(XmlPullParserException xmlPullParserException0) {
                }
                catch(IOException iOException0) {
                    goto label_39;
                }
                Log.e("ResourcesCompat", "Failed to parse xml resource " + s, xmlPullParserException0);
                goto label_40;
            label_39:
                Log.e("ResourcesCompat", "Failed to read xml resource " + s, iOException0);
            label_40:
                if(q0 != null) {
                    q0.callbackFailAsync(-3, handler0);
                }
            }
        }
        else if(q0 != null) {
            q0.callbackFailAsync(-3, handler0);
        }
    label_42:
        if(typeface0 == null && q0 == null && !z1) {
            throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(v) + " could not be retrieved.");
        }
        return typeface0;
    }

    public static void clearCachesForTheme(Resources.Theme resources$Theme0) {
        Object object0 = t.c;
        __monitor_enter(object0);
        try {
            Iterator iterator0 = t.b.keySet().iterator();
            while(iterator0.hasNext()) {
                Object object1 = iterator0.next();
                if(((p)object1) != null && resources$Theme0.equals(((p)object1).b)) {
                    iterator0.remove();
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    // 去混淆评级： 低(20)
    public static Typeface getCachedFont(Context context0, int v) {
        return context0.isRestricted() ? null : t.a(context0, v, new TypedValue(), 0, null, null, false, true);
    }

    public static int getColor(Resources resources0, int v, Resources.Theme resources$Theme0) {
        return m.a(resources0, v, resources$Theme0);
    }

    public static ColorStateList getColorStateList(Resources resources0, int v, Resources.Theme resources$Theme0) {
        ColorStateList colorStateList1;
        ColorStateList colorStateList0;
        SparseArray sparseArray0;
        p p0 = new p(resources0, resources$Theme0);
        Object object0 = t.c;
        __monitor_enter(object0);
        try {
            sparseArray0 = (SparseArray)t.b.get(p0);
            colorStateList0 = null;
            if(sparseArray0 == null || sparseArray0.size() <= 0) {
                goto label_27;
            }
            else {
                o o0 = (o)sparseArray0.get(v);
                if(o0 == null) {
                    goto label_24;
                }
                else {
                    Configuration configuration0 = resources0.getConfiguration();
                    if(!o0.b.equals(configuration0)) {
                        goto label_19;
                    }
                    else if(resources$Theme0 == null && o0.c == 0) {
                        colorStateList1 = o0.a;
                        goto label_17;
                    }
                    else if(resources$Theme0 != null && o0.c == resources$Theme0.hashCode()) {
                        colorStateList1 = o0.a;
                        goto label_17;
                    }
                    else {
                        sparseArray0.remove(v);
                        goto label_24;
                    }
                }
            }
            goto label_29;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_17:
        __monitor_exit(object0);
        goto label_29;
        try {
        label_19:
            sparseArray0.remove(v);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_24:
        __monitor_exit(object0);
        colorStateList1 = null;
        goto label_29;
    label_27:
        __monitor_exit(object0);
        colorStateList1 = null;
    label_29:
        if(colorStateList1 != null) {
            return colorStateList1;
        }
        ThreadLocal threadLocal0 = t.a;
        TypedValue typedValue0 = (TypedValue)threadLocal0.get();
        if(typedValue0 == null) {
            typedValue0 = new TypedValue();
            threadLocal0.set(typedValue0);
        }
        resources0.getValue(v, typedValue0, true);
        if(typedValue0.type < 28 || typedValue0.type > 0x1F) {
            XmlResourceParser xmlResourceParser0 = resources0.getXml(v);
            try {
                colorStateList0 = c.createFromXml(resources0, xmlResourceParser0, resources$Theme0);
            }
            catch(Exception exception0) {
                Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", exception0);
            }
        }
        if(colorStateList0 != null) {
            Object object1 = t.c;
            __monitor_enter(object1);
            try {
                WeakHashMap weakHashMap0 = t.b;
                SparseArray sparseArray1 = (SparseArray)weakHashMap0.get(p0);
                if(sparseArray1 == null) {
                    sparseArray1 = new SparseArray();
                    weakHashMap0.put(p0, sparseArray1);
                }
                sparseArray1.append(v, new o(colorStateList0, p0.a.getConfiguration(), resources$Theme0));
            }
            catch(Throwable throwable1) {
                __monitor_exit(object1);
                throw throwable1;
            }
            __monitor_exit(object1);
            return colorStateList0;
        }
        return m.b(resources0, v, resources$Theme0);
    }

    public static Drawable getDrawable(Resources resources0, int v, Resources.Theme resources$Theme0) {
        return l.a(resources0, v, resources$Theme0);
    }

    public static Drawable getDrawableForDensity(Resources resources0, int v, int v1, Resources.Theme resources$Theme0) {
        return l.b(resources0, v, v1, resources$Theme0);
    }

    public static float getFloat(Resources resources0, int v) {
        if(Build.VERSION.SDK_INT >= 29) {
            return w0.n.a(resources0, v);
        }
        ThreadLocal threadLocal0 = t.a;
        TypedValue typedValue0 = (TypedValue)threadLocal0.get();
        if(typedValue0 == null) {
            typedValue0 = new TypedValue();
            threadLocal0.set(typedValue0);
        }
        resources0.getValue(v, typedValue0, true);
        if(typedValue0.type != 4) {
            throw new Resources.NotFoundException("Resource ID #0x" + Integer.toHexString(v) + " type #0x" + Integer.toHexString(typedValue0.type) + " is not valid");
        }
        return typedValue0.getFloat();
    }

    // 去混淆评级： 低(20)
    public static Typeface getFont(Context context0, int v) {
        return context0.isRestricted() ? null : t.a(context0, v, new TypedValue(), 0, null, null, false, false);
    }

    // 去混淆评级： 低(20)
    public static Typeface getFont(Context context0, int v, TypedValue typedValue0, int v1, q q0) {
        return context0.isRestricted() ? null : t.a(context0, v, typedValue0, v1, q0, null, true, false);
    }

    public static void getFont(Context context0, int v, q q0, Handler handler0) {
        androidx.core.util.l.checkNotNull(q0);
        if(context0.isRestricted()) {
            q0.callbackFailAsync(-4, handler0);
            return;
        }
        t.a(context0, v, new TypedValue(), 0, q0, handler0, false, false);
    }
}

