package r;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Movie;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import java.io.InputStream;
import java.lang.ref.WeakReference;

public final class i2 extends o1 {
    public static final int MAX_SDK_WHERE_REQUIRED = 20;
    public final WeakReference b;
    public static boolean c = false;

    public i2(Context context0, Resources resources0) {
        super(resources0);
        this.b = new WeakReference(context0);
    }

    @Override  // r.o1
    public XmlResourceParser getAnimation(int v) {
        return super.getAnimation(v);
    }

    @Override  // r.o1
    public boolean getBoolean(int v) {
        return super.getBoolean(v);
    }

    @Override  // r.o1
    public int getColor(int v) {
        return super.getColor(v);
    }

    @Override  // r.o1
    public ColorStateList getColorStateList(int v) {
        return super.getColorStateList(v);
    }

    @Override  // r.o1
    public Configuration getConfiguration() {
        return super.getConfiguration();
    }

    @Override  // r.o1
    public float getDimension(int v) {
        return super.getDimension(v);
    }

    @Override  // r.o1
    public int getDimensionPixelOffset(int v) {
        return super.getDimensionPixelOffset(v);
    }

    @Override  // r.o1
    public int getDimensionPixelSize(int v) {
        return super.getDimensionPixelSize(v);
    }

    @Override  // r.o1
    public DisplayMetrics getDisplayMetrics() {
        return super.getDisplayMetrics();
    }

    @Override  // r.o1
    public Drawable getDrawable(int v) {
        Drawable drawable1;
        Context context0 = (Context)this.b.get();
        if(context0 != null) {
            n1 n10 = n1.get();
            __monitor_enter(n10);
            try {
                Drawable drawable0 = this.a(v);
                if(drawable0 != null) {
                    drawable1 = n10.d(context0, v, false, drawable0);
                    goto label_11;
                }
                goto label_13;
            }
            catch(Throwable throwable0) {
                __monitor_exit(n10);
                throw throwable0;
            }
        label_11:
            __monitor_exit(n10);
            return drawable1;
        label_13:
            __monitor_exit(n10);
            return null;
        }
        return this.a(v);
    }

    @Override  // r.o1
    public Drawable getDrawable(int v, Resources.Theme resources$Theme0) {
        return super.getDrawable(v, resources$Theme0);
    }

    @Override  // r.o1
    public Drawable getDrawableForDensity(int v, int v1) {
        return super.getDrawableForDensity(v, v1);
    }

    @Override  // r.o1
    public Drawable getDrawableForDensity(int v, int v1, Resources.Theme resources$Theme0) {
        return super.getDrawableForDensity(v, v1, resources$Theme0);
    }

    @Override  // r.o1
    public float getFraction(int v, int v1, int v2) {
        return super.getFraction(v, v1, v2);
    }

    @Override  // r.o1
    public int getIdentifier(String s, String s1, String s2) {
        return super.getIdentifier(s, s1, s2);
    }

    @Override  // r.o1
    public int[] getIntArray(int v) {
        return super.getIntArray(v);
    }

    @Override  // r.o1
    public int getInteger(int v) {
        return super.getInteger(v);
    }

    @Override  // r.o1
    public XmlResourceParser getLayout(int v) {
        return super.getLayout(v);
    }

    @Override  // r.o1
    public Movie getMovie(int v) {
        return super.getMovie(v);
    }

    @Override  // r.o1
    public String getQuantityString(int v, int v1) {
        return super.getQuantityString(v, v1);
    }

    @Override  // r.o1
    public String getQuantityString(int v, int v1, Object[] arr_object) {
        return super.getQuantityString(v, v1, arr_object);
    }

    @Override  // r.o1
    public CharSequence getQuantityText(int v, int v1) {
        return super.getQuantityText(v, v1);
    }

    @Override  // r.o1
    public String getResourceEntryName(int v) {
        return super.getResourceEntryName(v);
    }

    @Override  // r.o1
    public String getResourceName(int v) {
        return super.getResourceName(v);
    }

    @Override  // r.o1
    public String getResourcePackageName(int v) {
        return super.getResourcePackageName(v);
    }

    @Override  // r.o1
    public String getResourceTypeName(int v) {
        return super.getResourceTypeName(v);
    }

    @Override  // r.o1
    public String getString(int v) {
        return super.getString(v);
    }

    @Override  // r.o1
    public String getString(int v, Object[] arr_object) {
        return super.getString(v, arr_object);
    }

    @Override  // r.o1
    public String[] getStringArray(int v) {
        return super.getStringArray(v);
    }

    @Override  // r.o1
    public CharSequence getText(int v) {
        return super.getText(v);
    }

    @Override  // r.o1
    public CharSequence getText(int v, CharSequence charSequence0) {
        return super.getText(v, charSequence0);
    }

    @Override  // r.o1
    public CharSequence[] getTextArray(int v) {
        return super.getTextArray(v);
    }

    @Override  // r.o1
    public void getValue(int v, TypedValue typedValue0, boolean z) {
        super.getValue(v, typedValue0, z);
    }

    @Override  // r.o1
    public void getValue(String s, TypedValue typedValue0, boolean z) {
        super.getValue(s, typedValue0, z);
    }

    @Override  // r.o1
    public void getValueForDensity(int v, int v1, TypedValue typedValue0, boolean z) {
        super.getValueForDensity(v, v1, typedValue0, z);
    }

    @Override  // r.o1
    public XmlResourceParser getXml(int v) {
        return super.getXml(v);
    }

    public static boolean isCompatVectorFromResourcesEnabled() {
        return i2.c;
    }

    @Override  // r.o1
    public TypedArray obtainAttributes(AttributeSet attributeSet0, int[] arr_v) {
        return super.obtainAttributes(attributeSet0, arr_v);
    }

    @Override  // r.o1
    public TypedArray obtainTypedArray(int v) {
        return super.obtainTypedArray(v);
    }

    @Override  // r.o1
    public InputStream openRawResource(int v) {
        return super.openRawResource(v);
    }

    @Override  // r.o1
    public InputStream openRawResource(int v, TypedValue typedValue0) {
        return super.openRawResource(v, typedValue0);
    }

    @Override  // r.o1
    public AssetFileDescriptor openRawResourceFd(int v) {
        return super.openRawResourceFd(v);
    }

    @Override  // r.o1
    public void parseBundleExtra(String s, AttributeSet attributeSet0, Bundle bundle0) {
        super.parseBundleExtra(s, attributeSet0, bundle0);
    }

    @Override  // r.o1
    public void parseBundleExtras(XmlResourceParser xmlResourceParser0, Bundle bundle0) {
        super.parseBundleExtras(xmlResourceParser0, bundle0);
    }

    public static void setCompatVectorFromResourcesEnabled(boolean z) {
        i2.c = z;
    }

    public static boolean shouldBeUsed() [...] // Inlined contents

    @Override  // r.o1
    public void updateConfiguration(Configuration configuration0, DisplayMetrics displayMetrics0) {
        super.updateConfiguration(configuration0, displayMetrics0);
    }
}

