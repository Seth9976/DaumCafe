package net.daum.android.cafe.v5.presentation.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.domain.model.CheckCreateOtableLimitModel;
import net.daum.android.cafe.v5.domain.model.LimitTypeOfUserModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000E2\u00020\u0001:\u0001\u000EB\u0019\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001A\u0004\u0018\u00010\rR\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\u000F"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/CheckCreateOtableLimit;", "", "limitTypeOfUser", "Lnet/daum/android/cafe/v5/domain/model/LimitTypeOfUserModel;", "tableCreationLimitPolicy", "Lnet/daum/android/cafe/v5/presentation/model/OtableCreationLimitPolicy;", "<init>", "(Lnet/daum/android/cafe/v5/domain/model/LimitTypeOfUserModel;Lnet/daum/android/cafe/v5/presentation/model/OtableCreationLimitPolicy;)V", "getLimitTypeOfUser", "()Lnet/daum/android/cafe/v5/domain/model/LimitTypeOfUserModel;", "getTableCreationLimitPolicy", "()Lnet/daum/android/cafe/v5/presentation/model/OtableCreationLimitPolicy;", "toOcafeError", "Lnet/daum/android/cafe/v5/presentation/model/OcafeError;", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CheckCreateOtableLimit {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/CheckCreateOtableLimit$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/CheckCreateOtableLimitModel;", "Lnet/daum/android/cafe/v5/presentation/model/CheckCreateOtableLimit;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((CheckCreateOtableLimitModel)a0));
        }

        public CheckCreateOtableLimit from(CheckCreateOtableLimitModel checkCreateOtableLimitModel0) {
            A.checkNotNullParameter(checkCreateOtableLimitModel0, "model");
            return new CheckCreateOtableLimit(checkCreateOtableLimitModel0.getLimitTypeOfUser(), OtableCreationLimitPolicy.Companion.from(checkCreateOtableLimitModel0.getTableCreationLimitPolicy()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] arr_v = new int[LimitTypeOfUserModel.values().length];
            try {
                arr_v[LimitTypeOfUserModel.DAILY.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[LimitTypeOfUserModel.TOTAL.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$0 = arr_v;
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final LimitTypeOfUserModel limitTypeOfUser;
    private final OtableCreationLimitPolicy tableCreationLimitPolicy;

    static {
        CheckCreateOtableLimit.Companion = new Companion(null);
        CheckCreateOtableLimit.$stable = 8;
    }

    public CheckCreateOtableLimit(LimitTypeOfUserModel limitTypeOfUserModel0, OtableCreationLimitPolicy otableCreationLimitPolicy0) {
        A.checkNotNullParameter(otableCreationLimitPolicy0, "tableCreationLimitPolicy");
        super();
        this.limitTypeOfUser = limitTypeOfUserModel0;
        this.tableCreationLimitPolicy = otableCreationLimitPolicy0;
    }

    public final LimitTypeOfUserModel getLimitTypeOfUser() {
        return this.limitTypeOfUser;
    }

    public final OtableCreationLimitPolicy getTableCreationLimitPolicy() {
        return this.tableCreationLimitPolicy;
    }

    public final OcafeError toOcafeError() {
        switch((this.limitTypeOfUser == null ? -1 : WhenMappings.$EnumSwitchMapping$0[this.limitTypeOfUser.ordinal()])) {
            case 1: {
                return OcafeError.Companion.message(Z0.debug_message_for_create_table_error_cause_limit_count_daily, new Object[]{this.tableCreationLimitPolicy.getDailyMaxCount()});
            }
            case 2: {
                return OcafeError.Companion.message(Z0.debug_message_for_create_table_error_cause_limit_count_total, new Object[]{this.tableCreationLimitPolicy.getTotalMaxCount()});
            }
            default: {
                return null;
            }
        }
    }
}

