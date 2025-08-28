package com.kakao.tv.ad.util;

import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0012\u0010\u0007\u001A\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0006\"\u00020\u0001H\u0007¢\u0006\u0004\b\t\u0010\nJ3\u0010\t\u001A\u00020\b2\u0006\u0010\u000B\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u00042\u0012\u0010\u0007\u001A\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0006\"\u00020\u0001H\u0007¢\u0006\u0004\b\t\u0010\fJ+\u0010\r\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0012\u0010\u0007\u001A\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0006\"\u00020\u0001H\u0007¢\u0006\u0004\b\r\u0010\nJ3\u0010\r\u001A\u00020\b2\u0006\u0010\u000B\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u00042\u0012\u0010\u0007\u001A\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0006\"\u00020\u0001H\u0007¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\r\u001A\u00020\b2\u0006\u0010\u000F\u001A\u00020\u000EH\u0007¢\u0006\u0004\b\r\u0010\u0010J\u001F\u0010\r\u001A\u00020\b2\u0006\u0010\u000B\u001A\u00020\u00042\u0006\u0010\u000F\u001A\u00020\u000EH\u0007¢\u0006\u0004\b\r\u0010\u0011J\u0015\u0010\u0013\u001A\u00020\b2\u0006\u0010\u0012\u001A\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001A\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/kakao/tv/ad/util/AdLog;", "", "<init>", "()V", "", "format", "", "args", "Lkotlin/L;", "d", "(Ljava/lang/String;[Ljava/lang/Object;)V", "tag", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V", "e", "", "throwable", "(Ljava/lang/Throwable;)V", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "message", "i", "(Ljava/lang/String;)V", "TAG", "Ljava/lang/String;", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public final class AdLog {
    public static final AdLog INSTANCE = null;
    private static final String TAG = "adLog";

    static {
        AdLog.INSTANCE = new AdLog();
    }

    private AdLog() {
        super();
    }

    public static final void d(String s, String s1, Object[] arr_object) {
        A.checkNotNullParameter(s, "tag");
        A.checkNotNullParameter(s1, "format");
        A.checkNotNullParameter(arr_object, "args");
    }

    public static final void d(String s, Object[] arr_object) {
        A.checkNotNullParameter(s, "format");
        A.checkNotNullParameter(arr_object, "args");
        AdLog.d("adLog", s, new Object[]{arr_object});
    }

    public static final void e(String s, String s1, Object[] arr_object) {
        A.checkNotNullParameter(s, "tag");
        A.checkNotNullParameter(s1, "format");
        A.checkNotNullParameter(arr_object, "args");
    }

    public static final void e(String s, Throwable throwable0) {
        A.checkNotNullParameter(s, "tag");
        A.checkNotNullParameter(throwable0, "throwable");
    }

    public static final void e(String s, Object[] arr_object) {
        A.checkNotNullParameter(s, "format");
        A.checkNotNullParameter(arr_object, "args");
        AdLog.e("adLog", s, new Object[]{arr_object});
    }

    public static final void e(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "throwable");
        AdLog.e("adLog", throwable0);
    }

    public final void i(String s) {
        A.checkNotNullParameter(s, "message");
        Log.i("adLog", s);
    }
}

