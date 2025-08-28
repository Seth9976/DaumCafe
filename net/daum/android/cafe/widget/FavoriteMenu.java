package net.daum.android.cafe.widget;

import Ib.i3;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import xd.h;
import xd.i;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0013B\'\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000E\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000FJ\u000E\u0010\u0010\u001A\u00020\r2\u0006\u0010\u0011\u001A\u00020\u0012R\u000E\u0010\n\u001A\u00020\u000BX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/widget/FavoriteMenu;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lnet/daum/android/cafe/databinding/ViewFavoriteMenuBinding;", "setOnClickListener", "", "onClickListener", "Lnet/daum/android/cafe/widget/FavoriteMenu$OnClickListener;", "setSubscribeEnabled", "isEnabled", "", "OnClickListener", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class FavoriteMenu extends LinearLayout {
    public static final int $stable = 8;
    public final i3 b;

    public FavoriteMenu(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public FavoriteMenu(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public FavoriteMenu(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        i3 i30 = i3.inflate(LayoutInflater.from(context0), this, true);
        A.checkNotNullExpressionValue(i30, "inflate(...)");
        this.b = i30;
    }

    public FavoriteMenu(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public final void setOnClickListener(i i0) {
        A.checkNotNullParameter(i0, "onClickListener");
        h h0 = new h(i0, 0);
        this.b.favoriteLayout.setOnClickListener(h0);
        h h1 = new h(i0, 1);
        this.b.subscribeLayout.setOnClickListener(h1);
        String s = this.getContext().getString(i0.getFavoriteDescription());
        this.b.favoriteLayout.setContentDescription(s);
        String s1 = this.getContext().getString(i0.getSubscribeDescription());
        this.b.subscribeLayout.setContentDescription(s1);
    }

    public final void setSubscribeEnabled(boolean z) {
        this.b.subscribeIcon.setEnabled(z);
    }
}

