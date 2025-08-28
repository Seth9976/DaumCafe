package I2;

import D2.r;
import M2.i;
import V2.d;
import android.content.Context;
import android.content.res.Resources.Theme;
import android.content.res.Resources;

public final class z implements X {
    public final Context a;
    public final Object b;

    public z(Context context0, y y0) {
        super();
        this.a = context0.getApplicationContext();
        this.b = y0;
    }

    public static Y assetFileDescriptorFactory(Context context0) {
        return new u(context0);
    }

    public W buildLoadData(Integer integer0, int v, int v1, r r0) {
        Resources resources0;
        Resources.Theme resources$Theme0 = (Resources.Theme)r0.get(i.THEME);
        if(resources$Theme0 != null) {
            resources0 = resources$Theme0.getResources();
            return new W(new d(integer0), new x(resources$Theme0, resources0, ((y)this.b), ((int)integer0)));
        }
        resources0 = this.a.getResources();
        return new W(new d(integer0), new x(null, resources0, ((y)this.b), ((int)integer0)));
    }

    @Override  // I2.X
    public W buildLoadData(Object object0, int v, int v1, r r0) {
        return this.buildLoadData(((Integer)object0), v, v1, r0);
    }

    public static Y drawableFactory(Context context0) {
        return new v(context0);
    }

    public boolean handles(Integer integer0) {
        return true;
    }

    @Override  // I2.X
    public boolean handles(Object object0) {
        return this.handles(((Integer)object0));
    }

    public static Y inputStreamFactory(Context context0) {
        return new w(context0);
    }
}

