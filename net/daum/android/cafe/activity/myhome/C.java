package net.daum.android.cafe.activity.myhome;

import A7.g;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.model.Cafes;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import za.i;

public final class c implements g {
    public final int b;
    public final EditMyCafeActivity c;

    public c(EditMyCafeActivity editMyCafeActivity0, int v) {
        this.b = v;
        this.c = editMyCafeActivity0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        i i0 = null;
        EditMyCafeActivity editMyCafeActivity0 = this.c;
        switch(this.b) {
            case 0: {
                RequestResult requestResult0 = (RequestResult)object0;
                Kd.c c0 = editMyCafeActivity0.s;
                if(c0 == null) {
                    A.throwUninitializedPropertyAccessException("progressDialog");
                }
                else {
                    i0 = c0;
                }
                ((Kd.c)i0).dismiss();
                x0.showToast(editMyCafeActivity0, Z0.favorite_cafe_edit_success_message);
                editMyCafeActivity0.setResult(-1);
                editMyCafeActivity0.finish();
                return;
            }
            case 1: {
                Throwable throwable0 = (Throwable)object0;
                Kd.c c1 = editMyCafeActivity0.s;
                if(c1 == null) {
                    A.throwUninitializedPropertyAccessException("progressDialog");
                }
                else {
                    i0 = c1;
                }
                ((Kd.c)i0).dismiss();
                x0.showToast(editMyCafeActivity0, Z0.error_toast_request_fail);
                return;
            }
            case 2: {
                A.checkNotNullParameter(((Cafes)object0), "cafes");
                if(((Cafes)object0).getList() != null && !((Cafes)object0).getList().isEmpty()) {
                    i i2 = editMyCafeActivity0.r;
                    if(i2 == null) {
                        A.throwUninitializedPropertyAccessException("view");
                    }
                    else {
                        i0 = i2;
                    }
                    i0.onUpdateData(((Cafes)object0));
                    return;
                }
                i i3 = editMyCafeActivity0.r;
                if(i3 == null) {
                    A.throwUninitializedPropertyAccessException("view");
                }
                else {
                    i0 = i3;
                }
                i0.showErrorLayout(ErrorLayoutType.FAVCAFE_NOT_EXIST);
                return;
            }
            default: {
                i i1 = editMyCafeActivity0.r;
                if(i1 == null) {
                    A.throwUninitializedPropertyAccessException("view");
                }
                else {
                    i0 = i1;
                }
                i0.showErrorLayout(ExceptionCode.getErrorLayoutType(((Exception)(((Throwable)object0)))));
            }
        }
    }
}

