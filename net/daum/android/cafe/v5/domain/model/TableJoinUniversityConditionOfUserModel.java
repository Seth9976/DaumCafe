package net.daum.android.cafe.v5.domain.model;

import B.e;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0006\u0010\f\u001A\u00020\u000B¢\u0006\u0004\b\r\u0010\u000EJ\t\u0010\u0018\u001A\u00020\u0003HÆ\u0003J\u000B\u0010\u0019\u001A\u0004\u0018\u00010\u0005HÆ\u0003J\u000B\u0010\u001A\u001A\u0004\u0018\u00010\u0007HÆ\u0003J\u000B\u0010\u001B\u001A\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\u001C\u001A\u00020\u000BHÆ\u0003J\t\u0010\u001D\u001A\u00020\u000BHÆ\u0003JK\u0010\u001E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001A\u00020\u000B2\b\b\u0002\u0010\f\u001A\u00020\u000BHÆ\u0001J\u0013\u0010\u001F\u001A\u00020\u000B2\b\u0010 \u001A\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001A\u00020\u0003HÖ\u0001J\t\u0010#\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001A\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001A\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001A\u00020\u000B¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u0017R\u0011\u0010\f\u001A\u00020\u000B¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\u0017¨\u0006$"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/TableJoinUniversityConditionOfUserModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "identifier", "", "universityName", "", "educationalLevel", "Lnet/daum/android/cafe/v5/domain/model/EducationalLevelModel;", "credentialCategory", "Lnet/daum/android/cafe/v5/domain/model/CredentialCategoryConditionTypeModel;", "isMatched", "", "isCertified", "<init>", "(ILjava/lang/String;Lnet/daum/android/cafe/v5/domain/model/EducationalLevelModel;Lnet/daum/android/cafe/v5/domain/model/CredentialCategoryConditionTypeModel;ZZ)V", "getIdentifier", "()I", "getUniversityName", "()Ljava/lang/String;", "getEducationalLevel", "()Lnet/daum/android/cafe/v5/domain/model/EducationalLevelModel;", "getCredentialCategory", "()Lnet/daum/android/cafe/v5/domain/model/CredentialCategoryConditionTypeModel;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TableJoinUniversityConditionOfUserModel implements a {
    public static final int $stable;
    private final CredentialCategoryConditionTypeModel credentialCategory;
    private final EducationalLevelModel educationalLevel;
    private final int identifier;
    private final boolean isCertified;
    private final boolean isMatched;
    private final String universityName;

    public TableJoinUniversityConditionOfUserModel(int v, String s, EducationalLevelModel educationalLevelModel0, CredentialCategoryConditionTypeModel credentialCategoryConditionTypeModel0, boolean z, boolean z1) {
        super();
        this.identifier = v;
        this.universityName = s;
        this.educationalLevel = educationalLevelModel0;
        this.credentialCategory = credentialCategoryConditionTypeModel0;
        this.isMatched = z;
        this.isCertified = z1;
    }

    public final int component1() {
        return this.identifier;
    }

    public final String component2() {
        return this.universityName;
    }

    public final EducationalLevelModel component3() {
        return this.educationalLevel;
    }

    public final CredentialCategoryConditionTypeModel component4() {
        return this.credentialCategory;
    }

    public final boolean component5() {
        return this.isMatched;
    }

    public final boolean component6() {
        return this.isCertified;
    }

    public final TableJoinUniversityConditionOfUserModel copy(int v, String s, EducationalLevelModel educationalLevelModel0, CredentialCategoryConditionTypeModel credentialCategoryConditionTypeModel0, boolean z, boolean z1) {
        return new TableJoinUniversityConditionOfUserModel(v, s, educationalLevelModel0, credentialCategoryConditionTypeModel0, z, z1);
    }

    public static TableJoinUniversityConditionOfUserModel copy$default(TableJoinUniversityConditionOfUserModel tableJoinUniversityConditionOfUserModel0, int v, String s, EducationalLevelModel educationalLevelModel0, CredentialCategoryConditionTypeModel credentialCategoryConditionTypeModel0, boolean z, boolean z1, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = tableJoinUniversityConditionOfUserModel0.identifier;
        }
        if((v1 & 2) != 0) {
            s = tableJoinUniversityConditionOfUserModel0.universityName;
        }
        if((v1 & 4) != 0) {
            educationalLevelModel0 = tableJoinUniversityConditionOfUserModel0.educationalLevel;
        }
        if((v1 & 8) != 0) {
            credentialCategoryConditionTypeModel0 = tableJoinUniversityConditionOfUserModel0.credentialCategory;
        }
        if((v1 & 16) != 0) {
            z = tableJoinUniversityConditionOfUserModel0.isMatched;
        }
        if((v1 & 0x20) != 0) {
            z1 = tableJoinUniversityConditionOfUserModel0.isCertified;
        }
        return tableJoinUniversityConditionOfUserModel0.copy(v, s, educationalLevelModel0, credentialCategoryConditionTypeModel0, z, z1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof TableJoinUniversityConditionOfUserModel)) {
            return false;
        }
        if(this.identifier != ((TableJoinUniversityConditionOfUserModel)object0).identifier) {
            return false;
        }
        if(!A.areEqual(this.universityName, ((TableJoinUniversityConditionOfUserModel)object0).universityName)) {
            return false;
        }
        if(this.educationalLevel != ((TableJoinUniversityConditionOfUserModel)object0).educationalLevel) {
            return false;
        }
        if(this.credentialCategory != ((TableJoinUniversityConditionOfUserModel)object0).credentialCategory) {
            return false;
        }
        return this.isMatched == ((TableJoinUniversityConditionOfUserModel)object0).isMatched ? this.isCertified == ((TableJoinUniversityConditionOfUserModel)object0).isCertified : false;
    }

    public final CredentialCategoryConditionTypeModel getCredentialCategory() {
        return this.credentialCategory;
    }

    public final EducationalLevelModel getEducationalLevel() {
        return this.educationalLevel;
    }

    public final int getIdentifier() {
        return this.identifier;
    }

    public final String getUniversityName() {
        return this.universityName;
    }

    @Override
    public int hashCode() {
        int v = this.identifier;
        int v1 = 0;
        int v2 = this.universityName == null ? 0 : this.universityName.hashCode();
        int v3 = this.educationalLevel == null ? 0 : this.educationalLevel.hashCode();
        CredentialCategoryConditionTypeModel credentialCategoryConditionTypeModel0 = this.credentialCategory;
        if(credentialCategoryConditionTypeModel0 != null) {
            v1 = credentialCategoryConditionTypeModel0.hashCode();
        }
        return Boolean.hashCode(this.isCertified) + j0.f((((v * 0x1F + v2) * 0x1F + v3) * 0x1F + v1) * 0x1F, 0x1F, this.isMatched);
    }

    public final boolean isCertified() {
        return this.isCertified;
    }

    public final boolean isMatched() {
        return this.isMatched;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = e.w("TableJoinUniversityConditionOfUserModel(identifier=", this.identifier, ", universityName=", this.universityName, ", educationalLevel=");
        stringBuilder0.append(this.educationalLevel);
        stringBuilder0.append(", credentialCategory=");
        stringBuilder0.append(this.credentialCategory);
        stringBuilder0.append(", isMatched=");
        stringBuilder0.append(this.isMatched);
        stringBuilder0.append(", isCertified=");
        stringBuilder0.append(this.isCertified);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

