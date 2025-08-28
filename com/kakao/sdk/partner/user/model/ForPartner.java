package com.kakao.sdk.partner.user.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\u000E\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001A\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000B\u001A\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000B\u0010\fJ\u0012\u0010\r\u001A\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ4\u0010\u000E\u001A\u00020\u00002\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u000E\u0010\u000FJ\u0010\u0010\u0010\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0011\u001A\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001A\u0010\u0016\u001A\u00020\u00152\b\u0010\u0014\u001A\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001A\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0012J \u0010\u001D\u001A\u00020\u001C2\u0006\u0010\u001A\u001A\u00020\u00192\u0006\u0010\u001B\u001A\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001D\u0010\u001ER\u0019\u0010\u0003\u001A\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001F\u001A\u0004\b \u0010\nR\u0019\u0010\u0005\u001A\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001A\u0004\b\"\u0010\fR\u0019\u0010\u0006\u001A\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010!\u001A\u0004\b#\u0010\f¨\u0006$"}, d2 = {"Lcom/kakao/sdk/partner/user/model/ForPartner;", "Landroid/os/Parcelable;", "", "uuid", "", "remainingInviteCount", "remainingGroupMsgCount", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/kakao/sdk/partner/user/model/ForPartner;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getUuid", "Ljava/lang/Integer;", "getRemainingInviteCount", "getRemainingGroupMsgCount", "partner-user_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class ForPartner implements Parcelable {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final ForPartner createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            String s = parcel0.readString();
            Integer integer0 = null;
            Integer integer1 = parcel0.readInt() == 0 ? null : parcel0.readInt();
            if(parcel0.readInt() != 0) {
                integer0 = parcel0.readInt();
            }
            return new ForPartner(s, integer1, integer0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final ForPartner[] newArray(int v) {
            return new ForPartner[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    private final Integer remainingGroupMsgCount;
    private final Integer remainingInviteCount;
    private final String uuid;

    static {
        ForPartner.CREATOR = new Creator();
    }

    public ForPartner(String s, Integer integer0, Integer integer1) {
        super();
        this.uuid = s;
        this.remainingInviteCount = integer0;
        this.remainingGroupMsgCount = integer1;
    }

    public final String component1() {
        return this.uuid;
    }

    public final Integer component2() {
        return this.remainingInviteCount;
    }

    public final Integer component3() {
        return this.remainingGroupMsgCount;
    }

    public final ForPartner copy(String s, Integer integer0, Integer integer1) {
        return new ForPartner(s, integer0, integer1);
    }

    public static ForPartner copy$default(ForPartner forPartner0, String s, Integer integer0, Integer integer1, int v, Object object0) {
        if((v & 1) != 0) {
            s = forPartner0.uuid;
        }
        if((v & 2) != 0) {
            integer0 = forPartner0.remainingInviteCount;
        }
        if((v & 4) != 0) {
            integer1 = forPartner0.remainingGroupMsgCount;
        }
        return forPartner0.copy(s, integer0, integer1);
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
        if(!(object0 instanceof ForPartner)) {
            return false;
        }
        if(!A.areEqual(this.uuid, ((ForPartner)object0).uuid)) {
            return false;
        }
        return A.areEqual(this.remainingInviteCount, ((ForPartner)object0).remainingInviteCount) ? A.areEqual(this.remainingGroupMsgCount, ((ForPartner)object0).remainingGroupMsgCount) : false;
    }

    public final Integer getRemainingGroupMsgCount() {
        return this.remainingGroupMsgCount;
    }

    public final Integer getRemainingInviteCount() {
        return this.remainingInviteCount;
    }

    public final String getUuid() {
        return this.uuid;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.uuid == null ? 0 : this.uuid.hashCode();
        int v2 = this.remainingInviteCount == null ? 0 : this.remainingInviteCount.hashCode();
        Integer integer0 = this.remainingGroupMsgCount;
        if(integer0 != null) {
            v = integer0.hashCode();
        }
        return (v1 * 0x1F + v2) * 0x1F + v;
    }

    @Override
    public String toString() {
        return "ForPartner(uuid=" + this.uuid + ", remainingInviteCount=" + this.remainingInviteCount + ", remainingGroupMsgCount=" + this.remainingGroupMsgCount + ')';
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "out");
        parcel0.writeString(this.uuid);
        Integer integer0 = this.remainingInviteCount;
        if(integer0 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            parcel0.writeInt(((int)integer0));
        }
        Integer integer1 = this.remainingGroupMsgCount;
        if(integer1 == null) {
            parcel0.writeInt(0);
            return;
        }
        parcel0.writeInt(1);
        parcel0.writeInt(((int)integer1));
    }
}

