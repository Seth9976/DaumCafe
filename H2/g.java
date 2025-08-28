package h2;

import android.net.Uri;
import coil.request.p;

public final class g implements d {
    public g() {
        super();
    }

    public Uri map(String s, p p0) {
        return Uri.parse(s);
    }

    @Override  // h2.d
    public Object map(Object object0, p p0) {
        return this.map(((String)object0), p0);
    }
}

