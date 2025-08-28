package net.daum.android.cafe.external.tiara;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000Ej\u0002\b\u000Fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lnet/daum/android/cafe/external/tiara/Ref;", "", "<init>", "(Ljava/lang/String;I)V", "rec_shot", "search_post_shot", "search_directly", "search_recent_list", "signature_shot", "recommend_table_post_list", "favorite_table_feed", "all_table_recent_feed", "table_recent_feed", "table_popular_feed", "table_shot_search", "table_search", "unified_search", "linked_table_post", "popular_list", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class Ref extends Enum {
    private static final a $ENTRIES;
    private static final Ref[] $VALUES;
    public static final enum Ref all_table_recent_feed;
    public static final enum Ref favorite_table_feed;
    public static final enum Ref linked_table_post;
    public static final enum Ref popular_list;
    public static final enum Ref rec_shot;
    public static final enum Ref recommend_table_post_list;
    public static final enum Ref search_directly;
    public static final enum Ref search_post_shot;
    public static final enum Ref search_recent_list;
    public static final enum Ref signature_shot;
    public static final enum Ref table_popular_feed;
    public static final enum Ref table_recent_feed;
    public static final enum Ref table_search;
    public static final enum Ref table_shot_search;
    public static final enum Ref unified_search;

    private static final Ref[] $values() [...] // Inlined contents

    static {
        Ref.rec_shot = new Ref("rec_shot", 0);
        Ref.search_post_shot = new Ref("search_post_shot", 1);
        Ref.search_directly = new Ref("search_directly", 2);
        Ref.search_recent_list = new Ref("search_recent_list", 3);
        Ref.signature_shot = new Ref("signature_shot", 4);
        Ref.recommend_table_post_list = new Ref("recommend_table_post_list", 5);
        Ref.favorite_table_feed = new Ref("favorite_table_feed", 6);
        Ref.all_table_recent_feed = new Ref("all_table_recent_feed", 7);
        Ref.table_recent_feed = new Ref("table_recent_feed", 8);
        Ref.table_popular_feed = new Ref("table_popular_feed", 9);
        Ref.table_shot_search = new Ref("table_shot_search", 10);
        Ref.table_search = new Ref("table_search", 11);
        Ref.unified_search = new Ref("unified_search", 12);
        Ref.linked_table_post = new Ref("linked_table_post", 13);
        Ref.popular_list = new Ref("popular_list", 14);
        Ref[] arr_ref = {Ref.rec_shot, Ref.search_post_shot, Ref.search_directly, Ref.search_recent_list, Ref.signature_shot, Ref.recommend_table_post_list, Ref.favorite_table_feed, Ref.all_table_recent_feed, Ref.table_recent_feed, Ref.table_popular_feed, Ref.table_shot_search, Ref.table_search, Ref.unified_search, Ref.linked_table_post, Ref.popular_list};
        Ref.$VALUES = arr_ref;
        A.checkNotNullParameter(arr_ref, "entries");
        Ref.$ENTRIES = new EnumEntriesList(arr_ref);
    }

    private Ref(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return Ref.$ENTRIES;
    }

    public static Ref valueOf(String s) {
        return (Ref)Enum.valueOf(Ref.class, s);
    }

    public static Ref[] values() {
        return (Ref[])Ref.$VALUES.clone();
    }
}

