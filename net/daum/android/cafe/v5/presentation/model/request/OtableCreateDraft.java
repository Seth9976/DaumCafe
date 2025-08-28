package net.daum.android.cafe.v5.presentation.model.request;

import F9.d;
import U7.l;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.presentation.model.CertifiedTableEnterCondition;
import net.daum.android.cafe.v5.presentation.model.CertifiedTableGender;
import net.daum.android.cafe.v5.presentation.model.CertifiedTableYearOfBirth;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;
import net.daum.android.cafe.v5.presentation.model.TableType;
import net.daum.android.cafe.v5.presentation.model.UserInfo.Certified;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007\u0012\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001A\u00020\u000B\u0012\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\u000E\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u0010\u0010\u001D\u001A\u00020\u00002\b\u0010\u001E\u001A\u0004\u0018\u00010\u000EJ\u0006\u0010\u001F\u001A\u00020\u0007J\u0006\u0010 \u001A\u00020!J<\u0010\"\u001A\u00020\u00002\u0019\b\u0002\u0010#\u001A\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%0$\u00A2\u0006\u0002\b&2\u0019\b\u0002\u0010\'\u001A\u0013\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(0$\u00A2\u0006\u0002\b&J\u000B\u0010)\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\u000B\u0010*\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\u000B\u0010+\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\t\u0010,\u001A\u00020\u0007H\u00C6\u0003J\u000B\u0010-\u001A\u0004\u0018\u00010\tH\u00C6\u0003J\t\u0010.\u001A\u00020\u000BH\u00C6\u0003J\u000B\u0010/\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\u000B\u00100\u001A\u0004\u0018\u00010\u000EH\u00C6\u0003Je\u0010\"\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00072\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001A\u00020\u000B2\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\u000EH\u00C6\u0001J\u0013\u00101\u001A\u00020\u000B2\b\u00102\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003J\t\u00103\u001A\u000204H\u00D6\u0001J\t\u00105\u001A\u00020\u0003H\u00D6\u0001R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0013\u0010\b\u001A\u0004\u0018\u00010\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u0019R\u0013\u0010\f\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u0012R\u0013\u0010\r\u001A\u0004\u0018\u00010\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001C\u00A8\u00066"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/request/OtableCreateDraft;", "", "profileImageUrl", "", "description", "name", "tableType", "Lnet/daum/android/cafe/v5/presentation/model/TableType;", "condition", "Lnet/daum/android/cafe/v5/presentation/model/CertifiedTableEnterCondition;", "isPersonal", "", "profileId", "certifiedInfo", "Lnet/daum/android/cafe/v5/presentation/model/UserInfo$Certified;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/TableType;Lnet/daum/android/cafe/v5/presentation/model/CertifiedTableEnterCondition;ZLjava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/UserInfo$Certified;)V", "getProfileImageUrl", "()Ljava/lang/String;", "getDescription", "getName", "getTableType", "()Lnet/daum/android/cafe/v5/presentation/model/TableType;", "getCondition", "()Lnet/daum/android/cafe/v5/presentation/model/CertifiedTableEnterCondition;", "()Z", "getProfileId", "getCertifiedInfo", "()Lnet/daum/android/cafe/v5/presentation/model/UserInfo$Certified;", "changeCertifiedInfo", "info", "toggleType", "toProfileImage", "Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "copy", "gender", "Lkotlin/Function1;", "Lnet/daum/android/cafe/v5/presentation/model/CertifiedTableGender;", "Lkotlin/ExtensionFunctionType;", "yearOfBirth", "Lnet/daum/android/cafe/v5/presentation/model/CertifiedTableYearOfBirth;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "equals", "other", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableCreateDraft {
    public static final int $stable;
    private final Certified certifiedInfo;
    private final CertifiedTableEnterCondition condition;
    private final String description;
    private final boolean isPersonal;
    private final String name;
    private final String profileId;
    private final String profileImageUrl;
    private final TableType tableType;

    public OtableCreateDraft() {
        this(null, null, null, null, null, false, null, null, 0xFF, null);
    }

    public OtableCreateDraft(String s, String s1, String s2, TableType tableType0, CertifiedTableEnterCondition certifiedTableEnterCondition0, boolean z, String s3, Certified userInfo$Certified0) {
        A.checkNotNullParameter(tableType0, "tableType");
        super();
        this.profileImageUrl = s;
        this.description = s1;
        this.name = s2;
        this.tableType = tableType0;
        this.condition = certifiedTableEnterCondition0;
        this.isPersonal = z;
        this.profileId = s3;
        this.certifiedInfo = userInfo$Certified0;
    }

    public OtableCreateDraft(String s, String s1, String s2, TableType tableType0, CertifiedTableEnterCondition certifiedTableEnterCondition0, boolean z, String s3, Certified userInfo$Certified0, int v, s s4) {
        Certified userInfo$Certified1 = null;
        TableType tableType1 = (v & 8) == 0 ? tableType0 : TableType.Public;
        if((v & 0x80) == 0) {
            userInfo$Certified1 = userInfo$Certified0;
        }
        this(((v & 1) == 0 ? s : null), ((v & 2) == 0 ? s1 : null), ((v & 4) == 0 ? s2 : null), tableType1, ((v & 16) == 0 ? certifiedTableEnterCondition0 : null), ((v & 0x20) == 0 ? z : false), ((v & 0x40) == 0 ? s3 : null), userInfo$Certified1);
    }

    public static CertifiedTableYearOfBirth a(CertifiedTableYearOfBirth certifiedTableYearOfBirth0) {
        return OtableCreateDraft.copy$lambda$2(certifiedTableYearOfBirth0);
    }

    public static CertifiedTableGender b(CertifiedTableGender certifiedTableGender0) {
        return OtableCreateDraft.copy$lambda$1(certifiedTableGender0);
    }

    public final OtableCreateDraft changeCertifiedInfo(Certified userInfo$Certified0) {
        if(userInfo$Certified0 != null) {
            CertifiedTableEnterCondition certifiedTableEnterCondition0 = CertifiedTableEnterCondition.Companion.create(userInfo$Certified0);
            return certifiedTableEnterCondition0 == null ? OtableCreateDraft.copy$default(this, null, null, null, null, this.condition, false, null, userInfo$Certified0, 0x6F, null) : OtableCreateDraft.copy$default(this, null, null, null, null, certifiedTableEnterCondition0, false, null, userInfo$Certified0, 0x6F, null);
        }
        return OtableCreateDraft.copy$default(this, null, null, null, null, this.condition, false, null, null, 0x6F, null);
    }

    public final String component1() {
        return this.profileImageUrl;
    }

    public final String component2() {
        return this.description;
    }

    public final String component3() {
        return this.name;
    }

    public final TableType component4() {
        return this.tableType;
    }

    public final CertifiedTableEnterCondition component5() {
        return this.condition;
    }

    public final boolean component6() {
        return this.isPersonal;
    }

    public final String component7() {
        return this.profileId;
    }

    public final Certified component8() {
        return this.certifiedInfo;
    }

    public final OtableCreateDraft copy(l l0, l l1) {
        A.checkNotNullParameter(l0, "gender");
        A.checkNotNullParameter(l1, "yearOfBirth");
        return this.condition == null ? OtableCreateDraft.copy$default(this, null, null, null, null, null, false, null, null, 0xEF, null) : OtableCreateDraft.copy$default(this, null, null, null, null, this.condition.copy(l0, l1), false, null, null, 0xEF, null);
    }

    public final OtableCreateDraft copy(String s, String s1, String s2, TableType tableType0, CertifiedTableEnterCondition certifiedTableEnterCondition0, boolean z, String s3, Certified userInfo$Certified0) {
        A.checkNotNullParameter(tableType0, "tableType");
        return new OtableCreateDraft(s, s1, s2, tableType0, certifiedTableEnterCondition0, z, s3, userInfo$Certified0);
    }

    public static OtableCreateDraft copy$default(OtableCreateDraft otableCreateDraft0, l l0, l l1, int v, Object object0) {
        if((v & 1) != 0) {
            l0 = new d(8);
        }
        if((v & 2) != 0) {
            l1 = new d(9);
        }
        return otableCreateDraft0.copy(l0, l1);
    }

    public static OtableCreateDraft copy$default(OtableCreateDraft otableCreateDraft0, String s, String s1, String s2, TableType tableType0, CertifiedTableEnterCondition certifiedTableEnterCondition0, boolean z, String s3, Certified userInfo$Certified0, int v, Object object0) {
        String s4 = (v & 1) == 0 ? s : otableCreateDraft0.profileImageUrl;
        String s5 = (v & 2) == 0 ? s1 : otableCreateDraft0.description;
        String s6 = (v & 4) == 0 ? s2 : otableCreateDraft0.name;
        TableType tableType1 = (v & 8) == 0 ? tableType0 : otableCreateDraft0.tableType;
        CertifiedTableEnterCondition certifiedTableEnterCondition1 = (v & 16) == 0 ? certifiedTableEnterCondition0 : otableCreateDraft0.condition;
        boolean z1 = (v & 0x20) == 0 ? z : otableCreateDraft0.isPersonal;
        String s7 = (v & 0x40) == 0 ? s3 : otableCreateDraft0.profileId;
        return (v & 0x80) == 0 ? otableCreateDraft0.copy(s4, s5, s6, tableType1, certifiedTableEnterCondition1, z1, s7, userInfo$Certified0) : otableCreateDraft0.copy(s4, s5, s6, tableType1, certifiedTableEnterCondition1, z1, s7, otableCreateDraft0.certifiedInfo);
    }

    private static final CertifiedTableGender copy$lambda$1(CertifiedTableGender certifiedTableGender0) {
        A.checkNotNullParameter(certifiedTableGender0, "<this>");
        return certifiedTableGender0;
    }

    private static final CertifiedTableYearOfBirth copy$lambda$2(CertifiedTableYearOfBirth certifiedTableYearOfBirth0) {
        A.checkNotNullParameter(certifiedTableYearOfBirth0, "<this>");
        return certifiedTableYearOfBirth0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableCreateDraft)) {
            return false;
        }
        if(!A.areEqual(this.profileImageUrl, ((OtableCreateDraft)object0).profileImageUrl)) {
            return false;
        }
        if(!A.areEqual(this.description, ((OtableCreateDraft)object0).description)) {
            return false;
        }
        if(!A.areEqual(this.name, ((OtableCreateDraft)object0).name)) {
            return false;
        }
        if(this.tableType != ((OtableCreateDraft)object0).tableType) {
            return false;
        }
        if(!A.areEqual(this.condition, ((OtableCreateDraft)object0).condition)) {
            return false;
        }
        if(this.isPersonal != ((OtableCreateDraft)object0).isPersonal) {
            return false;
        }
        return A.areEqual(this.profileId, ((OtableCreateDraft)object0).profileId) ? A.areEqual(this.certifiedInfo, ((OtableCreateDraft)object0).certifiedInfo) : false;
    }

    public final Certified getCertifiedInfo() {
        return this.certifiedInfo;
    }

    public final CertifiedTableEnterCondition getCondition() {
        return this.condition;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getName() {
        return this.name;
    }

    public final String getProfileId() {
        return this.profileId;
    }

    public final String getProfileImageUrl() {
        return this.profileImageUrl;
    }

    public final TableType getTableType() {
        return this.tableType;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = j0.f(((this.tableType.hashCode() + (((this.profileImageUrl == null ? 0 : this.profileImageUrl.hashCode()) * 0x1F + (this.description == null ? 0 : this.description.hashCode())) * 0x1F + (this.name == null ? 0 : this.name.hashCode())) * 0x1F) * 0x1F + (this.condition == null ? 0 : this.condition.hashCode())) * 0x1F, 0x1F, this.isPersonal);
        int v2 = this.profileId == null ? 0 : this.profileId.hashCode();
        Certified userInfo$Certified0 = this.certifiedInfo;
        if(userInfo$Certified0 != null) {
            v = userInfo$Certified0.hashCode();
        }
        return (v1 + v2) * 0x1F + v;
    }

    public final boolean isPersonal() {
        return this.isPersonal;
    }

    public final OcafeImage toProfileImage() {
        return new OcafeImage(this.profileImageUrl);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = a.w("OtableCreateDraft(profileImageUrl=", this.profileImageUrl, ", description=", this.description, ", name=");
        stringBuilder0.append(this.name);
        stringBuilder0.append(", tableType=");
        stringBuilder0.append(this.tableType);
        stringBuilder0.append(", condition=");
        stringBuilder0.append(this.condition);
        stringBuilder0.append(", isPersonal=");
        stringBuilder0.append(this.isPersonal);
        stringBuilder0.append(", profileId=");
        stringBuilder0.append(this.profileId);
        stringBuilder0.append(", certifiedInfo=");
        stringBuilder0.append(this.certifiedInfo);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public final TableType toggleType() {
        return this.tableType == TableType.Public ? TableType.Certified : TableType.Public;
    }
}

