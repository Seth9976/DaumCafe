package net.daum.android.cafe.activity.profile;

import Eb.a;
import Qa.b;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.RequestResult;

public final class h extends a {
    public final ProfileActivity a;

    public h(ProfileActivity profileActivity0) {
        this.a = profileActivity0;
        super();
    }

    @Override  // Eb.a
    public void onFailed(Exception exception0) {
        A.checkNotNullParameter(exception0, "exception");
        b.show(this.a, exception0);
    }

    @Override  // Eb.a
    public void onFinish() {
        this.a.h().setShowProgressLayout(false);
    }

    @Override  // Eb.a
    public void onStart() {
        this.a.h().setShowProgressLayout(true);
    }

    @Override  // Eb.a
    public void onSuccess(Object object0) {
        this.onSuccess(((RequestResult)object0));
    }

    public void onSuccess(RequestResult requestResult0) {
        A.checkNotNullParameter(requestResult0, "requestResult");
        this.a.h().loadProfile(true);
    }
}

