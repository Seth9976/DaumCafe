package net.daum.android.cafe.activity.homemain.apphome;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import retrofit2.HttpException;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001A\u00020\u0004HÆ\u0003J\u0013\u0010\n\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u0004HÆ\u0001J\u0013\u0010\u000B\u001A\u00020\f2\b\u0010\r\u001A\u0004\u0018\u00010\u000EHÖ\u0003J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001A\u00020\u0012HÖ\u0001R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lnet/daum/android/cafe/activity/homemain/apphome/MigrationFailedException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "httpException", "Lretrofit2/HttpException;", "<init>", "(Lretrofit2/HttpException;)V", "getHttpException", "()Lretrofit2/HttpException;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class MigrationFailedException extends RuntimeException {
    public static final int $stable = 8;
    private final HttpException httpException;

    public MigrationFailedException(HttpException httpException0) {
        A.checkNotNullParameter(httpException0, "httpException");
        super(httpException0);
        this.httpException = httpException0;
    }

    public final HttpException component1() {
        return this.httpException;
    }

    public final MigrationFailedException copy(HttpException httpException0) {
        A.checkNotNullParameter(httpException0, "httpException");
        return new MigrationFailedException(httpException0);
    }

    public static MigrationFailedException copy$default(MigrationFailedException migrationFailedException0, HttpException httpException0, int v, Object object0) {
        if((v & 1) != 0) {
            httpException0 = migrationFailedException0.httpException;
        }
        return migrationFailedException0.copy(httpException0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof MigrationFailedException ? A.areEqual(this.httpException, ((MigrationFailedException)object0).httpException) : false;
    }

    public final HttpException getHttpException() {
        return this.httpException;
    }

    @Override
    public int hashCode() {
        return this.httpException.hashCode();
    }

    @Override
    public String toString() {
        return "MigrationFailedException(httpException=" + this.httpException + ")";
    }
}

