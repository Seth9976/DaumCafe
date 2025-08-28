package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;

public final class g {
    public final i a;

    public g(ClipData clipData0, int v) {
        super();
        if(Build.VERSION.SDK_INT >= 0x1F) {
            this.a = new h(clipData0, v);
            return;
        }
        j j0 = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
        j0.a = clipData0;
        j0.b = v;
        this.a = j0;
    }

    public g(n n0) {
        super();
        if(Build.VERSION.SDK_INT >= 0x1F) {
            this.a = new h(n0);
            return;
        }
        j j0 = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
        j0.a = n0.getClip();
        j0.b = n0.getSource();
        j0.c = n0.getFlags();
        j0.d = n0.getLinkUri();
        j0.e = n0.getExtras();
        this.a = j0;
    }

    public n build() {
        return this.a.build();
    }

    public g setClip(ClipData clipData0) {
        this.a.setClip(clipData0);
        return this;
    }

    public g setExtras(Bundle bundle0) {
        this.a.setExtras(bundle0);
        return this;
    }

    public g setFlags(int v) {
        this.a.setFlags(v);
        return this;
    }

    public g setLinkUri(Uri uri0) {
        this.a.setLinkUri(uri0);
        return this;
    }

    public g setSource(int v) {
        this.a.setSource(v);
        return this;
    }
}

