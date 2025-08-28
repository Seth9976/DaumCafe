package net.daum.android.cafe.v5.presentation.model;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.domain.model.GenderConditionModel;
import net.daum.android.cafe.v5.domain.model.JoinConditionModel;
import net.daum.android.cafe.v5.domain.model.JoinUniversityModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0002\b\u0005\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0001%B/\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000E\u0010\u0013\u001A\u00020\u00142\u0006\u0010\u0015\u001A\u00020\u0016J+\u0010\u0017\u001A\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001A\u00020\u00162\b\u0010\u0004\u001A\u0004\u0018\u00010\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0002\u0010\u0018J\u000E\u0010\u0019\u001A\u00020\u00142\u0006\u0010\u0015\u001A\u00020\u0016J\u000B\u0010\u001A\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001B\u001A\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000EJ\u0010\u0010\u001C\u001A\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000EJ\u000B\u0010\u001D\u001A\u0004\u0018\u00010\bHÆ\u0003J>\u0010\u001E\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001FJ\u0013\u0010 \u001A\u00020!2\b\u0010\"\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001A\u00020\u0005HÖ\u0001J\t\u0010$\u001A\u00020\u0014HÖ\u0001R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0015\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000F\u001A\u0004\b\r\u0010\u000ER\u0015\u0010\u0006\u001A\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000F\u001A\u0004\b\u0010\u0010\u000ER\u0013\u0010\u0007\u001A\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012¨\u0006&"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/JoinCondition;", "", "gender", "Lnet/daum/android/cafe/v5/presentation/model/GenderCondition;", "fromBirthYear", "", "toBirthYear", "university", "Lnet/daum/android/cafe/v5/presentation/model/University;", "<init>", "(Lnet/daum/android/cafe/v5/presentation/model/GenderCondition;Ljava/lang/Integer;Ljava/lang/Integer;Lnet/daum/android/cafe/v5/presentation/model/University;)V", "getGender", "()Lnet/daum/android/cafe/v5/presentation/model/GenderCondition;", "getFromBirthYear", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getToBirthYear", "getUniversity", "()Lnet/daum/android/cafe/v5/presentation/model/University;", "toGenderYearString", "", "context", "Landroid/content/Context;", "toBirthYearString", "(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/String;", "toUniversityString", "component1", "component2", "component3", "component4", "copy", "(Lnet/daum/android/cafe/v5/presentation/model/GenderCondition;Ljava/lang/Integer;Ljava/lang/Integer;Lnet/daum/android/cafe/v5/presentation/model/University;)Lnet/daum/android/cafe/v5/presentation/model/JoinCondition;", "equals", "", "other", "hashCode", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class JoinCondition {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/JoinCondition$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/JoinConditionModel;", "Lnet/daum/android/cafe/v5/presentation/model/JoinCondition;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((JoinConditionModel)a0));
        }

        public JoinCondition from(JoinConditionModel joinConditionModel0) {
            A.checkNotNullParameter(joinConditionModel0, "model");
            GenderConditionModel genderConditionModel0 = joinConditionModel0.getGender();
            University university0 = null;
            GenderCondition genderCondition0 = genderConditionModel0 == null ? null : GenderCondition.Companion.from(genderConditionModel0);
            Integer integer0 = joinConditionModel0.getFromBirthYear();
            Integer integer1 = joinConditionModel0.getToBirthYear();
            JoinUniversityModel joinUniversityModel0 = joinConditionModel0.getJoinUniversity();
            if(joinUniversityModel0 != null) {
                university0 = University.Companion.from(joinUniversityModel0);
            }
            return new JoinCondition(genderCondition0, integer0, integer1, university0);
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final Integer fromBirthYear;
    private final GenderCondition gender;
    private final Integer toBirthYear;
    private final University university;

    static {
        JoinCondition.Companion = new Companion(null);
        JoinCondition.$stable = 8;
    }

    public JoinCondition(GenderCondition genderCondition0, Integer integer0, Integer integer1, University university0) {
        super();
        this.gender = genderCondition0;
        this.fromBirthYear = integer0;
        this.toBirthYear = integer1;
        this.university = university0;
    }

    public final GenderCondition component1() {
        return this.gender;
    }

    public final Integer component2() {
        return this.fromBirthYear;
    }

    public final Integer component3() {
        return this.toBirthYear;
    }

    public final University component4() {
        return this.university;
    }

    public final JoinCondition copy(GenderCondition genderCondition0, Integer integer0, Integer integer1, University university0) {
        return new JoinCondition(genderCondition0, integer0, integer1, university0);
    }

    public static JoinCondition copy$default(JoinCondition joinCondition0, GenderCondition genderCondition0, Integer integer0, Integer integer1, University university0, int v, Object object0) {
        if((v & 1) != 0) {
            genderCondition0 = joinCondition0.gender;
        }
        if((v & 2) != 0) {
            integer0 = joinCondition0.fromBirthYear;
        }
        if((v & 4) != 0) {
            integer1 = joinCondition0.toBirthYear;
        }
        if((v & 8) != 0) {
            university0 = joinCondition0.university;
        }
        return joinCondition0.copy(genderCondition0, integer0, integer1, university0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof JoinCondition)) {
            return false;
        }
        if(this.gender != ((JoinCondition)object0).gender) {
            return false;
        }
        if(!A.areEqual(this.fromBirthYear, ((JoinCondition)object0).fromBirthYear)) {
            return false;
        }
        return A.areEqual(this.toBirthYear, ((JoinCondition)object0).toBirthYear) ? A.areEqual(this.university, ((JoinCondition)object0).university) : false;
    }

    public final Integer getFromBirthYear() {
        return this.fromBirthYear;
    }

    public final GenderCondition getGender() {
        return this.gender;
    }

    public final Integer getToBirthYear() {
        return this.toBirthYear;
    }

    public final University getUniversity() {
        return this.university;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.gender == null ? 0 : this.gender.hashCode();
        int v2 = this.fromBirthYear == null ? 0 : this.fromBirthYear.hashCode();
        int v3 = this.toBirthYear == null ? 0 : this.toBirthYear.hashCode();
        University university0 = this.university;
        if(university0 != null) {
            v = university0.hashCode();
        }
        return ((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v;
    }

    private final String toBirthYearString(Context context0, Integer integer0, Integer integer1) {
        if(integer0 != null && integer1 != null) {
            return context0.getString(Z0.OtableDetailsFragment_birth_year, new Object[]{integer0 + "-" + integer1});
        }
        if(integer0 != null) {
            return context0.getString(Z0.OtableDetailsFragment_birth_year, new Object[]{String.valueOf(integer0)});
        }
        return integer1 == null ? null : context0.getString(Z0.OtableDetailsFragment_birth_year, new Object[]{String.valueOf(integer1)});
    }

    public final String toGenderYearString(Context context0) {
        String s2;
        A.checkNotNullParameter(context0, "context");
        GenderCondition genderCondition0 = this.gender;
        String s = "";
        if(genderCondition0 == null) {
            s2 = "";
        }
        else {
            String s1 = genderCondition0.toGenderString(context0);
            if(s1 == null) {
                s2 = "";
            }
            else {
                s2 = s1 + " ";
                if(s2 == null) {
                    s2 = "";
                }
            }
        }
        String s3 = this.toBirthYearString(context0, this.fromBirthYear, this.toBirthYear);
        if(s3 != null) {
            s = s3;
        }
        String s4 = s2 + s;
        A.checkNotNullExpressionValue(s4, "toString(...)");
        return s4;
    }

    @Override
    public String toString() {
        return "JoinCondition(gender=" + this.gender + ", fromBirthYear=" + this.fromBirthYear + ", toBirthYear=" + this.toBirthYear + ", university=" + this.university + ")";
    }

    public final String toUniversityString(Context context0) {
        A.checkNotNullParameter(context0, "context");
        University university0 = this.university;
        if(university0 != null) {
            String s = university0.toUniversityString(context0);
            return s == null ? "" : s;
        }
        return "";
    }
}

