package androidx.compose.runtime;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;

@SuppressLint({"BanParcelableUsage"})
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 \u000F2\u00020\u00012\u00020\u0002:\u0001\u0010B\u000F\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001F\u0010\u000B\u001A\u00020\n2\u0006\u0010\b\u001A\u00020\u00072\u0006\u0010\t\u001A\u00020\u0003H\u0016¢\u0006\u0004\b\u000B\u0010\fJ\u000F\u0010\r\u001A\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000E¨\u0006\u0011"}, d2 = {"Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;", "Landroidx/compose/runtime/SnapshotMutableIntStateImpl;", "Landroid/os/Parcelable;", "", "value", "<init>", "(I)V", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Companion", "androidx/compose/runtime/M0", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class ParcelableSnapshotMutableIntState extends SnapshotMutableIntStateImpl implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    public static final M0 Companion;

    static {
        ParcelableSnapshotMutableIntState.Companion = new M0(null);
        ParcelableSnapshotMutableIntState.CREATOR = new L0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public ParcelableSnapshotMutableIntState(int v) {
        super(v);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override  // androidx.compose.runtime.SnapshotMutableIntStateImpl
    public Integer getValue() {
        return super.getValue();
    }

    @Override  // androidx.compose.runtime.SnapshotMutableIntStateImpl
    public Object getValue() {
        return super.getValue();
    }

    @Override  // androidx.compose.runtime.SnapshotMutableIntStateImpl
    public void setValue(int v) {
        super.setValue(v);
    }

    @Override  // androidx.compose.runtime.SnapshotMutableIntStateImpl
    public void setValue(Object object0) {
        super.setValue(object0);
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeInt(this.getIntValue());
    }
}

