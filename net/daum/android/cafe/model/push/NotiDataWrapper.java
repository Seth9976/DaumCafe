package net.daum.android.cafe.model.push;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001B\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\n\u001A\u00020\u000BR\u000E\u0010\u0002\u001A\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/model/push/NotiDataWrapper;", "", "aps", "Lnet/daum/android/cafe/model/push/CafeRawNotiData;", "daumid", "", "<init>", "(Lnet/daum/android/cafe/model/push/CafeRawNotiData;Ljava/lang/String;)V", "getDaumid", "()Ljava/lang/String;", "createNotiData", "Lnet/daum/android/cafe/model/push/NotiData;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NotiDataWrapper {
    public static final int $stable = 8;
    private final CafeRawNotiData aps;
    private final String daumid;

    public NotiDataWrapper(CafeRawNotiData cafeRawNotiData0, String s) {
        A.checkNotNullParameter(cafeRawNotiData0, "aps");
        super();
        this.aps = cafeRawNotiData0;
        this.daumid = s;
    }

    public NotiDataWrapper(CafeRawNotiData cafeRawNotiData0, String s, int v, s s1) {
        if((v & 2) != 0) {
            s = null;
        }
        this(cafeRawNotiData0, s);
    }

    public final NotiData createNotiData() {
        NotiData notiData0 = this.aps.createNotiDataByType();
        notiData0.onCompleted();
        return notiData0;
    }

    public final String getDaumid() {
        return this.daumid;
    }
}

