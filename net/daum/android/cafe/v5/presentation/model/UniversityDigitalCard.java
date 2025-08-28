package net.daum.android.cafe.v5.presentation.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.time.OffsetDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.UniversityDigitalCardModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u001B\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0001-BG\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0006\u0010\f\u001A\u00020\u000B\u0012\u0006\u0010\r\u001A\u00020\u0005\u0012\u0006\u0010\u000E\u001A\u00020\u000F\u00A2\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001F\u001A\u00020\u0003H\u00C6\u0003J\t\u0010 \u001A\u00020\u0005H\u00C6\u0003J\t\u0010!\u001A\u00020\u0007H\u00C6\u0003J\t\u0010\"\u001A\u00020\tH\u00C6\u0003J\t\u0010#\u001A\u00020\u000BH\u00C6\u0003J\t\u0010$\u001A\u00020\u000BH\u00C6\u0003J\t\u0010%\u001A\u00020\u0005H\u00C6\u0003J\t\u0010&\u001A\u00020\u000FH\u00C6\u0003JY\u0010\'\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\t2\b\b\u0002\u0010\n\u001A\u00020\u000B2\b\b\u0002\u0010\f\u001A\u00020\u000B2\b\b\u0002\u0010\r\u001A\u00020\u00052\b\b\u0002\u0010\u000E\u001A\u00020\u000FH\u00C6\u0001J\u0013\u0010(\u001A\u00020\u000F2\b\u0010)\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003J\t\u0010*\u001A\u00020+H\u00D6\u0001J\t\u0010,\u001A\u00020\u0005H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u001BR\u0011\u0010\f\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001BR\u0011\u0010\r\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u0015R\u0011\u0010\u000E\u001A\u00020\u000F\u00A2\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u001E\u00A8\u0006."}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/UniversityDigitalCard;", "", "id", "", "universityName", "", "educationalLevel", "Lnet/daum/android/cafe/v5/presentation/model/EducationalLevel;", "credentialCategoryType", "Lnet/daum/android/cafe/v5/presentation/model/CredentialCategoryType;", "validFrom", "Ljava/time/OffsetDateTime;", "validUntil", "logoImageUrl", "isValid", "", "<init>", "(JLjava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/EducationalLevel;Lnet/daum/android/cafe/v5/presentation/model/CredentialCategoryType;Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Ljava/lang/String;Z)V", "getId", "()J", "getUniversityName", "()Ljava/lang/String;", "getEducationalLevel", "()Lnet/daum/android/cafe/v5/presentation/model/EducationalLevel;", "getCredentialCategoryType", "()Lnet/daum/android/cafe/v5/presentation/model/CredentialCategoryType;", "getValidFrom", "()Ljava/time/OffsetDateTime;", "getValidUntil", "getLogoImageUrl", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class UniversityDigitalCard {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/UniversityDigitalCard$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/UniversityDigitalCardModel;", "Lnet/daum/android/cafe/v5/presentation/model/UniversityDigitalCard;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((UniversityDigitalCardModel)a0));
        }

        public UniversityDigitalCard from(UniversityDigitalCardModel universityDigitalCardModel0) {
            A.checkNotNullParameter(universityDigitalCardModel0, "model");
            return new UniversityDigitalCard(universityDigitalCardModel0.getIdentifier(), universityDigitalCardModel0.getUniversityName(), EducationalLevel.Companion.from(universityDigitalCardModel0.getEducationalLevel()), CredentialCategoryType.Companion.from(universityDigitalCardModel0.getCredentialCategoryType()), universityDigitalCardModel0.getValidFrom(), universityDigitalCardModel0.getValidUntil(), universityDigitalCardModel0.getLogoImageUrl(), universityDigitalCardModel0.isValid());
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final CredentialCategoryType credentialCategoryType;
    private final EducationalLevel educationalLevel;
    private final long id;
    private final boolean isValid;
    private final String logoImageUrl;
    private final String universityName;
    private final OffsetDateTime validFrom;
    private final OffsetDateTime validUntil;

    static {
        UniversityDigitalCard.Companion = new Companion(null);
        UniversityDigitalCard.$stable = 8;
    }

    public UniversityDigitalCard(long v, String s, EducationalLevel educationalLevel0, CredentialCategoryType credentialCategoryType0, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, String s1, boolean z) {
        A.checkNotNullParameter(s, "universityName");
        A.checkNotNullParameter(educationalLevel0, "educationalLevel");
        A.checkNotNullParameter(credentialCategoryType0, "credentialCategoryType");
        A.checkNotNullParameter(offsetDateTime0, "validFrom");
        A.checkNotNullParameter(offsetDateTime1, "validUntil");
        A.checkNotNullParameter(s1, "logoImageUrl");
        super();
        this.id = v;
        this.universityName = s;
        this.educationalLevel = educationalLevel0;
        this.credentialCategoryType = credentialCategoryType0;
        this.validFrom = offsetDateTime0;
        this.validUntil = offsetDateTime1;
        this.logoImageUrl = s1;
        this.isValid = z;
    }

    public final long component1() {
        return this.id;
    }

    public final String component2() {
        return this.universityName;
    }

    public final EducationalLevel component3() {
        return this.educationalLevel;
    }

    public final CredentialCategoryType component4() {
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

    public final UniversityDigitalCard copy(long v, String s, EducationalLevel educationalLevel0, CredentialCategoryType credentialCategoryType0, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, String s1, boolean z) {
        A.checkNotNullParameter(s, "universityName");
        A.checkNotNullParameter(educationalLevel0, "educationalLevel");
        A.checkNotNullParameter(credentialCategoryType0, "credentialCategoryType");
        A.checkNotNullParameter(offsetDateTime0, "validFrom");
        A.checkNotNullParameter(offsetDateTime1, "validUntil");
        A.checkNotNullParameter(s1, "logoImageUrl");
        return new UniversityDigitalCard(v, s, educationalLevel0, credentialCategoryType0, offsetDateTime0, offsetDateTime1, s1, z);
    }

    public static UniversityDigitalCard copy$default(UniversityDigitalCard universityDigitalCard0, long v, String s, EducationalLevel educationalLevel0, CredentialCategoryType credentialCategoryType0, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, String s1, boolean z, int v1, Object object0) {
        long v2 = (v1 & 1) == 0 ? v : universityDigitalCard0.id;
        String s2 = (v1 & 2) == 0 ? s : universityDigitalCard0.universityName;
        EducationalLevel educationalLevel1 = (v1 & 4) == 0 ? educationalLevel0 : universityDigitalCard0.educationalLevel;
        CredentialCategoryType credentialCategoryType1 = (v1 & 8) == 0 ? credentialCategoryType0 : universityDigitalCard0.credentialCategoryType;
        OffsetDateTime offsetDateTime2 = (v1 & 16) == 0 ? offsetDateTime0 : universityDigitalCard0.validFrom;
        OffsetDateTime offsetDateTime3 = (v1 & 0x20) == 0 ? offsetDateTime1 : universityDigitalCard0.validUntil;
        String s3 = (v1 & 0x40) == 0 ? s1 : universityDigitalCard0.logoImageUrl;
        return (v1 & 0x80) == 0 ? universityDigitalCard0.copy(v2, s2, educationalLevel1, credentialCategoryType1, offsetDateTime2, offsetDateTime3, s3, z) : universityDigitalCard0.copy(v2, s2, educationalLevel1, credentialCategoryType1, offsetDateTime2, offsetDateTime3, s3, universityDigitalCard0.isValid);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof UniversityDigitalCard)) {
            return false;
        }
        if(this.id != ((UniversityDigitalCard)object0).id) {
            return false;
        }
        if(!A.areEqual(this.universityName, ((UniversityDigitalCard)object0).universityName)) {
            return false;
        }
        if(this.educationalLevel != ((UniversityDigitalCard)object0).educationalLevel) {
            return false;
        }
        if(this.credentialCategoryType != ((UniversityDigitalCard)object0).credentialCategoryType) {
            return false;
        }
        if(!A.areEqual(this.validFrom, ((UniversityDigitalCard)object0).validFrom)) {
            return false;
        }
        if(!A.areEqual(this.validUntil, ((UniversityDigitalCard)object0).validUntil)) {
            return false;
        }
        return A.areEqual(this.logoImageUrl, ((UniversityDigitalCard)object0).logoImageUrl) ? this.isValid == ((UniversityDigitalCard)object0).isValid : false;
    }

    public final CredentialCategoryType getCredentialCategoryType() {
        return this.credentialCategoryType;
    }

    public final EducationalLevel getEducationalLevel() {
        return this.educationalLevel;
    }

    public final long getId() {
        return this.id;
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
        return Boolean.hashCode(this.isValid) + j0.e(z.c(this.validUntil, z.c(this.validFrom, (this.credentialCategoryType.hashCode() + (this.educationalLevel.hashCode() + j0.e(Long.hashCode(this.id) * 0x1F, 0x1F, this.universityName)) * 0x1F) * 0x1F, 0x1F), 0x1F), 0x1F, this.logoImageUrl);
    }

    public final boolean isValid() {
        return this.isValid;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("UniversityDigitalCard(id=", this.id, ", universityName=", this.universityName);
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

