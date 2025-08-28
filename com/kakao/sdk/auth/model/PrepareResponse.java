package com.kakao.sdk.auth.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001A\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001A\u00020\u000BHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001A\u0010\u0011\u001A\u00020\u00102\b\u0010\u000F\u001A\u0004\u0018\u00010\u000EHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001A\u00020\u000BHÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ \u0010\u0018\u001A\u00020\u00172\u0006\u0010\u0015\u001A\u00020\u00142\u0006\u0010\u0016\u001A\u00020\u000BHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001A\u001A\u0004\b\u001B\u0010\u0007¨\u0006\u001C"}, d2 = {"Lcom/kakao/sdk/auth/model/PrepareResponse;", "Landroid/os/Parcelable;", "", "kauthTxId", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/kakao/sdk/auth/model/PrepareResponse;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getKauthTxId", "auth_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class PrepareResponse implements Parcelable {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final PrepareResponse createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return new PrepareResponse(parcel0.readString());
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final PrepareResponse[] newArray(int v) {
            return new PrepareResponse[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    private final String kauthTxId;

    static {
        PrepareResponse.CREATOR = new Creator();
    }

    public PrepareResponse(String s) {
        A.checkNotNullParameter(s, "kauthTxId");
        super();
        this.kauthTxId = s;
    }

    public final String component1() {
        return this.kauthTxId;
    }

    public final PrepareResponse copy(String s) {
        A.checkNotNullParameter(s, "kauthTxId");
        return new PrepareResponse(s);
    }

    public static PrepareResponse copy$default(PrepareResponse prepareResponse0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = prepareResponse0.kauthTxId;
        }
        return prepareResponse0.copy(s);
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
        return object0 instanceof PrepareResponse ? A.areEqual(this.kauthTxId, ((PrepareResponse)object0).kauthTxId) : false;
    }

    public final String getKauthTxId() {
        return this.kauthTxId;
    }

    @Override
    public int hashCode() {
        return this.kauthTxId.hashCode();
    }

    @Override
    public String toString() {
        return j0.q(new StringBuilder("PrepareResponse(kauthTxId="), this.kauthTxId, ')');
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "out");
        parcel0.writeString(this.kauthTxId);
    }
}

