package La;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.profile.ProfileModel;

public final class p extends r {
    public static final int $stable = 8;
    public final ProfileModel a;

    public p(ProfileModel profileModel0) {
        A.checkNotNullParameter(profileModel0, "profileModel");
        super(null);
        this.a = profileModel0;
    }

    public final ProfileModel component1() {
        return this.a;
    }

    public final p copy(ProfileModel profileModel0) {
        A.checkNotNullParameter(profileModel0, "profileModel");
        return new p(profileModel0);
    }

    public static p copy$default(p p0, ProfileModel profileModel0, int v, Object object0) {
        if((v & 1) != 0) {
            profileModel0 = p0.a;
        }
        return p0.copy(profileModel0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof p ? A.areEqual(this.a, ((p)object0).a) : false;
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

