package net.daum.android.cafe.v5.presentation.screen.view;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.model.UserStatus.Error;
import net.daum.android.cafe.v5.presentation.model.UserStatus.InProgress;
import net.daum.android.cafe.v5.presentation.model.UserStatus.Init;
import net.daum.android.cafe.v5.presentation.model.UserStatus.LoggedIn;
import net.daum.android.cafe.v5.presentation.model.UserStatus.LoggedInWithProfile;
import net.daum.android.cafe.v5.presentation.model.UserStatus.LoggedOut;
import net.daum.android.cafe.v5.presentation.model.UserStatus;

public final class p {
    public p(s s0) {
        super();
    }

    public final t from(UserStatus userStatus0, OcafeProfile ocafeProfile0) {
        A.checkNotNullParameter(userStatus0, "userStatus");
        if(ocafeProfile0 == null) {
            if(userStatus0 instanceof LoggedInWithProfile) {
                return new net.daum.android.cafe.v5.presentation.screen.view.s(((LoggedInWithProfile)userStatus0).getPublicProfile());
            }
            if(userStatus0 instanceof InProgress) {
                OcafeProfile ocafeProfile1 = ((InProgress)userStatus0).getLastProfile();
                return ocafeProfile1 != null ? new net.daum.android.cafe.v5.presentation.screen.view.s(ocafeProfile1) : r.INSTANCE;
            }
            if(A.areEqual(userStatus0, LoggedIn.INSTANCE)) {
                return r.INSTANCE;
            }
            if(!A.areEqual(userStatus0, Init.INSTANCE) && !A.areEqual(userStatus0, Error.INSTANCE) && !A.areEqual(userStatus0, LoggedOut.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            return q.INSTANCE;
        }
        return new net.daum.android.cafe.v5.presentation.screen.view.s(ocafeProfile0);
    }

    public static t from$default(p p0, UserStatus userStatus0, OcafeProfile ocafeProfile0, int v, Object object0) {
        if((v & 2) != 0) {
            ocafeProfile0 = null;
        }
        return p0.from(userStatus0, ocafeProfile0);
    }
}

