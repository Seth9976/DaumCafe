package coil.util;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Drawable;
import androidx.lifecycle.F;
import androidx.lifecycle.y;
import kotlin.jvm.internal.A;
import m.a;
import org.xmlpull.v1.XmlPullParserException;
import u0.h;
import w0.t;

public abstract class d {
    public static final Drawable getDrawableCompat(Context context0, int v) {
        Drawable drawable0 = a.getDrawable(context0, v);
        if(drawable0 == null) {
            throw new IllegalStateException(("Invalid resource ID: " + v).toString());
        }
        return drawable0;
    }

    public static final Drawable getDrawableCompat(Resources resources0, int v, Resources.Theme resources$Theme0) {
        Drawable drawable0 = t.getDrawable(resources0, v, resources$Theme0);
        if(drawable0 == null) {
            throw new IllegalStateException(("Invalid resource ID: " + v).toString());
        }
        return drawable0;
    }

    public static final y getLifecycle(Context context0) {
        while(true) {
            if(context0 instanceof F) {
                return ((F)context0).getLifecycle();
            }
            if(!(context0 instanceof ContextWrapper)) {
                return null;
            }
            context0 = ((ContextWrapper)context0).getBaseContext();
        }
    }

    public static final Drawable getXmlDrawableCompat(Context context0, Resources resources0, int v) {
        XmlResourceParser xmlResourceParser0 = resources0.getXml(v);
        int v1;
        for(v1 = xmlResourceParser0.next(); v1 != 1 && v1 != 2; v1 = xmlResourceParser0.next()) {
        }
        if(v1 != 2) {
            throw new XmlPullParserException("No start tag found.");
        }
        return d.getDrawableCompat(resources0, v, context0.getTheme());
    }

    public static final boolean isPermissionGranted(Context context0, String s) {
        return h.checkSelfPermission(context0, s) == 0;
    }

    public static final Object requireSystemService(Context context0) {
        A.reifiedOperationMarker(4, "T");
        Object object0 = h.getSystemService(context0, Object.class);
        A.checkNotNull(object0);
        return object0;
    }
}

