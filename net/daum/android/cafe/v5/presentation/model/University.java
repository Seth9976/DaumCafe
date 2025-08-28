package net.daum.android.cafe.v5.presentation.model;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.JoinUniversityModel;
import net.daum.android.cafe.v5.domain.model.request.CredentialCategoryRequestModel;
import net.daum.android.cafe.v5.domain.model.request.EducationalLevelRequestModel;
import net.daum.android.cafe.v5.domain.model.request.UniversityConditionRequestModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 72\u00020\u0001:\u00017B7\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u000E\b\u0002\u0010\n\u001A\b\u0012\u0004\u0012\u00020\t0\u000B\u00A2\u0006\u0004\b\f\u0010\rJ\u000E\u0010\u001C\u001A\u00020\u00052\u0006\u0010\u001D\u001A\u00020\u001EJ\u000E\u0010\u001F\u001A\u00020\u00052\u0006\u0010\u001D\u001A\u00020\u001EJ\u0006\u0010 \u001A\u00020!J\u000E\u0010\"\u001A\u00020#2\u0006\u0010$\u001A\u00020\u0000J\t\u0010%\u001A\u00020\u0003H\u00C6\u0003J\t\u0010&\u001A\u00020\u0005H\u00C6\u0003J\t\u0010\'\u001A\u00020\u0007H\u00C2\u0003J\t\u0010(\u001A\u00020\tH\u00C2\u0003J\u000F\u0010)\u001A\b\u0012\u0004\u0012\u00020\t0\u000BH\u00C2\u0003JA\u0010*\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\t2\u000E\b\u0002\u0010\n\u001A\b\u0012\u0004\u0012\u00020\t0\u000BH\u00C6\u0001J\u0006\u0010+\u001A\u00020,J\u0013\u0010-\u001A\u00020#2\b\u0010.\u001A\u0004\u0018\u00010/H\u00D6\u0003J\t\u00100\u001A\u00020,H\u00D6\u0001J\t\u00101\u001A\u00020\u0005H\u00D6\u0001J\u0016\u00102\u001A\u0002032\u0006\u00104\u001A\u0002052\u0006\u00106\u001A\u00020,R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\tX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0014\u0010\n\u001A\b\u0012\u0004\u0012\u00020\t0\u000BX\u0082\u0004\u00A2\u0006\u0002\n\u0000R$\u0010\u0013\u001A\u00020\t2\u0006\u0010\u0012\u001A\u00020\t8F@FX\u0086\u000E\u00A2\u0006\f\u001A\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0018\u001A\b\u0012\u0004\u0012\u00020\t0\u00198F\u00A2\u0006\u0006\u001A\u0004\b\u001A\u0010\u001B\u00A8\u00068"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/University;", "Landroid/os/Parcelable;", "id", "", "name", "", "educationalLevel", "Lnet/daum/android/cafe/v5/presentation/model/EducationalLevel;", "credentialCategory", "Lnet/daum/android/cafe/v5/presentation/model/CredentialCategoryConditionType;", "enterConditionHolder", "Lnet/daum/android/cafe/v5/presentation/model/EnumHolder;", "<init>", "(JLjava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/EducationalLevel;Lnet/daum/android/cafe/v5/presentation/model/CredentialCategoryConditionType;Lnet/daum/android/cafe/v5/presentation/model/EnumHolder;)V", "getId", "()J", "getName", "()Ljava/lang/String;", "value", "enterCondition", "getEnterCondition", "()Lnet/daum/android/cafe/v5/presentation/model/CredentialCategoryConditionType;", "setEnterCondition", "(Lnet/daum/android/cafe/v5/presentation/model/CredentialCategoryConditionType;)V", "enterConditionList", "", "getEnterConditionList", "()Ljava/util/List;", "toUniversityString", "context", "Landroid/content/Context;", "toEnterConditionString", "toRequestModel", "Lnet/daum/android/cafe/v5/domain/model/request/UniversityConditionRequestModel;", "equal", "", "university", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class University implements Parcelable {
    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016J\u000E\u0010\u0006\u001A\u00020\u00032\u0006\u0010\b\u001A\u00020\t¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/University$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/JoinUniversityModel;", "Lnet/daum/android/cafe/v5/presentation/model/University;", "<init>", "()V", "from", "model", "universityDigitalCard", "Lnet/daum/android/cafe/v5/presentation/model/UniversityDigitalCard;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((JoinUniversityModel)a0));
        }

        public University from(JoinUniversityModel joinUniversityModel0) {
            A.checkNotNullParameter(joinUniversityModel0, "model");
            return new University(joinUniversityModel0.getIdentifier(), joinUniversityModel0.getUniversityName(), EducationalLevel.Companion.from(joinUniversityModel0.getEducationalLevel()), CredentialCategoryConditionType.Companion.from(joinUniversityModel0.getCredentialCategory()), null, 16, null);
        }

        public final University from(UniversityDigitalCard universityDigitalCard0) {
            A.checkNotNullParameter(universityDigitalCard0, "universityDigitalCard");
            return new University(universityDigitalCard0.getId(), universityDigitalCard0.getUniversityName(), universityDigitalCard0.getEducationalLevel(), universityDigitalCard0.getCredentialCategoryType().toCredentialCategory(), null, 16, null);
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

        public final University createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return new University(parcel0.readLong(), parcel0.readString(), ((EducationalLevel)EducationalLevel.CREATOR.createFromParcel(parcel0)), ((CredentialCategoryConditionType)CredentialCategoryConditionType.CREATOR.createFromParcel(parcel0)), ((EnumHolder)EnumHolder.CREATOR.createFromParcel(parcel0)));
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }

        public final University[] newArray(int v) {
            return new University[v];
        }
    }

    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    public static final Companion Companion;
    private final CredentialCategoryConditionType credentialCategory;
    private final EducationalLevel educationalLevel;
    private final EnumHolder enterConditionHolder;
    private final long id;
    private final String name;

    static {
        University.Companion = new Companion(null);
        University.CREATOR = new Creator();
        University.$stable = 8;
    }

    public University(long v, String s, EducationalLevel educationalLevel0, CredentialCategoryConditionType credentialCategoryConditionType0, EnumHolder enumHolder0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(educationalLevel0, "educationalLevel");
        A.checkNotNullParameter(credentialCategoryConditionType0, "credentialCategory");
        A.checkNotNullParameter(enumHolder0, "enterConditionHolder");
        super();
        this.id = v;
        this.name = s;
        this.educationalLevel = educationalLevel0;
        this.credentialCategory = credentialCategoryConditionType0;
        this.enterConditionHolder = enumHolder0;
    }

    public University(long v, String s, EducationalLevel educationalLevel0, CredentialCategoryConditionType credentialCategoryConditionType0, EnumHolder enumHolder0, int v1, s s1) {
        if((v1 & 16) != 0) {
            enumHolder0 = new EnumHolder(credentialCategoryConditionType0);
        }
        this(v, s, educationalLevel0, credentialCategoryConditionType0, enumHolder0);
    }

    public final long component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    private final EducationalLevel component3() {
        return this.educationalLevel;
    }

    private final CredentialCategoryConditionType component4() {
        return this.credentialCategory;
    }

    private final EnumHolder component5() {
        return this.enterConditionHolder;
    }

    public final University copy(long v, String s, EducationalLevel educationalLevel0, CredentialCategoryConditionType credentialCategoryConditionType0, EnumHolder enumHolder0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(educationalLevel0, "educationalLevel");
        A.checkNotNullParameter(credentialCategoryConditionType0, "credentialCategory");
        A.checkNotNullParameter(enumHolder0, "enterConditionHolder");
        return new University(v, s, educationalLevel0, credentialCategoryConditionType0, enumHolder0);
    }

    public static University copy$default(University university0, long v, String s, EducationalLevel educationalLevel0, CredentialCategoryConditionType credentialCategoryConditionType0, EnumHolder enumHolder0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = university0.id;
        }
        if((v1 & 2) != 0) {
            s = university0.name;
        }
        if((v1 & 4) != 0) {
            educationalLevel0 = university0.educationalLevel;
        }
        if((v1 & 8) != 0) {
            credentialCategoryConditionType0 = university0.credentialCategory;
        }
        if((v1 & 16) != 0) {
            enumHolder0 = university0.enterConditionHolder;
        }
        return university0.copy(v, s, educationalLevel0, credentialCategoryConditionType0, enumHolder0);
    }

    @Override  // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equal(University university0) {
        A.checkNotNullParameter(university0, "university");
        return this.id == university0.id && A.areEqual(this.name, university0.name) && this.educationalLevel == university0.educationalLevel && this.credentialCategory == university0.credentialCategory;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof University)) {
            return false;
        }
        if(this.id != ((University)object0).id) {
            return false;
        }
        if(!A.areEqual(this.name, ((University)object0).name)) {
            return false;
        }
        if(this.educationalLevel != ((University)object0).educationalLevel) {
            return false;
        }
        return this.credentialCategory == ((University)object0).credentialCategory ? A.areEqual(this.enterConditionHolder, ((University)object0).enterConditionHolder) : false;
    }

    public final CredentialCategoryConditionType getEnterCondition() {
        return (CredentialCategoryConditionType)this.enterConditionHolder.getValue();
    }

    public final List getEnterConditionList() {
        return this.credentialCategory == CredentialCategoryConditionType.ENROLL ? h0.listOf(new CredentialCategoryConditionType[]{CredentialCategoryConditionType.ENROLL, CredentialCategoryConditionType.ENROLL_OR_ALUMNI}) : h0.listOf(new CredentialCategoryConditionType[]{CredentialCategoryConditionType.ENROLL_OR_ALUMNI, CredentialCategoryConditionType.ALUMNI});
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    @Override
    public int hashCode() {
        return this.enterConditionHolder.hashCode() + (this.credentialCategory.hashCode() + (this.educationalLevel.hashCode() + j0.e(Long.hashCode(this.id) * 0x1F, 0x1F, this.name)) * 0x1F) * 0x1F;
    }

    public final void setEnterCondition(CredentialCategoryConditionType credentialCategoryConditionType0) {
        A.checkNotNullParameter(credentialCategoryConditionType0, "value");
        this.enterConditionHolder.setValue(credentialCategoryConditionType0);
    }

    public final String toEnterConditionString(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return this.getEnterCondition().toCredentialCategoryString(context0);
    }

    public final UniversityConditionRequestModel toRequestModel() {
        EducationalLevelRequestModel educationalLevelRequestModel0 = this.educationalLevel.toRequestModel();
        CredentialCategoryRequestModel credentialCategoryRequestModel0 = this.getEnterCondition().toRequestModel();
        return new UniversityConditionRequestModel(this.id, educationalLevelRequestModel0, credentialCategoryRequestModel0);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("University(id=", this.id, ", name=", this.name);
        stringBuilder0.append(", educationalLevel=");
        stringBuilder0.append(this.educationalLevel);
        stringBuilder0.append(", credentialCategory=");
        stringBuilder0.append(this.credentialCategory);
        stringBuilder0.append(", enterConditionHolder=");
        stringBuilder0.append(this.enterConditionHolder);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public final String toUniversityString(Context context0) {
        A.checkNotNullParameter(context0, "context");
        String s = this.credentialCategory.toCredentialCategoryString(context0);
        return this.name + " " + s;
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeLong(this.id);
        parcel0.writeString(this.name);
        this.educationalLevel.writeToParcel(parcel0, v);
        this.credentialCategory.writeToParcel(parcel0, v);
        this.enterConditionHolder.writeToParcel(parcel0, v);
    }
}

