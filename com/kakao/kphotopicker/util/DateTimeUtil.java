package com.kakao.kphotopicker.util;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\t\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000E\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/kphotopicker/util/DateTimeUtil;", "", "()V", "getDateTimeWithTimeStamp", "", "timestamp", "", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class DateTimeUtil {
    public static final DateTimeUtil INSTANCE;

    static {
        DateTimeUtil.INSTANCE = new DateTimeUtil();
    }

    private DateTimeUtil() {
        super();
    }

    public final String getDateTimeWithTimeStamp(long v) {
        String s = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date(v));
        A.checkNotNullExpressionValue(s, "format(...)");
        return s;
    }
}

