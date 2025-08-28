package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0005HÆ\u0003J\t\u0010\u000E\u001A\u00020\u0005HÆ\u0003J\'\u0010\u000F\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u0010\u001A\u00020\u00052\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0004\u0010\u000BR\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u000B¨\u0006\u0016"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/TableJoinGenderConditionOfUserModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "gender", "", "isMatched", "", "isCertified", "<init>", "(Ljava/lang/String;ZZ)V", "getGender", "()Ljava/lang/String;", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TableJoinGenderConditionOfUserModel implements a {
    public static final int $stable;
    private final String gender;
    private final boolean isCertified;
    private final boolean isMatched;

    public TableJoinGenderConditionOfUserModel(String s, boolean z, boolean z1) {
        A.checkNotNullParameter(s, "gender");
        super();
        this.gender = s;
        this.isMatched = z;
        this.isCertified = z1;
    }

    public final String component1() {
        return this.gender;
    }

    public final boolean component2() {
        return this.isMatched;
    }

    public final boolean component3() {
        return this.isCertified;
    }

    public final TableJoinGenderConditionOfUserModel copy(String s, boolean z, boolean z1) {
        A.checkNotNullParameter(s, "gender");
        return new TableJoinGenderConditionOfUserModel(s, z, z1);
    }

    public static TableJoinGenderConditionOfUserModel copy$default(TableJoinGenderConditionOfUserModel tableJoinGenderConditionOfUserModel0, String s, boolean z, boolean z1, int v, Object object0) {
        if((v & 1) != 0) {
            s = tableJoinGenderConditionOfUserModel0.gender;
        }
        if((v & 2) != 0) {
            z = tableJoinGenderConditionOfUserModel0.isMatched;
        }
        if((v & 4) != 0) {
            z1 = tableJoinGenderConditionOfUserModel0.isCertified;
        }
        return tableJoinGenderConditionOfUserModel0.copy(s, z, z1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof TableJoinGenderConditionOfUserModel)) {
            return false;
        }
        if(!A.areEqual(this.gender, ((TableJoinGenderConditionOfUserModel)object0).gender)) {
            return false;
        }
        return this.isMatched == ((TableJoinGenderConditionOfUserModel)object0).isMatched ? this.isCertified == ((TableJoinGenderConditionOfUserModel)object0).isCertified : false;
    }

    public final String getGender() {
        return this.gender;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.isCertified) + j0.f(this.gender.hashCode() * 0x1F, 0x1F, this.isMatched);
    }

    public final boolean isCertified() {
        return this.isCertified;
    }

    public final boolean isMatched() {
        return this.isMatched;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("TableJoinGenderConditionOfUserModel(gender=");
        stringBuilder0.append(this.gender);
        stringBuilder0.append(", isMatched=");
        stringBuilder0.append(this.isMatched);
        stringBuilder0.append(", isCertified=");
        return z.l(stringBuilder0, this.isCertified, ")");
    }
}

