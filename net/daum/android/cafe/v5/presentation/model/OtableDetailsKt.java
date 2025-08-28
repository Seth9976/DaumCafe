package net.daum.android.cafe.v5.presentation.model;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0000\u001A\f\u0010\u0000\u001A\u00020\u0001*\u0004\u0018\u00010\u0002\u001A\f\u0010\u0003\u001A\u00020\u0004*\u0004\u0018\u00010\u0002\u001A\f\u0010\u0005\u001A\u00020\u0006*\u0004\u0018\u00010\u0002¨\u0006\u0007"}, d2 = {"joinedProfileId", "Lnet/daum/android/cafe/v5/presentation/model/JoinedProfileType;", "Lnet/daum/android/cafe/v5/presentation/model/UserTableSettings;", "isFavorite", "", "isCreator", "", "app_prodRelease"}, k = 2, mv = {2, 2, 0}, xi = 0x30)
public final class OtableDetailsKt {
    public static final boolean isCreator(UserTableSettings userTableSettings0) {
        return userTableSettings0 == null ? false : userTableSettings0.isCreator();
    }

    public static final Object isFavorite(UserTableSettings userTableSettings0) {
        if(userTableSettings0 != null) {
            Object object0 = userTableSettings0.getFavoriteState();
            if(object0 != null) {
                return object0;
            }
        }
        return false;
    }

    public static final JoinedProfileType joinedProfileId(UserTableSettings userTableSettings0) {
        if(userTableSettings0 != null) {
            JoinedProfileType joinedProfileType0 = userTableSettings0.getJoinedProfileType();
            if(joinedProfileType0 != null) {
                return joinedProfileType0;
            }
        }
        return NotLoggedIn.INSTANCE;
    }
}

