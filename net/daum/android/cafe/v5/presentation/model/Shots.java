package net.daum.android.cafe.v5.presentation.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.M;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.ShotsResponseModel;
import net.daum.android.cafe.v5.presentation.base.X;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u000E\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001(B#\u0012\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\r\u001A\u00020\u000EJ\f\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u00110\u0010J\u000E\u0010\u0012\u001A\u00020\u00132\u0006\u0010\u0014\u001A\u00020\u0015J\u000E\u0010\u0016\u001A\u00020\u00132\u0006\u0010\u0017\u001A\u00020\u0011J\u000E\u0010\u0018\u001A\u00020\u00132\u0006\u0010\u0014\u001A\u00020\u0015J\b\u0010\u0019\u001A\u00020\u0000H\u0016J\u000F\u0010\u001A\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003J\u000F\u0010\u001B\u001A\b\u0012\u0004\u0012\u00020\u00070\u0004HÆ\u0003J)\u0010\u001C\u001A\u00020\u00002\u000E\b\u0002\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u00042\u000E\b\u0002\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00070\u0004HÆ\u0001J\u0006\u0010\u001D\u001A\u00020\u000EJ\u0013\u0010\u001E\u001A\u00020\u00132\b\u0010\u001F\u001A\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001A\u00020\u000EHÖ\u0001J\t\u0010\"\u001A\u00020\u0015HÖ\u0001J\u0016\u0010#\u001A\u00020$2\u0006\u0010%\u001A\u00020&2\u0006\u0010\'\u001A\u00020\u000ER\u0017\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0017\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\u000B¨\u0006)"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/Shots;", "Lnet/daum/android/cafe/v5/presentation/base/Updatable;", "Landroid/os/Parcelable;", "shots", "", "Lnet/daum/android/cafe/v5/presentation/model/Shot$Normal;", "userShots", "Lnet/daum/android/cafe/v5/presentation/model/Shot$User;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getShots", "()Ljava/util/List;", "getUserShots", "count", "", "all", "", "Lnet/daum/android/cafe/v5/presentation/model/Shot;", "addShot", "", "shotName", "", "removeShot", "shot", "find", "copyObj", "component1", "component2", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class Shots implements Parcelable, X {
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000E\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016J\"\u0010\u0006\u001A\u00020\u00032\f\u0010\b\u001A\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\n0\tJ\u0006\u0010\f\u001A\u00020\u0003¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/Shots$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/ShotsResponseModel;", "Lnet/daum/android/cafe/v5/presentation/model/Shots;", "<init>", "()V", "from", "model", "shots", "", "", "userShots", "empty", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final Shots empty() {
            return new Shots(new ArrayList(), new ArrayList());
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((ShotsResponseModel)a0));
        }

        public final Shots from(List list0, List list1) {
            A.checkNotNullParameter(list0, "shots");
            A.checkNotNullParameter(list1, "userShots");
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
            for(Object object0: list0) {
                arrayList0.add(new Normal(((String)object0)));
            }
            List list2 = s0.toMutableList(arrayList0);
            ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(list1, 10));
            for(Object object1: list1) {
                arrayList1.add(new User(((String)object1)));
            }
            return new Shots(list2, s0.toMutableList(arrayList1));
        }

        public Shots from(ShotsResponseModel shotsResponseModel0) {
            A.checkNotNullParameter(shotsResponseModel0, "model");
            return this.from(shotsResponseModel0.getShots(), shotsResponseModel0.getUserShots());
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

        public final Shots createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            int v = parcel0.readInt();
            ArrayList arrayList0 = new ArrayList(v);
            for(int v2 = 0; v2 != v; ++v2) {
                arrayList0.add(Normal.CREATOR.createFromParcel(parcel0));
            }
            int v3 = parcel0.readInt();
            ArrayList arrayList1 = new ArrayList(v3);
            for(int v1 = 0; v1 != v3; ++v1) {
                arrayList1.add(User.CREATOR.createFromParcel(parcel0));
            }
            return new Shots(arrayList0, arrayList1);
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }

        public final Shots[] newArray(int v) {
            return new Shots[v];
        }
    }

    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    public static final Companion Companion;
    private final List shots;
    private final List userShots;

    static {
        Shots.Companion = new Companion(null);
        Shots.CREATOR = new Creator();
        Shots.$stable = 8;
    }

    public Shots(List list0, List list1) {
        A.checkNotNullParameter(list0, "shots");
        A.checkNotNullParameter(list1, "userShots");
        super();
        this.shots = list0;
        this.userShots = list1;
    }

    public final boolean addShot(String s) {
        A.checkNotNullParameter(s, "shotName");
        User shot$User0 = new User(s);
        return this.userShots.add(shot$User0);
    }

    public final List all() {
        return s0.plus(this.shots, this.userShots);
    }

    public final List component1() {
        return this.shots;
    }

    public final List component2() {
        return this.userShots;
    }

    public final Shots copy(List list0, List list1) {
        A.checkNotNullParameter(list0, "shots");
        A.checkNotNullParameter(list1, "userShots");
        return new Shots(list0, list1);
    }

    public static Shots copy$default(Shots shots0, List list0, List list1, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = shots0.shots;
        }
        if((v & 2) != 0) {
            list1 = shots0.userShots;
        }
        return shots0.copy(list0, list1);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.X
    public Object copyObj() {
        return this.copyObj();
    }

    public Shots copyObj() {
        return this.copy(s0.toMutableList(this.shots), s0.toMutableList(this.userShots));
    }

    public final int count() {
        return this.userShots.size() + this.shots.size();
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
        if(!(object0 instanceof Shots)) {
            return false;
        }
        return A.areEqual(this.shots, ((Shots)object0).shots) ? A.areEqual(this.userShots, ((Shots)object0).userShots) : false;
    }

    public final boolean find(String s) {
        A.checkNotNullParameter(s, "shotName");
        for(Object object0: this.all()) {
            if(A.areEqual(((Shot)object0).getName(), s)) {
                return object0 != null;
            }
            if(false) {
                break;
            }
        }
        return false;
    }

    public final List getShots() {
        return this.shots;
    }

    public final List getUserShots() {
        return this.userShots;
    }

    @Override
    public int hashCode() {
        return this.userShots.hashCode() + this.shots.hashCode() * 0x1F;
    }

    public final boolean removeShot(Shot shot0) {
        A.checkNotNullParameter(shot0, "shot");
        return M.asMutableCollection(this.userShots).remove(shot0) || M.asMutableCollection(this.shots).remove(shot0);
    }

    @Override
    public String toString() {
        return "Shots(shots=" + this.shots + ", userShots=" + this.userShots + ")";
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeInt(this.shots.size());
        for(Object object0: this.shots) {
            ((Normal)object0).writeToParcel(parcel0, v);
        }
        parcel0.writeInt(this.userShots.size());
        for(Object object1: this.userShots) {
            ((User)object1).writeToParcel(parcel0, v);
        }
    }
}

