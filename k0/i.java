package K0;

import android.content.ClipDescription;
import android.net.Uri;

public final class i {
    public final g a;

    public i(g g0) {
        super();
        this.a = g0;
    }

    public i(Uri uri0, ClipDescription clipDescription0, Uri uri1) {
        super();
        this.a = new g(uri0, clipDescription0, uri1);
    }

    public Uri getContentUri() {
        return this.a.getContentUri();
    }

    public ClipDescription getDescription() {
        return this.a.getDescription();
    }

    public Uri getLinkUri() {
        return this.a.getLinkUri();
    }

    public void releasePermission() {
        this.a.releasePermission();
    }

    public void requestPermission() {
        this.a.requestPermission();
    }

    public Object unwrap() {
        return this.a.getInputContentInfo();
    }

    public static i wrap(Object object0) {
        return object0 == null ? null : new i(new g(object0));
    }
}

