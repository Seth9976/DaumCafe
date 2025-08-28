package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000B\u0010\u0013\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0014\u001A\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000EJ\u0010\u0010\u0015\u001A\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000EJ\u000B\u0010\u0016\u001A\u0004\u0018\u00010\bHÆ\u0003J>\u0010\u0017\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001A\u00020\u001A2\b\u0010\u001B\u001A\u0004\u0018\u00010\u001CHÖ\u0003J\t\u0010\u001D\u001A\u00020\u0005HÖ\u0001J\t\u0010\u001E\u001A\u00020\u001FHÖ\u0001R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0015\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000F\u001A\u0004\b\r\u0010\u000ER\u0015\u0010\u0006\u001A\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000F\u001A\u0004\b\u0010\u0010\u000ER\u0013\u0010\u0007\u001A\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/JoinConditionModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "gender", "Lnet/daum/android/cafe/v5/domain/model/GenderConditionModel;", "fromBirthYear", "", "toBirthYear", "joinUniversity", "Lnet/daum/android/cafe/v5/domain/model/JoinUniversityModel;", "<init>", "(Lnet/daum/android/cafe/v5/domain/model/GenderConditionModel;Ljava/lang/Integer;Ljava/lang/Integer;Lnet/daum/android/cafe/v5/domain/model/JoinUniversityModel;)V", "getGender", "()Lnet/daum/android/cafe/v5/domain/model/GenderConditionModel;", "getFromBirthYear", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getToBirthYear", "getJoinUniversity", "()Lnet/daum/android/cafe/v5/domain/model/JoinUniversityModel;", "component1", "component2", "component3", "component4", "copy", "(Lnet/daum/android/cafe/v5/domain/model/GenderConditionModel;Ljava/lang/Integer;Ljava/lang/Integer;Lnet/daum/android/cafe/v5/domain/model/JoinUniversityModel;)Lnet/daum/android/cafe/v5/domain/model/JoinConditionModel;", "equals", "", "other", "", "hashCode", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class JoinConditionModel implements a {
    public static final int $stable;
    private final Integer fromBirthYear;
    private final GenderConditionModel gender;
    private final JoinUniversityModel joinUniversity;
    private final Integer toBirthYear;

    public JoinConditionModel(GenderConditionModel genderConditionModel0, Integer integer0, Integer integer1, JoinUniversityModel joinUniversityModel0) {
        super();
        this.gender = genderConditionModel0;
        this.fromBirthYear = integer0;
        this.toBirthYear = integer1;
        this.joinUniversity = joinUniversityModel0;
    }

    public final GenderConditionModel component1() {
        return this.gender;
    }

    public final Integer component2() {
        return this.fromBirthYear;
    }

    public final Integer component3() {
        return this.toBirthYear;
    }

    public final JoinUniversityModel component4() {
        return this.joinUniversity;
    }

    public final JoinConditionModel copy(GenderConditionModel genderConditionModel0, Integer integer0, Integer integer1, JoinUniversityModel joinUniversityModel0) {
        return new JoinConditionModel(genderConditionModel0, integer0, integer1, joinUniversityModel0);
    }

    public static JoinConditionModel copy$default(JoinConditionModel joinConditionModel0, GenderConditionModel genderConditionModel0, Integer integer0, Integer integer1, JoinUniversityModel joinUniversityModel0, int v, Object object0) {
        if((v & 1) != 0) {
            genderConditionModel0 = joinConditionModel0.gender;
        }
        if((v & 2) != 0) {
            integer0 = joinConditionModel0.fromBirthYear;
        }
        if((v & 4) != 0) {
            integer1 = joinConditionModel0.toBirthYear;
        }
        if((v & 8) != 0) {
            joinUniversityModel0 = joinConditionModel0.joinUniversity;
        }
        return joinConditionModel0.copy(genderConditionModel0, integer0, integer1, joinUniversityModel0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof JoinConditionModel)) {
            return false;
        }
        if(this.gender != ((JoinConditionModel)object0).gender) {
            return false;
        }
        if(!A.areEqual(this.fromBirthYear, ((JoinConditionModel)object0).fromBirthYear)) {
            return false;
        }
        return A.areEqual(this.toBirthYear, ((JoinConditionModel)object0).toBirthYear) ? A.areEqual(this.joinUniversity, ((JoinConditionModel)object0).joinUniversity) : false;
    }

    public final Integer getFromBirthYear() {
        return this.fromBirthYear;
    }

    public final GenderConditionModel getGender() {
        return this.gender;
    }

    public final JoinUniversityModel getJoinUniversity() {
        return this.joinUniversity;
    }

    public final Integer getToBirthYear() {
        return this.toBirthYear;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.gender == null ? 0 : this.gender.hashCode();
        int v2 = this.fromBirthYear == null ? 0 : this.fromBirthYear.hashCode();
        int v3 = this.toBirthYear == null ? 0 : this.toBirthYear.hashCode();
        JoinUniversityModel joinUniversityModel0 = this.joinUniversity;
        if(joinUniversityModel0 != null) {
            v = joinUniversityModel0.hashCode();
        }
        return ((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v;
    }

    @Override
    public String toString() {
        return "JoinConditionModel(gender=" + this.gender + ", fromBirthYear=" + this.fromBirthYear + ", toBirthYear=" + this.toBirthYear + ", joinUniversity=" + this.joinUniversity + ")";
    }
}

