package net.daum.android.cafe.push;

import kotlin.Metadata;
import kotlin.coroutines.d;
import okhttp3.B0;
import re.f;
import re.o;
import re.s;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001A\u00020\u00032\b\b\u0001\u0010\u0004\u001A\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\t\u001A\u00020\nH§@¢\u0006\u0002\u0010\u000B¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/push/NotificationApi;", "", "getCafeIconUrl", "Lnet/daum/android/cafe/model/cafe/CafeIconResult;", "grpId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendPushLog", "Lnet/daum/android/cafe/model/RequestResult;", "requestBody", "Lokhttp3/RequestBody;", "(Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface a {
    @f("v1/cafeinfo/iconImage/{grpId}")
    Object getCafeIconUrl(@s("grpId") String arg1, d arg2);

    @o("v2/push/log")
    Object sendPushLog(@re.a B0 arg1, d arg2);
}

