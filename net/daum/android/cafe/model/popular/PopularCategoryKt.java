package net.daum.android.cafe.model.popular;

import java.text.SimpleDateFormat;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\"\u000E\u0010\u0000\u001A\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0002"}, d2 = {"CATEGORY_DAILY_FORMAT", "Ljava/text/SimpleDateFormat;", "app_prodRelease"}, k = 2, mv = {2, 2, 0}, xi = 0x30)
public final class PopularCategoryKt {
    private static final SimpleDateFormat CATEGORY_DAILY_FORMAT;

    static {
        PopularCategoryKt.CATEGORY_DAILY_FORMAT = new SimpleDateFormat("yyyyMMddHH");
    }

    public static final SimpleDateFormat access$getCATEGORY_DAILY_FORMAT$p() {
        return PopularCategoryKt.CATEGORY_DAILY_FORMAT;
    }
}

