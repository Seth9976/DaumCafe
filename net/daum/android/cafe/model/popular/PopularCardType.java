package net.daum.android.cafe.model.popular;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0017B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000Ej\u0002\b\u000Fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0018"}, d2 = {"Lnet/daum/android/cafe/model/popular/PopularCardType;", "", "viewType", "", "type", "", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "getViewType", "()I", "getType", "()Ljava/lang/String;", "TYPE_ARTICLE", "TYPE_ARTICLE_NOIMAGE", "TYPE_SIMPLE", "TYPE_IMAGE", "TYPE_NATIVE_AD", "TYPE_TABLE_LIST", "TYPE_BANNER_AD", "TYPE_MORE", "TYPE_LAST", "TYPE_DAILY_LAST", "TYPE_UNKNOWN", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PopularCardType extends Enum {
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000E\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u0007J\u000E\u0010\b\u001A\u00020\u00052\u0006\u0010\t\u001A\u00020\n¨\u0006\u000B"}, d2 = {"Lnet/daum/android/cafe/model/popular/PopularCardType$Companion;", "", "<init>", "()V", "byType", "Lnet/daum/android/cafe/model/popular/PopularCardType;", "type", "", "byViewType", "viewType", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final PopularCardType byType(String s) {
            A.checkNotNullParameter(s, "type");
            for(Object object0: PopularCardType.getEntries()) {
                if(A.areEqual(((PopularCardType)object0).getType(), s)) {
                    return ((PopularCardType)object0) == null ? PopularCardType.TYPE_UNKNOWN : ((PopularCardType)object0);
                }
                if(false) {
                    break;
                }
            }
            return PopularCardType.TYPE_UNKNOWN;
        }

        public final PopularCardType byViewType(int v) {
            for(Object object0: PopularCardType.getEntries()) {
                if(((PopularCardType)object0).getViewType() == v) {
                    return ((PopularCardType)object0) == null ? PopularCardType.TYPE_UNKNOWN : ((PopularCardType)object0);
                }
                if(false) {
                    break;
                }
            }
            return PopularCardType.TYPE_UNKNOWN;
        }
    }

    private static final a $ENTRIES;
    private static final PopularCardType[] $VALUES;
    public static final Companion Companion;
    public static final enum PopularCardType TYPE_ARTICLE;
    @f
    public static final enum PopularCardType TYPE_ARTICLE_NOIMAGE;
    public static final enum PopularCardType TYPE_BANNER_AD;
    public static final enum PopularCardType TYPE_DAILY_LAST;
    public static final enum PopularCardType TYPE_IMAGE;
    public static final enum PopularCardType TYPE_LAST;
    public static final enum PopularCardType TYPE_MORE;
    public static final enum PopularCardType TYPE_NATIVE_AD;
    public static final enum PopularCardType TYPE_SIMPLE;
    public static final enum PopularCardType TYPE_TABLE_LIST;
    public static final enum PopularCardType TYPE_UNKNOWN;
    private final String type;
    private final int viewType;

    private static final PopularCardType[] $values() [...] // Inlined contents

    static {
        PopularCardType.TYPE_ARTICLE = new PopularCardType("TYPE_ARTICLE", 0, 0, "article");
        PopularCardType.TYPE_ARTICLE_NOIMAGE = new PopularCardType("TYPE_ARTICLE_NOIMAGE", 1, 1, "article");
        PopularCardType.TYPE_SIMPLE = new PopularCardType("TYPE_SIMPLE", 2, 2, "simple");
        PopularCardType.TYPE_IMAGE = new PopularCardType("TYPE_IMAGE", 3, 3, "image");
        PopularCardType.TYPE_NATIVE_AD = new PopularCardType("TYPE_NATIVE_AD", 4, 5, "ad");
        PopularCardType.TYPE_TABLE_LIST = new PopularCardType("TYPE_TABLE_LIST", 5, 7, "tablePostList");
        PopularCardType.TYPE_BANNER_AD = new PopularCardType("TYPE_BANNER_AD", 6, 8, "dynamicBaAd");
        PopularCardType.TYPE_MORE = new PopularCardType("TYPE_MORE", 7, 99, "loadNextPage");
        PopularCardType.TYPE_LAST = new PopularCardType("TYPE_LAST", 8, 100, "last");
        PopularCardType.TYPE_DAILY_LAST = new PopularCardType("TYPE_DAILY_LAST", 9, 101, "lastDaily");
        PopularCardType.TYPE_UNKNOWN = new PopularCardType("TYPE_UNKNOWN", 10, -1, "unknown");
        PopularCardType[] arr_popularCardType = {PopularCardType.TYPE_ARTICLE, PopularCardType.TYPE_ARTICLE_NOIMAGE, PopularCardType.TYPE_SIMPLE, PopularCardType.TYPE_IMAGE, PopularCardType.TYPE_NATIVE_AD, PopularCardType.TYPE_TABLE_LIST, PopularCardType.TYPE_BANNER_AD, PopularCardType.TYPE_MORE, PopularCardType.TYPE_LAST, PopularCardType.TYPE_DAILY_LAST, PopularCardType.TYPE_UNKNOWN};
        PopularCardType.$VALUES = arr_popularCardType;
        A.checkNotNullParameter(arr_popularCardType, "entries");
        PopularCardType.$ENTRIES = new EnumEntriesList(arr_popularCardType);
        PopularCardType.Companion = new Companion(null);
    }

    private PopularCardType(String s, int v, int v1, String s1) {
        super(s, v);
        this.viewType = v1;
        this.type = s1;
    }

    public static a getEntries() {
        return PopularCardType.$ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public final int getViewType() {
        return this.viewType;
    }

    public static PopularCardType valueOf(String s) {
        return (PopularCardType)Enum.valueOf(PopularCardType.class, s);
    }

    public static PopularCardType[] values() {
        return (PopularCardType[])PopularCardType.$VALUES.clone();
    }
}

