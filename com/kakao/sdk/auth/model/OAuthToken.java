package com.kakao.sdk.auth.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import com.kakao.sdk.common.model.ClientError;
import com.kakao.sdk.common.model.ClientErrorCause;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.T;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u000F\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0087\b\u0018\u0000 12\u00020\u0001:\u00011BE\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0002\u0012\u0006\u0010\u0007\u001A\u00020\u0004\u0012\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\n\u001A\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t\u00A2\u0006\u0004\b\u000B\u0010\fJ\u0010\u0010\r\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\r\u0010\u000EJ\u0010\u0010\u000F\u001A\u00020\u0004H\u00C6\u0003\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u0010\u0010\u0011\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0011\u0010\u000EJ\u0010\u0010\u0012\u001A\u00020\u0004H\u00C6\u0003\u00A2\u0006\u0004\b\u0012\u0010\u0010J\u0012\u0010\u0013\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0013\u0010\u000EJ\u0018\u0010\u0014\u001A\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\tH\u00C6\u0003\u00A2\u0006\u0004\b\u0014\u0010\u0015JV\u0010\u0016\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u00022\b\b\u0002\u0010\u0007\u001A\u00020\u00042\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\n\u001A\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\tH\u00C6\u0001\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001A\u00020\u0002H\u00D6\u0001\u00A2\u0006\u0004\b\u0018\u0010\u000EJ\u0010\u0010\u001A\u001A\u00020\u0019H\u00D6\u0001\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u001A\u0010\u001F\u001A\u00020\u001E2\b\u0010\u001D\u001A\u0004\u0018\u00010\u001CH\u00D6\u0003\u00A2\u0006\u0004\b\u001F\u0010 J\u0010\u0010!\u001A\u00020\u0019H\u00D6\u0001\u00A2\u0006\u0004\b!\u0010\u001BJ \u0010&\u001A\u00020%2\u0006\u0010#\u001A\u00020\"2\u0006\u0010$\u001A\u00020\u0019H\u00D6\u0001\u00A2\u0006\u0004\b&\u0010\'R\u0017\u0010\u0003\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u0010(\u001A\u0004\b)\u0010\u000ER\u0017\u0010\u0005\u001A\u00020\u00048\u0006\u00A2\u0006\f\n\u0004\b\u0005\u0010*\u001A\u0004\b+\u0010\u0010R\u0017\u0010\u0006\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0006\u0010(\u001A\u0004\b,\u0010\u000ER\u0017\u0010\u0007\u001A\u00020\u00048\u0006\u00A2\u0006\f\n\u0004\b\u0007\u0010*\u001A\u0004\b-\u0010\u0010R\u0019\u0010\b\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\b\u0010(\u001A\u0004\b.\u0010\u000ER\u001F\u0010\n\u001A\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t8\u0006\u00A2\u0006\f\n\u0004\b\n\u0010/\u001A\u0004\b0\u0010\u0015\u00A8\u00062"}, d2 = {"Lcom/kakao/sdk/auth/model/OAuthToken;", "Landroid/os/Parcelable;", "", "accessToken", "Ljava/util/Date;", "accessTokenExpiresAt", "refreshToken", "refreshTokenExpiresAt", "idToken", "", "scopes", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/Date;", "component3", "component4", "component5", "component6", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/util/List;)Lcom/kakao/sdk/auth/model/OAuthToken;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getAccessToken", "Ljava/util/Date;", "getAccessTokenExpiresAt", "getRefreshToken", "getRefreshTokenExpiresAt", "getIdToken", "Ljava/util/List;", "getScopes", "Companion", "auth_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class OAuthToken implements Parcelable {
    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001A\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u00062\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0004¨\u0006\b"}, d2 = {"Lcom/kakao/sdk/auth/model/OAuthToken$Companion;", "", "()V", "fromResponse", "Lcom/kakao/sdk/auth/model/OAuthToken;", "response", "Lcom/kakao/sdk/auth/model/AccessTokenResponse;", "oldToken", "auth_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final OAuthToken fromResponse(AccessTokenResponse accessTokenResponse0, OAuthToken oAuthToken0) {
            Date date1;
            A.checkNotNullParameter(accessTokenResponse0, "response");
            String s = accessTokenResponse0.getAccessToken();
            Date date0 = new Date(accessTokenResponse0.getAccessTokenExpiresIn() * 1000L + new Date().getTime());
            String s1 = accessTokenResponse0.getRefreshToken();
            if(s1 == null) {
                s1 = oAuthToken0 == null ? null : oAuthToken0.getRefreshToken();
                if(s1 == null) {
                    throw new ClientError(ClientErrorCause.TokenNotFound, "Refresh token not found in the response.");
                }
            }
            if(accessTokenResponse0.getRefreshToken() == null) {
                date1 = oAuthToken0 == null ? null : oAuthToken0.getRefreshTokenExpiresAt();
                A.checkNotNull(date1);
            }
            else {
                Long long0 = accessTokenResponse0.getRefreshTokenExpiresIn();
                date1 = long0 == null ? null : new Date(long0.longValue() * 1000L + new Date().getTime());
                if(date1 == null) {
                    date1 = new Date();
                }
            }
            String s2 = accessTokenResponse0.getScope();
            List list0 = s2 == null ? null : T.split$default(s2, new String[]{" "}, false, 0, 6, null);
            if(list0 == null) {
                return oAuthToken0 == null ? new OAuthToken(s, date0, s1, date1, accessTokenResponse0.getIdToken(), null) : new OAuthToken(s, date0, s1, date1, accessTokenResponse0.getIdToken(), oAuthToken0.getScopes());
            }
            return new OAuthToken(s, date0, s1, date1, accessTokenResponse0.getIdToken(), list0);
        }

        public static OAuthToken fromResponse$default(Companion oAuthToken$Companion0, AccessTokenResponse accessTokenResponse0, OAuthToken oAuthToken0, int v, Object object0) {
            if((v & 2) != 0) {
                oAuthToken0 = null;
            }
            return oAuthToken$Companion0.fromResponse(accessTokenResponse0, oAuthToken0);
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final OAuthToken createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return new OAuthToken(parcel0.readString(), ((Date)parcel0.readSerializable()), parcel0.readString(), ((Date)parcel0.readSerializable()), parcel0.readString(), parcel0.createStringArrayList());
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final OAuthToken[] newArray(int v) {
            return new OAuthToken[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    public static final Companion Companion;
    private final String accessToken;
    private final Date accessTokenExpiresAt;
    private final String idToken;
    private final String refreshToken;
    private final Date refreshTokenExpiresAt;
    private final List scopes;

    static {
        OAuthToken.Companion = new Companion(null);
        OAuthToken.CREATOR = new Creator();
    }

    public OAuthToken(String s, Date date0, String s1, Date date1, String s2, List list0) {
        A.checkNotNullParameter(s, "accessToken");
        A.checkNotNullParameter(date0, "accessTokenExpiresAt");
        A.checkNotNullParameter(s1, "refreshToken");
        A.checkNotNullParameter(date1, "refreshTokenExpiresAt");
        super();
        this.accessToken = s;
        this.accessTokenExpiresAt = date0;
        this.refreshToken = s1;
        this.refreshTokenExpiresAt = date1;
        this.idToken = s2;
        this.scopes = list0;
    }

    public OAuthToken(String s, Date date0, String s1, Date date1, String s2, List list0, int v, s s3) {
        this(s, date0, s1, date1, ((v & 16) == 0 ? s2 : null), ((v & 0x20) == 0 ? list0 : null));
    }

    public final String component1() {
        return this.accessToken;
    }

    public final Date component2() {
        return this.accessTokenExpiresAt;
    }

    public final String component3() {
        return this.refreshToken;
    }

    public final Date component4() {
        return this.refreshTokenExpiresAt;
    }

    public final String component5() {
        return this.idToken;
    }

    public final List component6() {
        return this.scopes;
    }

    public final OAuthToken copy(String s, Date date0, String s1, Date date1, String s2, List list0) {
        A.checkNotNullParameter(s, "accessToken");
        A.checkNotNullParameter(date0, "accessTokenExpiresAt");
        A.checkNotNullParameter(s1, "refreshToken");
        A.checkNotNullParameter(date1, "refreshTokenExpiresAt");
        return new OAuthToken(s, date0, s1, date1, s2, list0);
    }

    public static OAuthToken copy$default(OAuthToken oAuthToken0, String s, Date date0, String s1, Date date1, String s2, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            s = oAuthToken0.accessToken;
        }
        if((v & 2) != 0) {
            date0 = oAuthToken0.accessTokenExpiresAt;
        }
        if((v & 4) != 0) {
            s1 = oAuthToken0.refreshToken;
        }
        if((v & 8) != 0) {
            date1 = oAuthToken0.refreshTokenExpiresAt;
        }
        if((v & 16) != 0) {
            s2 = oAuthToken0.idToken;
        }
        if((v & 0x20) != 0) {
            list0 = oAuthToken0.scopes;
        }
        return oAuthToken0.copy(s, date0, s1, date1, s2, list0);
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
        if(!(object0 instanceof OAuthToken)) {
            return false;
        }
        if(!A.areEqual(this.accessToken, ((OAuthToken)object0).accessToken)) {
            return false;
        }
        if(!A.areEqual(this.accessTokenExpiresAt, ((OAuthToken)object0).accessTokenExpiresAt)) {
            return false;
        }
        if(!A.areEqual(this.refreshToken, ((OAuthToken)object0).refreshToken)) {
            return false;
        }
        if(!A.areEqual(this.refreshTokenExpiresAt, ((OAuthToken)object0).refreshTokenExpiresAt)) {
            return false;
        }
        return A.areEqual(this.idToken, ((OAuthToken)object0).idToken) ? A.areEqual(this.scopes, ((OAuthToken)object0).scopes) : false;
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final Date getAccessTokenExpiresAt() {
        return this.accessTokenExpiresAt;
    }

    public final String getIdToken() {
        return this.idToken;
    }

    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final Date getRefreshTokenExpiresAt() {
        return this.refreshTokenExpiresAt;
    }

    public final List getScopes() {
        return this.scopes;
    }

    @Override
    public int hashCode() {
        int v = j0.e((this.accessTokenExpiresAt.hashCode() + this.accessToken.hashCode() * 0x1F) * 0x1F, 0x1F, this.refreshToken);
        int v1 = this.refreshTokenExpiresAt.hashCode();
        int v2 = 0;
        int v3 = this.idToken == null ? 0 : this.idToken.hashCode();
        List list0 = this.scopes;
        if(list0 != null) {
            v2 = list0.hashCode();
        }
        return ((v1 + v) * 0x1F + v3) * 0x1F + v2;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("OAuthToken(accessToken=");
        stringBuilder0.append(this.accessToken);
        stringBuilder0.append(", accessTokenExpiresAt=");
        stringBuilder0.append(this.accessTokenExpiresAt);
        stringBuilder0.append(", refreshToken=");
        stringBuilder0.append(this.refreshToken);
        stringBuilder0.append(", refreshTokenExpiresAt=");
        stringBuilder0.append(this.refreshTokenExpiresAt);
        stringBuilder0.append(", idToken=");
        stringBuilder0.append(this.idToken);
        stringBuilder0.append(", scopes=");
        return a.u(stringBuilder0, this.scopes, ')');
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "out");
        parcel0.writeString(this.accessToken);
        parcel0.writeSerializable(this.accessTokenExpiresAt);
        parcel0.writeString(this.refreshToken);
        parcel0.writeSerializable(this.refreshTokenExpiresAt);
        parcel0.writeString(this.idToken);
        parcel0.writeStringList(this.scopes);
    }
}

