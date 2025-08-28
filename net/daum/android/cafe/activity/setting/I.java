package net.daum.android.cafe.activity.setting;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\b\u001A\u0004\u0018\u00010\t2\u0006\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\r2\b\u0010\u000E\u001A\u0004\u0018\u00010\u000FH\u0016J\u001A\u0010\u0010\u001A\u00020\u00112\u0006\u0010\u0012\u001A\u00020\t2\b\u0010\u000E\u001A\u0004\u0018\u00010\u000FH\u0016J\b\u0010\u0013\u001A\u00020\u0011H\u0002J\u0010\u0010\u0014\u001A\u00020\u00112\u0006\u0010\u0015\u001A\u00020\u0016H\u0002R\u0010\u0010\u0004\u001A\u0004\u0018\u00010\u0005X\u0082\u000E¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lnet/daum/android/cafe/activity/setting/ChatBlockFragment;", "Lnet/daum/android/cafe/activity/CafeBaseFragment;", "<init>", "()V", "cafeLayout", "Lnet/daum/android/cafe/widget/cafelayout/CafeLayout;", "clickListener", "Landroid/view/View$OnClickListener;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "initCafeLayout", "addFragment", "fragment", "Landroidx/fragment/app/Fragment;", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class i extends CafeBaseFragment {
    public static final int $stable;
    public static final h Companion;
    public CafeLayout h;
    public final g i;
    public static final String j;

    static {
        i.Companion = new h(null);
        i.$stable = 8;
        String s = i.class.getSimpleName();
        A.checkNotNullExpressionValue(s, "getSimpleName(...)");
        i.j = s;
    }

    public i() {
        super();
        this.i = new g(this, 0);
    }

    public static final String access$getTAG$cp() {
        return i.j;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        return layoutInflater0.inflate(V0.fragment_chat_block_setting, viewGroup0, false);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        this.h = (CafeLayout)view0.findViewById(T0.cafe_layout);
        view0.findViewById(T0.fragment_chat_block_layout_member).setOnClickListener(this.i);
        view0.findViewById(T0.fragment_chat_block_layout_cafe).setOnClickListener(this.i);
        CafeLayout cafeLayout0 = this.h;
        if(cafeLayout0 != null) {
            cafeLayout0.setOnClickNavigationBarMenuListener(new d(this, 1));
        }
    }
}

