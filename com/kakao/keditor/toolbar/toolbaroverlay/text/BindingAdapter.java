package com.kakao.keditor.toolbar.toolbaroverlay.text;

import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001B\u0010\b\u001A\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001A\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001B\u0010\b\u001A\u00020\u0007*\u00020\n2\u0006\u0010\u0006\u001A\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\u000B¨\u0006\f"}, d2 = {"Lcom/kakao/keditor/toolbar/toolbaroverlay/text/BindingAdapter;", "", "<init>", "()V", "Lcom/kakao/keditor/toolbar/toolbaroverlay/text/TextColorMenuBtnView;", "", "color", "Lkotlin/L;", "setColor", "(Lcom/kakao/keditor/toolbar/toolbaroverlay/text/TextColorMenuBtnView;I)V", "Lcom/kakao/keditor/toolbar/toolbaroverlay/text/TextBackgroundColorMenuBtnView;", "(Lcom/kakao/keditor/toolbar/toolbaroverlay/text/TextBackgroundColorMenuBtnView;I)V", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class BindingAdapter {
    public static final BindingAdapter INSTANCE;

    static {
        BindingAdapter.INSTANCE = new BindingAdapter();
    }

    private BindingAdapter() {
        super();
    }

    public static final void setColor(TextBackgroundColorMenuBtnView textBackgroundColorMenuBtnView0, int v) {
        A.checkNotNullParameter(textBackgroundColorMenuBtnView0, "<this>");
        textBackgroundColorMenuBtnView0.setColor(v);
    }

    public static final void setColor(TextColorMenuBtnView textColorMenuBtnView0, int v) {
        A.checkNotNullParameter(textColorMenuBtnView0, "<this>");
        textColorMenuBtnView0.setColor(v);
    }
}

