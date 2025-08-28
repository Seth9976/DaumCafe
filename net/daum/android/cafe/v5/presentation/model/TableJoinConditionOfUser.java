package net.daum.android.cafe.v5.presentation.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.TableJoinBirthConditionOfUserModel;
import net.daum.android.cafe.v5.domain.model.TableJoinConditionOfUserModel;
import net.daum.android.cafe.v5.domain.model.TableJoinGenderConditionOfUserModel;
import net.daum.android.cafe.v5.domain.model.TableJoinUniversityConditionOfUserModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0001%B%\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0010\u001A\u00020\u0011J\u0006\u0010\u0012\u001A\u00020\u0011J\u0006\u0010\u0013\u001A\u00020\u0011J\u000B\u0010\u0014\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u000B\u0010\u0015\u001A\u0004\u0018\u00010\u0005HÆ\u0003J\u000B\u0010\u0016\u001A\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0017\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÆ\u0001J\u0006\u0010\u0018\u001A\u00020\u0019J\u0013\u0010\u001A\u001A\u00020\u00112\b\u0010\u001B\u001A\u0004\u0018\u00010\u001CHÖ\u0003J\t\u0010\u001D\u001A\u00020\u0019HÖ\u0001J\t\u0010\u001E\u001A\u00020\u001FHÖ\u0001J\u0016\u0010 \u001A\u00020!2\u0006\u0010\"\u001A\u00020#2\u0006\u0010$\u001A\u00020\u0019R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001A\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000F¨\u0006&"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/TableJoinConditionOfUser;", "Landroid/os/Parcelable;", "genderCondition", "Lnet/daum/android/cafe/v5/presentation/model/TableJoinGenderConditionOfUser;", "birthYearCondition", "Lnet/daum/android/cafe/v5/presentation/model/TableJoinBirthConditionOfUser;", "universityCondition", "Lnet/daum/android/cafe/v5/presentation/model/TableJoinUniversityConditionOfUser;", "<init>", "(Lnet/daum/android/cafe/v5/presentation/model/TableJoinGenderConditionOfUser;Lnet/daum/android/cafe/v5/presentation/model/TableJoinBirthConditionOfUser;Lnet/daum/android/cafe/v5/presentation/model/TableJoinUniversityConditionOfUser;)V", "getGenderCondition", "()Lnet/daum/android/cafe/v5/presentation/model/TableJoinGenderConditionOfUser;", "getBirthYearCondition", "()Lnet/daum/android/cafe/v5/presentation/model/TableJoinBirthConditionOfUser;", "getUniversityCondition", "()Lnet/daum/android/cafe/v5/presentation/model/TableJoinUniversityConditionOfUser;", "isGenderBirthdayCertified", "", "isGenderBirthdayMatchedAndUniversityNotCertified", "isUniversityCertified", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TableJoinConditionOfUser implements Parcelable {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/TableJoinConditionOfUser$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/TableJoinConditionOfUserModel;", "Lnet/daum/android/cafe/v5/presentation/model/TableJoinConditionOfUser;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((TableJoinConditionOfUserModel)a0));
        }

        public TableJoinConditionOfUser from(TableJoinConditionOfUserModel tableJoinConditionOfUserModel0) {
            A.checkNotNullParameter(tableJoinConditionOfUserModel0, "model");
            TableJoinGenderConditionOfUserModel tableJoinGenderConditionOfUserModel0 = tableJoinConditionOfUserModel0.getGenderCondition();
            TableJoinUniversityConditionOfUser tableJoinUniversityConditionOfUser0 = null;
            TableJoinGenderConditionOfUser tableJoinGenderConditionOfUser0 = tableJoinGenderConditionOfUserModel0 == null ? null : TableJoinGenderConditionOfUser.Companion.from(tableJoinGenderConditionOfUserModel0);
            TableJoinBirthConditionOfUserModel tableJoinBirthConditionOfUserModel0 = tableJoinConditionOfUserModel0.getBirthYearCondition();
            TableJoinBirthConditionOfUser tableJoinBirthConditionOfUser0 = tableJoinBirthConditionOfUserModel0 == null ? null : TableJoinBirthConditionOfUser.Companion.from(tableJoinBirthConditionOfUserModel0);
            TableJoinUniversityConditionOfUserModel tableJoinUniversityConditionOfUserModel0 = tableJoinConditionOfUserModel0.getUniversityCondition();
            if(tableJoinUniversityConditionOfUserModel0 != null) {
                tableJoinUniversityConditionOfUser0 = TableJoinUniversityConditionOfUser.Companion.from(tableJoinUniversityConditionOfUserModel0);
            }
            return new TableJoinConditionOfUser(tableJoinGenderConditionOfUser0, tableJoinBirthConditionOfUser0, tableJoinUniversityConditionOfUser0);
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

        public final TableJoinConditionOfUser createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            Object object0 = null;
            Object object1 = parcel0.readInt() == 0 ? null : TableJoinGenderConditionOfUser.CREATOR.createFromParcel(parcel0);
            Object object2 = parcel0.readInt() == 0 ? null : TableJoinBirthConditionOfUser.CREATOR.createFromParcel(parcel0);
            if(parcel0.readInt() != 0) {
                object0 = TableJoinUniversityConditionOfUser.CREATOR.createFromParcel(parcel0);
            }
            return new TableJoinConditionOfUser(((TableJoinGenderConditionOfUser)object1), ((TableJoinBirthConditionOfUser)object2), ((TableJoinUniversityConditionOfUser)object0));
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }

        public final TableJoinConditionOfUser[] newArray(int v) {
            return new TableJoinConditionOfUser[v];
        }
    }

    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    public static final Companion Companion;
    private final TableJoinBirthConditionOfUser birthYearCondition;
    private final TableJoinGenderConditionOfUser genderCondition;
    private final TableJoinUniversityConditionOfUser universityCondition;

    static {
        TableJoinConditionOfUser.Companion = new Companion(null);
        TableJoinConditionOfUser.CREATOR = new Creator();
    }

    public TableJoinConditionOfUser(TableJoinGenderConditionOfUser tableJoinGenderConditionOfUser0, TableJoinBirthConditionOfUser tableJoinBirthConditionOfUser0, TableJoinUniversityConditionOfUser tableJoinUniversityConditionOfUser0) {
        super();
        this.genderCondition = tableJoinGenderConditionOfUser0;
        this.birthYearCondition = tableJoinBirthConditionOfUser0;
        this.universityCondition = tableJoinUniversityConditionOfUser0;
    }

    public final TableJoinGenderConditionOfUser component1() {
        return this.genderCondition;
    }

    public final TableJoinBirthConditionOfUser component2() {
        return this.birthYearCondition;
    }

    public final TableJoinUniversityConditionOfUser component3() {
        return this.universityCondition;
    }

    public final TableJoinConditionOfUser copy(TableJoinGenderConditionOfUser tableJoinGenderConditionOfUser0, TableJoinBirthConditionOfUser tableJoinBirthConditionOfUser0, TableJoinUniversityConditionOfUser tableJoinUniversityConditionOfUser0) {
        return new TableJoinConditionOfUser(tableJoinGenderConditionOfUser0, tableJoinBirthConditionOfUser0, tableJoinUniversityConditionOfUser0);
    }

    public static TableJoinConditionOfUser copy$default(TableJoinConditionOfUser tableJoinConditionOfUser0, TableJoinGenderConditionOfUser tableJoinGenderConditionOfUser0, TableJoinBirthConditionOfUser tableJoinBirthConditionOfUser0, TableJoinUniversityConditionOfUser tableJoinUniversityConditionOfUser0, int v, Object object0) {
        if((v & 1) != 0) {
            tableJoinGenderConditionOfUser0 = tableJoinConditionOfUser0.genderCondition;
        }
        if((v & 2) != 0) {
            tableJoinBirthConditionOfUser0 = tableJoinConditionOfUser0.birthYearCondition;
        }
        if((v & 4) != 0) {
            tableJoinUniversityConditionOfUser0 = tableJoinConditionOfUser0.universityCondition;
        }
        return tableJoinConditionOfUser0.copy(tableJoinGenderConditionOfUser0, tableJoinBirthConditionOfUser0, tableJoinUniversityConditionOfUser0);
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
        if(!(object0 instanceof TableJoinConditionOfUser)) {
            return false;
        }
        if(!A.areEqual(this.genderCondition, ((TableJoinConditionOfUser)object0).genderCondition)) {
            return false;
        }
        return A.areEqual(this.birthYearCondition, ((TableJoinConditionOfUser)object0).birthYearCondition) ? A.areEqual(this.universityCondition, ((TableJoinConditionOfUser)object0).universityCondition) : false;
    }

    public final TableJoinBirthConditionOfUser getBirthYearCondition() {
        return this.birthYearCondition;
    }

    public final TableJoinGenderConditionOfUser getGenderCondition() {
        return this.genderCondition;
    }

    public final TableJoinUniversityConditionOfUser getUniversityCondition() {
        return this.universityCondition;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.genderCondition == null ? 0 : this.genderCondition.hashCode();
        int v2 = this.birthYearCondition == null ? 0 : this.birthYearCondition.hashCode();
        TableJoinUniversityConditionOfUser tableJoinUniversityConditionOfUser0 = this.universityCondition;
        if(tableJoinUniversityConditionOfUser0 != null) {
            v = tableJoinUniversityConditionOfUser0.hashCode();
        }
        return (v1 * 0x1F + v2) * 0x1F + v;
    }

    // 去混淆评级： 中等(50)
    public final boolean isGenderBirthdayCertified() {
        return this.genderCondition == null && this.birthYearCondition == null || this.genderCondition != null && this.genderCondition.isCertified() || this.birthYearCondition != null && this.birthYearCondition.isCertified();
    }

    public final boolean isGenderBirthdayMatchedAndUniversityNotCertified() {
        if(this.genderCondition != null && !this.genderCondition.isMatched()) {
            return false;
        }
        return this.birthYearCondition == null || this.birthYearCondition.isMatched() ? this.universityCondition != null && !this.universityCondition.isCertified() : false;
    }

    public final boolean isUniversityCertified() {
        return this.universityCondition == null ? true : this.universityCondition.isCertified();
    }

    @Override
    public String toString() {
        return "TableJoinConditionOfUser(genderCondition=" + this.genderCondition + ", birthYearCondition=" + this.birthYearCondition + ", universityCondition=" + this.universityCondition + ")";
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        TableJoinGenderConditionOfUser tableJoinGenderConditionOfUser0 = this.genderCondition;
        if(tableJoinGenderConditionOfUser0 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            tableJoinGenderConditionOfUser0.writeToParcel(parcel0, v);
        }
        TableJoinBirthConditionOfUser tableJoinBirthConditionOfUser0 = this.birthYearCondition;
        if(tableJoinBirthConditionOfUser0 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            tableJoinBirthConditionOfUser0.writeToParcel(parcel0, v);
        }
        TableJoinUniversityConditionOfUser tableJoinUniversityConditionOfUser0 = this.universityCondition;
        if(tableJoinUniversityConditionOfUser0 == null) {
            parcel0.writeInt(0);
            return;
        }
        parcel0.writeInt(1);
        tableJoinUniversityConditionOfUser0.writeToParcel(parcel0, v);
    }
}

