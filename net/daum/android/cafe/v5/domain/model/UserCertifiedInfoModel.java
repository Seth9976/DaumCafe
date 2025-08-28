package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000B\u001A\u00020\u0003HÆ\u0003J\u001D\u0010\f\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001A\u00020\u000E2\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001A\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/UserCertifiedInfoModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "gender", "", "birthday", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getGender", "()Ljava/lang/String;", "getBirthday", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class UserCertifiedInfoModel implements a {
    public static final int $stable;
    private final String birthday;
    private final String gender;

    public UserCertifiedInfoModel(String s, String s1) {
        A.checkNotNullParameter(s, "gender");
        A.checkNotNullParameter(s1, "birthday");
        super();
        this.gender = s;
        this.birthday = s1;
    }

    public final String component1() {
        return this.gender;
    }

    public final String component2() {
        return this.birthday;
    }

    public final UserCertifiedInfoModel copy(String s, String s1) {
        A.checkNotNullParameter(s, "gender");
        A.checkNotNullParameter(s1, "birthday");
        return new UserCertifiedInfoModel(s, s1);
    }

    public static UserCertifiedInfoModel copy$default(UserCertifiedInfoModel userCertifiedInfoModel0, String s, String s1, int v, Object object0) {
        if((v & 1) != 0) {
            s = userCertifiedInfoModel0.gender;
        }
        if((v & 2) != 0) {
            s1 = userCertifiedInfoModel0.birthday;
        }
        return userCertifiedInfoModel0.copy(s, s1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof UserCertifiedInfoModel)) {
            return false;
        }
        return A.areEqual(this.gender, ((UserCertifiedInfoModel)object0).gender) ? A.areEqual(this.birthday, ((UserCertifiedInfoModel)object0).birthday) : false;
    }

    public final String getBirthday() {
        return this.birthday;
    }

    public final String getGender() {
        return this.gender;
    }

    @Override
    public int hashCode() {
        return this.birthday.hashCode() + this.gender.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "UserCertifiedInfoModel(gender=" + this.gender + ", birthday=" + this.birthday + ")";
    }
}

