package com.kakao.sdk.partner.user.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.ui.contentcapture.a;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0002\u0012\u0014\u0010\u0006\u001A\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\n\u0012\b\u0010\r\u001A\u0004\u0018\u00010\f\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u000E\u0012\b\u0010\u0010\u001A\u0004\u0018\u00010\u000E\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u001E\u0010\u0015\u001A\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u00C6\u0003\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001A\u0004\u0018\u00010\u0007H\u00C6\u0003\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001A\u0004\u0018\u00010\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u0012\u0010\u001B\u001A\u0004\u0018\u00010\nH\u00C6\u0003\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\u0012\u0010\u001D\u001A\u0004\u0018\u00010\fH\u00C6\u0003\u00A2\u0006\u0004\b\u001D\u0010\u001EJ\u0012\u0010\u001F\u001A\u0004\u0018\u00010\u000EH\u00C6\u0003\u00A2\u0006\u0004\b\u001F\u0010 J\u0012\u0010!\u001A\u0004\u0018\u00010\u000EH\u00C6\u0003\u00A2\u0006\u0004\b!\u0010 J|\u0010\"\u001A\u00020\u00002\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u00022\u0016\b\u0002\u0010\u0006\u001A\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000F\u001A\u0004\u0018\u00010\u000E2\n\b\u0002\u0010\u0010\u001A\u0004\u0018\u00010\u000EH\u00C6\u0001\u00A2\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001A\u00020\u0005H\u00D6\u0001\u00A2\u0006\u0004\b$\u0010\u001AJ\u0010\u0010&\u001A\u00020%H\u00D6\u0001\u00A2\u0006\u0004\b&\u0010\'J\u001A\u0010*\u001A\u00020\n2\b\u0010)\u001A\u0004\u0018\u00010(H\u00D6\u0003\u00A2\u0006\u0004\b*\u0010+J\u0010\u0010,\u001A\u00020%H\u00D6\u0001\u00A2\u0006\u0004\b,\u0010\'J \u00101\u001A\u0002002\u0006\u0010.\u001A\u00020-2\u0006\u0010/\u001A\u00020%H\u00D6\u0001\u00A2\u0006\u0004\b1\u00102R\u0019\u0010\u0003\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u00103\u001A\u0004\b4\u0010\u0014R%\u0010\u0006\u001A\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006\u00A2\u0006\f\n\u0004\b\u0006\u00105\u001A\u0004\b6\u0010\u0016R\u0019\u0010\b\u001A\u0004\u0018\u00010\u00078\u0006\u00A2\u0006\f\n\u0004\b\b\u00107\u001A\u0004\b8\u0010\u0018R\u0019\u0010\t\u001A\u0004\u0018\u00010\u00058\u0006\u00A2\u0006\f\n\u0004\b\t\u00109\u001A\u0004\b:\u0010\u001AR\u0019\u0010\u000B\u001A\u0004\u0018\u00010\n8\u0006\u00A2\u0006\f\n\u0004\b\u000B\u0010;\u001A\u0004\b<\u0010\u001CR\u0019\u0010\r\u001A\u0004\u0018\u00010\f8\u0006\u00A2\u0006\f\n\u0004\b\r\u0010=\u001A\u0004\b>\u0010\u001ER\u0019\u0010\u000F\u001A\u0004\u0018\u00010\u000E8\u0006\u00A2\u0006\f\n\u0004\b\u000F\u0010?\u001A\u0004\b@\u0010 R\u0019\u0010\u0010\u001A\u0004\u0018\u00010\u000E8\u0006\u00A2\u0006\f\n\u0004\b\u0010\u0010?\u001A\u0004\bA\u0010 \u00A8\u0006B"}, d2 = {"Lcom/kakao/sdk/partner/user/model/PartnerUser;", "Landroid/os/Parcelable;", "", "id", "", "", "properties", "Lcom/kakao/sdk/partner/user/model/PartnerAccount;", "kakaoAccount", "groupUserToken", "", "hasSignedUp", "Lcom/kakao/sdk/partner/user/model/ForPartner;", "forPartner", "Ljava/util/Date;", "connectedAt", "synchedAt", "<init>", "(Ljava/lang/Long;Ljava/util/Map;Lcom/kakao/sdk/partner/user/model/PartnerAccount;Ljava/lang/String;Ljava/lang/Boolean;Lcom/kakao/sdk/partner/user/model/ForPartner;Ljava/util/Date;Ljava/util/Date;)V", "component1", "()Ljava/lang/Long;", "component2", "()Ljava/util/Map;", "component3", "()Lcom/kakao/sdk/partner/user/model/PartnerAccount;", "component4", "()Ljava/lang/String;", "component5", "()Ljava/lang/Boolean;", "component6", "()Lcom/kakao/sdk/partner/user/model/ForPartner;", "component7", "()Ljava/util/Date;", "component8", "copy", "(Ljava/lang/Long;Ljava/util/Map;Lcom/kakao/sdk/partner/user/model/PartnerAccount;Ljava/lang/String;Ljava/lang/Boolean;Lcom/kakao/sdk/partner/user/model/ForPartner;Ljava/util/Date;Ljava/util/Date;)Lcom/kakao/sdk/partner/user/model/PartnerUser;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/Long;", "getId", "Ljava/util/Map;", "getProperties", "Lcom/kakao/sdk/partner/user/model/PartnerAccount;", "getKakaoAccount", "Ljava/lang/String;", "getGroupUserToken", "Ljava/lang/Boolean;", "getHasSignedUp", "Lcom/kakao/sdk/partner/user/model/ForPartner;", "getForPartner", "Ljava/util/Date;", "getConnectedAt", "getSynchedAt", "partner-user_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class PartnerUser implements Parcelable {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final PartnerUser createFromParcel(Parcel parcel0) {
            Boolean boolean0;
            LinkedHashMap linkedHashMap0;
            A.checkNotNullParameter(parcel0, "parcel");
            Object object0 = null;
            Long long0 = parcel0.readInt() == 0 ? null : parcel0.readLong();
            boolean z = false;
            if(parcel0.readInt() == 0) {
                linkedHashMap0 = null;
            }
            else {
                int v = parcel0.readInt();
                linkedHashMap0 = new LinkedHashMap(v);
                for(int v1 = 0; v1 != v; ++v1) {
                    linkedHashMap0.put(parcel0.readString(), parcel0.readString());
                }
            }
            Object object1 = parcel0.readInt() == 0 ? null : PartnerAccount.CREATOR.createFromParcel(parcel0);
            String s = parcel0.readString();
            if(parcel0.readInt() == 0) {
                boolean0 = null;
            }
            else {
                if(parcel0.readInt() != 0) {
                    z = true;
                }
                boolean0 = Boolean.valueOf(z);
            }
            if(parcel0.readInt() != 0) {
                object0 = ForPartner.CREATOR.createFromParcel(parcel0);
            }
            return new PartnerUser(long0, linkedHashMap0, ((PartnerAccount)object1), s, boolean0, ((ForPartner)object0), ((Date)parcel0.readSerializable()), ((Date)parcel0.readSerializable()));
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final PartnerUser[] newArray(int v) {
            return new PartnerUser[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    private final Date connectedAt;
    private final ForPartner forPartner;
    private final String groupUserToken;
    private final Boolean hasSignedUp;
    private final Long id;
    private final PartnerAccount kakaoAccount;
    private final Map properties;
    private final Date synchedAt;

    static {
        PartnerUser.CREATOR = new Creator();
    }

    public PartnerUser(Long long0, Map map0, PartnerAccount partnerAccount0, String s, Boolean boolean0, ForPartner forPartner0, Date date0, Date date1) {
        super();
        this.id = long0;
        this.properties = map0;
        this.kakaoAccount = partnerAccount0;
        this.groupUserToken = s;
        this.hasSignedUp = boolean0;
        this.forPartner = forPartner0;
        this.connectedAt = date0;
        this.synchedAt = date1;
    }

    public final Long component1() {
        return this.id;
    }

    public final Map component2() {
        return this.properties;
    }

    public final PartnerAccount component3() {
        return this.kakaoAccount;
    }

    public final String component4() {
        return this.groupUserToken;
    }

    public final Boolean component5() {
        return this.hasSignedUp;
    }

    public final ForPartner component6() {
        return this.forPartner;
    }

    public final Date component7() {
        return this.connectedAt;
    }

    public final Date component8() {
        return this.synchedAt;
    }

    public final PartnerUser copy(Long long0, Map map0, PartnerAccount partnerAccount0, String s, Boolean boolean0, ForPartner forPartner0, Date date0, Date date1) {
        return new PartnerUser(long0, map0, partnerAccount0, s, boolean0, forPartner0, date0, date1);
    }

    public static PartnerUser copy$default(PartnerUser partnerUser0, Long long0, Map map0, PartnerAccount partnerAccount0, String s, Boolean boolean0, ForPartner forPartner0, Date date0, Date date1, int v, Object object0) {
        Long long1 = (v & 1) == 0 ? long0 : partnerUser0.id;
        Map map1 = (v & 2) == 0 ? map0 : partnerUser0.properties;
        PartnerAccount partnerAccount1 = (v & 4) == 0 ? partnerAccount0 : partnerUser0.kakaoAccount;
        String s1 = (v & 8) == 0 ? s : partnerUser0.groupUserToken;
        Boolean boolean1 = (v & 16) == 0 ? boolean0 : partnerUser0.hasSignedUp;
        ForPartner forPartner1 = (v & 0x20) == 0 ? forPartner0 : partnerUser0.forPartner;
        Date date2 = (v & 0x40) == 0 ? date0 : partnerUser0.connectedAt;
        return (v & 0x80) == 0 ? partnerUser0.copy(long1, map1, partnerAccount1, s1, boolean1, forPartner1, date2, date1) : partnerUser0.copy(long1, map1, partnerAccount1, s1, boolean1, forPartner1, date2, partnerUser0.synchedAt);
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
        if(!(object0 instanceof PartnerUser)) {
            return false;
        }
        if(!A.areEqual(this.id, ((PartnerUser)object0).id)) {
            return false;
        }
        if(!A.areEqual(this.properties, ((PartnerUser)object0).properties)) {
            return false;
        }
        if(!A.areEqual(this.kakaoAccount, ((PartnerUser)object0).kakaoAccount)) {
            return false;
        }
        if(!A.areEqual(this.groupUserToken, ((PartnerUser)object0).groupUserToken)) {
            return false;
        }
        if(!A.areEqual(this.hasSignedUp, ((PartnerUser)object0).hasSignedUp)) {
            return false;
        }
        if(!A.areEqual(this.forPartner, ((PartnerUser)object0).forPartner)) {
            return false;
        }
        return A.areEqual(this.connectedAt, ((PartnerUser)object0).connectedAt) ? A.areEqual(this.synchedAt, ((PartnerUser)object0).synchedAt) : false;
    }

    public final Date getConnectedAt() {
        return this.connectedAt;
    }

    public final ForPartner getForPartner() {
        return this.forPartner;
    }

    public final String getGroupUserToken() {
        return this.groupUserToken;
    }

    public final Boolean getHasSignedUp() {
        return this.hasSignedUp;
    }

    public final Long getId() {
        return this.id;
    }

    public final PartnerAccount getKakaoAccount() {
        return this.kakaoAccount;
    }

    public final Map getProperties() {
        return this.properties;
    }

    public final Date getSynchedAt() {
        return this.synchedAt;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.id == null ? 0 : this.id.hashCode();
        int v2 = this.properties == null ? 0 : this.properties.hashCode();
        int v3 = this.kakaoAccount == null ? 0 : this.kakaoAccount.hashCode();
        int v4 = this.groupUserToken == null ? 0 : this.groupUserToken.hashCode();
        int v5 = this.hasSignedUp == null ? 0 : this.hasSignedUp.hashCode();
        int v6 = this.forPartner == null ? 0 : this.forPartner.hashCode();
        int v7 = this.connectedAt == null ? 0 : this.connectedAt.hashCode();
        Date date0 = this.synchedAt;
        if(date0 != null) {
            v = date0.hashCode();
        }
        return ((((((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v5) * 0x1F + v6) * 0x1F + v7) * 0x1F + v;
    }

    @Override
    public String toString() {
        return "PartnerUser(id=" + this.id + ", properties=" + this.properties + ", kakaoAccount=" + this.kakaoAccount + ", groupUserToken=" + this.groupUserToken + ", hasSignedUp=" + this.hasSignedUp + ", forPartner=" + this.forPartner + ", connectedAt=" + this.connectedAt + ", synchedAt=" + this.synchedAt + ')';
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
        Map map0 = this.properties;
        if(map0 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            parcel0.writeInt(map0.size());
            for(Object object0: map0.entrySet()) {
                parcel0.writeString(((String)((Map.Entry)object0).getKey()));
                parcel0.writeString(((String)((Map.Entry)object0).getValue()));
            }
        }
        PartnerAccount partnerAccount0 = this.kakaoAccount;
        if(partnerAccount0 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            partnerAccount0.writeToParcel(parcel0, v);
        }
        parcel0.writeString(this.groupUserToken);
        Boolean boolean0 = this.hasSignedUp;
        if(boolean0 == null) {
            parcel0.writeInt(0);
        }
        else {
            a.B(parcel0, 1, boolean0);
        }
        ForPartner forPartner0 = this.forPartner;
        if(forPartner0 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            forPartner0.writeToParcel(parcel0, v);
        }
        parcel0.writeSerializable(this.connectedAt);
        parcel0.writeSerializable(this.synchedAt);
    }
}

