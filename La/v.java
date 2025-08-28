package La;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.profile.ProfileModel;

public final class v extends x {
    public static final int $stable = 8;
    public final ProfileModel a;

    public v(ProfileModel profileModel0) {
        A.checkNotNullParameter(profileModel0, "profileModel");
        super(null);
        this.a = profileModel0;
    }

    public final ProfileModel component1() {
        return this.a;
    }

    public final v copy(ProfileModel profileModel0) {
        A.checkNotNullParameter(profileModel0, "profileModel");
        return new v(profileModel0);
    }

    public static v copy$default(v v0, ProfileModel profileModel0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            profileModel0 = v0.a;
        }
        return v0.copy(profileModel0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof v ? A.areEqual(this.a, ((v)object0).a) : false;
    }

    public final ProfileModel getProfileModel() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "Refresh(profileModel=" + this.a + ")";
    }
}

