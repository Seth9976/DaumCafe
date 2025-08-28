package androidx.compose.runtime;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@SuppressLint({"BanParcelableUsage"})
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 \u0012*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003:\u0001\u0013B\u001D\u0012\u0006\u0010\u0004\u001A\u00028\u0000\u0012\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001F\u0010\u000E\u001A\u00020\r2\u0006\u0010\n\u001A\u00020\t2\u0006\u0010\f\u001A\u00020\u000BH\u0016¢\u0006\u0004\b\u000E\u0010\u000FJ\u000F\u0010\u0010\u001A\u00020\u000BH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Landroidx/compose/runtime/ParcelableSnapshotMutableState;", "T", "Landroidx/compose/runtime/SnapshotMutableStateImpl;", "Landroid/os/Parcelable;", "value", "Landroidx/compose/runtime/M1;", "policy", "<init>", "(Ljava/lang/Object;Landroidx/compose/runtime/M1;)V", "Landroid/os/Parcel;", "parcel", "", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Companion", "androidx/compose/runtime/Q0", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class ParcelableSnapshotMutableState extends SnapshotMutableStateImpl implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    public static final Q0 Companion;

    static {
        ParcelableSnapshotMutableState.Companion = new Q0(null);
        ParcelableSnapshotMutableState.CREATOR = new P0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public ParcelableSnapshotMutableState(Object object0, M1 m10) {
        super(object0, m10);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        int v1;
        parcel0.writeValue(this.getValue());
        M1 m10 = this.getPolicy();
        if(A.areEqual(m10, N1.neverEqualPolicy())) {
            v1 = 0;
        }
        else if(A.areEqual(m10, N1.structuralEqualityPolicy())) {
            v1 = 1;
        }
        else if(A.areEqual(m10, N1.referentialEqualityPolicy())) {
            v1 = 2;
        }
        else {
            throw new IllegalStateException("Only known types of MutableState\'s SnapshotMutationPolicy are supported");
        }
        parcel0.writeInt(v1);
    }
}

