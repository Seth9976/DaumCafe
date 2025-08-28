package net.daum.android.cafe.activity.myfeed.subscribe;

import U7.l;
import androidx.fragment.app.O;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.myfeed.subscribe.entity.ToastType;
import net.daum.android.cafe.util.ad.CafeAdManager.Type;
import net.daum.android.cafe.util.x0;
import qa.e;
import qc.a;

public final class f implements l {
    public final int b;
    public final w c;

    public f(w w0, int v) {
        this.b = v;
        this.c = w0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        w w0 = this.c;
        switch(this.b) {
            case 0: {
                switch((((ToastType)object0) == null ? -1 : o.$EnumSwitchMapping$1[((ToastType)object0).ordinal()])) {
                    case 1: {
                        x0.showToast(w0.getContext(), Z0.error_toast_request_fail);
                        return L.INSTANCE;
                    }
                    case 2: {
                        x0.showToast(w0.getContext(), Z0.Toast_unsubscribe_successed);
                        return L.INSTANCE;
                    }
                    case 3: {
                        x0.showToast(w0.getContext(), Z0.Toast_unsubscribe_failed);
                        return L.INSTANCE;
                    }
                    case 4: {
                        x0.showToast(w0.getContext(), Z0.error_code_20067);
                        return L.INSTANCE;
                    }
                    default: {
                        return L.INSTANCE;
                    }
                }
            }
            case 1: {
                A.checkNotNull(((List)object0));
                for(Object object1: ((List)object0)) {
                    SubscribeViewModel subscribeViewModel1 = w0.m();
                    O o0 = w0.requireActivity();
                    A.checkNotNullExpressionValue(o0, "requireActivity(...)");
                    subscribeViewModel1.loadAd(a.INSTANCE.get(o0, CafeAdManager.Type.MY_FEED_SUBSCRIBE), ((e)object1));
                }
                return L.INSTANCE;
            }
            default: {
                SubscribeViewModel subscribeViewModel0 = w0.m();
                A.checkNotNull(((List)object0));
                subscribeViewModel0.loadPopular(((List)object0));
                return L.INSTANCE;
            }
        }
    }
}

