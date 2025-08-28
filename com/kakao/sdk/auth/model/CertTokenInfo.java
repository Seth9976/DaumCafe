package com.kakao.sdk.auth.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001A\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000BJ$\u0010\f\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000E\u001A\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000E\u0010\u000BJ\u0010\u0010\u0010\u001A\u00020\u000FHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001A\u0010\u0015\u001A\u00020\u00142\b\u0010\u0013\u001A\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001A\u00020\u000FHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0011J \u0010\u001C\u001A\u00020\u001B2\u0006\u0010\u0019\u001A\u00020\u00182\u0006\u0010\u001A\u001A\u00020\u000FHÖ\u0001¢\u0006\u0004\b\u001C\u0010\u001DR\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001E\u001A\u0004\b\u001F\u0010\tR\u0017\u0010\u0005\u001A\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001A\u0004\b!\u0010\u000B¨\u0006\""}, d2 = {"Lcom/kakao/sdk/auth/model/CertTokenInfo;", "Landroid/os/Parcelable;", "Lcom/kakao/sdk/auth/model/OAuthToken;", "token", "", "txId", "<init>", "(Lcom/kakao/sdk/auth/model/OAuthToken;Ljava/lang/String;)V", "component1", "()Lcom/kakao/sdk/auth/model/OAuthToken;", "component2", "()Ljava/lang/String;", "copy", "(Lcom/kakao/sdk/auth/model/OAuthToken;Ljava/lang/String;)Lcom/kakao/sdk/auth/model/CertTokenInfo;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lcom/kakao/sdk/auth/model/OAuthToken;", "getToken", "Ljava/lang/String;", "getTxId", "auth_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class CertTokenInfo implements Parcelable {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final CertTokenInfo createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return new CertTokenInfo(((OAuthToken)OAuthToken.CREATOR.createFromParcel(parcel0)), parcel0.readString());
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final CertTokenInfo[] newArray(int v) {
            return new CertTokenInfo[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    private final OAuthToken token;
    private final String txId;

    static {
        CertTokenInfo.CREATOR = new Creator();
    }

    public CertTokenInfo(OAuthToken oAuthToken0, String s) {
        A.checkNotNullParameter(oAuthToken0, "token");
        A.checkNotNullParameter(s, "txId");
        super();
        this.token = oAuthToken0;
        this.txId = s;
    }

    public final OAuthToken component1() {
        return this.token;
    }

    public final String component2() {
        return this.txId;
    }

    public final CertTokenInfo copy(OAuthToken oAuthToken0, String s) {
        A.checkNotNullParameter(oAuthToken0, "token");
        A.checkNotNullParameter(s, "txId");
        return new CertTokenInfo(oAuthToken0, s);
    }

    public static CertTokenInfo copy$default(CertTokenInfo certTokenInfo0, OAuthToken oAuthToken0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            oAuthToken0 = certTokenInfo0.token;
        }
        if((v & 2) != 0) {
            s = certTokenInfo0.txId;
        }
        return certTokenInfo0.copy(oAuthToken0, s);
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
        if(!(object0 instanceof CertTokenInfo)) {
            return false;
        }
        return A.areEqual(this.token, ((CertTokenInfo)object0).token) ? A.areEqual(this.txId, ((CertTokenInfo)object0).txId) : false;
    }

    public final OAuthToken getToken() {
        return this.token;
    }

    public final String getTxId() {
        return this.txId;
    }

    @Override
    public int hashCode() {
        return this.txId.hashCode() + this.token.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("CertTokenInfo(token=");
        stringBuilder0.append(this.token);
        stringBuilder0.append(", txId=");
        return j0.q(stringBuilder0, this.txId, ')');
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "out");
        this.token.writeToParcel(parcel0, v);
        parcel0.writeString(this.txId);
    }
}

