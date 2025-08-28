package I2;

import D2.r;
import android.content.res.Resources.NotFoundException;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;

public final class l0 implements X {
    public final X a;
    public final Resources b;

    public l0(Resources resources0, X x0) {
        super();
        this.b = resources0;
        this.a = x0;
    }

    public W buildLoadData(Integer integer0, int v, int v1, r r0) {
        try {
            Uri uri0 = Uri.parse(("android.resource://" + this.b.getResourcePackageName(((int)integer0)) + '/' + this.b.getResourceTypeName(((int)integer0)) + '/' + this.b.getResourceEntryName(((int)integer0))));
            return uri0 == null ? null : this.a.buildLoadData(uri0, v, v1, r0);
        }
        catch(Resources.NotFoundException resources$NotFoundException0) {
            if(Log.isLoggable("ResourceLoader", 5)) {
                Log.w("ResourceLoader", "Received invalid resource id: " + integer0, resources$NotFoundException0);
            }
            return null;
        }
    }

    @Override  // I2.X
    public W buildLoadData(Object object0, int v, int v1, r r0) {
        return this.buildLoadData(((Integer)object0), v, v1, r0);
    }

    public boolean handles(Integer integer0) {
        return true;
    }

    @Override  // I2.X
    public boolean handles(Object object0) {
        return this.handles(((Integer)object0));
    }
}

