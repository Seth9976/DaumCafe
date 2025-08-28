package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000B\u0010\u0010\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u000B\u0010\u0011\u001A\u0004\u0018\u00010\u0005HÆ\u0003J\u000B\u0010\u0012\u001A\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001A\u00020\u00152\b\u0010\u0016\u001A\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001A\u00020\u0019HÖ\u0001J\t\u0010\u001A\u001A\u00020\u001BHÖ\u0001R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001A\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000F¨\u0006\u001C"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/TableJoinConditionOfUserModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "genderCondition", "Lnet/daum/android/cafe/v5/domain/model/TableJoinGenderConditionOfUserModel;", "birthYearCondition", "Lnet/daum/android/cafe/v5/domain/model/TableJoinBirthConditionOfUserModel;", "universityCondition", "Lnet/daum/android/cafe/v5/domain/model/TableJoinUniversityConditionOfUserModel;", "<init>", "(Lnet/daum/android/cafe/v5/domain/model/TableJoinGenderConditionOfUserModel;Lnet/daum/android/cafe/v5/domain/model/TableJoinBirthConditionOfUserModel;Lnet/daum/android/cafe/v5/domain/model/TableJoinUniversityConditionOfUserModel;)V", "getGenderCondition", "()Lnet/daum/android/cafe/v5/domain/model/TableJoinGenderConditionOfUserModel;", "getBirthYearCondition", "()Lnet/daum/android/cafe/v5/domain/model/TableJoinBirthConditionOfUserModel;", "getUniversityCondition", "()Lnet/daum/android/cafe/v5/domain/model/TableJoinUniversityConditionOfUserModel;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TableJoinConditionOfUserModel implements a {
    public static final int $stable;
    private final TableJoinBirthConditionOfUserModel birthYearCondition;
    private final TableJoinGenderConditionOfUserModel genderCondition;
    private final TableJoinUniversityConditionOfUserModel universityCondition;

    public TableJoinConditionOfUserModel(TableJoinGenderConditionOfUserModel tableJoinGenderConditionOfUserModel0, TableJoinBirthConditionOfUserModel tableJoinBirthConditionOfUserModel0, TableJoinUniversityConditionOfUserModel tableJoinUniversityConditionOfUserModel0) {
        super();
        this.genderCondition = tableJoinGenderConditionOfUserModel0;
        this.birthYearCondition = tableJoinBirthConditionOfUserModel0;
        this.universityCondition = tableJoinUniversityConditionOfUserModel0;
    }

    public final TableJoinGenderConditionOfUserModel component1() {
        return this.genderCondition;
    }

    public final TableJoinBirthConditionOfUserModel component2() {
        return this.birthYearCondition;
    }

    public final TableJoinUniversityConditionOfUserModel component3() {
        return this.universityCondition;
    }

    public final TableJoinConditionOfUserModel copy(TableJoinGenderConditionOfUserModel tableJoinGenderConditionOfUserModel0, TableJoinBirthConditionOfUserModel tableJoinBirthConditionOfUserModel0, TableJoinUniversityConditionOfUserModel tableJoinUniversityConditionOfUserModel0) {
        return new TableJoinConditionOfUserModel(tableJoinGenderConditionOfUserModel0, tableJoinBirthConditionOfUserModel0, tableJoinUniversityConditionOfUserModel0);
    }

    public static TableJoinConditionOfUserModel copy$default(TableJoinConditionOfUserModel tableJoinConditionOfUserModel0, TableJoinGenderConditionOfUserModel tableJoinGenderConditionOfUserModel0, TableJoinBirthConditionOfUserModel tableJoinBirthConditionOfUserModel0, TableJoinUniversityConditionOfUserModel tableJoinUniversityConditionOfUserModel0, int v, Object object0) {
        if((v & 1) != 0) {
            tableJoinGenderConditionOfUserModel0 = tableJoinConditionOfUserModel0.genderCondition;
        }
        if((v & 2) != 0) {
            tableJoinBirthConditionOfUserModel0 = tableJoinConditionOfUserModel0.birthYearCondition;
        }
        if((v & 4) != 0) {
            tableJoinUniversityConditionOfUserModel0 = tableJoinConditionOfUserModel0.universityCondition;
        }
        return tableJoinConditionOfUserModel0.copy(tableJoinGenderConditionOfUserModel0, tableJoinBirthConditionOfUserModel0, tableJoinUniversityConditionOfUserModel0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof TableJoinConditionOfUserModel)) {
            return false;
        }
        if(!A.areEqual(this.genderCondition, ((TableJoinConditionOfUserModel)object0).genderCondition)) {
            return false;
        }
        return A.areEqual(this.birthYearCondition, ((TableJoinConditionOfUserModel)object0).birthYearCondition) ? A.areEqual(this.universityCondition, ((TableJoinConditionOfUserModel)object0).universityCondition) : false;
    }

    public final TableJoinBirthConditionOfUserModel getBirthYearCondition() {
        return this.birthYearCondition;
    }

    public final TableJoinGenderConditionOfUserModel getGenderCondition() {
        return this.genderCondition;
    }

    public final TableJoinUniversityConditionOfUserModel getUniversityCondition() {
        return this.universityCondition;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.genderCondition == null ? 0 : this.genderCondition.hashCode();
        int v2 = this.birthYearCondition == null ? 0 : this.birthYearCondition.hashCode();
        TableJoinUniversityConditionOfUserModel tableJoinUniversityConditionOfUserModel0 = this.universityCondition;
        if(tableJoinUniversityConditionOfUserModel0 != null) {
            v = tableJoinUniversityConditionOfUserModel0.hashCode();
        }
        return (v1 * 0x1F + v2) * 0x1F + v;
    }

    @Override
    public String toString() {
        return "TableJoinConditionOfUserModel(genderCondition=" + this.genderCondition + ", birthYearCondition=" + this.birthYearCondition + ", universityCondition=" + this.universityCondition + ")";
    }
}

