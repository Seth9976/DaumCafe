package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo.Builder;
import androidx.core.splashscreen.k;

public final class h implements i {
    public final ContentInfo.Builder a;

    public h(ClipData clipData0, int v) {
        super();
        this.a = k.i(clipData0, v);
    }

    public h(n n0) {
        super();
        k.r();
        this.a = k.j(n0.toContentInfo());
    }

    @Override  // androidx.core.view.i
    public n build() {
        return new n(new androidx.core.view.k(this.a.build()));
    }

    @Override  // androidx.core.view.i
    public void setClip(ClipData clipData0) {
        this.a.setClip(clipData0);
    }

    @Override  // androidx.core.view.i
    public void setExtras(Bundle bundle0) {
        this.a.setExtras(bundle0);
    }

    @Override  // androidx.core.view.i
    public void setFlags(int v) {
        this.a.setFlags(v);
    }

    @Override  // androidx.core.view.i
    public void setLinkUri(Uri uri0) {
        this.a.setLinkUri(uri0);
    }

    @Override  // androidx.core.view.i
    public void setSource(int v) {
        this.a.setSource(v);
    }
}

