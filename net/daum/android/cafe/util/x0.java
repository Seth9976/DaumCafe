package net.daum.android.cafe.util;

import android.content.Context;
import android.widget.Toast;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.exception.ExceptionCode;

public final class x0 {
    public x0() {
        super();
    }

    public static void showErrorToast(Context context0, Exception exception0) {
        ExceptionCode exceptionCode0 = ExceptionCode.getExceptionCode(exception0);
        if(ExceptionCode.MCAFE_INTERNAL_NETWORK_ERROR.equals(exceptionCode0)) {
            x0.showToast(context0, Z0.error_toast_bad_network);
            return;
        }
        x0.showToast(context0, Z0.error_toast_request_fail);
    }

    public static void showToast(Context context0, int v) {
        if(context0 != null && v != 0) {
            Toast.makeText(context0, v, 0).show();
        }
    }

    public static void showToast(Context context0, CharSequence charSequence0) {
        if(context0 != null && !z.isEmpty(charSequence0)) {
            Toast.makeText(context0, charSequence0, 0).show();
        }
    }
}

