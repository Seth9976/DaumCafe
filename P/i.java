package p;

import B.e;
import android.view.InflateException;
import android.view.MenuItem.OnMenuItemClickListener;
import android.view.MenuItem;
import java.lang.reflect.Method;

public final class i implements MenuItem.OnMenuItemClickListener {
    public final Object a;
    public final Method b;
    public static final Class[] c;

    static {
        i.c = new Class[]{MenuItem.class};
    }

    public i(Object object0, String s) {
        super();
        this.a = object0;
        Class class0 = object0.getClass();
        try {
            this.b = class0.getMethod(s, i.c);
        }
        catch(Exception exception0) {
            StringBuilder stringBuilder0 = e.y("Couldn\'t resolve menu item onClick handler ", s, " in class ");
            stringBuilder0.append(class0.getName());
            InflateException inflateException0 = new InflateException(stringBuilder0.toString());
            inflateException0.initCause(exception0);
            throw inflateException0;
        }
    }

    @Override  // android.view.MenuItem$OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem0) {
        try {
            Method method0 = this.b;
            Class class0 = method0.getReturnType();
            Object object0 = this.a;
            if(class0 == Boolean.TYPE) {
                return ((Boolean)method0.invoke(object0, menuItem0)).booleanValue();
            }
            method0.invoke(object0, menuItem0);
            return true;
        }
        catch(Exception exception0) {
        }
        throw new RuntimeException(exception0);
    }
}

