package net.daum.android.cafe.favorite;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.exception.NestedCafeException;

public final class i {
    public i(s s0) {
        super();
    }

    public final int getErrorMessageResId(f f0, Throwable throwable0) {
        A.checkNotNullParameter(f0, "info");
        A.checkNotNullParameter(throwable0, "throwable");
        if(throwable0 instanceof NestedCafeException) {
            if(((NestedCafeException)throwable0).getExceptionCode() == ExceptionCode.MCAFE_MEMBER_JOIN_NORMAL_NOTMEMBER) {
                return Z0.FavoriteActionTemplateForFriend_toast_failed_not_member;
            }
            if(A.areEqual("44407", ((NestedCafeException)throwable0).getNestException().getResultCode())) {
                return Z0.FavoriteActionTemplateForFriend_toast_failed_reach_limited;
            }
            switch(h.$EnumSwitchMapping$0[FavoriteActionResultMessageType.Companion.from(f0).ordinal()]) {
                case 1: {
                    return Z0.FavoriteAction_toast_failed_follow_to_listen;
                }
                case 4: {
                    return Z0.FavoriteAction_toast_failed_listen_to_follow;
                }
                default: {
                    return Z0.FavoriteAction_toast_failed;
                }
            }
        }
        switch(h.$EnumSwitchMapping$0[FavoriteActionResultMessageType.Companion.from(f0).ordinal()]) {
            case 1: {
                return Z0.FavoriteAction_toast_failed_follow_to_listen;
            }
            case 4: {
                return Z0.FavoriteAction_toast_failed_listen_to_follow;
            }
            default: {
                return Z0.FavoriteAction_toast_failed;
            }
        }
    }

    public final int getSuccessMessageResId(f f0) {
        A.checkNotNullParameter(f0, "info");
        if(f0 instanceof a) {
            switch(h.$EnumSwitchMapping$0[FavoriteActionResultMessageType.Companion.from(f0).ordinal()]) {
                case 1: {
                    return Z0.FavoriteActionTemplateForBoard_toast_to_listen;
                }
                case 2: {
                    return Z0.FavoriteActionTemplateForBoard_toast_follow_to_not_follow;
                }
                case 3: {
                    return Z0.FavoriteActionTemplateForBoard_toast_not_follow_to_follow;
                }
                case 4: {
                    return Z0.FavoriteAction_toast_listen_to_follow;
                }
                default: {
                    return Z0.empty;
                }
            }
        }
        return Z0.empty;
    }
}

