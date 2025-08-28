package com.kakao.sdk.partner.user.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003B\u0017\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001A\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000BJ\u0010\u0010\f\u001A\u00020\u0006HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ$\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u000E\u0010\u000FJ\u0010\u0010\u0010\u001A\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0010\u0010\rJ\u0010\u0010\u0012\u001A\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001A\u0010\u0017\u001A\u00020\u00162\b\u0010\u0015\u001A\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001A\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0013J \u0010\u001E\u001A\u00020\u001D2\u0006\u0010\u001B\u001A\u00020\u001A2\u0006\u0010\u001C\u001A\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u001E\u0010\u001FR\u0017\u0010\u0005\u001A\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001A\u0004\b!\u0010\u000BR\u0017\u0010\u0007\u001A\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\"\u001A\u0004\b#\u0010\r¨\u0006$"}, d2 = {"Lcom/kakao/sdk/partner/user/model/AgeAuthError;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Landroid/os/Parcelable;", "Lcom/kakao/sdk/partner/user/model/AgeAuthErrorCause;", "reason", "", "msg", "<init>", "(Lcom/kakao/sdk/partner/user/model/AgeAuthErrorCause;Ljava/lang/String;)V", "component1", "()Lcom/kakao/sdk/partner/user/model/AgeAuthErrorCause;", "component2", "()Ljava/lang/String;", "copy", "(Lcom/kakao/sdk/partner/user/model/AgeAuthErrorCause;Ljava/lang/String;)Lcom/kakao/sdk/partner/user/model/AgeAuthError;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lcom/kakao/sdk/partner/user/model/AgeAuthErrorCause;", "getReason", "Ljava/lang/String;", "getMsg", "partner-user_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class AgeAuthError extends RuntimeException implements Parcelable {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final AgeAuthError createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return new AgeAuthError(AgeAuthErrorCause.valueOf(parcel0.readString()), parcel0.readString());
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final AgeAuthError[] newArray(int v) {
            return new AgeAuthError[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    private final String msg;
    private final AgeAuthErrorCause reason;

    static {
        AgeAuthError.CREATOR = new Creator();
    }

    public AgeAuthError(AgeAuthErrorCause ageAuthErrorCause0, String s) {
        A.checkNotNullParameter(ageAuthErrorCause0, "reason");
        A.checkNotNullParameter(s, "msg");
        super(s);
        this.reason = ageAuthErrorCause0;
        this.msg = s;
    }

    public final AgeAuthErrorCause component1() {
        return this.reason;
    }

    public final String component2() {
        return this.msg;
    }

    public final AgeAuthError copy(AgeAuthErrorCause ageAuthErrorCause0, String s) {
        A.checkNotNullParameter(ageAuthErrorCause0, "reason");
        A.checkNotNullParameter(s, "msg");
        return new AgeAuthError(ageAuthErrorCause0, s);
    }

    public static AgeAuthError copy$default(AgeAuthError ageAuthError0, AgeAuthErrorCause ageAuthErrorCause0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            ageAuthErrorCause0 = ageAuthError0.reason;
        }
        if((v & 2) != 0) {
            s = ageAuthError0.msg;
        }
        return ageAuthError0.copy(ageAuthErrorCause0, s);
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
        if(!(object0 instanceof AgeAuthError)) {
            return false;
        }
        return this.reason == ((AgeAuthError)object0).reason ? A.areEqual(this.msg, ((AgeAuthError)object0).msg) : false;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final AgeAuthErrorCause getReason() {
        return this.reason;
    }

    @Override
    public int hashCode() {
        return this.msg.hashCode() + this.reason.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("AgeAuthError(reason=");
        stringBuilder0.append(this.reason);
        stringBuilder0.append(", msg=");
        return j0.q(stringBuilder0, this.msg, ')');
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "out");
        parcel0.writeString(this.reason.name());
        parcel0.writeString(this.msg);
    }
}

