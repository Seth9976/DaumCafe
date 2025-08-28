package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\b¨\u0006\u000B"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/TableCreationLimitPolicyModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "totalMaxCount", "", "dailyMaxCount", "<init>", "(II)V", "getTotalMaxCount", "()I", "getDailyMaxCount", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TableCreationLimitPolicyModel implements a {
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001A\u00020\u0005¨\u0006\u0006"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/TableCreationLimitPolicyModel$Companion;", "", "<init>", "()V", "default", "Lnet/daum/android/cafe/v5/domain/model/TableCreationLimitPolicyModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final TableCreationLimitPolicyModel default() {
            return new TableCreationLimitPolicyModel(30, 3);
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final int dailyMaxCount;
    private final int totalMaxCount;

    static {
        TableCreationLimitPolicyModel.Companion = new Companion(null);
    }

    public TableCreationLimitPolicyModel(int v, int v1) {
        super();
        this.totalMaxCount = v;
        this.dailyMaxCount = v1;
    }

    public final int getDailyMaxCount() {
        return this.dailyMaxCount;
    }

    public final int getTotalMaxCount() {
        return this.totalMaxCount;
    }
}

