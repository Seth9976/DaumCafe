package net.daum.android.cafe.v5.domain.model.request;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.b;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0007HÆ\u0003J\'\u0010\u0013\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001A\u00020\u00152\b\u0010\u0016\u001A\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001A\u00020\u0019HÖ\u0001J\t\u0010\u001A\u001A\u00020\u001BHÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000F¨\u0006\u001C"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/request/UniversityConditionRequestModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseRequestModel;", "identifier", "", "educationalLevel", "Lnet/daum/android/cafe/v5/domain/model/request/EducationalLevelRequestModel;", "credentialCategory", "Lnet/daum/android/cafe/v5/domain/model/request/CredentialCategoryRequestModel;", "<init>", "(JLnet/daum/android/cafe/v5/domain/model/request/EducationalLevelRequestModel;Lnet/daum/android/cafe/v5/domain/model/request/CredentialCategoryRequestModel;)V", "getIdentifier", "()J", "getEducationalLevel", "()Lnet/daum/android/cafe/v5/domain/model/request/EducationalLevelRequestModel;", "getCredentialCategory", "()Lnet/daum/android/cafe/v5/domain/model/request/CredentialCategoryRequestModel;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class UniversityConditionRequestModel implements b {
    public static final int $stable;
    private final CredentialCategoryRequestModel credentialCategory;
    private final EducationalLevelRequestModel educationalLevel;
    private final long identifier;

    public UniversityConditionRequestModel(long v, EducationalLevelRequestModel educationalLevelRequestModel0, CredentialCategoryRequestModel credentialCategoryRequestModel0) {
        A.checkNotNullParameter(educationalLevelRequestModel0, "educationalLevel");
        A.checkNotNullParameter(credentialCategoryRequestModel0, "credentialCategory");
        super();
        this.identifier = v;
        this.educationalLevel = educationalLevelRequestModel0;
        this.credentialCategory = credentialCategoryRequestModel0;
    }

    public final long component1() {
        return this.identifier;
    }

    public final EducationalLevelRequestModel component2() {
        return this.educationalLevel;
    }

    public final CredentialCategoryRequestModel component3() {
        return this.credentialCategory;
    }

    public final UniversityConditionRequestModel copy(long v, EducationalLevelRequestModel educationalLevelRequestModel0, CredentialCategoryRequestModel credentialCategoryRequestModel0) {
        A.checkNotNullParameter(educationalLevelRequestModel0, "educationalLevel");
        A.checkNotNullParameter(credentialCategoryRequestModel0, "credentialCategory");
        return new UniversityConditionRequestModel(v, educationalLevelRequestModel0, credentialCategoryRequestModel0);
    }

    public static UniversityConditionRequestModel copy$default(UniversityConditionRequestModel universityConditionRequestModel0, long v, EducationalLevelRequestModel educationalLevelRequestModel0, CredentialCategoryRequestModel credentialCategoryRequestModel0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = universityConditionRequestModel0.identifier;
        }
        if((v1 & 2) != 0) {
            educationalLevelRequestModel0 = universityConditionRequestModel0.educationalLevel;
        }
        if((v1 & 4) != 0) {
            credentialCategoryRequestModel0 = universityConditionRequestModel0.credentialCategory;
        }
        return universityConditionRequestModel0.copy(v, educationalLevelRequestModel0, credentialCategoryRequestModel0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof UniversityConditionRequestModel)) {
            return false;
        }
        if(this.identifier != ((UniversityConditionRequestModel)object0).identifier) {
            return false;
        }
        return this.educationalLevel == ((UniversityConditionRequestModel)object0).educationalLevel ? this.credentialCategory == ((UniversityConditionRequestModel)object0).credentialCategory : false;
    }

    public final CredentialCategoryRequestModel getCredentialCategory() {
        return this.credentialCategory;
    }

    public final EducationalLevelRequestModel getEducationalLevel() {
        return this.educationalLevel;
    }

    public final long getIdentifier() {
        return this.identifier;
    }

    @Override
    public int hashCode() {
        return this.credentialCategory.hashCode() + (this.educationalLevel.hashCode() + Long.hashCode(this.identifier) * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        return "UniversityConditionRequestModel(identifier=" + this.identifier + ", educationalLevel=" + this.educationalLevel + ", credentialCategory=" + this.credentialCategory + ")";
    }
}

