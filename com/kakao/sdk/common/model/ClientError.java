package com.kakao.sdk.common.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001A\u00020\u0003HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000B\u001A\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000B\u0010\fJ$\u0010\r\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000EJ\u0010\u0010\u000F\u001A\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000F\u0010\fJ\u0010\u0010\u0011\u001A\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001A\u0010\u0016\u001A\u00020\u00152\b\u0010\u0014\u001A\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001A\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0012J \u0010\u001D\u001A\u00020\u001C2\u0006\u0010\u001A\u001A\u00020\u00192\u0006\u0010\u001B\u001A\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u001D\u0010\u001ER\u0017\u0010\u0004\u001A\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001F\u001A\u0004\b \u0010\nR\u001A\u0010\u0006\u001A\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001A\u0004\b\"\u0010\f¨\u0006#"}, d2 = {"Lcom/kakao/sdk/common/model/ClientError;", "Lcom/kakao/sdk/common/model/KakaoSdkError;", "Landroid/os/Parcelable;", "Lcom/kakao/sdk/common/model/ClientErrorCause;", "reason", "", "msg", "<init>", "(Lcom/kakao/sdk/common/model/ClientErrorCause;Ljava/lang/String;)V", "component1", "()Lcom/kakao/sdk/common/model/ClientErrorCause;", "component2", "()Ljava/lang/String;", "copy", "(Lcom/kakao/sdk/common/model/ClientErrorCause;Ljava/lang/String;)Lcom/kakao/sdk/common/model/ClientError;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lcom/kakao/sdk/common/model/ClientErrorCause;", "getReason", "Ljava/lang/String;", "getMsg", "common_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class ClientError extends KakaoSdkError implements Parcelable {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final ClientError createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return new ClientError(ClientErrorCause.valueOf(parcel0.readString()), parcel0.readString());
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final ClientError[] newArray(int v) {
            return new ClientError[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    private final String msg;
    private final ClientErrorCause reason;

    static {
        ClientError.CREATOR = new Creator();
    }

    public ClientError(ClientErrorCause clientErrorCause0, String s) {
        A.checkNotNullParameter(clientErrorCause0, "reason");
        A.checkNotNullParameter(s, "msg");
        super(s, null);
        this.reason = clientErrorCause0;
        this.msg = s;
    }

    public ClientError(ClientErrorCause clientErrorCause0, String s, int v, s s1) {
        if((v & 2) != 0) {
            Description description0 = (Description)clientErrorCause0.getClass().getField(clientErrorCause0.name()).getAnnotation(Description.class);
            if(description0 == null) {
                s = "Client-side error";
            }
            else {
                s = description0.value();
                if(s == null) {
                    s = "Client-side error";
                }
            }
        }
        this(clientErrorCause0, s);
    }

    public final ClientErrorCause component1() {
        return this.reason;
    }

    public final String component2() {
        return this.getMsg();
    }

    public final ClientError copy(ClientErrorCause clientErrorCause0, String s) {
        A.checkNotNullParameter(clientErrorCause0, "reason");
        A.checkNotNullParameter(s, "msg");
        return new ClientError(clientErrorCause0, s);
    }

    public static ClientError copy$default(ClientError clientError0, ClientErrorCause clientErrorCause0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            clientErrorCause0 = clientError0.reason;
        }
        if((v & 2) != 0) {
            s = clientError0.getMsg();
        }
        return clientError0.copy(clientErrorCause0, s);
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
        if(!(object0 instanceof ClientError)) {
            return false;
        }
        return this.reason == ((ClientError)object0).reason ? A.areEqual(this.getMsg(), ((ClientError)object0).getMsg()) : false;
    }

    @Override  // com.kakao.sdk.common.model.KakaoSdkError
    public String getMsg() {
        return this.msg;
    }

    public final ClientErrorCause getReason() {
        return this.reason;
    }

    @Override
    public int hashCode() {
        return this.getMsg().hashCode() + this.reason.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "ClientError(reason=" + this.reason + ", msg=" + this.getMsg() + ')';
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "out");
        parcel0.writeString(this.reason.name());
        parcel0.writeString(this.msg);
    }
}

