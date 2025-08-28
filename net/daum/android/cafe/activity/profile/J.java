package net.daum.android.cafe.activity.profile;

import A7.g;
import La.e;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.model.profile.ProfileModel;

public final class j implements g {
    public final int b;
    public final ProfileActivityViewModel c;

    public j(ProfileActivityViewModel profileActivityViewModel0, int v) {
        this.b = v;
        this.c = profileActivityViewModel0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        ProfileActivityViewModel profileActivityViewModel0 = this.c;
        if(this.b != 0) {
            A.checkNotNull(((Throwable)object0));
            profileActivityViewModel0.getClass();
            e e0 = new e(((Throwable)object0));
            profileActivityViewModel0.y.setValue(e0);
            profileActivityViewModel0.setShowProgressLayout(false);
            return;
        }
        RequestResult requestResult0 = (RequestResult)object0;
        ProfileModel profileModel0 = profileActivityViewModel0.getProfileModel();
        A.checkNotNull(profileModel0);
        profileModel0.getMember().allowFollowing();
        profileActivityViewModel0.setShowProgressLayout(false);
    }
}

