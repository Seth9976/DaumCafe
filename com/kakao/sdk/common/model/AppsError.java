package com.kakao.sdk.common.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.kakao.sdk.common.util.KakaoJson;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0087\b\u0018\u0000 )2\u00020\u00012\u00020\u0002:\u0001)B\u001F\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000B\u001A\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000B\u0010\fJ\u0010\u0010\r\u001A\u00020\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000EJ\u0010\u0010\u000F\u001A\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u000F\u0010\u0010J.\u0010\u0011\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001A\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001A\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0016\u0010\fJ\u001A\u0010\u001A\u001A\u00020\u00192\b\u0010\u0018\u001A\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001A\u0010\u001BJ\u0010\u0010\u001C\u001A\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001C\u0010\fJ \u0010!\u001A\u00020 2\u0006\u0010\u001E\u001A\u00020\u001D2\u0006\u0010\u001F\u001A\u00020\u0003HÖ\u0001¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0004\u001A\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010#\u001A\u0004\b$\u0010\fR\u0017\u0010\u0006\u001A\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010%\u001A\u0004\b&\u0010\u000ER\u0017\u0010\b\u001A\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\'\u001A\u0004\b(\u0010\u0010¨\u0006*"}, d2 = {"Lcom/kakao/sdk/common/model/AppsError;", "Lcom/kakao/sdk/common/model/KakaoSdkError;", "Landroid/os/Parcelable;", "", "statusCode", "Lcom/kakao/sdk/common/model/AppsErrorCause;", "reason", "Lcom/kakao/sdk/common/model/AppsErrorResponse;", "response", "<init>", "(ILcom/kakao/sdk/common/model/AppsErrorCause;Lcom/kakao/sdk/common/model/AppsErrorResponse;)V", "component1", "()I", "component2", "()Lcom/kakao/sdk/common/model/AppsErrorCause;", "component3", "()Lcom/kakao/sdk/common/model/AppsErrorResponse;", "copy", "(ILcom/kakao/sdk/common/model/AppsErrorCause;Lcom/kakao/sdk/common/model/AppsErrorResponse;)Lcom/kakao/sdk/common/model/AppsError;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getStatusCode", "Lcom/kakao/sdk/common/model/AppsErrorCause;", "getReason", "Lcom/kakao/sdk/common/model/AppsErrorResponse;", "getResponse", "Companion", "common_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class AppsError extends KakaoSdkError implements Parcelable {
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u00062\b\u0010\u0007\u001A\u0004\u0018\u00010\b2\b\u0010\t\u001A\u0004\u0018\u00010\b¨\u0006\n"}, d2 = {"Lcom/kakao/sdk/common/model/AppsError$Companion;", "", "()V", "create", "Lcom/kakao/sdk/common/model/AppsError;", "statusCode", "", "code", "", "message", "common_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final AppsError create(int v, String s, String s1) {
            Object object0;
            try {
                if(s == null) {
                    s = "unknown";
                }
                if(s1 == null) {
                    s1 = "unknown";
                }
                object0 = Result.constructor-impl(((AppsErrorCause)KakaoJson.INSTANCE.fromJson(s, AppsErrorCause.class)));
            }
            catch(Throwable throwable0) {
                object0 = Result.constructor-impl(r.createFailure(throwable0));
            }
            AppsErrorCause appsErrorCause0 = AppsErrorCause.Unknown;
            if(Result.isFailure-impl(object0)) {
                object0 = appsErrorCause0;
            }
            return new AppsError(v, ((AppsErrorCause)object0), new AppsErrorResponse(s, s1));
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final AppsError createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return new AppsError(parcel0.readInt(), AppsErrorCause.valueOf(parcel0.readString()), ((AppsErrorResponse)AppsErrorResponse.CREATOR.createFromParcel(parcel0)));
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final AppsError[] newArray(int v) {
            return new AppsError[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    public static final Companion Companion;
    private final AppsErrorCause reason;
    private final AppsErrorResponse response;
    private final int statusCode;

    static {
        AppsError.Companion = new Companion(null);
        AppsError.CREATOR = new Creator();
    }

    public AppsError(int v, AppsErrorCause appsErrorCause0, AppsErrorResponse appsErrorResponse0) {
        A.checkNotNullParameter(appsErrorCause0, "reason");
        A.checkNotNullParameter(appsErrorResponse0, "response");
        super(appsErrorResponse0.getErrorMessage(), null);
        this.statusCode = v;
        this.reason = appsErrorCause0;
        this.response = appsErrorResponse0;
    }

    public final int component1() {
        return this.statusCode;
    }

    public final AppsErrorCause component2() {
        return this.reason;
    }

    public final AppsErrorResponse component3() {
        return this.response;
    }

    public final AppsError copy(int v, AppsErrorCause appsErrorCause0, AppsErrorResponse appsErrorResponse0) {
        A.checkNotNullParameter(appsErrorCause0, "reason");
        A.checkNotNullParameter(appsErrorResponse0, "response");
        return new AppsError(v, appsErrorCause0, appsErrorResponse0);
    }

    public static AppsError copy$default(AppsError appsError0, int v, AppsErrorCause appsErrorCause0, AppsErrorResponse appsErrorResponse0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = appsError0.statusCode;
        }
        if((v1 & 2) != 0) {
            appsErrorCause0 = appsError0.reason;
        }
        if((v1 & 4) != 0) {
            appsErrorResponse0 = appsError0.response;
        }
        return appsError0.copy(v, appsErrorCause0, appsErrorResponse0);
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
        if(!(object0 instanceof AppsError)) {
            return false;
        }
        if(this.statusCode != ((AppsError)object0).statusCode) {
            return false;
        }
        return this.reason == ((AppsError)object0).reason ? A.areEqual(this.response, ((AppsError)object0).response) : false;
    }

    public final AppsErrorCause getReason() {
        return this.reason;
    }

    public final AppsErrorResponse getResponse() {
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
        return "AppsError(statusCode=" + this.statusCode + ", reason=" + this.reason + ", response=" + this.response + ')';
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "out");
        parcel0.writeInt(this.statusCode);
        parcel0.writeString(this.reason.name());
        this.response.writeToParcel(parcel0, v);
    }
}

