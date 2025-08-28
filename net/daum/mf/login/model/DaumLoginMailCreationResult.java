package net.daum.mf.login.model;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.core.os.e;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import u0.m;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001A\u00020\t¢\u0006\u0004\b\n\u0010\u000BJ\u0010\u0010\f\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u001A\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000E\u0010\u000FJ\u0010\u0010\u0010\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\rJ\u0010\u0010\u0012\u001A\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001A\u0010\u0017\u001A\u00020\u00162\b\u0010\u0015\u001A\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001A\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0013J \u0010\u001E\u001A\u00020\u001D2\u0006\u0010\u001B\u001A\u00020\u001A2\u0006\u0010\u001C\u001A\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u001E\u0010\u001FR\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001A\u0004\b!\u0010\r¨\u0006#"}, d2 = {"Lnet/daum/mf/login/model/DaumLoginMailCreationResult;", "Landroid/os/Parcelable;", "", "daumId", "<init>", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "toBundle", "()Landroid/os/Bundle;", "Landroid/content/Intent;", "toIntent", "()Landroid/content/Intent;", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lnet/daum/mf/login/model/DaumLoginMailCreationResult;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getDaumId", "Companion", "daum-login-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class DaumLoginMailCreationResult implements Parcelable {
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001A\u0004\u0018\u00010\u00042\b\u0010\u0003\u001A\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0005\u001A\u0004\u0018\u00010\u00042\b\u0010\b\u001A\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tR\u0014\u0010\u000B\u001A\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000B\u0010\f¨\u0006\r"}, d2 = {"Lnet/daum/mf/login/model/DaumLoginMailCreationResult$Companion;", "", "Landroid/os/Bundle;", "bundle", "Lnet/daum/mf/login/model/DaumLoginMailCreationResult;", "parse", "(Landroid/os/Bundle;)Lnet/daum/mf/login/model/DaumLoginMailCreationResult;", "Landroid/content/Intent;", "intent", "(Landroid/content/Intent;)Lnet/daum/mf/login/model/DaumLoginMailCreationResult;", "", "KEY", "Ljava/lang/String;", "daum-login-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        public Companion(s s0) {
            super();
        }

        public final DaumLoginMailCreationResult parse(Intent intent0) {
            return intent0 == null ? null : ((DaumLoginMailCreationResult)m.getParcelableExtra(intent0, "key.mail.creation.result", DaumLoginMailCreationResult.class));
        }

        public final DaumLoginMailCreationResult parse(Bundle bundle0) {
            return bundle0 == null ? null : ((DaumLoginMailCreationResult)e.getParcelable(bundle0, "key.mail.creation.result", DaumLoginMailCreationResult.class));
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final DaumLoginMailCreationResult createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return new DaumLoginMailCreationResult(parcel0.readString());
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }

        public final DaumLoginMailCreationResult[] newArray(int v) {
            return new DaumLoginMailCreationResult[v];
        }
    }

    public static final Parcelable.Creator CREATOR = null;
    public static final Companion Companion = null;
    private static final String KEY = "key.mail.creation.result";
    private final String daumId;

    static {
        DaumLoginMailCreationResult.Companion = new Companion(null);
        DaumLoginMailCreationResult.CREATOR = new Creator();
    }

    public DaumLoginMailCreationResult(String s) {
        A.checkNotNullParameter(s, "daumId");
        super();
        this.daumId = s;
    }

    public final String component1() {
        return this.daumId;
    }

    public final DaumLoginMailCreationResult copy(String s) {
        A.checkNotNullParameter(s, "daumId");
        return new DaumLoginMailCreationResult(s);
    }

    public static DaumLoginMailCreationResult copy$default(DaumLoginMailCreationResult daumLoginMailCreationResult0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = daumLoginMailCreationResult0.daumId;
        }
        return daumLoginMailCreationResult0.copy(s);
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
        return object0 instanceof DaumLoginMailCreationResult ? A.areEqual(this.daumId, ((DaumLoginMailCreationResult)object0).daumId) : false;
    }

    public final String getDaumId() {
        return this.daumId;
    }

    @Override
    public int hashCode() {
        return this.daumId.hashCode();
    }

    public final Bundle toBundle() {
        Bundle bundle0 = new Bundle();
        bundle0.putParcelable("key.mail.creation.result", this);
        return bundle0;
    }

    public final Intent toIntent() {
        Intent intent0 = new Intent();
        intent0.putExtra("key.mail.creation.result", this);
        return intent0;
    }

    @Override
    public String toString() {
        return "DaumLoginMailCreationResult(daumId=" + this.daumId + ")";
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "out");
        parcel0.writeString(this.daumId);
    }
}

