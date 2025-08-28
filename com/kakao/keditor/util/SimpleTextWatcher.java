package com.kakao.keditor.util;

import android.text.Editable;
import android.text.TextWatcher;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\b\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u000E\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\t2\u0006\u0010\u000B\u001A\u00020\n2\u0006\u0010\f\u001A\u00020\n2\u0006\u0010\r\u001A\u00020\nH\u0016¢\u0006\u0004\b\u000E\u0010\u000FJ/\u0010\u0011\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\t2\u0006\u0010\u000B\u001A\u00020\n2\u0006\u0010\u0010\u001A\u00020\n2\u0006\u0010\f\u001A\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u000F¨\u0006\u0012"}, d2 = {"Lcom/kakao/keditor/util/SimpleTextWatcher;", "Landroid/text/TextWatcher;", "<init>", "()V", "Landroid/text/Editable;", "s", "Lkotlin/L;", "afterTextChanged", "(Landroid/text/Editable;)V", "", "", "start", "count", "after", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public class SimpleTextWatcher implements TextWatcher {
    public SimpleTextWatcher() {
        super();
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
        A.checkNotNullParameter(editable0, "s");
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
        A.checkNotNullParameter(charSequence0, "s");
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
        A.checkNotNullParameter(charSequence0, "s");
    }
}

