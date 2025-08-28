package com.kakao.adfit.common.matrix.exception;

import kotlin.Metadata;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u0000 \u00072\u00060\u0001j\u0002`\u0002:\u0001\u0007B\u0013\b\u0016\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/kakao/adfit/common/matrix/exception/InvalidDsnException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "", "cause", "<init>", "(Ljava/lang/Throwable;)V", "a", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1})
public final class InvalidDsnException extends RuntimeException {
    public static final class a {
        private a() {
            super();
        }

        public a(s s0) {
            this();
        }
    }

    public static final a a;

    static {
        InvalidDsnException.a = new a(null);
    }

    public InvalidDsnException(Throwable throwable0) {
        super(throwable0);
    }
}

