package net.daum.android.cafe.v5.domain.model;

import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.presentation.base.G;
import net.daum.android.cafe.v5.presentation.base.I;
import net.daum.android.cafe.v5.presentation.base.J;
import net.daum.android.cafe.v5.presentation.model.DisplayErrorMethod;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u000F\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u001A2\u00020\u0001:\u0001\u001AB%\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0007HÆ\u0003J\'\u0010\u0013\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001A\u00020\u00072\b\u0010\u0015\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001A\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000F¨\u0006\u001B"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/ErrorHandleParam;", "", "displayErrorMethod", "Lnet/daum/android/cafe/v5/presentation/model/DisplayErrorMethod;", "actionOnErrorAlertOk", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel$OnAlertClickEvent;", "cancellableAlert", "", "<init>", "(Lnet/daum/android/cafe/v5/presentation/model/DisplayErrorMethod;Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel$OnAlertClickEvent;Z)V", "getDisplayErrorMethod", "()Lnet/daum/android/cafe/v5/presentation/model/DisplayErrorMethod;", "getActionOnErrorAlertOk", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel$OnAlertClickEvent;", "getCancellableAlert", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ErrorHandleParam {
    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000E\u0010\b\u001A\u00020\u00052\u0006\u0010\b\u001A\u00020\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/ErrorHandleParam$Companion;", "", "<init>", "()V", "FINISH_VIEW_ON_ERROR", "Lnet/daum/android/cafe/v5/domain/model/ErrorHandleParam;", "getFINISH_VIEW_ON_ERROR", "()Lnet/daum/android/cafe/v5/domain/model/ErrorHandleParam;", "finishViewOnError", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        // 去混淆评级： 低(20)
        public final ErrorHandleParam finishViewOnError(boolean z) {
            return z ? new ErrorHandleParam(null, G.INSTANCE, false, 5, null) : new ErrorHandleParam(null, I.INSTANCE, false, 5, null);
        }

        public final ErrorHandleParam getFINISH_VIEW_ON_ERROR() {
            return ErrorHandleParam.FINISH_VIEW_ON_ERROR;
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private static final ErrorHandleParam FINISH_VIEW_ON_ERROR;
    private final J actionOnErrorAlertOk;
    private final boolean cancellableAlert;
    private final DisplayErrorMethod displayErrorMethod;

    static {
        ErrorHandleParam.Companion = new Companion(null);
        ErrorHandleParam.FINISH_VIEW_ON_ERROR = new ErrorHandleParam(null, G.INSTANCE, false, 5, null);
    }

    public ErrorHandleParam() {
        this(null, null, false, 7, null);
    }

    public ErrorHandleParam(DisplayErrorMethod displayErrorMethod0, J j0, boolean z) {
        A.checkNotNullParameter(displayErrorMethod0, "displayErrorMethod");
        A.checkNotNullParameter(j0, "actionOnErrorAlertOk");
        super();
        this.displayErrorMethod = displayErrorMethod0;
        this.actionOnErrorAlertOk = j0;
        this.cancellableAlert = z;
    }

    public ErrorHandleParam(DisplayErrorMethod displayErrorMethod0, J j0, boolean z, int v, s s0) {
        if((v & 1) != 0) {
            displayErrorMethod0 = DisplayErrorMethod.Alert;
        }
        if((v & 2) != 0) {
            j0 = I.INSTANCE;
        }
        if((v & 4) != 0) {
            z = false;
        }
        this(displayErrorMethod0, j0, z);
    }

    public final DisplayErrorMethod component1() {
        return this.displayErrorMethod;
    }

    public final J component2() {
        return this.actionOnErrorAlertOk;
    }

    public final boolean component3() {
        return this.cancellableAlert;
    }

    public final ErrorHandleParam copy(DisplayErrorMethod displayErrorMethod0, J j0, boolean z) {
        A.checkNotNullParameter(displayErrorMethod0, "displayErrorMethod");
        A.checkNotNullParameter(j0, "actionOnErrorAlertOk");
        return new ErrorHandleParam(displayErrorMethod0, j0, z);
    }

    public static ErrorHandleParam copy$default(ErrorHandleParam errorHandleParam0, DisplayErrorMethod displayErrorMethod0, J j0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            displayErrorMethod0 = errorHandleParam0.displayErrorMethod;
        }
        if((v & 2) != 0) {
            j0 = errorHandleParam0.actionOnErrorAlertOk;
        }
        if((v & 4) != 0) {
            z = errorHandleParam0.cancellableAlert;
        }
        return errorHandleParam0.copy(displayErrorMethod0, j0, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof ErrorHandleParam)) {
            return false;
        }
        if(this.displayErrorMethod != ((ErrorHandleParam)object0).displayErrorMethod) {
            return false;
        }
        return A.areEqual(this.actionOnErrorAlertOk, ((ErrorHandleParam)object0).actionOnErrorAlertOk) ? this.cancellableAlert == ((ErrorHandleParam)object0).cancellableAlert : false;
    }

    public final J getActionOnErrorAlertOk() {
        return this.actionOnErrorAlertOk;
    }

    public final boolean getCancellableAlert() {
        return this.cancellableAlert;
    }

    public final DisplayErrorMethod getDisplayErrorMethod() {
        return this.displayErrorMethod;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.cancellableAlert) + (this.actionOnErrorAlertOk.hashCode() + this.displayErrorMethod.hashCode() * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ErrorHandleParam(displayErrorMethod=");
        stringBuilder0.append(this.displayErrorMethod);
        stringBuilder0.append(", actionOnErrorAlertOk=");
        stringBuilder0.append(this.actionOnErrorAlertOk);
        stringBuilder0.append(", cancellableAlert=");
        return z.l(stringBuilder0, this.cancellableAlert, ")");
    }
}

