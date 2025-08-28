package net.daum.android.cafe.v5.presentation.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u0000*\u000E\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00020\u0003B\u000F\u0012\u0006\u0010\u0004\u001A\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u000E\u0010\u000B\u001A\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\bJ\u001E\u0010\f\u001A\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0004\u001A\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\rJ\u0006\u0010\u000E\u001A\u00020\u000FJ\u0013\u0010\u0010\u001A\u00020\u00112\b\u0010\u0012\u001A\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001A\u00020\u000FHÖ\u0001J\t\u0010\u0015\u001A\u00020\u0016HÖ\u0001J\u0016\u0010\u0017\u001A\u00020\u00182\u0006\u0010\u0019\u001A\u00020\u001A2\u0006\u0010\u001B\u001A\u00020\u000FR\u001C\u0010\u0004\u001A\u00028\u0000X\u0086\u000E¢\u0006\u0010\n\u0002\u0010\n\u001A\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u001C"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/EnumHolder;", "T", "", "Landroid/os/Parcelable;", "value", "<init>", "(Ljava/lang/Enum;)V", "getValue", "()Ljava/lang/Enum;", "setValue", "Ljava/lang/Enum;", "component1", "copy", "(Ljava/lang/Enum;)Lnet/daum/android/cafe/v5/presentation/model/EnumHolder;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class EnumHolder implements Parcelable {
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final EnumHolder createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return new EnumHolder(((Enum)parcel0.readSerializable()));
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }

        public final EnumHolder[] newArray(int v) {
            return new EnumHolder[v];
        }
    }

    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private Enum value;

    static {
        EnumHolder.CREATOR = new Creator();
        EnumHolder.$stable = 8;
    }

    public EnumHolder(Enum enum0) {
        A.checkNotNullParameter(enum0, "value");
        super();
        this.value = enum0;
    }

    public final Enum component1() {
        return this.value;
    }

    public final EnumHolder copy(Enum enum0) {
        A.checkNotNullParameter(enum0, "value");
        return new EnumHolder(enum0);
    }

    public static EnumHolder copy$default(EnumHolder enumHolder0, Enum enum0, int v, Object object0) {
        if((v & 1) != 0) {
            enum0 = enumHolder0.value;
        }
        return enumHolder0.copy(enum0);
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
        return object0 instanceof EnumHolder ? A.areEqual(this.value, ((EnumHolder)object0).value) : false;
    }

    public final Enum getValue() {
        return this.value;
    }

    @Override
    public int hashCode() {
        return this.value.hashCode();
    }

    public final void setValue(Enum enum0) {
        A.checkNotNullParameter(enum0, "<set-?>");
        this.value = enum0;
    }

    @Override
    public String toString() {
        return "EnumHolder(value=" + this.value + ")";
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeSerializable(this.value);
    }
}

