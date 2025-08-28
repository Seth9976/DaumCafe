package net.daum.android.cafe.activity.comment;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.M;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001D\u0012\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\t\u001A\u00020\u0005J\u0006\u0010\n\u001A\u00020\u000BJ\u0006\u0010\f\u001A\u00020\rJ\u0006\u0010\u000E\u001A\u00020\u0005J\u0006\u0010\u000F\u001A\u00020\u0005J\b\u0010\u0010\u001A\u0004\u0018\u00010\u0003J\u000B\u0010\u0011\u001A\u0004\u0018\u00010\u0003HÂ\u0003J\t\u0010\u0012\u001A\u00020\u0005HÆ\u0003J\u001F\u0010\u0013\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0005HÆ\u0001J\u0006\u0010\u0014\u001A\u00020\u000BJ\u0013\u0010\u0015\u001A\u00020\u00052\b\u0010\u0016\u001A\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001A\u00020\u000BHÖ\u0001J\t\u0010\u0019\u001A\u00020\u0003HÖ\u0001J\u0016\u0010\u001A\u001A\u00020\u001B2\u0006\u0010\u001C\u001A\u00020\u001D2\u0006\u0010\u001E\u001A\u00020\u000BR\u0010\u0010\u0002\u001A\u0004\u0018\u00010\u0003X\u0082\u000E¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0004\u0010\b¨\u0006\u001F"}, d2 = {"Lnet/daum/android/cafe/activity/comment/LastReadCommentId;", "Landroid/os/Parcelable;", "value", "", "isFinalized", "", "<init>", "(Ljava/lang/String;Z)V", "()Z", "existsLastReadData", "asInt", "", "asLong", "", "isValid", "isValueNotNull", "getValueAndClear", "component1", "component2", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class LastReadCommentId implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    public String b;
    public final boolean c;

    static {
        LastReadCommentId.CREATOR = new A0();
        LastReadCommentId.$stable = 8;
    }

    public LastReadCommentId() {
        this(null, false, 3, null);
    }

    public LastReadCommentId(String s, boolean z) {
        super();
        this.b = s;
        this.c = z;
    }

    public LastReadCommentId(String s, boolean z, int v, s s1) {
        if((v & 1) != 0) {
            s = null;
        }
        if((v & 2) != 0) {
            z = true;
        }
        this(s, z);
    }

    public final int asInt() {
        String s = this.b;
        if(s != null) {
            Integer integer0 = M.toIntOrNull(s);
            return integer0 == null ? 0 : ((int)integer0);
        }
        return 0;
    }

    public final long asLong() {
        return this.b == null ? 0L : Long.parseLong(this.b);
    }

    public final boolean component2() {
        return this.c;
    }

    public final LastReadCommentId copy(String s, boolean z) {
        return new LastReadCommentId(s, z);
    }

    public static LastReadCommentId copy$default(LastReadCommentId lastReadCommentId0, String s, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            s = lastReadCommentId0.b;
        }
        if((v & 2) != 0) {
            z = lastReadCommentId0.c;
        }
        return lastReadCommentId0.copy(s, z);
    }

    @Override  // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof LastReadCommentId)) {
            return false;
        }
        return A.areEqual(this.b, ((LastReadCommentId)object0).b) ? this.c == ((LastReadCommentId)object0).c : false;
    }

    public final boolean existsLastReadData() {
        return this.b != null;
    }

    public final String getValueAndClear() {
        String s = this.b;
        this.b = null;
        return s;
    }

    @Override
    public int hashCode() {
        return this.b == null ? Boolean.hashCode(this.c) : Boolean.hashCode(this.c) + this.b.hashCode() * 0x1F;
    }

    public final boolean isFinalized() {
        return this.c;
    }

    public final boolean isValid() {
        return this.asLong() > 0L;
    }

    public final boolean isValueNotNull() {
        return this.b != null;
    }

    @Override
    public String toString() {
        return "LastReadCommentId(value=" + this.b + ", isFinalized=" + this.c + ")";
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeString(this.b);
        parcel0.writeInt(((int)this.c));
    }
}

