package com.kakao.keditor.toolbar;

import android.widget.ImageView;
import com.kakao.common.widget.ContentDescriptionKt;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.R.drawable;
import com.kakao.keditor.R.string;
import com.kakao.keditor.plugin.attrs.Alignment.Center;
import com.kakao.keditor.plugin.attrs.Alignment.Justify;
import com.kakao.keditor.plugin.attrs.Alignment.Left;
import com.kakao.keditor.plugin.attrs.Alignment.Right;
import com.kakao.keditor.plugin.attrs.Alignment;
import com.kakao.keditor.plugin.attrs.item.MobileStyle;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001A\u0019\u0010\u0004\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001A\u001B\u0010\b\u001A\u00020\u0003*\u00020\u00002\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroid/widget/ImageView;", "Lcom/kakao/keditor/plugin/attrs/Alignment;", "alignment", "Lkotlin/L;", "setAlignment", "(Landroid/widget/ImageView;Lcom/kakao/keditor/plugin/attrs/Alignment;)V", "Lcom/kakao/keditor/plugin/attrs/item/MobileStyle;", "input", "setMobileStyleVisible", "(Landroid/widget/ImageView;Lcom/kakao/keditor/plugin/attrs/item/MobileStyle;)V", "keditor_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class ToolbarStandardKt {
    public static final void setAlignment(ImageView imageView0, Alignment alignment0) {
        int v1;
        int v;
        A.checkNotNullParameter(imageView0, "<this>");
        A.checkNotNullParameter(alignment0, "alignment");
        if(alignment0 instanceof Left) {
            v = drawable.ke_toolbar_btn_align_left;
        }
        else {
            if(alignment0 instanceof Center) {
                v = drawable.ke_toolbar_btn_align_center;
                goto label_13;
            }
            if(alignment0 instanceof Right) {
                v = drawable.ke_toolbar_btn_align_right;
            }
            else if(alignment0 instanceof Justify) {
                v = drawable.ke_toolbar_btn_align_justify;
            }
            else {
                throw new NoWhenBranchMatchedException();
            }
        }
    label_13:
        imageView0.setImageResource(v);
        if(alignment0 instanceof Left) {
            v1 = string.cd_align_type_left;
        }
        else {
            if(alignment0 instanceof Center) {
                v1 = string.cd_align_type_center;
                ContentDescriptionKt.setContentDescriptionWith(imageView0, v1, new Object[0]);
                return;
            }
            if(alignment0 instanceof Right) {
                v1 = string.cd_align_type_right;
            }
            else if(alignment0 instanceof Justify) {
                v1 = string.cd_align_type_justify;
            }
            else {
                throw new NoWhenBranchMatchedException();
            }
        }
        ContentDescriptionKt.setContentDescriptionWith(imageView0, v1, new Object[0]);
    }

    public static final void setMobileStyleVisible(ImageView imageView0, MobileStyle mobileStyle0) {
        A.checkNotNullParameter(imageView0, "<this>");
        if(mobileStyle0 != null) {
            Object object0 = Keditor.INSTANCE.getConfig().get("image_style");
            String[] arr_s = null;
            if(!(object0 instanceof String[])) {
                object0 = null;
            }
            if(((String[])object0) != null) {
                arr_s = (String[])object0;
            }
            if(arr_s != null) {
                imageView0.setVisibility((arr_s.length <= 1 || b0.contains(arr_s, mobileStyle0.getStr()) ? 8 : 0));
            }
        }
    }
}

