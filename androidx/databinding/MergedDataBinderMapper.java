package androidx.databinding;

import android.util.Log;
import android.view.View;
import java.util.HashSet;
import java.util.concurrent.CopyOnWriteArrayList;

public class MergedDataBinderMapper extends g {
    public final HashSet a;
    public final CopyOnWriteArrayList b;
    public final CopyOnWriteArrayList c;

    public MergedDataBinderMapper() {
        super();
        this.a = new HashSet();
        this.b = new CopyOnWriteArrayList();
        this.c = new CopyOnWriteArrayList();
    }

    public final boolean a() {
        CopyOnWriteArrayList copyOnWriteArrayList0 = this.c;
        boolean z = false;
        for(Object object0: copyOnWriteArrayList0) {
            String s = (String)object0;
            try {
                Class class0 = Class.forName(s);
                if(!g.class.isAssignableFrom(class0)) {
                    continue;
                }
                this.addMapper(((g)class0.newInstance()));
                copyOnWriteArrayList0.remove(s);
                z = true;
                continue;
            }
            catch(ClassNotFoundException unused_ex) {
                continue;
            }
            catch(IllegalAccessException illegalAccessException0) {
            }
            catch(InstantiationException instantiationException0) {
                goto label_16;
            }
            Log.e("MergedDataBinderMapper", "unable to add feature mapper for " + s, illegalAccessException0);
            continue;
        label_16:
            Log.e("MergedDataBinderMapper", "unable to add feature mapper for " + s, instantiationException0);
        }
        return z;
    }

    public void addMapper(g g0) {
        Class class0 = g0.getClass();
        if(this.a.add(class0)) {
            this.b.add(g0);
            for(Object object0: g0.collectDependencies()) {
                this.addMapper(((g)object0));
            }
        }
    }

    @Override  // androidx.databinding.g
    public String convertBrIdToString(int v) {
        for(Object object0: this.b) {
            String s = ((g)object0).convertBrIdToString(v);
            if(s != null) {
                return s;
            }
            if(false) {
                break;
            }
        }
        return this.a() ? this.convertBrIdToString(v) : null;
    }

    @Override  // androidx.databinding.g
    public W getDataBinder(h h0, View view0, int v) {
        for(Object object0: this.b) {
            W w0 = ((g)object0).getDataBinder(h0, view0, v);
            if(w0 != null) {
                return w0;
            }
            if(false) {
                break;
            }
        }
        return this.a() ? this.getDataBinder(h0, view0, v) : null;
    }

    @Override  // androidx.databinding.g
    public W getDataBinder(h h0, View[] arr_view, int v) {
        for(Object object0: this.b) {
            W w0 = ((g)object0).getDataBinder(h0, arr_view, v);
            if(w0 != null) {
                return w0;
            }
            if(false) {
                break;
            }
        }
        return this.a() ? this.getDataBinder(h0, arr_view, v) : null;
    }

    @Override  // androidx.databinding.g
    public int getLayoutId(String s) {
        for(Object object0: this.b) {
            int v = ((g)object0).getLayoutId(s);
            if(v != 0) {
                return v;
            }
            if(false) {
                break;
            }
        }
        return this.a() ? this.getLayoutId(s) : 0;
    }
}

