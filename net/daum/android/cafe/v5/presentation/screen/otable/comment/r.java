package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import Fd.d;
import android.text.Editable;
import android.text.TextWatcher;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.util.z;

public final class r implements TextWatcher {
    public final OtableCommentWriterView b;

    public r(OtableCommentWriterView otableCommentWriterView0) {
        this.b = otableCommentWriterView0;
        super();
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
        boolean z;
        String s = String.valueOf(editable0);
        OtableCommentWriterView otableCommentWriterView0 = this.b;
        OtableCommentWriterView.access$applyHintTextSize(otableCommentWriterView0, s);
        if(s.length() <= 0) {
            d d0 = otableCommentWriterView0.d;
            if(d0 == null) {
                A.throwUninitializedPropertyAccessException("attachLayout");
                d0 = null;
            }
            z = d0.hasAttach();
        }
        else {
            z = true;
        }
        OtableCommentWriterView.access$updateEditState(otableCommentWriterView0, z);
        z.limitEditTextByCharLength(otableCommentWriterView0.getBinding().commentWriterEditContent, 600);
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }
}

