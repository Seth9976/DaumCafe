package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.time.OffsetDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u001A\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0006\u0010\f\u001A\u00020\u000B\u0012\u0006\u0010\r\u001A\u00020\u0005\u0012\u0006\u0010\u000E\u001A\u00020\u000F\u00A2\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001F\u001A\u00020\u0003H\u00C6\u0003J\t\u0010 \u001A\u00020\u0005H\u00C6\u0003J\t\u0010!\u001A\u00020\u0007H\u00C6\u0003J\t\u0010\"\u001A\u00020\tH\u00C6\u0003J\t\u0010#\u001A\u00020\u000BH\u00C6\u0003J\t\u0010$\u001A\u00020\u000BH\u00C6\u0003J\t\u0010%\u001A\u00020\u0005H\u00C6\u0003J\t\u0010&\u001A\u00020\u000FH\u00C6\u0003JY\u0010\'\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\t2\b\b\u0002\u0010\n\u001A\u00020\u000B2\b\b\u0002\u0010\f\u001A\u00020\u000B2\b\b\u0002\u0010\r\u001A\u00020\u00052\b\b\u0002\u0010\u000E\u001A\u00020\u000FH\u00C6\u0001J\u0013\u0010(\u001A\u00020\u000F2\b\u0010)\u001A\u0004\u0018\u00010*H\u00D6\u0003J\t\u0010+\u001A\u00020,H\u00D6\u0001J\t\u0010-\u001A\u00020\u0005H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u001BR\u0011\u0010\f\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001BR\u0011\u0010\r\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u0015R\u0011\u0010\u000E\u001A\u00020\u000F\u00A2\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u001E\u00A8\u0006."}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/UniversityDigitalCardModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "identifier", "", "universityName", "", "educationalLevel", "Lnet/daum/android/cafe/v5/domain/model/EducationalLevelModel;", "credentialCategoryType", "Lnet/daum/android/cafe/v5/domain/model/CredentialCategoryTypeModel;", "validFrom", "Ljava/time/OffsetDateTime;", "validUntil", "logoImageUrl", "isValid", "", "<init>", "(JLjava/lang/String;Lnet/daum/android/cafe/v5/domain/model/EducationalLevelModel;Lnet/daum/android/cafe/v5/domain/model/CredentialCategoryTypeModel;Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Ljava/lang/String;Z)V", "getIdentifier", "()J", "getUniversityName", "()Ljava/lang/String;", "getEducationalLevel", "()Lnet/daum/android/cafe/v5/domain/model/EducationalLevelModel;", "getCredentialCategoryType", "()Lnet/daum/android/cafe/v5/domain/model/CredentialCategoryTypeModel;", "getValidFrom", "()Ljava/time/OffsetDateTime;", "getValidUntil", "getLogoImageUrl", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class UniversityDigitalCardModel implements a {
    public static final int $stable = 8;
    private final CredentialCategoryTypeModel credentialCategoryType;
    private final EducationalLevelModel educationalLevel;
    private final long identifier;
    private final boolean isValid;
    private final String logoImageUrl;
    private final String universityName;
    private final OffsetDateTime validFrom;
    private final OffsetDateTime validUntil;

    public UniversityDigitalCardModel(long v, String s, EducationalLevelModel educationalLevelModel0, CredentialCategoryTypeModel credentialCategoryTypeModel0, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, String s1, boolean z) {
        A.checkNotNullParameter(s, "universityName");
        A.checkNotNullParameter(educationalLevelModel0, "educationalLevel");
        A.checkNotNullParameter(credentialCategoryTypeModel0, "credentialCategoryType");
        A.checkNotNullParameter(offsetDateTime0, "validFrom");
        A.checkNotNullParameter(offsetDateTime1, "validUntil");
        A.checkNotNullParameter(s1, "logoImageUrl");
        super();
        this.identifier = v;
        this.universityName = s;
        this.educationalLevel = educationalLevelModel0;
        this.credentialCategoryType = credentialCategoryTypeModel0;
        this.validFrom = offsetDateTime0;
        this.validUntil = offsetDateTime1;
        this.logoImageUrl = s1;
        this.isValid = z;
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

    public final CredentialCategoryTypeModel component4() {
        return this.credentialCategoryType;
    }

    public final OffsetDateTime component5() {
        return this.validFrom;
    }

    public final OffsetDateTime component6() {
        return this.validUntil;
    }

    public final String component7() {
        return this.logoImageUrl;
    }

    public final boolean component8() {
        return this.isValid;
    }

    public final UniversityDigitalCardModel copy(long v, String s, EducationalLevelModel educationalLevelModel0, CredentialCategoryTypeModel credentialCategoryTypeModel0, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, String s1, boolean z) {
        A.checkNotNullParameter(s, "universityName");
        A.checkNotNullParameter(educationalLevelModel0, "educationalLevel");
        A.checkNotNullParameter(credentialCategoryTypeModel0, "credentialCategoryType");
        A.checkNotNullParameter(offsetDateTime0, "validFrom");
        A.checkNotNullParameter(offsetDateTime1, "validUntil");
        A.checkNotNullParameter(s1, "logoImageUrl");
        return new UniversityDigitalCardModel(v, s, educationalLevelModel0, credentialCategoryTypeModel0, offsetDateTime0, offsetDateTime1, s1, z);
    }

    public static UniversityDigitalCardModel copy$default(UniversityDigitalCardModel universityDigitalCardModel0, long v, String s, EducationalLevelModel educationalLevelModel0, CredentialCategoryTypeModel credentialCategoryTypeModel0, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, String s1, boolean z, int v1, Object object0) {
        long v2 = (v1 & 1) == 0 ? v : universityDigitalCardModel0.identifier;
        String s2 = (v1 & 2) == 0 ? s : universityDigitalCardModel0.universityName;
        EducationalLevelModel educationalLevelModel1 = (v1 & 4) == 0 ? educationalLevelModel0 : universityDigitalCardModel0.educationalLevel;
        CredentialCategoryTypeModel credentialCategoryTypeModel1 = (v1 & 8) == 0 ? credentialCategoryTypeModel0 : universityDigitalCardModel0.credentialCategoryType;
        OffsetDateTime offsetDateTime2 = (v1 & 16) == 0 ? offsetDateTime0 : universityDigitalCardModel0.validFrom;
        OffsetDateTime offsetDateTime3 = (v1 & 0x20) == 0 ? offsetDateTime1 : universityDigitalCardModel0.validUntil;
        String s3 = (v1 & 0x40) == 0 ? s1 : universityDigitalCardModel0.logoImageUrl;
        return (v1 & 0x80) == 0 ? universityDigitalCardModel0.copy(v2, s2, educationalLevelModel1, credentialCategoryTypeModel1, offsetDateTime2, offsetDateTime3, s3, z) : universityDigitalCardModel0.copy(v2, s2, educationalLevelModel1, credentialCategoryTypeModel1, offsetDateTime2, offsetDateTime3, s3, universityDigitalCardModel0.isValid);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof UniversityDigitalCardModel)) {
            return false;
        }
        if(this.identifier != ((UniversityDigitalCardModel)object0).identifier) {
            return false;
        }
        if(!A.areEqual(this.universityName, ((UniversityDigitalCardModel)object0).universityName)) {
            return false;
        }
        if(this.educationalLevel != ((UniversityDigitalCardModel)object0).educationalLevel) {
            return false;
        }
        if(this.credentialCategoryType != ((UniversityDigitalCardModel)object0).credentialCategoryType) {
            return false;
        }
        if(!A.areEqual(this.validFrom, ((UniversityDigitalCardModel)object0).validFrom)) {
            return false;
        }
        if(!A.areEqual(this.validUntil, ((UniversityDigitalCardModel)object0).validUntil)) {
            return false;
        }
        return A.areEqual(this.logoImageUrl, ((UniversityDigitalCardModel)object0).logoImageUrl) ? this.isValid == ((UniversityDigitalCardModel)object0).isValid : false;
    }

    public final CredentialCategoryTypeModel getCredentialCategoryType() {
        return this.credentialCategoryType;
    }

    public final EducationalLevelModel getEducationalLevel() {
        return this.educationalLevel;
    }

    public final long getIdentifier() {
        return this.identifier;
    }

    public final String getLogoImageUrl() {
        return this.logoImageUrl;
    }

    public final String getUniversityName() {
        return this.universityName;
    }

    public final OffsetDateTime getValidFrom() {
        return this.validFrom;
    }

    public final OffsetDateTime getValidUntil() {
        return this.validUntil;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.isValid) + j0.e(z.c(this.validUntil, z.c(this.validFrom, (this.credentialCategoryType.hashCode() + (this.educationalLevel.hashCode() + j0.e(Long.hashCode(this.identifier) * 0x1F, 0x1F, this.universityName)) * 0x1F) * 0x1F, 0x1F), 0x1F), 0x1F, this.logoImageUrl);
    }

    public final boolean isValid() {
        return this.isValid;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("UniversityDigitalCardModel(identifier=", this.identifier, ", universityName=", this.universityName);
        stringBuilder0.append(", educationalLevel=");
        stringBuilder0.append(this.educationalLevel);
        stringBuilder0.append(", credentialCategoryType=");
        stringBuilder0.append(this.credentialCategoryType);
        stringBuilder0.append(", validFrom=");
        stringBuilder0.append(this.validFrom);
        stringBuilder0.append(", validUntil=");
        stringBuilder0.append(this.validUntil);
        stringBuilder0.append(", logoImageUrl=");
        stringBuilder0.append(this.logoImageUrl);
        stringBuilder0.append(", isValid=");
        stringBuilder0.append(this.isValid);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

