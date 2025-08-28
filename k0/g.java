package K0;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

public final class g implements h {
    public final InputContentInfo a;

    public g(Uri uri0, ClipDescription clipDescription0, Uri uri1) {
        super();
        this.a = new InputContentInfo(uri0, clipDescription0, uri1);
    }

    public g(Object object0) {
        super();
        this.a = (InputContentInfo)object0;
    }

    @Override  // K0.h
    public Uri getContentUri() {
        return this.a.getContentUri();
    }

    @Override  // K0.h
    public ClipDescription getDescription() {
        return this.a.getDescription();
    }

    @Override  // K0.h
    public Object getInputContentInfo() {
        return this.a;
    }

    @Override  // K0.h
    public Uri getLinkUri() {
        return this.a.getLinkUri();
    }

    @Override  // K0.h
    public void releasePermission() {
        this.a.releasePermission();
    }

    @Override  // K0.h
    public void requestPermission() {
        this.a.requestPermission();
    }
}

