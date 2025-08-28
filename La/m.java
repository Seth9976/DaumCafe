package La;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.profile.ProfileModel;

public final class m extends o {
    public static final int $stable = 8;
    public final ProfileModel a;

    public m(ProfileModel profileModel0) {
        A.checkNotNullParameter(profileModel0, "profileModel");
        super(null);
        this.a = profileModel0;
    }

    public final ProfileModel component1() {
        return this.a;
    }

    public final m copy(ProfileModel profileModel0) {
        A.checkNotNullParameter(profileModel0, "profileModel");
        return new m(profileModel0);
    }

    public static m copy$default(m m0, ProfileModel profileModel0, int v, Object object0) {
        if((v & 1) != 0) {
            profileModel0 = m0.a;
        }
        return m0.copy(profileModel0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof m ? A.areEqual(this.a, ((m)object0).a) : false;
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

