package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t¢\u0006\u0004\b\n\u0010\u000BJ\t\u0010\u0014\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001A\u00020\tHÆ\u0003J1\u0010\u0018\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001A\u00020\u001A2\b\u0010\u001B\u001A\u0004\u0018\u00010\u001CHÖ\u0003J\t\u0010\u001D\u001A\u00020\u001EHÖ\u0001J\t\u0010\u001F\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/JoinUniversityModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "identifier", "", "universityName", "", "educationalLevel", "Lnet/daum/android/cafe/v5/domain/model/EducationalLevelModel;", "credentialCategory", "Lnet/daum/android/cafe/v5/domain/model/CredentialCategoryConditionTypeModel;", "<init>", "(JLjava/lang/String;Lnet/daum/android/cafe/v5/domain/model/EducationalLevelModel;Lnet/daum/android/cafe/v5/domain/model/CredentialCategoryConditionTypeModel;)V", "getIdentifier", "()J", "getUniversityName", "()Ljava/lang/String;", "getEducationalLevel", "()Lnet/daum/android/cafe/v5/domain/model/EducationalLevelModel;", "getCredentialCategory", "()Lnet/daum/android/cafe/v5/domain/model/CredentialCategoryConditionTypeModel;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class JoinUniversityModel implements a {
    public static final int $stable;
    private final CredentialCategoryConditionTypeModel credentialCategory;
    private final EducationalLevelModel educationalLevel;
    private final long identifier;
    private final String universityName;

    public JoinUniversityModel(long v, String s, EducationalLevelModel educationalLevelModel0, CredentialCategoryConditionTypeModel credentialCategoryConditionTypeModel0) {
        A.checkNotNullParameter(s, "universityName");
        A.checkNotNullParameter(educationalLevelModel0, "educationalLevel");
        A.checkNotNullParameter(credentialCategoryConditionTypeModel0, "credentialCategory");
        super();
        this.identifier = v;
        this.universityName = s;
        this.educationalLevel = educationalLevelModel0;
        this.credentialCategory = credentialCategoryConditionTypeModel0;
    }

    public final long component1() {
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

    public final JoinUniversityModel copy(long v, String s, EducationalLevelModel educationalLevelModel0, CredentialCategoryConditionTypeModel credentialCategoryConditionTypeModel0) {
        A.checkNotNullParameter(s, "universityName");
        A.checkNotNullParameter(educationalLevelModel0, "educationalLevel");
        A.checkNotNullParameter(credentialCategoryConditionTypeModel0, "credentialCategory");
        return new JoinUniversityModel(v, s, educationalLevelModel0, credentialCategoryConditionTypeModel0);
    }

    public static JoinUniversityModel copy$default(JoinUniversityModel joinUniversityModel0, long v, String s, EducationalLevelModel educationalLevelModel0, CredentialCategoryConditionTypeModel credentialCategoryConditionTypeModel0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = joinUniversityModel0.identifier;
        }
        if((v1 & 2) != 0) {
            s = joinUniversityModel0.universityName;
        }
        if((v1 & 4) != 0) {
            educationalLevelModel0 = joinUniversityModel0.educationalLevel;
        }
        if((v1 & 8) != 0) {
            credentialCategoryConditionTypeModel0 = joinUniversityModel0.credentialCategory;
        }
        return joinUniversityModel0.copy(v, s, educationalLevelModel0, credentialCategoryConditionTypeModel0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof JoinUniversityModel)) {
            return false;
        }
        if(this.identifier != ((JoinUniversityModel)object0).identifier) {
            return false;
        }
        if(!A.areEqual(this.universityName, ((JoinUniversityModel)object0).universityName)) {
            return false;
        }
        return this.educationalLevel == ((JoinUniversityModel)object0).educationalLevel ? this.credentialCategory == ((JoinUniversityModel)object0).credentialCategory : false;
    }

    public final CredentialCategoryConditionTypeModel getCredentialCategory() {
        return this.credentialCategory;
    }

    public final EducationalLevelModel getEducationalLevel() {
        return this.educationalLevel;
    }

    public final long getIdentifier() {
        return this.identifier;
    }

    public final String getUniversityName() {
        return this.universityName;
    }

    @Override
    public int hashCode() {
        return this.credentialCategory.hashCode() + (this.educationalLevel.hashCode() + j0.e(Long.hashCode(this.identifier) * 0x1F, 0x1F, this.universityName)) * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("JoinUniversityModel(identifier=", this.identifier, ", universityName=", this.universityName);
        stringBuilder0.append(", educationalLevel=");
        stringBuilder0.append(this.educationalLevel);
        stringBuilder0.append(", credentialCategory=");
        stringBuilder0.append(this.credentialCategory);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

