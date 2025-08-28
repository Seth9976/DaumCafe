package com.kakao.keditor.plugin.itemspec.menulistener;

import com.kakao.keditor.plugin.attrs.Alignment;
import com.kakao.keditor.plugin.attrs.item.MobileStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0003\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000F\u0010\u0007\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000F\u0010\t\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001A\u00020\u00042\u0006\u0010\u000B\u001A\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000F\u0010\u000E\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\u000E\u0010\bJ\u000F\u0010\u000F\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\u000F\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/menulistener/MediaMenuClickListener;", "", "Lcom/kakao/keditor/plugin/attrs/item/MobileStyle;", "mobileStyle", "Lkotlin/L;", "onMobileStyleChangeClicked", "(Lcom/kakao/keditor/plugin/attrs/item/MobileStyle;)V", "onLinkClicked", "()V", "onEditImageClicked", "Lcom/kakao/keditor/plugin/attrs/Alignment;", "alignment", "onAlignmentChanged", "(Lcom/kakao/keditor/plugin/attrs/Alignment;)V", "onRemoveMenuClicked", "onEditImageGridClicked", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface MediaMenuClickListener {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public static final class DefaultImpls {
        public static void onAlignmentChanged(MediaMenuClickListener mediaMenuClickListener0, Alignment alignment0) {
            A.checkNotNullParameter(alignment0, "alignment");
        }

        public static void onEditImageClicked(MediaMenuClickListener mediaMenuClickListener0) {
        }

        public static void onEditImageGridClicked(MediaMenuClickListener mediaMenuClickListener0) {
        }

        public static void onLinkClicked(MediaMenuClickListener mediaMenuClickListener0) {
        }

        public static void onMobileStyleChangeClicked(MediaMenuClickListener mediaMenuClickListener0, MobileStyle mobileStyle0) {
            A.checkNotNullParameter(mobileStyle0, "mobileStyle");
        }

        public static void onRemoveMenuClicked(MediaMenuClickListener mediaMenuClickListener0) {
        }
    }

    void onAlignmentChanged(Alignment arg1);

    void onEditImageClicked();

    void onEditImageGridClicked();

    void onLinkClicked();

    void onMobileStyleChangeClicked(MobileStyle arg1);

    void onRemoveMenuClicked();
}

