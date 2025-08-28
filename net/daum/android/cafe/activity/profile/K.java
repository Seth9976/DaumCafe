package net.daum.android.cafe.activity.profile;

import net.daum.android.cafe.activity.profile.entity.ProfileFriendTab;
import net.daum.android.cafe.activity.profile.entity.ProfileTab;

public abstract class k {
    public static final int[] $EnumSwitchMapping$0;
    public static final int[] $EnumSwitchMapping$1;

    static {
        int[] arr_v = new int[ProfileTab.values().length];
        try {
            arr_v[ProfileTab.ARTICLE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ProfileTab.BLOCK.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ProfileTab.COMMENT_ARTICLE.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ProfileTab.FRIEND.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        k.$EnumSwitchMapping$0 = arr_v;
        int[] arr_v1 = new int[ProfileFriendTab.values().length];
        try {
            arr_v1[ProfileFriendTab.FOLLOWING.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[ProfileFriendTab.FOLLOWER.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        k.$EnumSwitchMapping$1 = arr_v1;
    }
}

