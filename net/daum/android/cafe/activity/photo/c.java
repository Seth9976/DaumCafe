package net.daum.android.cafe.activity.photo;

import kotlin.jvm.internal.s;

public final class C {
    public C(s s0) {
        super();
    }

    public final int getMessage(int v) {
        PickerError[] arr_pickerError = PickerError.values();
        for(int v1 = 0; v1 < arr_pickerError.length; ++v1) {
            if(arr_pickerError[v1].getCode() == v) {
                return arr_pickerError[v1].getMessageRes();
            }
        }
        return PickerError.PICKER_ATTACH_ERROR.getMessageRes();
    }
}

