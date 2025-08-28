package net.daum.android.cafe.util;

import kotlin.collections.h0;
import kotlin.jvm.internal.A;

public final class o {
    public static final int $stable = 0;
    public static final String ALBUM = "5";
    public static final String APPLY = "L";
    public static final String CAFE_FAVORITE_ARTICLE = "CAFEFAVORITEARTICLE";
    public static final String EMPTYLINE = "J";
    public static final String ESCROW = "V";
    public static final String FANMAGAZINE = "Z";
    public static final String FAVOR = "N";
    public static final String IMAGE = "S";
    public static final o INSTANCE = null;
    public static final String LINK = "I";
    public static final String MEMO = "C";
    public static final String NORMAL = "";
    public static final String OPENSEARCH = "OPENSEARCH";
    public static final String PHONEALBUM = "2";
    public static final String POPULAR = "POPULAR";
    public static final String PROFILE = "PROFILE";
    public static final String RECENT = "M";
    public static final String SCHEDULE = "Q";
    public static final String SEARCH = "SEARCH";
    public static final String SEPARATOR = "8";
    public static final String TITLE = "7";

    static {
        o.INSTANCE = new o();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final boolean isSearchable(String s) {
        A.checkNotNullParameter(s, "boardType");
        return h0.listOf(new String[]{"", "5", "2", "C", "V"}).contains(s);
    }
}

