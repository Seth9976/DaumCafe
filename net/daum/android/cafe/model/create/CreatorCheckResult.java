package net.daum.android.cafe.model.create;

import net.daum.android.cafe.model.RequestResult;

public class CreatorCheckResult extends RequestResult {
    private UserProvision userProvision;

    public CreatorCheckResult() {
        super();
    }

    public UserProvision getUserProvision() {
        return this.userProvision;
    }
}

