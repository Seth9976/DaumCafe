package com.kakao.sdk.common.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u001F\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000B\u001A\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000B\u0010\fJ\u0010\u0010\r\u001A\u00020\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000EJ\u0010\u0010\u000F\u001A\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u000F\u0010\u0010J.\u0010\u0011\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001A\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001A\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0016\u0010\fJ\u001A\u0010\u001A\u001A\u00020\u00192\b\u0010\u0018\u001A\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001A\u0010\u001BJ\u0010\u0010\u001C\u001A\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001C\u0010\fJ \u0010!\u001A\u00020 2\u0006\u0010\u001E\u001A\u00020\u001D2\u0006\u0010\u001F\u001A\u00020\u0003HÖ\u0001¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0004\u001A\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010#\u001A\u0004\b$\u0010\fR\u0017\u0010\u0006\u001A\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010%\u001A\u0004\b&\u0010\u000ER\u0017\u0010\b\u001A\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\'\u001A\u0004\b(\u0010\u0010¨\u0006)"}, d2 = {"Lcom/kakao/sdk/common/model/AuthError;", "Lcom/kakao/sdk/common/model/KakaoSdkError;", "Landroid/os/Parcelable;", "", "statusCode", "Lcom/kakao/sdk/common/model/AuthErrorCause;", "reason", "Lcom/kakao/sdk/common/model/AuthErrorResponse;", "response", "<init>", "(ILcom/kakao/sdk/common/model/AuthErrorCause;Lcom/kakao/sdk/common/model/AuthErrorResponse;)V", "component1", "()I", "component2", "()Lcom/kakao/sdk/common/model/AuthErrorCause;", "component3", "()Lcom/kakao/sdk/common/model/AuthErrorResponse;", "copy", "(ILcom/kakao/sdk/common/model/AuthErrorCause;Lcom/kakao/sdk/common/model/AuthErrorResponse;)Lcom/kakao/sdk/common/model/AuthError;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getStatusCode", "Lcom/kakao/sdk/common/model/AuthErrorCause;", "getReason", "Lcom/kakao/sdk/common/model/AuthErrorResponse;", "getResponse", "common_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class AuthError extends KakaoSdkError implements Parcelable {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final AuthError createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return new AuthError(parcel0.readInt(), AuthErrorCause.valueOf(parcel0.readString()), ((AuthErrorResponse)AuthErrorResponse.CREATOR.createFromParcel(parcel0)));
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final AuthError[] newArray(int v) {
            return new AuthError[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    private final AuthErrorCause reason;
    private final AuthErrorResponse response;
    private final int statusCode;

    static {
        AuthError.CREATOR = new Creator();
    }

    public AuthError(int v, AuthErrorCause authErrorCause0, AuthErrorResponse authErrorResponse0) {
        A.checkNotNullParameter(authErrorCause0, "reason");
        A.checkNotNullParameter(authErrorResponse0, "response");
        String s = authErrorResponse0.getErrorDescription();
        if(s == null) {
            s = authErrorResponse0.getError();
        }
        super(s, null);
        this.statusCode = v;
        this.reason = authErrorCause0;
        this.response = authErrorResponse0;
    }

    public final int component1() {
        return this.statusCode;
    }

    public final AuthErrorCause component2() {
        return this.reason;
    }

    public final AuthErrorResponse component3() {
        return this.response;
    }

    public final AuthError copy(int v, AuthErrorCause authErrorCause0, AuthErrorResponse authErrorResponse0) {
        A.checkNotNullParameter(authErrorCause0, "reason");
        A.checkNotNullParameter(authErrorResponse0, "response");
        return new AuthError(v, authErrorCause0, authErrorResponse0);
    }

    public static AuthError copy$default(AuthError authError0, int v, AuthErrorCause authErrorCause0, AuthErrorResponse authErrorResponse0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = authError0.statusCode;
        }
        if((v1 & 2) != 0) {
            authErrorCause0 = authError0.reason;
        }
        if((v1 & 4) != 0) {
            authErrorResponse0 = authError0.response;
        }
        return authError0.copy(v, authErrorCause0, authErrorResponse0);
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
        if(!(object0 instanceof AuthError)) {
            return false;
        }
        if(this.statusCode != ((AuthError)object0).statusCode) {
            return false;
        }
        return this.reason == ((AuthError)object0).reason ? A.areEqual(this.response, ((AuthError)object0).response) : false;
    }

    public final AuthErrorCause getReason() {
        return this.reason;
    }

    public final AuthErrorResponse getResponse() {
        return this.response;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    @Override
    public int hashCode() {
        return this.response.hashCode() + (this.reason.hashCode() + this.statusCode * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        return "AuthError(statusCode=" + this.statusCode + ", reason=" + this.reason + ", response=" + this.response + ')';
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "out");
        parcel0.writeInt(this.statusCode);
        parcel0.writeString(this.reason.name());
        this.response.writeToParcel(parcel0, v);
    }
}

