package net.daum.android.cafe.activity.profile;

import U7.l;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;
import net.daum.android.cafe.model.profile.Follow;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class ProfileFriendFragment.initView.4 extends FunctionReferenceImpl implements l {
    public ProfileFriendFragment.initView.4(Object object0) {
        super(1, object0, ProfileFriendFragment.class, "onClickFriend", "onClickFriend(Lnet/daum/android/cafe/model/profile/Follow;)V", 0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((Follow)object0));
        return L.INSTANCE;
    }

    public final void invoke(Follow follow0) {
        A.checkNotNullParameter(follow0, "p0");
        ProfileFriendFragment.access$onClickFriend(((ProfileFriendFragment)this.receiver), follow0);
    }
}

