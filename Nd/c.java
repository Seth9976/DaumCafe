package nd;

import Ib.H;
import Id.e;
import U7.a;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.util.setting.l;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001F2\u00020\u0001:\u0001\u001FB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0012\u001A\u00020\u00132\u0006\u0010\u0014\u001A\u00020\u00152\b\u0010\u0016\u001A\u0004\u0018\u00010\u00172\b\u0010\u0018\u001A\u0004\u0018\u00010\u0019H\u0016J\u001A\u0010\u001A\u001A\u00020\u00062\u0006\u0010\u001B\u001A\u00020\u00132\b\u0010\u0018\u001A\u0004\u0018\u00010\u0019H\u0016J\u0010\u0010\u001C\u001A\u00020\u00062\u0006\u0010\u001D\u001A\u00020\u001EH\u0002R(\u0010\u0004\u001A\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000BR(\u0010\f\u001A\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\r\u0010\t\"\u0004\b\u000E\u0010\u000BR(\u0010\u000F\u001A\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000B¨\u0006 "}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/home/view/OtableBottomSheetMenu;", "Lnet/daum/android/cafe/widget/popup/CafeBottomSheetMenu;", "<init>", "()V", "onSelectInviteToKakaoTalk", "Lkotlin/Function0;", "", "Lnet/daum/android/cafe/extension/CafeAction;", "getOnSelectInviteToKakaoTalk", "()Lkotlin/jvm/functions/Function0;", "setOnSelectInviteToKakaoTalk", "(Lkotlin/jvm/functions/Function0;)V", "onSelectShareUrl", "getOnSelectShareUrl", "setOnSelectShareUrl", "onSelectReportTestNotAllowed", "getOnSelectReportTestNotAllowed", "setOnSelectReportTestNotAllowed", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "initView", "binding", "Lnet/daum/android/cafe/databinding/BottomMenuOtableBinding;", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class c extends e {
    public static final int $stable;
    public static final b Companion;
    public a c;
    public a d;
    public a e;
    public static final String f;

    static {
        c.Companion = new b(null);
        c.$stable = 8;
        c.f = c.class.getCanonicalName();
    }

    public c() {
        super();
    }

    public static final String access$getTAG$cp() {
        return c.f;
    }

    public final a getOnSelectInviteToKakaoTalk() {
        return this.c;
    }

    public final a getOnSelectReportTestNotAllowed() {
        return this.e;
    }

    public final a getOnSelectShareUrl() {
        return this.d;
    }

    @Override  // androidx.fragment.app.J
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        View view0 = H.inflate(layoutInflater0).getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // Id.e
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        H h0 = H.bind(view0);
        A.checkNotNullExpressionValue(h0, "bind(...)");
        A.checkNotNullExpressionValue(h0.popupMenuInviteToKakaotalk, "popupMenuInviteToKakaotalk");
        nd.a a0 = new nd.a(this, 0);
        ViewKt.onClick$default(h0.popupMenuInviteToKakaotalk, 0L, 0, false, false, false, a0, 0x1F, null);
        A.checkNotNullExpressionValue(h0.popupMenuButtonShare, "popupMenuButtonShare");
        nd.a a1 = new nd.a(this, 1);
        ViewKt.onClick$default(h0.popupMenuButtonShare, 0L, 0, false, false, false, a1, 0x1F, null);
        boolean z = l.isDev();
        ViewKt.setVisibleOrGone(h0.popupMenuButtonReportTestNotAllowed, z);
        A.checkNotNullExpressionValue(h0.popupMenuButtonReportTestNotAllowed, "popupMenuButtonReportTestNotAllowed");
        nd.a a2 = new nd.a(this, 2);
        ViewKt.onClick$default(h0.popupMenuButtonReportTestNotAllowed, 0L, 0, false, false, false, a2, 0x1F, null);
    }

    public final void setOnSelectInviteToKakaoTalk(a a0) {
        this.c = a0;
    }

    public final void setOnSelectReportTestNotAllowed(a a0) {
        this.e = a0;
    }

    public final void setOnSelectShareUrl(a a0) {
        this.d = a0;
    }
}

