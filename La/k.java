package La;

import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.profile.entity.ProfileFriendTab;

public final class k {
    public k(s s0) {
        super();
    }

    public final ProfileFriendTab get(int v, ProfileFriendTab profileFriendTab0) {
        A.checkNotNullParameter(profileFriendTab0, "defaultValue");
        a a0 = ProfileFriendTab.getEntries();
        return v >= 0 && v < a0.size() ? a0.get(v) : profileFriendTab0;
    }

    public static ProfileFriendTab get$default(k k0, int v, ProfileFriendTab profileFriendTab0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            profileFriendTab0 = ProfileFriendTab.FOLLOWING;
        }
        return k0.get(v, profileFriendTab0);
    }
}

