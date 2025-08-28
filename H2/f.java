package h2;

import android.content.res.Resources;
import android.net.Uri;
import coil.request.p;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.text.T;

public final class f implements d {
    public f() {
        super();
    }

    public Uri map(Uri uri0, p p0) {
        if(A.areEqual(uri0.getScheme(), "android.resource")) {
            String s = uri0.getAuthority();
            if(s != null && !T.isBlank(s) && uri0.getPathSegments().size() == 2) {
                String s1 = uri0.getAuthority();
                if(s1 == null) {
                    s1 = "";
                }
                Resources resources0 = p0.getContext().getPackageManager().getResourcesForApplication(s1);
                List list0 = uri0.getPathSegments();
                String s2 = (String)list0.get(0);
                int v = resources0.getIdentifier(((String)list0.get(1)), s2, s1);
                if(v == 0) {
                    throw new IllegalStateException(("Invalid android.resource URI: " + uri0).toString());
                }
                return Uri.parse(("android.resource://" + s1 + '/' + v));
            }
        }
        return null;
    }

    @Override  // h2.d
    public Object map(Object object0, p p0) {
        return this.map(((Uri)object0), p0);
    }
}

