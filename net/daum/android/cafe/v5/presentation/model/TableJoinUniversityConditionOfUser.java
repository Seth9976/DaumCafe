package net.daum.android.cafe.v5.presentation.model;

import B.e;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.CredentialCategoryConditionTypeModel;
import net.daum.android.cafe.v5.domain.model.EducationalLevelModel;
import net.daum.android.cafe.v5.domain.model.TableJoinUniversityConditionOfUserModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u000E\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0001-B=\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0006\u0010\f\u001A\u00020\u000B\u00A2\u0006\u0004\b\r\u0010\u000EJ\u000E\u0010\u0018\u001A\u00020\u00052\u0006\u0010\u0019\u001A\u00020\u001AJ\t\u0010\u001B\u001A\u00020\u0003H\u00C6\u0003J\u000B\u0010\u001C\u001A\u0004\u0018\u00010\u0005H\u00C6\u0003J\u000B\u0010\u001D\u001A\u0004\u0018\u00010\u0007H\u00C6\u0003J\u000B\u0010\u001E\u001A\u0004\u0018\u00010\tH\u00C6\u0003J\t\u0010\u001F\u001A\u00020\u000BH\u00C6\u0003J\t\u0010 \u001A\u00020\u000BH\u00C6\u0003JK\u0010!\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001A\u00020\u000B2\b\b\u0002\u0010\f\u001A\u00020\u000BH\u00C6\u0001J\u0006\u0010\"\u001A\u00020\u0003J\u0013\u0010#\u001A\u00020\u000B2\b\u0010$\u001A\u0004\u0018\u00010%H\u00D6\u0003J\t\u0010&\u001A\u00020\u0003H\u00D6\u0001J\t\u0010\'\u001A\u00020\u0005H\u00D6\u0001J\u0016\u0010(\u001A\u00020)2\u0006\u0010*\u001A\u00020+2\u0006\u0010,\u001A\u00020\u0003R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001A\u0004\u0018\u00010\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001A\u0004\u0018\u00010\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u0017R\u0011\u0010\f\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b\f\u0010\u0017\u00A8\u0006."}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/TableJoinUniversityConditionOfUser;", "Landroid/os/Parcelable;", "identifier", "", "universityName", "", "educationalLevel", "Lnet/daum/android/cafe/v5/presentation/model/EducationalLevel;", "credentialCategory", "Lnet/daum/android/cafe/v5/presentation/model/CredentialCategoryConditionType;", "isCertified", "", "isMatched", "<init>", "(ILjava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/EducationalLevel;Lnet/daum/android/cafe/v5/presentation/model/CredentialCategoryConditionType;ZZ)V", "getIdentifier", "()I", "getUniversityName", "()Ljava/lang/String;", "getEducationalLevel", "()Lnet/daum/android/cafe/v5/presentation/model/EducationalLevel;", "getCredentialCategory", "()Lnet/daum/android/cafe/v5/presentation/model/CredentialCategoryConditionType;", "()Z", "universityAndEducationLevel", "context", "Landroid/content/Context;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TableJoinUniversityConditionOfUser implements Parcelable {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/TableJoinUniversityConditionOfUser$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/TableJoinUniversityConditionOfUserModel;", "Lnet/daum/android/cafe/v5/presentation/model/TableJoinUniversityConditionOfUser;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((TableJoinUniversityConditionOfUserModel)a0));
        }

        public TableJoinUniversityConditionOfUser from(TableJoinUniversityConditionOfUserModel tableJoinUniversityConditionOfUserModel0) {
            A.checkNotNullParameter(tableJoinUniversityConditionOfUserModel0, "model");
            int v = tableJoinUniversityConditionOfUserModel0.getIdentifier();
            String s = tableJoinUniversityConditionOfUserModel0.getUniversityName();
            EducationalLevelModel educationalLevelModel0 = tableJoinUniversityConditionOfUserModel0.getEducationalLevel();
            EducationalLevel educationalLevel0 = educationalLevelModel0 == null ? null : EducationalLevel.Companion.from(educationalLevelModel0);
            CredentialCategoryConditionTypeModel credentialCategoryConditionTypeModel0 = tableJoinUniversityConditionOfUserModel0.getCredentialCategory();
            return credentialCategoryConditionTypeModel0 == null ? new TableJoinUniversityConditionOfUser(v, s, educationalLevel0, null, tableJoinUniversityConditionOfUserModel0.isCertified(), tableJoinUniversityConditionOfUserModel0.isMatched()) : new TableJoinUniversityConditionOfUser(v, s, educationalLevel0, CredentialCategoryConditionType.Companion.from(credentialCategoryConditionTypeModel0), tableJoinUniversityConditionOfUserModel0.isCertified(), tableJoinUniversityConditionOfUserModel0.isMatched());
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

        public final TableJoinUniversityConditionOfUser createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            int v = parcel0.readInt();
            String s = parcel0.readString();
            Object object0 = null;
            Object object1 = parcel0.readInt() == 0 ? null : EducationalLevel.CREATOR.createFromParcel(parcel0);
            if(parcel0.readInt() != 0) {
                object0 = CredentialCategoryConditionType.CREATOR.createFromParcel(parcel0);
            }
            boolean z = true;
            boolean z1 = parcel0.readInt() != 0;
            if(parcel0.readInt() == 0) {
                z = false;
            }
            return new TableJoinUniversityConditionOfUser(v, s, ((EducationalLevel)object1), ((CredentialCategoryConditionType)object0), z1, z);
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }

        public final TableJoinUniversityConditionOfUser[] newArray(int v) {
            return new TableJoinUniversityConditionOfUser[v];
        }
    }

    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    public static final Companion Companion;
    private final CredentialCategoryConditionType credentialCategory;
    private final EducationalLevel educationalLevel;
    private final int identifier;
    private final boolean isCertified;
    private final boolean isMatched;
    private final String universityName;

    static {
        TableJoinUniversityConditionOfUser.Companion = new Companion(null);
        TableJoinUniversityConditionOfUser.CREATOR = new Creator();
        TableJoinUniversityConditionOfUser.$stable = 8;
    }

    public TableJoinUniversityConditionOfUser(int v, String s, EducationalLevel educationalLevel0, CredentialCategoryConditionType credentialCategoryConditionType0, boolean z, boolean z1) {
        super();
        this.identifier = v;
        this.universityName = s;
        this.educationalLevel = educationalLevel0;
        this.credentialCategory = credentialCategoryConditionType0;
        this.isCertified = z;
        this.isMatched = z1;
    }

    public final int component1() {
        return this.identifier;
    }

    public final String component2() {
        return this.universityName;
    }

    public final EducationalLevel component3() {
        return this.educationalLevel;
    }

    public final CredentialCategoryConditionType component4() {
        return this.credentialCategory;
    }

    public final boolean component5() {
        return this.isCertified;
    }

    public final boolean component6() {
        return this.isMatched;
    }

    public final TableJoinUniversityConditionOfUser copy(int v, String s, EducationalLevel educationalLevel0, CredentialCategoryConditionType credentialCategoryConditionType0, boolean z, boolean z1) {
        return new TableJoinUniversityConditionOfUser(v, s, educationalLevel0, credentialCategoryConditionType0, z, z1);
    }

    public static TableJoinUniversityConditionOfUser copy$default(TableJoinUniversityConditionOfUser tableJoinUniversityConditionOfUser0, int v, String s, EducationalLevel educationalLevel0, CredentialCategoryConditionType credentialCategoryConditionType0, boolean z, boolean z1, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = tableJoinUniversityConditionOfUser0.identifier;
        }
        if((v1 & 2) != 0) {
            s = tableJoinUniversityConditionOfUser0.universityName;
        }
        if((v1 & 4) != 0) {
            educationalLevel0 = tableJoinUniversityConditionOfUser0.educationalLevel;
        }
        if((v1 & 8) != 0) {
            credentialCategoryConditionType0 = tableJoinUniversityConditionOfUser0.credentialCategory;
        }
        if((v1 & 16) != 0) {
            z = tableJoinUniversityConditionOfUser0.isCertified;
        }
        if((v1 & 0x20) != 0) {
            z1 = tableJoinUniversityConditionOfUser0.isMatched;
        }
        return tableJoinUniversityConditionOfUser0.copy(v, s, educationalLevel0, credentialCategoryConditionType0, z, z1);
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
        if(!(object0 instanceof TableJoinUniversityConditionOfUser)) {
            return false;
        }
        if(this.identifier != ((TableJoinUniversityConditionOfUser)object0).identifier) {
            return false;
        }
        if(!A.areEqual(this.universityName, ((TableJoinUniversityConditionOfUser)object0).universityName)) {
            return false;
        }
        if(this.educationalLevel != ((TableJoinUniversityConditionOfUser)object0).educationalLevel) {
            return false;
        }
        if(this.credentialCategory != ((TableJoinUniversityConditionOfUser)object0).credentialCategory) {
            return false;
        }
        return this.isCertified == ((TableJoinUniversityConditionOfUser)object0).isCertified ? this.isMatched == ((TableJoinUniversityConditionOfUser)object0).isMatched : false;
    }

    public final CredentialCategoryConditionType getCredentialCategory() {
        return this.credentialCategory;
    }

    public final EducationalLevel getEducationalLevel() {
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
        CredentialCategoryConditionType credentialCategoryConditionType0 = this.credentialCategory;
        if(credentialCategoryConditionType0 != null) {
            v1 = credentialCategoryConditionType0.hashCode();
        }
        return Boolean.hashCode(this.isMatched) + j0.f((((v * 0x1F + v2) * 0x1F + v3) * 0x1F + v1) * 0x1F, 0x1F, this.isCertified);
    }

    public final boolean isCertified() {
        return this.isCertified;
    }

    public final boolean isMatched() {
        return this.isMatched;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = e.w("TableJoinUniversityConditionOfUser(identifier=", this.identifier, ", universityName=", this.universityName, ", educationalLevel=");
        stringBuilder0.append(this.educationalLevel);
        stringBuilder0.append(", credentialCategory=");
        stringBuilder0.append(this.credentialCategory);
        stringBuilder0.append(", isCertified=");
        stringBuilder0.append(this.isCertified);
        stringBuilder0.append(", isMatched=");
        stringBuilder0.append(this.isMatched);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public final String universityAndEducationLevel(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return this.credentialCategory == null ? this.universityName + " " + null : this.universityName + " " + this.credentialCategory.toCredentialCategoryString(context0);
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeInt(this.identifier);
        parcel0.writeString(this.universityName);
        EducationalLevel educationalLevel0 = this.educationalLevel;
        if(educationalLevel0 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            educationalLevel0.writeToParcel(parcel0, v);
        }
        CredentialCategoryConditionType credentialCategoryConditionType0 = this.credentialCategory;
        if(credentialCategoryConditionType0 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            credentialCategoryConditionType0.writeToParcel(parcel0, v);
        }
        parcel0.writeInt(((int)this.isCertified));
        parcel0.writeInt(((int)this.isMatched));
    }
}

