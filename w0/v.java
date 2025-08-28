package w0;

import U7.l;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.A;

public abstract class v {
    public static final void a(TypedArray typedArray0, int v) {
        if(!typedArray0.hasValue(v)) {
            throw new IllegalArgumentException("Attribute not defined in set.");
        }
    }

    public static final boolean getBooleanOrThrow(TypedArray typedArray0, int v) {
        v.a(typedArray0, v);
        return typedArray0.getBoolean(v, false);
    }

    public static final int getColorOrThrow(TypedArray typedArray0, int v) {
        v.a(typedArray0, v);
        return typedArray0.getColor(v, 0);
    }

    public static final ColorStateList getColorStateListOrThrow(TypedArray typedArray0, int v) {
        v.a(typedArray0, v);
        ColorStateList colorStateList0 = typedArray0.getColorStateList(v);
        if(colorStateList0 == null) {
            throw new IllegalStateException("Attribute value was not a color or color state list.");
        }
        return colorStateList0;
    }

    public static final float getDimensionOrThrow(TypedArray typedArray0, int v) {
        v.a(typedArray0, v);
        return typedArray0.getDimension(v, 0.0f);
    }

    public static final int getDimensionPixelOffsetOrThrow(TypedArray typedArray0, int v) {
        v.a(typedArray0, v);
        return typedArray0.getDimensionPixelOffset(v, 0);
    }

    public static final int getDimensionPixelSizeOrThrow(TypedArray typedArray0, int v) {
        v.a(typedArray0, v);
        return typedArray0.getDimensionPixelSize(v, 0);
    }

    public static final Drawable getDrawableOrThrow(TypedArray typedArray0, int v) {
        v.a(typedArray0, v);
        Drawable drawable0 = typedArray0.getDrawable(v);
        A.checkNotNull(drawable0);
        return drawable0;
    }

    public static final float getFloatOrThrow(TypedArray typedArray0, int v) {
        v.a(typedArray0, v);
        return typedArray0.getFloat(v, 0.0f);
    }

    public static final Typeface getFontOrThrow(TypedArray typedArray0, int v) {
        v.a(typedArray0, v);
        return u.getFont(typedArray0, v);
    }

    public static final int getIntOrThrow(TypedArray typedArray0, int v) {
        v.a(typedArray0, v);
        return typedArray0.getInt(v, 0);
    }

    public static final int getIntegerOrThrow(TypedArray typedArray0, int v) {
        v.a(typedArray0, v);
        return typedArray0.getInteger(v, 0);
    }

    public static final int getResourceIdOrThrow(TypedArray typedArray0, int v) {
        v.a(typedArray0, v);
        return typedArray0.getResourceId(v, 0);
    }

    public static final String getStringOrThrow(TypedArray typedArray0, int v) {
        v.a(typedArray0, v);
        String s = typedArray0.getString(v);
        if(s == null) {
            throw new IllegalStateException("Attribute value could not be coerced to String.");
        }
        return s;
    }

    public static final CharSequence[] getTextArrayOrThrow(TypedArray typedArray0, int v) {
        v.a(typedArray0, v);
        return typedArray0.getTextArray(v);
    }

    public static final CharSequence getTextOrThrow(TypedArray typedArray0, int v) {
        v.a(typedArray0, v);
        CharSequence charSequence0 = typedArray0.getText(v);
        if(charSequence0 == null) {
            throw new IllegalStateException("Attribute value could not be coerced to CharSequence.");
        }
        return charSequence0;
    }

    public static final Object use(TypedArray typedArray0, l l0) {
        Object object0 = l0.invoke(typedArray0);
        typedArray0.recycle();
        return object0;
    }
}

