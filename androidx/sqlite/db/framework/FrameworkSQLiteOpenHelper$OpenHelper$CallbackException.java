package androidx.sqlite.db.framework;

import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\n\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001A\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001A\u0004\b\n\u0010\u000BR\u001A\u0010\u0006\u001A\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001A\u0004\b\r\u0010\u000E¨\u0006\u000F"}, d2 = {"androidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$OpenHelper$CallbackException", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$OpenHelper$CallbackName;", "callbackName", "", "cause", "<init>", "(Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$OpenHelper$CallbackName;Ljava/lang/Throwable;)V", "Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$OpenHelper$CallbackName;", "getCallbackName", "()Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$OpenHelper$CallbackName;", "Ljava/lang/Throwable;", "getCause", "()Ljava/lang/Throwable;", "sqlite-framework_release"}, k = 1, mv = {2, 0, 0}, xi = 0x30)
final class FrameworkSQLiteOpenHelper.OpenHelper.CallbackException extends RuntimeException {
    private final FrameworkSQLiteOpenHelper.OpenHelper.CallbackName callbackName;
    private final Throwable cause;

    public FrameworkSQLiteOpenHelper.OpenHelper.CallbackException(FrameworkSQLiteOpenHelper.OpenHelper.CallbackName frameworkSQLiteOpenHelper$OpenHelper$CallbackName0, Throwable throwable0) {
        A.checkNotNullParameter(frameworkSQLiteOpenHelper$OpenHelper$CallbackName0, "callbackName");
        A.checkNotNullParameter(throwable0, "cause");
        super(throwable0);
        this.callbackName = frameworkSQLiteOpenHelper$OpenHelper$CallbackName0;
        this.cause = throwable0;
    }

    public final FrameworkSQLiteOpenHelper.OpenHelper.CallbackName getCallbackName() {
        return this.callbackName;
    }

    @Override
    public Throwable getCause() {
        return this.cause;
    }
}

