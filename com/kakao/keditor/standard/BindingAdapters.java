package com.kakao.keditor.standard;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.Button;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.kakao.common.widget.ContentDescriptionKt;
import com.kakao.keditor.plugin.attrs.Alignment;
import com.kakao.keditor.plugin.attrs.item.Aligned;
import com.kakao.keditor.plugin.attrs.item.MobileStyle;
import com.kakao.keditor.toolbar.ToolbarStandardKt;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u000E\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00C6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00A2\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006H\u0007\u00A2\u0006\u0004\b\t\u0010\nJ!\u0010\u000B\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006H\u0007\u00A2\u0006\u0004\b\u000B\u0010\nJ3\u0010\u0011\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\r\u001A\u00020\f2\b\u0010\u000F\u001A\u0004\u0018\u00010\u000E2\b\u0010\u0010\u001A\u0004\u0018\u00010\u000EH\u0007\u00A2\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u0011\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0013\u001A\u00020\u000E2\b\u0010\u000F\u001A\u0004\u0018\u00010\u000E2\b\u0010\u0010\u001A\u0004\u0018\u00010\u000EH\u0007\u00A2\u0006\u0004\b\u0011\u0010\u0014J3\u0010\u0018\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0015\u001A\u00020\u00062\b\u0010\u0016\u001A\u0004\u0018\u00010\u000E2\b\u0010\u0017\u001A\u0004\u0018\u00010\u0006H\u0007\u00A2\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001B\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\b\b\u0001\u0010\u001A\u001A\u00020\fH\u0007\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\u001F\u0010 \u001A\u00020\b2\u0006\u0010\u001E\u001A\u00020\u001D2\u0006\u0010\u001F\u001A\u00020\fH\u0007\u00A2\u0006\u0004\b \u0010!J\u001F\u0010$\u001A\u00020\b2\u0006\u0010\u001E\u001A\u00020\u001D2\u0006\u0010#\u001A\u00020\"H\u0007\u00A2\u0006\u0004\b$\u0010%J\u001F\u0010&\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010#\u001A\u00020\"H\u0007\u00A2\u0006\u0004\b&\u0010\'J\u001F\u0010)\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010(\u001A\u00020\u0006H\u0007\u00A2\u0006\u0004\b)\u0010*J\u001B\u0010-\u001A\u00020\b*\u00020\u00042\u0006\u0010,\u001A\u00020+H\u0007\u00A2\u0006\u0004\b-\u0010.J!\u00100\u001A\u00020\b2\u0006\u0010\u001E\u001A\u00020\u001D2\b\u00100\u001A\u0004\u0018\u00010/H\u0007\u00A2\u0006\u0004\b0\u00101J!\u00104\u001A\u00020\b2\u0006\u0010\u001E\u001A\u00020\u001D2\b\u00103\u001A\u0004\u0018\u000102H\u0007\u00A2\u0006\u0004\b4\u00105\u00A8\u00066"}, d2 = {"Lcom/kakao/keditor/standard/BindingAdapters;", "", "<init>", "()V", "Landroid/view/View;", "view", "", "visible", "Lkotlin/L;", "goneUnless", "(Landroid/view/View;Ljava/lang/Boolean;)V", "invisibleUnless", "", "templateResId", "", "arg", "extra", "setContentDescriptionWith", "(Landroid/view/View;ILjava/lang/String;Ljava/lang/String;)V", "template", "(Landroid/view/View;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "isButton", "hint", "talkBackIsSelected", "applyAccessibilityInfo", "(Landroid/view/View;ZLjava/lang/String;Ljava/lang/Boolean;)V", "id", "setRuntimeId", "(Landroid/view/View;I)V", "Landroid/widget/ImageView;", "imageView", "resId", "setSrc", "(Landroid/widget/ImageView;I)V", "Landroid/graphics/drawable/Drawable;", "drawable", "setSrcDrawable", "(Landroid/widget/ImageView;Landroid/graphics/drawable/Drawable;)V", "setBackgroundSrcDrawable", "(Landroid/view/View;Landroid/graphics/drawable/Drawable;)V", "selected", "setSelected", "(Landroid/view/View;Z)V", "Lcom/kakao/keditor/plugin/attrs/item/Aligned;", "aligned", "setAlign", "(Landroid/view/View;Lcom/kakao/keditor/plugin/attrs/item/Aligned;)V", "Lcom/kakao/keditor/plugin/attrs/Alignment;", "alignment", "(Landroid/widget/ImageView;Lcom/kakao/keditor/plugin/attrs/Alignment;)V", "Lcom/kakao/keditor/plugin/attrs/item/MobileStyle;", "mobileStyle", "mobileStyleVisible", "(Landroid/widget/ImageView;Lcom/kakao/keditor/plugin/attrs/item/MobileStyle;)V", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class BindingAdapters {
    public static final BindingAdapters INSTANCE;

    static {
        BindingAdapters.INSTANCE = new BindingAdapters();
    }

    private BindingAdapters() {
        super();
    }

    public static final void alignment(ImageView imageView0, Alignment alignment0) {
        A.checkNotNullParameter(imageView0, "imageView");
        if(alignment0 != null) {
            ToolbarStandardKt.setAlignment(imageView0, alignment0);
        }
    }

    public static final void applyAccessibilityInfo(View view0, boolean z, String s, Boolean boolean0) {
        A.checkNotNullParameter(view0, "view");
        if(z) {
            ContentDescriptionKt.applyAccessibilityInfo$default(view0, G.getOrCreateKotlinClass(Button.class), s, null, null, boolean0, 12, null);
            return;
        }
        ContentDescriptionKt.applyAccessibilityInfo$default(view0, null, s, null, null, boolean0, 13, null);
    }

    public static final void goneUnless(View view0, Boolean boolean0) {
        A.checkNotNullParameter(view0, "view");
        view0.setVisibility((A.areEqual(boolean0, Boolean.TRUE) ? 0 : 8));
    }

    public static final void invisibleUnless(View view0, Boolean boolean0) {
        A.checkNotNullParameter(view0, "view");
        view0.setVisibility((A.areEqual(boolean0, Boolean.TRUE) ? 0 : 4));
    }

    public static final void mobileStyleVisible(ImageView imageView0, MobileStyle mobileStyle0) {
        A.checkNotNullParameter(imageView0, "imageView");
        ToolbarStandardKt.setMobileStyleVisible(imageView0, mobileStyle0);
    }

    public static final void setAlign(View view0, Aligned aligned0) {
        A.checkNotNullParameter(view0, "<this>");
        A.checkNotNullParameter(aligned0, "aligned");
        if(view0.getParent() instanceof FrameLayout) {
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
            A.checkNotNull(viewGroup$LayoutParams0, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            ((FrameLayout.LayoutParams)viewGroup$LayoutParams0).gravity = aligned0.getAlignment().toGravity();
            view0.requestLayout();
        }
    }

    public static final void setBackgroundSrcDrawable(View view0, Drawable drawable0) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(drawable0, "drawable");
        view0.setBackgroundDrawable(drawable0);
    }

    public static final void setContentDescriptionWith(View view0, int v, String s, String s1) {
        A.checkNotNullParameter(view0, "view");
        ContentDescriptionKt.setContentDescriptionWith(view0, v, new Object[]{s, s1});
    }

    public static final void setContentDescriptionWith(View view0, String s, String s1, String s2) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(s, "template");
        ContentDescriptionKt.setContentDescriptionWith(view0, s, new Object[]{s1, s2});
    }

    public static final void setRuntimeId(View view0, int v) {
        A.checkNotNullParameter(view0, "view");
        view0.setId(v);
    }

    public static final void setSelected(View view0, boolean z) {
        A.checkNotNullParameter(view0, "view");
        view0.setSelected(z);
    }

    public static final void setSrc(ImageView imageView0, int v) {
        A.checkNotNullParameter(imageView0, "imageView");
        imageView0.setImageResource(v);
    }

    public static final void setSrcDrawable(ImageView imageView0, Drawable drawable0) {
        A.checkNotNullParameter(imageView0, "imageView");
        A.checkNotNullParameter(drawable0, "drawable");
        imageView0.setImageDrawable(drawable0);
    }
}

