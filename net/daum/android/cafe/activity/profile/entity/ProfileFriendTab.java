package net.daum.android.cafe.activity.profile.entity;

import La.k;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/activity/profile/entity/ProfileFriendTab;", "", "<init>", "(Ljava/lang/String;I)V", "FOLLOWING", "FOLLOWER", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ProfileFriendTab extends Enum {
    private static final a $ENTRIES;
    private static final ProfileFriendTab[] $VALUES;
    public static final k Companion;
    public static final enum ProfileFriendTab FOLLOWER;
    public static final enum ProfileFriendTab FOLLOWING;

    private static final ProfileFriendTab[] $values() [...] // Inlined contents

    static {
        ProfileFriendTab.FOLLOWING = new ProfileFriendTab("FOLLOWING", 0);
        ProfileFriendTab.FOLLOWER = new ProfileFriendTab("FOLLOWER", 1);
        ProfileFriendTab[] arr_profileFriendTab = {ProfileFriendTab.FOLLOWING, ProfileFriendTab.FOLLOWER};
        ProfileFriendTab.$VALUES = arr_profileFriendTab;
        A.checkNotNullParameter(arr_profileFriendTab, "entries");
        ProfileFriendTab.$ENTRIES = new EnumEntriesList(arr_profileFriendTab);
        ProfileFriendTab.Companion = new k(null);
    }

    private ProfileFriendTab(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return ProfileFriendTab.$ENTRIES;
    }

    public static ProfileFriendTab valueOf(String s) {
        return (ProfileFriendTab)Enum.valueOf(ProfileFriendTab.class, s);
    }

    public static ProfileFriendTab[] values() {
        return (ProfileFriendTab[])ProfileFriendTab.$VALUES.clone();
    }
}

