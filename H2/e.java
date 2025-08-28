package h2;

import android.content.Context;
import android.content.res.Resources.NotFoundException;
import android.net.Uri;
import coil.request.p;

public final class e implements d {
    public e() {
        super();
    }

    public Uri map(int v, p p0) {
        Context context0 = p0.getContext();
        try {
            if(context0.getResources().getResourceEntryName(v) != null) {
                return Uri.parse(("android.resource://" + p0.getContext().getPackageName() + '/' + v));
            }
        }
        catch(Resources.NotFoundException unused_ex) {
        }
        return null;
    }

    @Override  // h2.d
    public Object map(Object object0, p p0) {
        return this.map(((Number)object0).intValue(), p0);
    }
}

