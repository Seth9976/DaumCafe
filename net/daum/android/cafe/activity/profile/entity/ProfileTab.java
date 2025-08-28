package net.daum.android.cafe.activity.profile.entity;

import La.l;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/activity/profile/entity/ProfileTab;", "", "<init>", "(Ljava/lang/String;I)V", "ARTICLE", "COMMENT_ARTICLE", "FRIEND", "BLOCK", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ProfileTab extends Enum {
    private static final a $ENTRIES;
    private static final ProfileTab[] $VALUES;
    public static final enum ProfileTab ARTICLE;
    public static final enum ProfileTab BLOCK;
    public static final enum ProfileTab COMMENT_ARTICLE;
    public static final l Companion;
    public static final enum ProfileTab FRIEND;

    private static final ProfileTab[] $values() [...] // Inlined contents

    static {
        ProfileTab.ARTICLE = new ProfileTab("ARTICLE", 0);
        ProfileTab.COMMENT_ARTICLE = new ProfileTab("COMMENT_ARTICLE", 1);
        ProfileTab.FRIEND = new ProfileTab("FRIEND", 2);
        ProfileTab.BLOCK = new ProfileTab("BLOCK", 3);
        ProfileTab[] arr_profileTab = {ProfileTab.ARTICLE, ProfileTab.COMMENT_ARTICLE, ProfileTab.FRIEND, ProfileTab.BLOCK};
        ProfileTab.$VALUES = arr_profileTab;
        A.checkNotNullParameter(arr_profileTab, "entries");
        ProfileTab.$ENTRIES = new EnumEntriesList(arr_profileTab);
        ProfileTab.Companion = new l(null);
    }

    private ProfileTab(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return ProfileTab.$ENTRIES;
    }

    public static ProfileTab valueOf(String s) {
        return (ProfileTab)Enum.valueOf(ProfileTab.class, s);
    }

    public static ProfileTab[] values() {
        return (ProfileTab[])ProfileTab.$VALUES.clone();
    }
}

