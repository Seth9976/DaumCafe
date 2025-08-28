package com.kakao.adfit.common.media;

import android.content.Context;
import com.kakao.adfit.l.a.b;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\b\u001A\u00020\t2\u0006\u0010\n\u001A\u00020\u000B2\u0006\u0010\f\u001A\u00020\rH\u0016R\u001A\u0010\u0003\u001A\u00020\u0001X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\u000E"}, d2 = {"Lcom/kakao/adfit/common/media/AdFitVideoAdPlayerFactory;", "Lcom/kakao/adfit/common/media/AdFitVideoAdPlayer$Factory;", "()V", "factory", "getFactory", "()Lcom/kakao/adfit/common/media/AdFitVideoAdPlayer$Factory;", "setFactory", "(Lcom/kakao/adfit/common/media/AdFitVideoAdPlayer$Factory;)V", "create", "Lcom/kakao/adfit/common/media/AdFitVideoAdPlayer;", "context", "Landroid/content/Context;", "path", "", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1}, xi = 0x30)
public final class AdFitVideoAdPlayerFactory implements Factory {
    public static final AdFitVideoAdPlayerFactory INSTANCE;
    private static Factory factory;

    static {
        AdFitVideoAdPlayerFactory.INSTANCE = new AdFitVideoAdPlayerFactory();
        AdFitVideoAdPlayerFactory.factory = new b();
    }

    private AdFitVideoAdPlayerFactory() {
        super();
    }

    @Override  // com.kakao.adfit.common.media.AdFitVideoAdPlayer$Factory
    public AdFitVideoAdPlayer create(Context context0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "path");
        return AdFitVideoAdPlayerFactory.factory.create(context0, s);
    }

    public final Factory getFactory() {
        return AdFitVideoAdPlayerFactory.factory;
    }

    public final void setFactory(Factory adFitVideoAdPlayer$Factory0) {
        A.checkNotNullParameter(adFitVideoAdPlayer$Factory0, "<set-?>");
        AdFitVideoAdPlayerFactory.factory = adFitVideoAdPlayer$Factory0;
    }
}

