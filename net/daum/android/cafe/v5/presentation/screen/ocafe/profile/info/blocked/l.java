package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;
import net.daum.android.cafe.v5.presentation.model.ProfileType;

public final class l {
    public static final int $stable;
    public static final k Companion;
    public final String a;
    public final String b;
    public final OcafeImage c;
    public final ProfileType d;

    static {
        l.Companion = new k(null);
        l.$stable = 8;
    }

    public l(String s, String s1, OcafeImage ocafeImage0, ProfileType profileType0) {
        A.checkNotNullParameter(s, "profileId");
        A.checkNotNullParameter(s1, "nickname");
        A.checkNotNullParameter(ocafeImage0, "image");
        A.checkNotNullParameter(profileType0, "type");
        super();
        this.a = s;
        this.b = s1;
        this.c = ocafeImage0;
        this.d = profileType0;
    }

    public final String component1() {
        return this.a;
    }

    public final String component2() {
        return this.b;
    }

    public final OcafeImage component3() {
        return this.c;
    }

    public final ProfileType component4() {
        return this.d;
    }

    public final l copy(String s, String s1, OcafeImage ocafeImage0, ProfileType profileType0) {
        A.checkNotNullParameter(s, "profileId");
        A.checkNotNullParameter(s1, "nickname");
        A.checkNotNullParameter(ocafeImage0, "image");
        A.checkNotNullParameter(profileType0, "type");
        return new l(s, s1, ocafeImage0, profileType0);
    }

    public static l copy$default(l l0, String s, String s1, OcafeImage ocafeImage0, ProfileType profileType0, int v, Object object0) {
        if((v & 1) != 0) {
            s = l0.a;
        }
        if((v & 2) != 0) {
            s1 = l0.b;
        }
        if((v & 4) != 0) {
            ocafeImage0 = l0.c;
        }
        if((v & 8) != 0) {
            profileType0 = l0.d;
        }
        return l0.copy(s, s1, ocafeImage0, profileType0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof l)) {
            return false;
        }
        if(!A.areEqual(this.a, ((l)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((l)object0).b)) {
            return false;
        }
        return A.areEqual(this.c, ((l)object0).c) ? this.d == ((l)object0).d : false;
    }

    public final OcafeImage getImage() {
        return this.c;
    }

    public final String getNickname() {
        return this.b;
    }

    public final String getProfileId() {
        return this.a;
    }

    public final ProfileType getType() {
        return this.d;
    }

    @Override
    public int hashCode() {
        return this.d.hashCode() + z.d(this.c, j0.e(this.a.hashCode() * 0x1F, 0x1F, this.b), 0x1F);
    }

    @Override
    public String toString() {
        return "OtableProfileBlockedUser(profileId=" + this.a + ", nickname=" + this.b + ", image=" + this.c + ", type=" + this.d + ")";
    }
}

