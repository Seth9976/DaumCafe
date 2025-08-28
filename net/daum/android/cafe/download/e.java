package net.daum.android.cafe.download;

import kotlin.jvm.internal.A;

public final class e {
    public final boolean a;
    public final String url;

    public e(CafeDownloadManager cafeDownloadManager0, String s, boolean z) {
        A.checkNotNullParameter(s, "url");
        super();
        this.url = s;
        this.a = z;
    }

    public final boolean isSaveToPublicShareScope() {
        return this.a;
    }
}

