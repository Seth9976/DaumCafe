package net.daum.android.cafe.v5.presentation.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.TableCreationLimitPolicyModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000B\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001A2\u00020\u0001:\u0001\u001AB\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000B\u001A\u00020\u0003HÆ\u0003J\u001D\u0010\f\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0003HÆ\u0001J\u0006\u0010\r\u001A\u00020\u0003J\u0013\u0010\u000E\u001A\u00020\u000F2\b\u0010\u0010\u001A\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001A\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001J\u0016\u0010\u0015\u001A\u00020\u00162\u0006\u0010\u0017\u001A\u00020\u00182\u0006\u0010\u0019\u001A\u00020\u0003R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\b¨\u0006\u001B"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableCreationLimitPolicy;", "Landroid/os/Parcelable;", "totalMaxCount", "", "dailyMaxCount", "<init>", "(II)V", "getTotalMaxCount", "()I", "getDailyMaxCount", "component1", "component2", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableCreationLimitPolicy implements Parcelable {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001A\u00020\u0003J\u0010\u0010\u0007\u001A\u00020\u00032\u0006\u0010\b\u001A\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableCreationLimitPolicy$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/TableCreationLimitPolicyModel;", "Lnet/daum/android/cafe/v5/presentation/model/OtableCreationLimitPolicy;", "<init>", "()V", "default", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final OtableCreationLimitPolicy default() {
            return new OtableCreationLimitPolicy(30, 3);
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((TableCreationLimitPolicyModel)a0));
        }

        public OtableCreationLimitPolicy from(TableCreationLimitPolicyModel tableCreationLimitPolicyModel0) {
            A.checkNotNullParameter(tableCreationLimitPolicyModel0, "model");
            return new OtableCreationLimitPolicy(tableCreationLimitPolicyModel0.getTotalMaxCount(), tableCreationLimitPolicyModel0.getDailyMaxCount());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final OtableCreationLimitPolicy createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return new OtableCreationLimitPolicy(parcel0.readInt(), parcel0.readInt());
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }

        public final OtableCreationLimitPolicy[] newArray(int v) {
            return new OtableCreationLimitPolicy[v];
        }
    }

    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    public static final Companion Companion;
    private final int dailyMaxCount;
    private final int totalMaxCount;

    static {
        OtableCreationLimitPolicy.Companion = new Companion(null);
        OtableCreationLimitPolicy.CREATOR = new Creator();
        OtableCreationLimitPolicy.$stable = 8;
    }

    public OtableCreationLimitPolicy(int v, int v1) {
        super();
        this.totalMaxCount = v;
        this.dailyMaxCount = v1;
    }

    public final int component1() {
        return this.totalMaxCount;
    }

    public final int component2() {
        return this.dailyMaxCount;
    }

    public final OtableCreationLimitPolicy copy(int v, int v1) {
        return new OtableCreationLimitPolicy(v, v1);
    }

    public static OtableCreationLimitPolicy copy$default(OtableCreationLimitPolicy otableCreationLimitPolicy0, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = otableCreationLimitPolicy0.totalMaxCount;
        }
        if((v2 & 2) != 0) {
            v1 = otableCreationLimitPolicy0.dailyMaxCount;
        }
        return otableCreationLimitPolicy0.copy(v, v1);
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
        if(!(object0 instanceof OtableCreationLimitPolicy)) {
            return false;
        }
        return this.totalMaxCount == ((OtableCreationLimitPolicy)object0).totalMaxCount ? this.dailyMaxCount == ((OtableCreationLimitPolicy)object0).dailyMaxCount : false;
    }

    public final int getDailyMaxCount() {
        return this.dailyMaxCount;
    }

    public final int getTotalMaxCount() {
        return this.totalMaxCount;
    }

    @Override
    public int hashCode() {
        return this.dailyMaxCount + this.totalMaxCount * 0x1F;
    }

    @Override
    public String toString() {
        return "OtableCreationLimitPolicy(totalMaxCount=" + this.totalMaxCount + ", dailyMaxCount=" + this.dailyMaxCount + ")";
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeInt(this.totalMaxCount);
        parcel0.writeInt(this.dailyMaxCount);
    }
}

