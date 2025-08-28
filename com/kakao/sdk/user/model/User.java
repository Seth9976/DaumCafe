package com.kakao.sdk.user.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0002\u0012\u0014\u0010\u0006\u001A\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\n\u0012\b\u0010\f\u001A\u0004\u0018\u00010\n\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\r\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u0012\u0010\u0011\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u001E\u0010\u0013\u001A\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u00C6\u0003\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001A\u0004\u0018\u00010\u0007H\u00C6\u0003\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001A\u0004\u0018\u00010\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001A\u0004\u0018\u00010\nH\u00C6\u0003\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u0012\u0010\u001B\u001A\u0004\u0018\u00010\nH\u00C6\u0003\u00A2\u0006\u0004\b\u001B\u0010\u001AJ\u0012\u0010\u001C\u001A\u0004\u0018\u00010\rH\u00C6\u0003\u00A2\u0006\u0004\b\u001C\u0010\u001DJp\u0010\u001E\u001A\u00020\u00002\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u00022\u0016\b\u0002\u0010\u0006\u001A\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000E\u001A\u0004\u0018\u00010\rH\u00C6\u0001\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\u0010\u0010 \u001A\u00020\u0005H\u00D6\u0001\u00A2\u0006\u0004\b \u0010\u0018J\u0010\u0010\"\u001A\u00020!H\u00D6\u0001\u00A2\u0006\u0004\b\"\u0010#J\u001A\u0010&\u001A\u00020\r2\b\u0010%\u001A\u0004\u0018\u00010$H\u00D6\u0003\u00A2\u0006\u0004\b&\u0010\'J\u0010\u0010(\u001A\u00020!H\u00D6\u0001\u00A2\u0006\u0004\b(\u0010#J \u0010-\u001A\u00020,2\u0006\u0010*\u001A\u00020)2\u0006\u0010+\u001A\u00020!H\u00D6\u0001\u00A2\u0006\u0004\b-\u0010.R\u0019\u0010\u0003\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u0010/\u001A\u0004\b0\u0010\u0012R%\u0010\u0006\u001A\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006\u00A2\u0006\f\n\u0004\b\u0006\u00101\u001A\u0004\b2\u0010\u0014R\u0019\u0010\b\u001A\u0004\u0018\u00010\u00078\u0006\u00A2\u0006\f\n\u0004\b\b\u00103\u001A\u0004\b4\u0010\u0016R\u0019\u0010\t\u001A\u0004\u0018\u00010\u00058\u0006\u00A2\u0006\f\n\u0004\b\t\u00105\u001A\u0004\b6\u0010\u0018R\u0019\u0010\u000B\u001A\u0004\u0018\u00010\n8\u0006\u00A2\u0006\f\n\u0004\b\u000B\u00107\u001A\u0004\b8\u0010\u001AR\u0019\u0010\f\u001A\u0004\u0018\u00010\n8\u0006\u00A2\u0006\f\n\u0004\b\f\u00107\u001A\u0004\b9\u0010\u001AR\u0019\u0010\u000E\u001A\u0004\u0018\u00010\r8\u0006\u00A2\u0006\f\n\u0004\b\u000E\u0010:\u001A\u0004\b;\u0010\u001D\u00A8\u0006<"}, d2 = {"Lcom/kakao/sdk/user/model/User;", "Landroid/os/Parcelable;", "", "id", "", "", "properties", "Lcom/kakao/sdk/user/model/Account;", "kakaoAccount", "groupUserToken", "Ljava/util/Date;", "connectedAt", "synchedAt", "", "hasSignedUp", "<init>", "(Ljava/lang/Long;Ljava/util/Map;Lcom/kakao/sdk/user/model/Account;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/Long;", "component2", "()Ljava/util/Map;", "component3", "()Lcom/kakao/sdk/user/model/Account;", "component4", "()Ljava/lang/String;", "component5", "()Ljava/util/Date;", "component6", "component7", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/Long;Ljava/util/Map;Lcom/kakao/sdk/user/model/Account;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/Boolean;)Lcom/kakao/sdk/user/model/User;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/Long;", "getId", "Ljava/util/Map;", "getProperties", "Lcom/kakao/sdk/user/model/Account;", "getKakaoAccount", "Ljava/lang/String;", "getGroupUserToken", "Ljava/util/Date;", "getConnectedAt", "getSynchedAt", "Ljava/lang/Boolean;", "getHasSignedUp", "user_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class User implements Parcelable {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final User createFromParcel(Parcel parcel0) {
            LinkedHashMap linkedHashMap0;
            A.checkNotNullParameter(parcel0, "parcel");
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
            Object object0 = parcel0.readInt() == 0 ? null : Account.CREATOR.createFromParcel(parcel0);
            String s = parcel0.readString();
            Serializable serializable0 = parcel0.readSerializable();
            Serializable serializable1 = parcel0.readSerializable();
            if(parcel0.readInt() == 0) {
                return new User(long0, linkedHashMap0, ((Account)object0), s, ((Date)serializable0), ((Date)serializable1), null);
            }
            if(parcel0.readInt() != 0) {
                z = true;
            }
            return new User(long0, linkedHashMap0, ((Account)object0), s, ((Date)serializable0), ((Date)serializable1), Boolean.valueOf(z));
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final User[] newArray(int v) {
            return new User[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    private final Date connectedAt;
    private final String groupUserToken;
    private final Boolean hasSignedUp;
    private final Long id;
    private final Account kakaoAccount;
    private final Map properties;
    private final Date synchedAt;

    static {
        User.CREATOR = new Creator();
    }

    public User(Long long0, Map map0, Account account0, String s, Date date0, Date date1, Boolean boolean0) {
        super();
        this.id = long0;
        this.properties = map0;
        this.kakaoAccount = account0;
        this.groupUserToken = s;
        this.connectedAt = date0;
        this.synchedAt = date1;
        this.hasSignedUp = boolean0;
    }

    public final Long component1() {
        return this.id;
    }

    public final Map component2() {
        return this.properties;
    }

    public final Account component3() {
        return this.kakaoAccount;
    }

    public final String component4() {
        return this.groupUserToken;
    }

    public final Date component5() {
        return this.connectedAt;
    }

    public final Date component6() {
        return this.synchedAt;
    }

    public final Boolean component7() {
        return this.hasSignedUp;
    }

    public final User copy(Long long0, Map map0, Account account0, String s, Date date0, Date date1, Boolean boolean0) {
        return new User(long0, map0, account0, s, date0, date1, boolean0);
    }

    public static User copy$default(User user0, Long long0, Map map0, Account account0, String s, Date date0, Date date1, Boolean boolean0, int v, Object object0) {
        if((v & 1) != 0) {
            long0 = user0.id;
        }
        if((v & 2) != 0) {
            map0 = user0.properties;
        }
        if((v & 4) != 0) {
            account0 = user0.kakaoAccount;
        }
        if((v & 8) != 0) {
            s = user0.groupUserToken;
        }
        if((v & 16) != 0) {
            date0 = user0.connectedAt;
        }
        if((v & 0x20) != 0) {
            date1 = user0.synchedAt;
        }
        if((v & 0x40) != 0) {
            boolean0 = user0.hasSignedUp;
        }
        return user0.copy(long0, map0, account0, s, date0, date1, boolean0);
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
        if(!(object0 instanceof User)) {
            return false;
        }
        if(!A.areEqual(this.id, ((User)object0).id)) {
            return false;
        }
        if(!A.areEqual(this.properties, ((User)object0).properties)) {
            return false;
        }
        if(!A.areEqual(this.kakaoAccount, ((User)object0).kakaoAccount)) {
            return false;
        }
        if(!A.areEqual(this.groupUserToken, ((User)object0).groupUserToken)) {
            return false;
        }
        if(!A.areEqual(this.connectedAt, ((User)object0).connectedAt)) {
            return false;
        }
        return A.areEqual(this.synchedAt, ((User)object0).synchedAt) ? A.areEqual(this.hasSignedUp, ((User)object0).hasSignedUp) : false;
    }

    public final Date getConnectedAt() {
        return this.connectedAt;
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

    public final Account getKakaoAccount() {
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
        int v5 = this.connectedAt == null ? 0 : this.connectedAt.hashCode();
        int v6 = this.synchedAt == null ? 0 : this.synchedAt.hashCode();
        Boolean boolean0 = this.hasSignedUp;
        if(boolean0 != null) {
            v = boolean0.hashCode();
        }
        return (((((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v5) * 0x1F + v6) * 0x1F + v;
    }

    @Override
    public String toString() {
        return "User(id=" + this.id + ", properties=" + this.properties + ", kakaoAccount=" + this.kakaoAccount + ", groupUserToken=" + this.groupUserToken + ", connectedAt=" + this.connectedAt + ", synchedAt=" + this.synchedAt + ", hasSignedUp=" + this.hasSignedUp + ')';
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
        Account account0 = this.kakaoAccount;
        if(account0 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            account0.writeToParcel(parcel0, v);
        }
        parcel0.writeString(this.groupUserToken);
        parcel0.writeSerializable(this.connectedAt);
        parcel0.writeSerializable(this.synchedAt);
        Boolean boolean0 = this.hasSignedUp;
        if(boolean0 == null) {
            parcel0.writeInt(0);
            return;
        }
        a.B(parcel0, 1, boolean0);
    }
}

