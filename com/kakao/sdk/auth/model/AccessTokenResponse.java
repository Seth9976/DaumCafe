package com.kakao.sdk.auth.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import kotlin.Metadata;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import r6.c;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001A\u00020\u0002\u0012\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u0002\u00A2\u0006\u0004\b\r\u0010\u000EJ\u0010\u0010\u000F\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u0012\u0010\u0011\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001A\u00020\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001A\u0004\u0018\u00010\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0016\u0010\u0010J\u0010\u0010\u0017\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0017\u0010\u0010J\u0012\u0010\u0018\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0018\u0010\u0010J\u0012\u0010\u0019\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0019\u0010\u0010J\u0012\u0010\u001A\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u001A\u0010\u0010Jv\u0010\u001B\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001A\u00020\u00052\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u00022\b\b\u0002\u0010\t\u001A\u00020\u00022\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u0002H\u00C6\u0001\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\u0010\u0010\u001D\u001A\u00020\u0002H\u00D6\u0001\u00A2\u0006\u0004\b\u001D\u0010\u0010J\u0010\u0010\u001F\u001A\u00020\u001EH\u00D6\u0001\u00A2\u0006\u0004\b\u001F\u0010 J\u001A\u0010$\u001A\u00020#2\b\u0010\"\u001A\u0004\u0018\u00010!H\u00D6\u0003\u00A2\u0006\u0004\b$\u0010%J\u0010\u0010&\u001A\u00020\u001EH\u00D6\u0001\u00A2\u0006\u0004\b&\u0010 J \u0010+\u001A\u00020*2\u0006\u0010(\u001A\u00020\'2\u0006\u0010)\u001A\u00020\u001EH\u00D6\u0001\u00A2\u0006\u0004\b+\u0010,R\u0017\u0010\u0003\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u0010-\u001A\u0004\b.\u0010\u0010R\u0019\u0010\u0004\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0004\u0010-\u001A\u0004\b/\u0010\u0010R\u001A\u0010\u0006\u001A\u00020\u00058\u0006X\u0087\u0004\u00A2\u0006\f\n\u0004\b\u0006\u00100\u001A\u0004\b1\u0010\u0013R\u0019\u0010\u0007\u001A\u0004\u0018\u00010\u00058\u0006\u00A2\u0006\f\n\u0004\b\u0007\u00102\u001A\u0004\b3\u0010\u0015R\u0019\u0010\b\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\b\u0010-\u001A\u0004\b4\u0010\u0010R\u0017\u0010\t\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\t\u0010-\u001A\u0004\b5\u0010\u0010R\u0019\u0010\n\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\n\u0010-\u001A\u0004\b6\u0010\u0010R\"\u0010\u000B\u001A\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00A2\u0006\u0012\n\u0004\b\u000B\u0010-\u0012\u0004\b8\u00109\u001A\u0004\b7\u0010\u0010R\u0019\u0010\f\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\f\u0010-\u001A\u0004\b:\u0010\u0010\u00A8\u0006;"}, d2 = {"Lcom/kakao/sdk/auth/model/AccessTokenResponse;", "Landroid/os/Parcelable;", "", "accessToken", "refreshToken", "", "accessTokenExpiresIn", "refreshTokenExpiresIn", "idToken", "tokenType", "scope", "scopes", "txId", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()J", "component4", "()Ljava/lang/Long;", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/kakao/sdk/auth/model/AccessTokenResponse;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getAccessToken", "getRefreshToken", "J", "getAccessTokenExpiresIn", "Ljava/lang/Long;", "getRefreshTokenExpiresIn", "getIdToken", "getTokenType", "getScope", "getScopes", "getScopes$annotations", "()V", "getTxId", "auth_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class AccessTokenResponse implements Parcelable {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final AccessTokenResponse createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            String s = parcel0.readString();
            String s1 = parcel0.readString();
            long v = parcel0.readLong();
            return parcel0.readInt() == 0 ? new AccessTokenResponse(s, s1, v, null, parcel0.readString(), parcel0.readString(), parcel0.readString(), parcel0.readString(), parcel0.readString()) : new AccessTokenResponse(s, s1, v, parcel0.readLong(), parcel0.readString(), parcel0.readString(), parcel0.readString(), parcel0.readString(), parcel0.readString());
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final AccessTokenResponse[] newArray(int v) {
            return new AccessTokenResponse[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    private final String accessToken;
    @c("expires_in")
    private final long accessTokenExpiresIn;
    private final String idToken;
    private final String refreshToken;
    private final Long refreshTokenExpiresIn;
    private final String scope;
    private final String scopes;
    private final String tokenType;
    private final String txId;

    static {
        AccessTokenResponse.CREATOR = new Creator();
    }

    public AccessTokenResponse(String s, String s1, long v, Long long0, String s2, String s3, String s4, String s5, String s6) {
        A.checkNotNullParameter(s, "accessToken");
        A.checkNotNullParameter(s3, "tokenType");
        super();
        this.accessToken = s;
        this.refreshToken = s1;
        this.accessTokenExpiresIn = v;
        this.refreshTokenExpiresIn = long0;
        this.idToken = s2;
        this.tokenType = s3;
        this.scope = s4;
        this.scopes = s5;
        this.txId = s6;
    }

    public AccessTokenResponse(String s, String s1, long v, Long long0, String s2, String s3, String s4, String s5, String s6, int v1, s s7) {
        this(s, ((v1 & 2) == 0 ? s1 : null), v, ((v1 & 8) == 0 ? long0 : null), ((v1 & 16) == 0 ? s2 : null), s3, ((v1 & 0x40) == 0 ? s4 : null), ((v1 & 0x80) == 0 ? s5 : null), ((v1 & 0x100) == 0 ? s6 : null));
    }

    public final String component1() {
        return this.accessToken;
    }

    public final String component2() {
        return this.refreshToken;
    }

    public final long component3() {
        return this.accessTokenExpiresIn;
    }

    public final Long component4() {
        return this.refreshTokenExpiresIn;
    }

    public final String component5() {
        return this.idToken;
    }

    public final String component6() {
        return this.tokenType;
    }

    public final String component7() {
        return this.scope;
    }

    public final String component8() {
        return this.scopes;
    }

    public final String component9() {
        return this.txId;
    }

    public final AccessTokenResponse copy(String s, String s1, long v, Long long0, String s2, String s3, String s4, String s5, String s6) {
        A.checkNotNullParameter(s, "accessToken");
        A.checkNotNullParameter(s3, "tokenType");
        return new AccessTokenResponse(s, s1, v, long0, s2, s3, s4, s5, s6);
    }

    public static AccessTokenResponse copy$default(AccessTokenResponse accessTokenResponse0, String s, String s1, long v, Long long0, String s2, String s3, String s4, String s5, String s6, int v1, Object object0) {
        String s7 = (v1 & 1) == 0 ? s : accessTokenResponse0.accessToken;
        String s8 = (v1 & 2) == 0 ? s1 : accessTokenResponse0.refreshToken;
        long v2 = (v1 & 4) == 0 ? v : accessTokenResponse0.accessTokenExpiresIn;
        Long long1 = (v1 & 8) == 0 ? long0 : accessTokenResponse0.refreshTokenExpiresIn;
        String s9 = (v1 & 16) == 0 ? s2 : accessTokenResponse0.idToken;
        String s10 = (v1 & 0x20) == 0 ? s3 : accessTokenResponse0.tokenType;
        String s11 = (v1 & 0x40) == 0 ? s4 : accessTokenResponse0.scope;
        String s12 = (v1 & 0x80) == 0 ? s5 : accessTokenResponse0.scopes;
        return (v1 & 0x100) == 0 ? accessTokenResponse0.copy(s7, s8, v2, long1, s9, s10, s11, s12, s6) : accessTokenResponse0.copy(s7, s8, v2, long1, s9, s10, s11, s12, accessTokenResponse0.txId);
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
        if(!(object0 instanceof AccessTokenResponse)) {
            return false;
        }
        if(!A.areEqual(this.accessToken, ((AccessTokenResponse)object0).accessToken)) {
            return false;
        }
        if(!A.areEqual(this.refreshToken, ((AccessTokenResponse)object0).refreshToken)) {
            return false;
        }
        if(this.accessTokenExpiresIn != ((AccessTokenResponse)object0).accessTokenExpiresIn) {
            return false;
        }
        if(!A.areEqual(this.refreshTokenExpiresIn, ((AccessTokenResponse)object0).refreshTokenExpiresIn)) {
            return false;
        }
        if(!A.areEqual(this.idToken, ((AccessTokenResponse)object0).idToken)) {
            return false;
        }
        if(!A.areEqual(this.tokenType, ((AccessTokenResponse)object0).tokenType)) {
            return false;
        }
        if(!A.areEqual(this.scope, ((AccessTokenResponse)object0).scope)) {
            return false;
        }
        return A.areEqual(this.scopes, ((AccessTokenResponse)object0).scopes) ? A.areEqual(this.txId, ((AccessTokenResponse)object0).txId) : false;
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final long getAccessTokenExpiresIn() {
        return this.accessTokenExpiresIn;
    }

    public final String getIdToken() {
        return this.idToken;
    }

    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final Long getRefreshTokenExpiresIn() {
        return this.refreshTokenExpiresIn;
    }

    public final String getScope() {
        return this.scope;
    }

    public final String getScopes() {
        return this.scopes;
    }

    @f
    public static void getScopes$annotations() {
    }

    public final String getTokenType() {
        return this.tokenType;
    }

    public final String getTxId() {
        return this.txId;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = j0.e(((a.c((this.accessToken.hashCode() * 0x1F + (this.refreshToken == null ? 0 : this.refreshToken.hashCode())) * 0x1F, 0x1F, this.accessTokenExpiresIn) + (this.refreshTokenExpiresIn == null ? 0 : this.refreshTokenExpiresIn.hashCode())) * 0x1F + (this.idToken == null ? 0 : this.idToken.hashCode())) * 0x1F, 0x1F, this.tokenType);
        int v2 = this.scope == null ? 0 : this.scope.hashCode();
        int v3 = this.scopes == null ? 0 : this.scopes.hashCode();
        String s = this.txId;
        if(s != null) {
            v = s.hashCode();
        }
        return ((v1 + v2) * 0x1F + v3) * 0x1F + v;
    }

    @Override
    public String toString() {
        return "AccessTokenResponse(accessToken=" + this.accessToken + ", refreshToken=" + this.refreshToken + ", accessTokenExpiresIn=" + this.accessTokenExpiresIn + ", refreshTokenExpiresIn=" + this.refreshTokenExpiresIn + ", idToken=" + this.idToken + ", tokenType=" + this.tokenType + ", scope=" + this.scope + ", scopes=" + this.scopes + ", txId=" + this.txId + ')';
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "out");
        parcel0.writeString(this.accessToken);
        parcel0.writeString(this.refreshToken);
        parcel0.writeLong(this.accessTokenExpiresIn);
        Long long0 = this.refreshTokenExpiresIn;
        if(long0 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            parcel0.writeLong(((long)long0));
        }
        parcel0.writeString(this.idToken);
        parcel0.writeString(this.tokenType);
        parcel0.writeString(this.scope);
        parcel0.writeString(this.scopes);
        parcel0.writeString(this.txId);
    }
}

