package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001A\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0003HÆ\u0003J\u0010\u0010\u0013\u001A\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000B\u0010\u0014\u001A\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0003HÆ\u0003JD\u0010\u0016\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001A\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001A\u00020\u00032\b\u0010\u0019\u001A\u0004\u0018\u00010\u001AHÖ\u0003J\t\u0010\u001B\u001A\u00020\u001CHÖ\u0001J\t\u0010\u001D\u001A\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0002\u0010\u000BR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\u000BR\u0015\u0010\u0005\u001A\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000E\u001A\u0004\b\u0005\u0010\rR\u0013\u0010\u0006\u001A\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\b\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\u000B¨\u0006\u001E"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/UserTableSettingsModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "isFavorite", "", "newPostAlimOn", "isCreator", "joinedProfileId", "", "isSuspended", "<init>", "(ZZLjava/lang/Boolean;Ljava/lang/String;Z)V", "()Z", "getNewPostAlimOn", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getJoinedProfileId", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "(ZZLjava/lang/Boolean;Ljava/lang/String;Z)Lnet/daum/android/cafe/v5/domain/model/UserTableSettingsModel;", "equals", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class UserTableSettingsModel implements a {
    public static final int $stable;
    private final Boolean isCreator;
    private final boolean isFavorite;
    private final boolean isSuspended;
    private final String joinedProfileId;
    private final boolean newPostAlimOn;

    public UserTableSettingsModel(boolean z, boolean z1, Boolean boolean0, String s, boolean z2) {
        super();
        this.isFavorite = z;
        this.newPostAlimOn = z1;
        this.isCreator = boolean0;
        this.joinedProfileId = s;
        this.isSuspended = z2;
    }

    public final boolean component1() {
        return this.isFavorite;
    }

    public final boolean component2() {
        return this.newPostAlimOn;
    }

    public final Boolean component3() {
        return this.isCreator;
    }

    public final String component4() {
        return this.joinedProfileId;
    }

    public final boolean component5() {
        return this.isSuspended;
    }

    public final UserTableSettingsModel copy(boolean z, boolean z1, Boolean boolean0, String s, boolean z2) {
        return new UserTableSettingsModel(z, z1, boolean0, s, z2);
    }

    public static UserTableSettingsModel copy$default(UserTableSettingsModel userTableSettingsModel0, boolean z, boolean z1, Boolean boolean0, String s, boolean z2, int v, Object object0) {
        if((v & 1) != 0) {
            z = userTableSettingsModel0.isFavorite;
        }
        if((v & 2) != 0) {
            z1 = userTableSettingsModel0.newPostAlimOn;
        }
        if((v & 4) != 0) {
            boolean0 = userTableSettingsModel0.isCreator;
        }
        if((v & 8) != 0) {
            s = userTableSettingsModel0.joinedProfileId;
        }
        if((v & 16) != 0) {
            z2 = userTableSettingsModel0.isSuspended;
        }
        return userTableSettingsModel0.copy(z, z1, boolean0, s, z2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof UserTableSettingsModel)) {
            return false;
        }
        if(this.isFavorite != ((UserTableSettingsModel)object0).isFavorite) {
            return false;
        }
        if(this.newPostAlimOn != ((UserTableSettingsModel)object0).newPostAlimOn) {
            return false;
        }
        if(!A.areEqual(this.isCreator, ((UserTableSettingsModel)object0).isCreator)) {
            return false;
        }
        return A.areEqual(this.joinedProfileId, ((UserTableSettingsModel)object0).joinedProfileId) ? this.isSuspended == ((UserTableSettingsModel)object0).isSuspended : false;
    }

    public final String getJoinedProfileId() {
        return this.joinedProfileId;
    }

    public final boolean getNewPostAlimOn() {
        return this.newPostAlimOn;
    }

    @Override
    public int hashCode() {
        int v = j0.f(Boolean.hashCode(this.isFavorite) * 0x1F, 0x1F, this.newPostAlimOn);
        int v1 = 0;
        int v2 = this.isCreator == null ? 0 : this.isCreator.hashCode();
        String s = this.joinedProfileId;
        if(s != null) {
            v1 = s.hashCode();
        }
        return Boolean.hashCode(this.isSuspended) + ((v + v2) * 0x1F + v1) * 0x1F;
    }

    public final Boolean isCreator() {
        return this.isCreator;
    }

    public final boolean isFavorite() {
        return this.isFavorite;
    }

    public final boolean isSuspended() {
        return this.isSuspended;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("UserTableSettingsModel(isFavorite=");
        stringBuilder0.append(this.isFavorite);
        stringBuilder0.append(", newPostAlimOn=");
        stringBuilder0.append(this.newPostAlimOn);
        stringBuilder0.append(", isCreator=");
        stringBuilder0.append(this.isCreator);
        stringBuilder0.append(", joinedProfileId=");
        stringBuilder0.append(this.joinedProfileId);
        stringBuilder0.append(", isSuspended=");
        return z.l(stringBuilder0, this.isSuspended, ")");
    }
}

