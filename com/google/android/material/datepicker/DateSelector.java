package com.google.android.material.datepicker;

import Ab.k;
import Va.b;
import android.os.Parcelable;
import android.widget.EditText;

public interface DateSelector extends Parcelable {
    static void showKeyboardWithAutoHideBehavior(EditText[] arr_editText) {
        if(arr_editText.length == 0) {
            return;
        }
        b b0 = new b(arr_editText, 1);
        for(int v = 0; v < arr_editText.length; ++v) {
            arr_editText[v].setOnFocusChangeListener(b0);
        }
        EditText editText0 = arr_editText[0];
        editText0.postDelayed(new k(editText0, 22), 100L);
    }
}

