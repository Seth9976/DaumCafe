package net.daum.android.cafe.v5.domain.model.error;

import kotlin.Metadata;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Z0;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\n\u000B\f\r\u000EB\u001B\b\u0004\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\b\u0082\u0001\u0005\u000F\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/error/CafeErrorCodeModel;", "", "code", "", "message", "<init>", "(II)V", "getCode", "()I", "getMessage", "MSEARCH_FORBIDDEN", "MSEARCH_REALNAMEFAIL", "MSEARCH_FORBIDDEN_ADULT", "NETWORK_ERROR", "UNKNOWN", "Lnet/daum/android/cafe/v5/domain/model/error/CafeErrorCodeModel$MSEARCH_FORBIDDEN;", "Lnet/daum/android/cafe/v5/domain/model/error/CafeErrorCodeModel$MSEARCH_FORBIDDEN_ADULT;", "Lnet/daum/android/cafe/v5/domain/model/error/CafeErrorCodeModel$MSEARCH_REALNAMEFAIL;", "Lnet/daum/android/cafe/v5/domain/model/error/CafeErrorCodeModel$NETWORK_ERROR;", "Lnet/daum/android/cafe/v5/domain/model/error/CafeErrorCodeModel$UNKNOWN;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class CafeErrorCodeModel {
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/error/CafeErrorCodeModel$MSEARCH_FORBIDDEN;", "Lnet/daum/android/cafe/v5/domain/model/error/CafeErrorCodeModel;", "<init>", "()V", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class MSEARCH_FORBIDDEN extends CafeErrorCodeModel {
        public static final int $stable;
        public static final MSEARCH_FORBIDDEN INSTANCE;

        static {
            MSEARCH_FORBIDDEN.INSTANCE = new MSEARCH_FORBIDDEN();
        }

        private MSEARCH_FORBIDDEN() {
            super(60086, Z0.cafe_error_code_60086, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/error/CafeErrorCodeModel$MSEARCH_FORBIDDEN_ADULT;", "Lnet/daum/android/cafe/v5/domain/model/error/CafeErrorCodeModel;", "<init>", "()V", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class MSEARCH_FORBIDDEN_ADULT extends CafeErrorCodeModel {
        public static final int $stable;
        public static final MSEARCH_FORBIDDEN_ADULT INSTANCE;

        static {
            MSEARCH_FORBIDDEN_ADULT.INSTANCE = new MSEARCH_FORBIDDEN_ADULT();
        }

        private MSEARCH_FORBIDDEN_ADULT() {
            super(60088, Z0.cafe_error_code_60088, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/error/CafeErrorCodeModel$MSEARCH_REALNAMEFAIL;", "Lnet/daum/android/cafe/v5/domain/model/error/CafeErrorCodeModel;", "<init>", "()V", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class MSEARCH_REALNAMEFAIL extends CafeErrorCodeModel {
        public static final int $stable;
        public static final MSEARCH_REALNAMEFAIL INSTANCE;

        static {
            MSEARCH_REALNAMEFAIL.INSTANCE = new MSEARCH_REALNAMEFAIL();
        }

        private MSEARCH_REALNAMEFAIL() {
            super(60087, Z0.cafe_error_code_60087, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/error/CafeErrorCodeModel$NETWORK_ERROR;", "Lnet/daum/android/cafe/v5/domain/model/error/CafeErrorCodeModel;", "<init>", "()V", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class NETWORK_ERROR extends CafeErrorCodeModel {
        public static final int $stable;
        public static final NETWORK_ERROR INSTANCE;

        static {
            NETWORK_ERROR.INSTANCE = new NETWORK_ERROR();
        }

        private NETWORK_ERROR() {
            super(-11, Z0.error_toast_bad_network, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/error/CafeErrorCodeModel$UNKNOWN;", "Lnet/daum/android/cafe/v5/domain/model/error/CafeErrorCodeModel;", "<init>", "()V", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class UNKNOWN extends CafeErrorCodeModel {
        public static final int $stable;
        public static final UNKNOWN INSTANCE;

        static {
            UNKNOWN.INSTANCE = new UNKNOWN();
        }

        private UNKNOWN() {
            super(0, Z0.ErrorLayout_description_common_exception_dao, null);
        }
    }

    public static final int $stable;
    private final int code;
    private final int message;

    private CafeErrorCodeModel(int v, int v1) {
        super();
        this.code = v;
        this.message = v1;
    }

    public CafeErrorCodeModel(int v, int v1, s s0) {
        this(v, v1);
    }

    public final int getCode() {
        return this.code;
    }

    public final int getMessage() {
        return this.message;
    }
}

