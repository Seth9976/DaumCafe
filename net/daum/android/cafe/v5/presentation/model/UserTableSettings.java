package net.daum.android.cafe.v5.presentation.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.v5.domain.model.UserTableSettingsModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0001$B\'\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0005HÆ\u0003J1\u0010\u0016\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\u0005HÆ\u0001J\u0006\u0010\u0017\u001A\u00020\u0018J\u0013\u0010\u0019\u001A\u00020\u00052\b\u0010\u001A\u001A\u0004\u0018\u00010\u001BHÖ\u0003J\t\u0010\u001C\u001A\u00020\u0018HÖ\u0001J\t\u0010\u001D\u001A\u00020\u001EHÖ\u0001J\u0016\u0010\u001F\u001A\u00020 2\u0006\u0010!\u001A\u00020\"2\u0006\u0010#\u001A\u00020\u0018R\u001A\u0010\u0002\u001A\u00020\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000B\u0010\f\"\u0004\b\r\u0010\u000ER\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0004\u0010\u000FR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\u000F¨\u0006%"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/UserTableSettings;", "Landroid/os/Parcelable;", "favoriteState", "Lnet/daum/android/cafe/favorite/FavoriteState;", "isCreator", "", "joinedProfileType", "Lnet/daum/android/cafe/v5/presentation/model/JoinedProfileType;", "isSuspended", "<init>", "(Lnet/daum/android/cafe/favorite/FavoriteState;ZLnet/daum/android/cafe/v5/presentation/model/JoinedProfileType;Z)V", "getFavoriteState", "()Lnet/daum/android/cafe/favorite/FavoriteState;", "setFavoriteState", "(Lnet/daum/android/cafe/favorite/FavoriteState;)V", "()Z", "getJoinedProfileType", "()Lnet/daum/android/cafe/v5/presentation/model/JoinedProfileType;", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class UserTableSettings implements Parcelable {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/UserTableSettings$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/UserTableSettingsModel;", "Lnet/daum/android/cafe/v5/presentation/model/UserTableSettings;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((UserTableSettingsModel)a0));
        }

        public UserTableSettings from(UserTableSettingsModel userTableSettingsModel0) {
            A.checkNotNullParameter(userTableSettingsModel0, "model");
            FavoriteState favoriteState0 = FavoriteState.Companion.from(userTableSettingsModel0.isFavorite(), userTableSettingsModel0.getNewPostAlimOn());
            Boolean boolean0 = userTableSettingsModel0.isCreator();
            boolean z = boolean0 == null ? false : boolean0.booleanValue();
            String s = userTableSettingsModel0.getJoinedProfileId();
            Certified joinedProfileType$Certified0 = s == null ? null : new Certified(s);
            if(joinedProfileType$Certified0 == null) {
                joinedProfileType$Certified0 = Public.INSTANCE;
            }
            return new UserTableSettings(favoriteState0, z, joinedProfileType$Certified0, userTableSettingsModel0.isSuspended());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final UserTableSettings createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            FavoriteState favoriteState0 = (FavoriteState)parcel0.readParcelable(UserTableSettings.class.getClassLoader());
            boolean z = false;
            boolean z1 = parcel0.readInt() != 0;
            JoinedProfileType joinedProfileType0 = (JoinedProfileType)parcel0.readParcelable(UserTableSettings.class.getClassLoader());
            if(parcel0.readInt() != 0) {
                z = true;
            }
            return new UserTableSettings(favoriteState0, z1, joinedProfileType0, z);
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }

        public final UserTableSettings[] newArray(int v) {
            return new UserTableSettings[v];
        }
    }

    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    public static final Companion Companion;
    private FavoriteState favoriteState;
    private final boolean isCreator;
    private final boolean isSuspended;
    private final JoinedProfileType joinedProfileType;

    static {
        UserTableSettings.Companion = new Companion(null);
        UserTableSettings.CREATOR = new Creator();
        UserTableSettings.$stable = 8;
    }

    public UserTableSettings(FavoriteState favoriteState0, boolean z, JoinedProfileType joinedProfileType0, boolean z1) {
        A.checkNotNullParameter(favoriteState0, "favoriteState");
        A.checkNotNullParameter(joinedProfileType0, "joinedProfileType");
        super();
        this.favoriteState = favoriteState0;
        this.isCreator = z;
        this.joinedProfileType = joinedProfileType0;
        this.isSuspended = z1;
    }

    public final FavoriteState component1() {
        return this.favoriteState;
    }

    public final boolean component2() {
        return this.isCreator;
    }

    public final JoinedProfileType component3() {
        return this.joinedProfileType;
    }

    public final boolean component4() {
        return this.isSuspended;
    }

    public final UserTableSettings copy(FavoriteState favoriteState0, boolean z, JoinedProfileType joinedProfileType0, boolean z1) {
        A.checkNotNullParameter(favoriteState0, "favoriteState");
        A.checkNotNullParameter(joinedProfileType0, "joinedProfileType");
        return new UserTableSettings(favoriteState0, z, joinedProfileType0, z1);
    }

    public static UserTableSettings copy$default(UserTableSettings userTableSettings0, FavoriteState favoriteState0, boolean z, JoinedProfileType joinedProfileType0, boolean z1, int v, Object object0) {
        if((v & 1) != 0) {
            favoriteState0 = userTableSettings0.favoriteState;
        }
        if((v & 2) != 0) {
            z = userTableSettings0.isCreator;
        }
        if((v & 4) != 0) {
            joinedProfileType0 = userTableSettings0.joinedProfileType;
        }
        if((v & 8) != 0) {
            z1 = userTableSettings0.isSuspended;
        }
        return userTableSettings0.copy(favoriteState0, z, joinedProfileType0, z1);
    }

    @Override  // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof UserTableSettings)) {
            return false;
        }
        if(!A.areEqual(this.favoriteState, ((UserTableSettings)object0).favoriteState)) {
            return false;
        }
        if(this.isCreator != ((UserTableSettings)object0).isCreator) {
            return false;
        }
        return A.areEqual(this.joinedProfileType, ((UserTableSettings)object0).joinedProfileType) ? this.isSuspended == ((UserTableSettings)object0).isSuspended : false;
    }

    public final FavoriteState getFavoriteState() {
        return this.favoriteState;
    }

    public final JoinedProfileType getJoinedProfileType() {
        return this.joinedProfileType;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.isSuspended) + (this.joinedProfileType.hashCode() + j0.f(this.favoriteState.hashCode() * 0x1F, 0x1F, this.isCreator)) * 0x1F;
    }

    public final boolean isCreator() {
        return this.isCreator;
    }

    public final boolean isSuspended() {
        return this.isSuspended;
    }

    public final void setFavoriteState(FavoriteState favoriteState0) {
        A.checkNotNullParameter(favoriteState0, "<set-?>");
        this.favoriteState = favoriteState0;
    }

    @Override
    public String toString() {
        return "UserTableSettings(favoriteState=" + this.favoriteState + ", isCreator=" + this.isCreator + ", joinedProfileType=" + this.joinedProfileType + ", isSuspended=" + this.isSuspended + ")";
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeParcelable(this.favoriteState, v);
        parcel0.writeInt(((int)this.isCreator));
        parcel0.writeParcelable(this.joinedProfileType, v);
        parcel0.writeInt(((int)this.isSuspended));
    }
}

