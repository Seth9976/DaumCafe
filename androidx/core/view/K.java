package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

public final class k implements l {
    public final ContentInfo a;

    public k(ContentInfo contentInfo0) {
        super();
        this.a = androidx.core.splashscreen.k.l(androidx.core.util.l.checkNotNull(contentInfo0));
    }

    @Override  // androidx.core.view.l
    public ClipData getClip() {
        return this.a.getClip();
    }

    @Override  // androidx.core.view.l
    public Bundle getExtras() {
        return this.a.getExtras();
    }

    @Override  // androidx.core.view.l
    public int getFlags() {
        return this.a.getFlags();
    }

    @Override  // androidx.core.view.l
    public Uri getLinkUri() {
        return this.a.getLinkUri();
    }

    @Override  // androidx.core.view.l
    public int getSource() {
        return this.a.getSource();
    }

    @Override  // androidx.core.view.l
    public ContentInfo getWrapped() {
        return this.a;
    }

    @Override
    public String toString() {
        return "ContentInfoCompat{" + this.a + "}";
    }
}

