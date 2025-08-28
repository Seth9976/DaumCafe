package pb;

import android.os.Bundle;
import kotlin.L;
import net.daum.android.cafe.activity.share.ShareType;

public final class a implements U7.a {
    public final int b;
    public final d c;

    public a(d d0, int v) {
        this.b = v;
        this.c = d0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        boolean z = false;
        d d0 = this.c;
        switch(this.b) {
            case 0: {
                ShareType shareType0 = ShareType.KAKAO_LINK;
                c c0 = d0.c;
                if(c0 != null) {
                    c0.shareArticleTo(shareType0);
                }
                d0.dismissAllowingStateLoss();
                return L.INSTANCE;
            }
            case 1: {
                ShareType shareType1 = ShareType.COPY_URL;
                c c1 = d0.c;
                if(c1 != null) {
                    c1.shareArticleTo(shareType1);
                }
                d0.dismissAllowingStateLoss();
                return L.INSTANCE;
            }
            case 2: {
                ShareType shareType2 = ShareType.ETC;
                c c2 = d0.c;
                if(c2 != null) {
                    c2.shareArticleTo(shareType2);
                }
                d0.dismissAllowingStateLoss();
                return L.INSTANCE;
            }
            case 3: {
                Bundle bundle1 = d0.getArguments();
                if(bundle1 != null) {
                    z = bundle1.getBoolean("IS_KAKAOTALK_VISIBLE");
                }
                return Boolean.valueOf(z);
            }
            case 4: {
                Bundle bundle2 = d0.getArguments();
                if(bundle2 != null) {
                    z = bundle2.getBoolean("IS_COPY_URL_VISIBLE");
                }
                return Boolean.valueOf(z);
            }
            default: {
                Bundle bundle0 = d0.getArguments();
                if(bundle0 != null) {
                    z = bundle0.getBoolean("IS_MORE_VISIBLE");
                }
                return Boolean.valueOf(z);
            }
        }
    }
}

