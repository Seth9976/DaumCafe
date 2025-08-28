package net.daum.android.cafe.activity.image;

import Bb.c;
import android.text.Spanned;
import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import net.daum.android.cafe.widget.cafelayout.ProgressableView;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.cafelayout.navigationbar.i;
import u0.h;

public final class s {
    public static final int $stable = 8;
    public final ImageViewerActivity a;
    public final CafeLayout b;
    public final int c;

    public s(ImageViewerActivity imageViewerActivity0, CafeLayout cafeLayout0, int v) {
        A.checkNotNullParameter(imageViewerActivity0, "activity");
        A.checkNotNullParameter(cafeLayout0, "cafeLayout");
        super();
        this.a = imageViewerActivity0;
        this.b = cafeLayout0;
        this.c = v;
        cafeLayout0.overlayNavigationBar();
        cafeLayout0.transparentAppbarLayout();
        cafeLayout0.setOnClickNavigationBarMenuListener(new c(this, 17));
    }

    public static final ImageViewerActivity access$getActivity$p(s s0) {
        return s0.a;
    }

    public static final void access$setDownloadButtonInProgress(s s0) {
        s0.getClass();
        i i0 = s0.b.getNavigationBar();
        View view0 = null;
        View view1 = i0 == null ? null : i0.findButtonByType(NavigationButtonType.DOWNLOAD);
        if(view1 instanceof ProgressableView) {
            view0 = view1;
        }
        if(((ProgressableView)view0) != null) {
            ((ProgressableView)view0).showShortProgress();
        }
    }

    public final void hide() {
        this.b.hideNavigationBar(false);
    }

    public final boolean isShownNavigationBar() {
        return this.b.isExpendedAppbar();
    }

    public final void setCopyEnabled(boolean z) {
        i i0 = this.b.getNavigationBar();
        View view0 = null;
        View view1 = i0 == null ? null : i0.findButtonByType(NavigationButtonType.DOWNLOAD);
        if(view1 != null) {
            view0 = view1;
        }
        if(view0 != null) {
            view0.setEnabled(z);
        }
    }

    public final void setTitle(int v, int v1) {
        int v2 = Z0.ImageViewerActivity_title;
        String[] arr_s = {x.toHexColor(h.getColor(this.a, Q0.type_red)), String.valueOf(v + 1), String.valueOf(v1)};
        Spanned spanned0 = z.getTemplateMessage(this.a, v2, arr_s);
        A.checkNotNull(spanned0);
        this.b.setNavigationBarTitle(spanned0, false);
    }

    public final void show() {
        this.b.showNavigationBar(false);
    }

    public final void showDownloadButton(boolean z) {
        i i0 = this.b.getNavigationBar();
        View view0 = null;
        View view1 = i0 == null ? null : i0.findButtonByType(NavigationButtonType.DOWNLOAD);
        if(view1 != null) {
            view0 = view1;
        }
        if(view0 != null) {
            ViewKt.setVisibleOrInVisible(view0, z);
        }
    }
}

