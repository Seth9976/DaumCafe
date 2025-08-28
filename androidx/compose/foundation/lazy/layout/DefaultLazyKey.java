package androidx.compose.foundation.lazy.layout;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;

@SuppressLint({"BanParcelableUsage"})
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0005\b\u0083\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u001AB\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001F\u0010\n\u001A\u00020\t2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\b\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000BJ\u000F\u0010\f\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001A\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000E\u0010\u000FJ\u0010\u0010\u0011\u001A\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ\u001A\u0010\u0017\u001A\u00020\u00162\b\u0010\u0015\u001A\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001B"}, d2 = {"Landroidx/compose/foundation/lazy/layout/DefaultLazyKey;", "Landroid/os/Parcelable;", "", "index", "<init>", "(I)V", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "copy", "(I)Landroidx/compose/foundation/lazy/layout/DefaultLazyKey;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Companion", "androidx/compose/foundation/lazy/layout/e", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class DefaultLazyKey implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public static final e Companion;
    public final int b;

    static {
        DefaultLazyKey.Companion = new e(null);
        DefaultLazyKey.CREATOR = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public DefaultLazyKey(int v) {
        super();
        this.b = v;
    }

    public final DefaultLazyKey copy(int v) {
        return new DefaultLazyKey(v);
    }

    public static DefaultLazyKey copy$default(DefaultLazyKey defaultLazyKey0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = defaultLazyKey0.b;
        }
        return defaultLazyKey0.copy(v);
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
        return object0 instanceof DefaultLazyKey ? this.b == ((DefaultLazyKey)object0).b : false;
    }

    @Override
    public int hashCode() {
        return this.b;
    }

    @Override
    public String toString() {
        return B.e.r(new StringBuilder("DefaultLazyKey(index="), this.b, ')');
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeInt(this.b);
    }
}

