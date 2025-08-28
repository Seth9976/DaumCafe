package net.daum.android.cafe.v5.presentation.model;

import Tc.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.SuspendProfileListModel;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\u001D\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000F\u001A\u00020\u0004HÆ\u0003J\u000F\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00020\u0006HÆ\u0003J#\u0010\u0011\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\u000E\b\u0002\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001A\u00020\u00132\b\u0010\u0014\u001A\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001A\u00020\u0004HÖ\u0001J\t\u0010\u0017\u001A\u00020\u0018HÖ\u0001R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u001A\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u000E\u0010\f¨\u0006\u001A"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/SuspendProfileList;", "Lnet/daum/android/cafe/v5/presentation/screen/composable/foundation/lazy/CafeItemsProvider;", "Lnet/daum/android/cafe/v5/domain/model/SuspendProfileModel;", "suspendProfileCount", "", "suspendProfiles", "", "<init>", "(ILjava/util/List;)V", "getSuspendProfileCount", "()I", "getSuspendProfiles", "()Ljava/util/List;", "items", "getItems", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SuspendProfileList implements c {
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000E\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/SuspendProfileList$Companion;", "", "<init>", "()V", "from", "Lnet/daum/android/cafe/v5/presentation/model/SuspendProfileList;", "model", "Lnet/daum/android/cafe/v5/domain/model/SuspendProfileListModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final SuspendProfileList from(SuspendProfileListModel suspendProfileListModel0) {
            A.checkNotNullParameter(suspendProfileListModel0, "model");
            return new SuspendProfileList(suspendProfileListModel0.getSuspendProfileCount(), suspendProfileListModel0.getSuspendProfiles());
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final int suspendProfileCount;
    private final List suspendProfiles;

    static {
        SuspendProfileList.Companion = new Companion(null);
        SuspendProfileList.$stable = 8;
    }

    public SuspendProfileList(int v, List list0) {
        A.checkNotNullParameter(list0, "suspendProfiles");
        super();
        this.suspendProfileCount = v;
        this.suspendProfiles = list0;
    }

    public final int component1() {
        return this.suspendProfileCount;
    }

    public final List component2() {
        return this.suspendProfiles;
    }

    public final SuspendProfileList copy(int v, List list0) {
        A.checkNotNullParameter(list0, "suspendProfiles");
        return new SuspendProfileList(v, list0);
    }

    public static SuspendProfileList copy$default(SuspendProfileList suspendProfileList0, int v, List list0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = suspendProfileList0.suspendProfileCount;
        }
        if((v1 & 2) != 0) {
            list0 = suspendProfileList0.suspendProfiles;
        }
        return suspendProfileList0.copy(v, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof SuspendProfileList)) {
            return false;
        }
        return this.suspendProfileCount == ((SuspendProfileList)object0).suspendProfileCount ? A.areEqual(this.suspendProfiles, ((SuspendProfileList)object0).suspendProfiles) : false;
    }

    @Override  // Tc.c
    public List getItems() {
        return this.suspendProfiles;
    }

    public final int getSuspendProfileCount() {
        return this.suspendProfileCount;
    }

    public final List getSuspendProfiles() {
        return this.suspendProfiles;
    }

    @Override
    public int hashCode() {
        return this.suspendProfiles.hashCode() + this.suspendProfileCount * 0x1F;
    }

    @Override
    public String toString() {
        return "SuspendProfileList(suspendProfileCount=" + this.suspendProfileCount + ", suspendProfiles=" + this.suspendProfiles + ")";
    }
}

