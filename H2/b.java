package h2;

import android.net.Uri;
import coil.request.p;
import coil.util.q;
import java.io.File;
import kotlin.jvm.internal.A;
import kotlin.text.T;

public final class b implements d {
    public b() {
        super();
    }

    public File map(Uri uri0, p p0) {
        if(!q.isAssetUri(uri0)) {
            String s = uri0.getScheme();
            if(s == null || A.areEqual(s, "file")) {
                String s1 = uri0.getPath();
                if(s1 == null) {
                    s1 = "";
                }
                if(T.startsWith$default(s1, '/', false, 2, null) && q.getFirstPathSegment(uri0) != null) {
                    if(A.areEqual(uri0.getScheme(), "file")) {
                        String s2 = uri0.getPath();
                        return s2 == null ? null : new File(s2);
                    }
                    return new File(uri0.toString());
                }
            }
        }
        return null;
    }

    @Override  // h2.d
    public Object map(Object object0, p p0) {
        return this.map(((Uri)object0), p0);
    }
}

