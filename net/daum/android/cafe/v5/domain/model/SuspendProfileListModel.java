package net.daum.android.cafe.v5.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001D\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/SuspendProfileListModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "suspendProfileCount", "", "suspendProfiles", "", "Lnet/daum/android/cafe/v5/domain/model/SuspendProfileModel;", "<init>", "(ILjava/util/List;)V", "getSuspendProfileCount", "()I", "getSuspendProfiles", "()Ljava/util/List;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SuspendProfileListModel implements a {
    public static final int $stable = 8;
    private final int suspendProfileCount;
    private final List suspendProfiles;

    public SuspendProfileListModel(int v, List list0) {
        A.checkNotNullParameter(list0, "suspendProfiles");
        super();
        this.suspendProfileCount = v;
        this.suspendProfiles = list0;
    }

    public final int getSuspendProfileCount() {
        return this.suspendProfileCount;
    }

    public final List getSuspendProfiles() {
        return this.suspendProfiles;
    }
}

