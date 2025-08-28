package net.daum.android.cafe.activity.photo;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.c;
import kotlin.jvm.internal.A;

public final class q implements c {
    public final int b;
    public final w c;

    public q(w w0, int v) {
        this.b = v;
        this.c = w0;
        super();
    }

    @Override  // androidx.activity.result.c
    public final void onActivityResult(Object object0) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((ActivityResult)object0), "it");
                w w1 = this.c;
                if(((ActivityResult)object0).getResultCode() == -1) {
                    w1.d(((ActivityResult)object0).getData());
                    return;
                }
                if(((ActivityResult)object0).getResultCode() == 0) {
                    w1.a(PickerError.PICKER_CANCEL.getCode());
                }
                return;
            }
            case 1: {
                A.checkNotNullParameter(((ActivityResult)object0), "it");
                w w2 = this.c;
                if(((ActivityResult)object0).getResultCode() == -1) {
                    w2.d(((ActivityResult)object0).getData());
                    return;
                }
                if(((ActivityResult)object0).getResultCode() == 0) {
                    w2.a(PickerError.PICKER_CANCEL.getCode());
                }
                return;
            }
            case 2: {
                A.checkNotNullParameter(((ActivityResult)object0), "it");
                w w3 = this.c;
                if(((ActivityResult)object0).getResultCode() == -1) {
                    w3.c(((ActivityResult)object0).getData());
                    return;
                }
                if(((ActivityResult)object0).getResultCode() == 0) {
                    w3.a(PickerError.PICKER_CANCEL.getCode());
                }
                return;
            }
            default: {
                A.checkNotNullParameter(((ActivityResult)object0), "it");
                w w0 = this.c;
                if(((ActivityResult)object0).getResultCode() == -1) {
                    w0.c(((ActivityResult)object0).getData());
                    return;
                }
                if(((ActivityResult)object0).getResultCode() == 0) {
                    w0.a(PickerError.PICKER_CANCEL.getCode());
                }
            }
        }
    }
}

