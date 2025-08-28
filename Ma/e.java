package Ma;

import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.model.profile.Member;
import net.daum.android.cafe.model.profile.ProfileModel;

public interface e {
    void onDeleteProfileImage(String arg1);

    void onFailedGetProfile(RequestResult arg1);

    boolean onFailedGetProfile(Throwable arg1);

    void onGetProfile(ProfileModel arg1);

    void onResetProfile(RequestResult arg1);

    void onSetFollowable(RequestResult arg1);

    void onUpdateMemberInfo(Member arg1);

    void onUpdateNickName(RequestResult arg1);

    void onUpdateProfileImage(String arg1);
}

