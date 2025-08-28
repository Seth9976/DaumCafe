package androidx.databinding;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

public abstract class i {
    public static final DataBinderMapperImpl a;

    static {
        i.a = new DataBinderMapperImpl();
    }

    public static W a(ViewGroup viewGroup0, int v, int v1) {
        int v2 = viewGroup0.getChildCount();
        int v3 = v2 - v;
        DataBinderMapperImpl dataBinderMapperImpl0 = i.a;
        if(v3 == 1) {
            return dataBinderMapperImpl0.getDataBinder(null, viewGroup0.getChildAt(v2 - 1), v1);
        }
        View[] arr_view = new View[v3];
        for(int v4 = 0; v4 < v3; ++v4) {
            arr_view[v4] = viewGroup0.getChildAt(v4 + v);
        }
        return dataBinderMapperImpl0.getDataBinder(null, arr_view, v1);
    }

    public static W bind(View view0) {
        return i.bind(view0, null);
    }

    public static W bind(View view0, h h0) {
        W w0 = i.getBinding(view0);
        if(w0 != null) {
            return w0;
        }
        Object object0 = view0.getTag();
        if(!(object0 instanceof String)) {
            throw new IllegalArgumentException("View is not a binding layout");
        }
        DataBinderMapperImpl dataBinderMapperImpl0 = i.a;
        int v = dataBinderMapperImpl0.getLayoutId(((String)object0));
        if(v == 0) {
            throw new IllegalArgumentException("View is not a binding layout. Tag: " + object0);
        }
        return dataBinderMapperImpl0.getDataBinder(h0, view0, v);
    }

    public static String convertBrIdToString(int v) {
        return i.a.convertBrIdToString(v);
    }

    public static W findBinding(View view0) {
        while(view0 != null) {
            W w0 = W.getBinding(view0);
            if(w0 != null) {
                return w0;
            }
            Object object0 = view0.getTag();
            if(object0 instanceof String && ((String)object0).startsWith("layout") && ((String)object0).endsWith("_0")) {
                int v = ((String)object0).charAt(6);
                int v1 = ((String)object0).indexOf(0x2F, 7);
                if(v == 0x2F) {
                    if(v1 == -1) {
                        return null;
                    }
                }
                else if(v == 45 && v1 != -1 && ((String)object0).indexOf(0x2F, v1 + 1) == -1) {
                    return null;
                }
            }
            ViewParent viewParent0 = view0.getParent();
            view0 = viewParent0 instanceof View ? ((View)viewParent0) : null;
        }
        return null;
    }

    public static W getBinding(View view0) {
        return W.getBinding(view0);
    }

    public static h getDefaultComponent() {
        return null;
    }

    public static W inflate(LayoutInflater layoutInflater0, int v, ViewGroup viewGroup0, boolean z) {
        return i.inflate(layoutInflater0, v, viewGroup0, z, null);
    }

    public static W inflate(LayoutInflater layoutInflater0, int v, ViewGroup viewGroup0, boolean z, h h0) {
        int v1 = 0;
        boolean z1 = viewGroup0 != null && z;
        if(z1) {
            v1 = viewGroup0.getChildCount();
        }
        View view0 = layoutInflater0.inflate(v, viewGroup0, z);
        return z1 ? i.a(viewGroup0, v1, v) : i.a.getDataBinder(h0, view0, v);
    }

    public static W setContentView(Activity activity0, int v) {
        return i.setContentView(activity0, v, null);
    }

    public static W setContentView(Activity activity0, int v, h h0) {
        activity0.setContentView(v);
        return i.a(((ViewGroup)activity0.getWindow().getDecorView().findViewById(0x1020002)), 0, v);
    }

    public static void setDefaultComponent(h h0) {
    }
}

