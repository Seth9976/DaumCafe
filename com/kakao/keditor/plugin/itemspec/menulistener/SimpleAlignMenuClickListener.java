package com.kakao.keditor.plugin.itemspec.menulistener;

import com.kakao.keditor.plugin.attrs.Alignment;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0003\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000F\u0010\u0007\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/menulistener/SimpleAlignMenuClickListener;", "", "Lcom/kakao/keditor/plugin/attrs/Alignment;", "alignment", "Lkotlin/L;", "onAlignmentClicked", "(Lcom/kakao/keditor/plugin/attrs/Alignment;)V", "onRemoveMenuClicked", "()V", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface SimpleAlignMenuClickListener {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public static final class DefaultImpls {
        public static void onAlignmentClicked(SimpleAlignMenuClickListener simpleAlignMenuClickListener0, Alignment alignment0) {
            A.checkNotNullParameter(alignment0, "alignment");
        }

        public static void onRemoveMenuClicked(SimpleAlignMenuClickListener simpleAlignMenuClickListener0) {
        }
    }

    void onAlignmentClicked(Alignment arg1);

    void onRemoveMenuClicked();
}

