package com.kakao.keditor.plugin.pluginspec.emoticon;

import android.view.View;
import android.view.ViewGroup.LayoutParams;
import com.kakao.keditor.plugin.itemspec.emoticon.EmoticonItem;
import com.kakao.kemoticon.Emoticon;
import com.kakao.kemoticon.EmoticonView;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001F\u0010\t\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001F\u0010\u000E\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u000B2\u0006\u0010\r\u001A\u00020\fH\u0007¢\u0006\u0004\b\u000E\u0010\u000FJ\u001F\u0010\u0011\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u000B2\u0006\u0010\u0010\u001A\u00020\fH\u0007¢\u0006\u0004\b\u0011\u0010\u000F¨\u0006\u0012"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/emoticon/BindingAdapter;", "", "<init>", "()V", "Lcom/kakao/kemoticon/EmoticonView;", "view", "Lcom/kakao/keditor/plugin/itemspec/emoticon/EmoticonItem;", "emoticonItem", "Lkotlin/L;", "setEmoticon", "(Lcom/kakao/kemoticon/EmoticonView;Lcom/kakao/keditor/plugin/itemspec/emoticon/EmoticonItem;)V", "Landroid/view/View;", "", "height", "setLayoutHeight", "(Landroid/view/View;F)V", "width", "setLayoutWidth", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class BindingAdapter {
    public static final BindingAdapter INSTANCE;

    static {
        BindingAdapter.INSTANCE = new BindingAdapter();
    }

    private BindingAdapter() {
        super();
    }

    public static final void setEmoticon(EmoticonView emoticonView0, EmoticonItem emoticonItem0) {
        A.checkNotNullParameter(emoticonView0, "view");
        A.checkNotNullParameter(emoticonItem0, "emoticonItem");
        emoticonView0.setEmoticon(new Emoticon(emoticonItem0.getPackId(), emoticonItem0.getId(), emoticonItem0.getSrc()));
    }

    public static final void setLayoutHeight(View view0, float f) {
        A.checkNotNullParameter(view0, "view");
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
        A.checkNotNullExpressionValue(viewGroup$LayoutParams0, "getLayoutParams(...)");
        viewGroup$LayoutParams0.height = (int)f;
        view0.setLayoutParams(viewGroup$LayoutParams0);
    }

    public static final void setLayoutWidth(View view0, float f) {
        A.checkNotNullParameter(view0, "view");
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
        A.checkNotNullExpressionValue(viewGroup$LayoutParams0, "getLayoutParams(...)");
        viewGroup$LayoutParams0.width = (int)f;
        view0.setLayoutParams(viewGroup$LayoutParams0);
    }
}

