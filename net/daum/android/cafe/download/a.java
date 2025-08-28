package net.daum.android.cafe.download;

import kotlin.L;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.flow.StateFlowImpl;
import net.daum.android.cafe.push.DownloadState;

public final class a implements U7.a {
    public final int b;
    public final Object c;

    public a(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                CafeDownloadManager cafeDownloadManager0 = (CafeDownloadManager)this.c;
                N0 n00 = cafeDownloadManager0.c;
                if(n00 != null) {
                    L0.cancel$default(n00, null, 1, null);
                }
                ((StateFlowImpl)cafeDownloadManager0.f).setValue(DownloadState.Failure);
                return L.INSTANCE;
            }
            case 1: {
                CafeDownloadManager cafeDownloadManager1 = (CafeDownloadManager)this.c;
                N0 n01 = cafeDownloadManager1.c;
                if(n01 != null) {
                    L0.cancel$default(n01, null, 1, null);
                }
                ((StateFlowImpl)cafeDownloadManager1.f).setValue(DownloadState.Failure);
                return L.INSTANCE;
            }
            default: {
                ((o)this.c).b.invoke();
                ((o)this.c).onFailure();
                return L.INSTANCE;
            }
        }
    }
}

