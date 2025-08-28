package androidx.core.view;

import android.os.Build.VERSION;
import android.text.TextUtils;
import android.view.View;

public final class r0 {
    public final int a;
    public final Class b;
    public final int c;
    public final int d;
    public final int e;

    public r0(int v, Class class0, int v1, int v2, int v3) {
        this.e = v3;
        super();
        this.a = v;
        this.b = class0;
        this.d = v1;
        this.c = v2;
    }

    public final void a(View view0, Object object0) {
        int v1;
        Object object1;
        if(Build.VERSION.SDK_INT >= this.c) {
            switch(this.e) {
                case 0: {
                    A0.i(view0, ((Boolean)object0).booleanValue());
                    return;
                }
                case 1: {
                    A0.h(view0, ((CharSequence)object0));
                    return;
                }
                case 2: {
                    C0.e(view0, ((CharSequence)object0));
                    return;
                }
                default: {
                    A0.g(view0, ((Boolean)object0).booleanValue());
                    return;
                }
            }
        }
        if(Build.VERSION.SDK_INT >= this.c) {
            switch(this.e) {
                case 0: {
                    object1 = Boolean.valueOf(A0.d(view0));
                    break;
                }
                case 1: {
                    object1 = A0.b(view0);
                    break;
                }
                case 2: {
                    object1 = C0.b(view0);
                    break;
                }
                default: {
                    object1 = Boolean.valueOf(A0.c(view0));
                }
            }
        }
        else {
            object1 = view0.getTag(this.a);
            if(!this.b.isInstance(object1)) {
                object1 = null;
            }
        }
        int v = 0;
        switch(this.e) {
            case 0: {
                if((((Boolean)object1) == null || !((Boolean)object1).booleanValue() ? 0 : 1) == (((Boolean)object0) == null || !((Boolean)object0).booleanValue() ? 0 : 1)) {
                    v = 1;
                }
                v1 = v ^ 1;
                break;
            }
            case 1: {
                v1 = !TextUtils.equals(((CharSequence)object1), ((CharSequence)object0));
                break;
            }
            case 2: {
                v1 = !TextUtils.equals(((CharSequence)object1), ((CharSequence)object0));
                break;
            }
            default: {
                if((((Boolean)object1) == null || !((Boolean)object1).booleanValue() ? 0 : 1) == (((Boolean)object0) == null || !((Boolean)object0).booleanValue() ? 0 : 1)) {
                    v = 1;
                }
                v1 = v ^ 1;
            }
        }
        if(v1 != 0) {
            b b0 = G0.getAccessibilityDelegate(view0);
            if(b0 == null) {
                b0 = new b();
            }
            G0.setAccessibilityDelegate(view0, b0);
            view0.setTag(this.a, object0);
            G0.c(this.d, view0);
        }
    }
}

