package l;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.d;
import androidx.collection.z0;
import androidx.core.view.G0;
import java.lang.reflect.Constructor;
import k.j;
import p.e;
import r.B;
import r.G;
import r.K;
import r.O;
import r.P1;
import r.P;
import r.t0;
import r.z;

public class e0 {
    public final Object[] a;
    public static final Class[] b;
    public static final int[] c;
    public static final int[] d;
    public static final int[] e;
    public static final int[] f;
    public static final String[] g;
    public static final z0 h;

    static {
        e0.b = new Class[]{Context.class, AttributeSet.class};
        e0.c = new int[]{0x101026F};
        e0.d = new int[]{0x1010580};
        e0.e = new int[]{0x101057C};
        e0.f = new int[]{0x1010574};
        e0.g = new String[]{"android.widget.", "android.view.", "android.webkit."};
        e0.h = new z0();
    }

    public e0() {
        super();
        this.a = new Object[2];
    }

    public z a(Context context0, AttributeSet attributeSet0) {
        return new z(context0, attributeSet0);
    }

    public AppCompatButton b(Context context0, AttributeSet attributeSet0) {
        return new AppCompatButton(context0, attributeSet0);
    }

    public AppCompatCheckBox c(Context context0, AttributeSet attributeSet0) {
        return new AppCompatCheckBox(context0, attributeSet0);
    }

    public final View createView(View view0, String s, Context context0, AttributeSet attributeSet0, boolean z, boolean z1, boolean z2, boolean z3) {
        View view4;
        View view3;
        int v1;
        View view2;
        Context context1 = !z || view0 == null ? context0 : view0.getContext();
        if(z1 || z2) {
            TypedArray typedArray0 = context1.obtainStyledAttributes(attributeSet0, j.View, 0, 0);
            int v = z1 ? typedArray0.getResourceId(j.View_android_theme, 0) : 0;
            if(z2 && v == 0) {
                v = typedArray0.getResourceId(j.View_theme, 0);
                if(v != 0) {
                    Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
                }
            }
            typedArray0.recycle();
            if(v != 0 && (!(context1 instanceof e) || ((e)context1).getThemeResId() != v)) {
                context1 = new e(context1, v);
            }
        }
        if(z3) {
            context1 = P1.wrap(context1);
        }
        s.getClass();
        View view1 = null;
        switch(s) {
            case "AutoCompleteTextView": {
                view2 = this.a(context1, attributeSet0);
                break;
            }
            case "Button": {
                view2 = this.b(context1, attributeSet0);
                break;
            }
            case "CheckBox": {
                view2 = this.c(context1, attributeSet0);
                break;
            }
            case "CheckedTextView": {
                view2 = new B(context1, attributeSet0);
                break;
            }
            case "EditText": {
                view2 = new G(context1, attributeSet0);
                break;
            }
            case "ImageButton": {
                view2 = new AppCompatImageButton(context1, attributeSet0);
                break;
            }
            case "ImageView": {
                view2 = new AppCompatImageView(context1, attributeSet0);
                break;
            }
            case "MultiAutoCompleteTextView": {
                view2 = new K(context1, attributeSet0);
                break;
            }
            case "RadioButton": {
                view2 = this.d(context1, attributeSet0);
                break;
            }
            case "RatingBar": {
                view2 = new P(context1, attributeSet0);
                break;
            }
            case "SeekBar": {
                view2 = new AppCompatSeekBar(context1, attributeSet0);
                break;
            }
            case "Spinner": {
                view2 = new d(context1, attributeSet0);
                break;
            }
            case "TextView": {
                view2 = this.e(context1, attributeSet0);
                break;
            }
            case "ToggleButton": {
                view2 = new t0(context1, attributeSet0);
                break;
            }
            default: {
                view2 = null;
            }
        }
        if(view2 == null && context0 != context1) {
            Object[] arr_object = this.a;
            if(s.equals("view")) {
                s = attributeSet0.getAttributeValue(null, "class");
            }
            try {
                arr_object[0] = context1;
                arr_object[1] = attributeSet0;
                if(-1 == s.indexOf(46)) {
                    for(v1 = 0; true; ++v1) {
                        String[] arr_s = e0.g;
                        if(v1 >= 3) {
                            arr_object[0] = null;
                            arr_object[1] = null;
                            break;
                        }
                        view3 = this.f(context1, s, arr_s[v1]);
                        if(view3 != null) {
                            arr_object[0] = null;
                            arr_object[1] = null;
                            view1 = view3;
                            break;
                        }
                    }
                }
                else {
                    goto label_66;
                }
                goto label_78;
            }
            catch(Exception unused_ex) {
                arr_object[0] = null;
                arr_object[1] = null;
                goto label_78;
            }
            catch(Throwable throwable0) {
                arr_object[0] = null;
                arr_object[1] = null;
                throw throwable0;
            }
            arr_object[0] = null;
            arr_object[1] = null;
            view1 = view3;
            goto label_78;
            try {
            label_66:
                view4 = this.f(context1, s, null);
            }
            catch(Exception unused_ex) {
                arr_object[0] = null;
                arr_object[1] = null;
                goto label_78;
            }
            catch(Throwable throwable0) {
                arr_object[0] = null;
                arr_object[1] = null;
                throw throwable0;
            }
            arr_object[0] = null;
            arr_object[1] = null;
            view1 = view4;
        label_78:
            view2 = view1;
        }
        if(view2 != null) {
            Context context2 = view2.getContext();
            if(context2 instanceof ContextWrapper && view2.hasOnClickListeners()) {
                TypedArray typedArray1 = context2.obtainStyledAttributes(attributeSet0, e0.c);
                String s1 = typedArray1.getString(0);
                if(s1 != null) {
                    view2.setOnClickListener(new d0(view2, s1));
                }
                typedArray1.recycle();
            }
            if(Build.VERSION.SDK_INT <= 28) {
                TypedArray typedArray2 = context1.obtainStyledAttributes(attributeSet0, e0.d);
                if(typedArray2.hasValue(0)) {
                    G0.setAccessibilityHeading(view2, typedArray2.getBoolean(0, false));
                }
                typedArray2.recycle();
                TypedArray typedArray3 = context1.obtainStyledAttributes(attributeSet0, e0.e);
                if(typedArray3.hasValue(0)) {
                    G0.setAccessibilityPaneTitle(view2, typedArray3.getString(0));
                }
                typedArray3.recycle();
                TypedArray typedArray4 = context1.obtainStyledAttributes(attributeSet0, e0.f);
                if(typedArray4.hasValue(0)) {
                    G0.setScreenReaderFocusable(view2, typedArray4.getBoolean(0, false));
                }
                typedArray4.recycle();
            }
        }
        return view2;
    }

    public O d(Context context0, AttributeSet attributeSet0) {
        return new O(context0, attributeSet0);
    }

    public AppCompatTextView e(Context context0, AttributeSet attributeSet0) {
        return new AppCompatTextView(context0, attributeSet0);
    }

    public final View f(Context context0, String s, String s1) {
        z0 z00 = e0.h;
        Constructor constructor0 = (Constructor)z00.get(s);
        try {
            if(constructor0 == null) {
                constructor0 = Class.forName((s1 == null ? s : s1 + s), false, context0.getClassLoader()).asSubclass(View.class).getConstructor(e0.b);
                z00.put(s, constructor0);
            }
            constructor0.setAccessible(true);
            return (View)constructor0.newInstance(this.a);
        }
        catch(Exception unused_ex) {
            return null;
        }
    }
}

