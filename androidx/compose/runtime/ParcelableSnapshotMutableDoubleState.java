package androidx.compose.runtime;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;

@SuppressLint({"BanParcelableUsage"})
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 \u00102\u00020\u00012\u00020\u0002:\u0001\u0011B\u000F\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001F\u0010\f\u001A\u00020\u000B2\u0006\u0010\b\u001A\u00020\u00072\u0006\u0010\n\u001A\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000F\u0010\u000E\u001A\u00020\tH\u0016¢\u0006\u0004\b\u000E\u0010\u000F¨\u0006\u0012"}, d2 = {"Landroidx/compose/runtime/ParcelableSnapshotMutableDoubleState;", "Landroidx/compose/runtime/SnapshotMutableDoubleStateImpl;", "Landroid/os/Parcelable;", "", "value", "<init>", "(D)V", "Landroid/os/Parcel;", "parcel", "", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Companion", "androidx/compose/runtime/I0", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class ParcelableSnapshotMutableDoubleState extends SnapshotMutableDoubleStateImpl implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    public static final I0 Companion;

    static {
        ParcelableSnapshotMutableDoubleState.Companion = new I0(null);
        ParcelableSnapshotMutableDoubleState.CREATOR = new H0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public ParcelableSnapshotMutableDoubleState(double f) {
        super(f);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override  // androidx.compose.runtime.SnapshotMutableDoubleStateImpl
    public Double getValue() {
        return super.getValue();
    }

    @Override  // androidx.compose.runtime.SnapshotMutableDoubleStateImpl
    public Object getValue() {
        return super.getValue();
    }

    @Override  // androidx.compose.runtime.SnapshotMutableDoubleStateImpl
    public void setValue(double f) {
        super.setValue(f);
    }

    @Override  // androidx.compose.runtime.SnapshotMutableDoubleStateImpl
    public void setValue(Object object0) {
        super.setValue(object0);
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeDouble(this.getDoubleValue());
    }
}

