package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;

public final class j implements i {
    public ClipData a;
    public int b;
    public int c;
    public Uri d;
    public Bundle e;

    @Override  // androidx.core.view.i
    public n build() {
        return new n(new m(this));
    }

    @Override  // androidx.core.view.i
    public void setClip(ClipData clipData0) {
        this.a = clipData0;
    }

    @Override  // androidx.core.view.i
    public void setExtras(Bundle bundle0) {
        this.e = bundle0;
    }

    @Override  // androidx.core.view.i
    public void setFlags(int v) {
        this.c = v;
    }

    @Override  // androidx.core.view.i
    public void setLinkUri(Uri uri0) {
        this.d = uri0;
    }

    @Override  // androidx.core.view.i
    public void setSource(int v) {
        this.b = v;
    }
}

