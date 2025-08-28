package com.kakao.sdk.partner.user.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001A\u0004\u0018\u00010\b\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\n\u0012\b\u0010\f\u001A\u0004\u0018\u00010\b\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\r\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u0012\u0010\u0011\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001A\u0004\u0018\u00010\u0004H\u00C6\u0003\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001A\u0004\u0018\u00010\u0006H\u00C6\u0003\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001A\u0004\u0018\u00010\bH\u00C6\u0003\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001A\u0004\u0018\u00010\nH\u00C6\u0003\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u0012\u0010\u001B\u001A\u0004\u0018\u00010\bH\u00C6\u0003\u00A2\u0006\u0004\b\u001B\u0010\u0018J\u0012\u0010\u001C\u001A\u0004\u0018\u00010\rH\u00C6\u0003\u00A2\u0006\u0004\b\u001C\u0010\u001DJd\u0010\u001E\u001A\u00020\u00002\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000E\u001A\u0004\u0018\u00010\rH\u00C6\u0001\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\u0010\u0010 \u001A\u00020\rH\u00D6\u0001\u00A2\u0006\u0004\b \u0010\u001DJ\u0010\u0010!\u001A\u00020\u0006H\u00D6\u0001\u00A2\u0006\u0004\b!\u0010\"J\u001A\u0010%\u001A\u00020\b2\b\u0010$\u001A\u0004\u0018\u00010#H\u00D6\u0003\u00A2\u0006\u0004\b%\u0010&J\u0010\u0010\'\u001A\u00020\u0006H\u00D6\u0001\u00A2\u0006\u0004\b\'\u0010\"J \u0010,\u001A\u00020+2\u0006\u0010)\u001A\u00020(2\u0006\u0010*\u001A\u00020\u0006H\u00D6\u0001\u00A2\u0006\u0004\b,\u0010-R\u0019\u0010\u0003\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u0010.\u001A\u0004\b/\u0010\u0012R\u0019\u0010\u0005\u001A\u0004\u0018\u00010\u00048\u0006\u00A2\u0006\f\n\u0004\b\u0005\u00100\u001A\u0004\b1\u0010\u0014R\u0019\u0010\u0007\u001A\u0004\u0018\u00010\u00068\u0006\u00A2\u0006\f\n\u0004\b\u0007\u00102\u001A\u0004\b3\u0010\u0016R\u0019\u0010\t\u001A\u0004\u0018\u00010\b8\u0006\u00A2\u0006\f\n\u0004\b\t\u00104\u001A\u0004\b5\u0010\u0018R\u0019\u0010\u000B\u001A\u0004\u0018\u00010\n8\u0006\u00A2\u0006\f\n\u0004\b\u000B\u00106\u001A\u0004\b7\u0010\u001AR\u0019\u0010\f\u001A\u0004\u0018\u00010\b8\u0006\u00A2\u0006\f\n\u0004\b\f\u00104\u001A\u0004\b8\u0010\u0018R\u0019\u0010\u000E\u001A\u0004\u0018\u00010\r8\u0006\u00A2\u0006\f\n\u0004\b\u000E\u00109\u001A\u0004\b:\u0010\u001D\u00A8\u0006;"}, d2 = {"Lcom/kakao/sdk/partner/user/model/AgeAuthInfo;", "Landroid/os/Parcelable;", "", "id", "Lcom/kakao/sdk/partner/user/model/AgeAuthLevel;", "authLevel", "", "authLevelCode", "", "bypassAgeLimit", "Ljava/util/Date;", "authenticatedAt", "ciNeedsAgreement", "", "ci", "<init>", "(Ljava/lang/Long;Lcom/kakao/sdk/partner/user/model/AgeAuthLevel;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/Date;Ljava/lang/Boolean;Ljava/lang/String;)V", "component1", "()Ljava/lang/Long;", "component2", "()Lcom/kakao/sdk/partner/user/model/AgeAuthLevel;", "component3", "()Ljava/lang/Integer;", "component4", "()Ljava/lang/Boolean;", "component5", "()Ljava/util/Date;", "component6", "component7", "()Ljava/lang/String;", "copy", "(Ljava/lang/Long;Lcom/kakao/sdk/partner/user/model/AgeAuthLevel;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/Date;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/kakao/sdk/partner/user/model/AgeAuthInfo;", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/Long;", "getId", "Lcom/kakao/sdk/partner/user/model/AgeAuthLevel;", "getAuthLevel", "Ljava/lang/Integer;", "getAuthLevelCode", "Ljava/lang/Boolean;", "getBypassAgeLimit", "Ljava/util/Date;", "getAuthenticatedAt", "getCiNeedsAgreement", "Ljava/lang/String;", "getCi", "partner-user_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class AgeAuthInfo implements Parcelable {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final AgeAuthInfo createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            Long long0 = parcel0.readInt() == 0 ? null : parcel0.readLong();
            AgeAuthLevel ageAuthLevel0 = parcel0.readInt() == 0 ? null : AgeAuthLevel.valueOf(parcel0.readString());
            Integer integer0 = parcel0.readInt() == 0 ? null : parcel0.readInt();
            boolean z = false;
            Boolean boolean0 = parcel0.readInt() == 0 ? null : Boolean.valueOf(parcel0.readInt() != 0);
            Serializable serializable0 = parcel0.readSerializable();
            if(parcel0.readInt() == 0) {
                return new AgeAuthInfo(long0, ageAuthLevel0, integer0, boolean0, ((Date)serializable0), null, parcel0.readString());
            }
            if(parcel0.readInt() != 0) {
                z = true;
            }
            return new AgeAuthInfo(long0, ageAuthLevel0, integer0, boolean0, ((Date)serializable0), Boolean.valueOf(z), parcel0.readString());
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final AgeAuthInfo[] newArray(int v) {
            return new AgeAuthInfo[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    private final AgeAuthLevel authLevel;
    private final Integer authLevelCode;
    private final Date authenticatedAt;
    private final Boolean bypassAgeLimit;
    private final String ci;
    private final Boolean ciNeedsAgreement;
    private final Long id;

    static {
        AgeAuthInfo.CREATOR = new Creator();
    }

    public AgeAuthInfo(Long long0, AgeAuthLevel ageAuthLevel0, Integer integer0, Boolean boolean0, Date date0, Boolean boolean1, String s) {
        super();
        this.id = long0;
        this.authLevel = ageAuthLevel0;
        this.authLevelCode = integer0;
        this.bypassAgeLimit = boolean0;
        this.authenticatedAt = date0;
        this.ciNeedsAgreement = boolean1;
        this.ci = s;
    }

    public final Long component1() {
        return this.id;
    }

    public final AgeAuthLevel component2() {
        return this.authLevel;
    }

    public final Integer component3() {
        return this.authLevelCode;
    }

    public final Boolean component4() {
        return this.bypassAgeLimit;
    }

    public final Date component5() {
        return this.authenticatedAt;
    }

    public final Boolean component6() {
        return this.ciNeedsAgreement;
    }

    public final String component7() {
        return this.ci;
    }

    public final AgeAuthInfo copy(Long long0, AgeAuthLevel ageAuthLevel0, Integer integer0, Boolean boolean0, Date date0, Boolean boolean1, String s) {
        return new AgeAuthInfo(long0, ageAuthLevel0, integer0, boolean0, date0, boolean1, s);
    }

    public static AgeAuthInfo copy$default(AgeAuthInfo ageAuthInfo0, Long long0, AgeAuthLevel ageAuthLevel0, Integer integer0, Boolean boolean0, Date date0, Boolean boolean1, String s, int v, Object object0) {
        if((v & 1) != 0) {
            long0 = ageAuthInfo0.id;
        }
        if((v & 2) != 0) {
            ageAuthLevel0 = ageAuthInfo0.authLevel;
        }
        if((v & 4) != 0) {
            integer0 = ageAuthInfo0.authLevelCode;
        }
        if((v & 8) != 0) {
            boolean0 = ageAuthInfo0.bypassAgeLimit;
        }
        if((v & 16) != 0) {
            date0 = ageAuthInfo0.authenticatedAt;
        }
        if((v & 0x20) != 0) {
            boolean1 = ageAuthInfo0.ciNeedsAgreement;
        }
        if((v & 0x40) != 0) {
            s = ageAuthInfo0.ci;
        }
        return ageAuthInfo0.copy(long0, ageAuthLevel0, integer0, boolean0, date0, boolean1, s);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof AgeAuthInfo)) {
            return false;
        }
        if(!A.areEqual(this.id, ((AgeAuthInfo)object0).id)) {
            return false;
        }
        if(this.authLevel != ((AgeAuthInfo)object0).authLevel) {
            return false;
        }
        if(!A.areEqual(this.authLevelCode, ((AgeAuthInfo)object0).authLevelCode)) {
            return false;
        }
        if(!A.areEqual(this.bypassAgeLimit, ((AgeAuthInfo)object0).bypassAgeLimit)) {
            return false;
        }
        if(!A.areEqual(this.authenticatedAt, ((AgeAuthInfo)object0).authenticatedAt)) {
            return false;
        }
        return A.areEqual(this.ciNeedsAgreement, ((AgeAuthInfo)object0).ciNeedsAgreement) ? A.areEqual(this.ci, ((AgeAuthInfo)object0).ci) : false;
    }

    public final AgeAuthLevel getAuthLevel() {
        return this.authLevel;
    }

    public final Integer getAuthLevelCode() {
        return this.authLevelCode;
    }

    public final Date getAuthenticatedAt() {
        return this.authenticatedAt;
    }

    public final Boolean getBypassAgeLimit() {
        return this.bypassAgeLimit;
    }

    public final String getCi() {
        return this.ci;
    }

    public final Boolean getCiNeedsAgreement() {
        return this.ciNeedsAgreement;
    }

    public final Long getId() {
        return this.id;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.id == null ? 0 : this.id.hashCode();
        int v2 = this.authLevel == null ? 0 : this.authLevel.hashCode();
        int v3 = this.authLevelCode == null ? 0 : this.authLevelCode.hashCode();
        int v4 = this.bypassAgeLimit == null ? 0 : this.bypassAgeLimit.hashCode();
        int v5 = this.authenticatedAt == null ? 0 : this.authenticatedAt.hashCode();
        int v6 = this.ciNeedsAgreement == null ? 0 : this.ciNeedsAgreement.hashCode();
        String s = this.ci;
        if(s != null) {
            v = s.hashCode();
        }
        return (((((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v5) * 0x1F + v6) * 0x1F + v;
    }

    @Override
    public String toString() {
        return "AgeAuthInfo(id=" + this.id + ", authLevel=" + this.authLevel + ", authLevelCode=" + this.authLevelCode + ", bypassAgeLimit=" + this.bypassAgeLimit + ", authenticatedAt=" + this.authenticatedAt + ", ciNeedsAgreement=" + this.ciNeedsAgreement + ", ci=" + this.ci + ')';
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "out");
        Long long0 = this.id;
        if(long0 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            parcel0.writeLong(((long)long0));
        }
        AgeAuthLevel ageAuthLevel0 = this.authLevel;
        if(ageAuthLevel0 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            parcel0.writeString(ageAuthLevel0.name());
        }
        Integer integer0 = this.authLevelCode;
        if(integer0 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            parcel0.writeInt(((int)integer0));
        }
        Boolean boolean0 = this.bypassAgeLimit;
        if(boolean0 == null) {
            parcel0.writeInt(0);
        }
        else {
            a.B(parcel0, 1, boolean0);
        }
        parcel0.writeSerializable(this.authenticatedAt);
        Boolean boolean1 = this.ciNeedsAgreement;
        if(boolean1 == null) {
            parcel0.writeInt(0);
        }
        else {
            a.B(parcel0, 1, boolean1);
        }
        parcel0.writeString(this.ci);
    }
}

