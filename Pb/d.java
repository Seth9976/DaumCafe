package pb;

import Ib.P2;
import Id.e;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import net.daum.android.cafe.extension.ViewKt;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000  2\u00020\u0001:\u0002\u001F B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000F\u001A\u00020\u00002\b\u0010\u0010\u001A\u0004\u0018\u00010\u0005J$\u0010\u0011\u001A\u00020\u00122\u0006\u0010\u0013\u001A\u00020\u00142\b\u0010\u0015\u001A\u0004\u0018\u00010\u00162\b\u0010\u0017\u001A\u0004\u0018\u00010\u0018H\u0016J\u001A\u0010\u0019\u001A\u00020\u001A2\u0006\u0010\u001B\u001A\u00020\u00122\b\u0010\u0017\u001A\u0004\u0018\u00010\u0018H\u0016J\u0010\u0010\u001C\u001A\u00020\u001A2\u0006\u0010\u001D\u001A\u00020\u001EH\u0002R\u0010\u0010\u0004\u001A\u0004\u0018\u00010\u0005X\u0082\u000E¢\u0006\u0002\n\u0000R\u001B\u0010\u0006\u001A\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001A\u0004\b\u0006\u0010\bR\u001B\u0010\u000B\u001A\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\n\u001A\u0004\b\u000B\u0010\bR\u001B\u0010\r\u001A\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000E\u0010\n\u001A\u0004\b\r\u0010\b¨\u0006!"}, d2 = {"Lnet/daum/android/cafe/activity/share/ArticleShareFragment;", "Lnet/daum/android/cafe/widget/popup/CafeBottomSheetMenu;", "<init>", "()V", "resultListener", "Lnet/daum/android/cafe/activity/share/ArticleShareFragment$ShareDialogResultListener;", "isKakaoTalkVisible", "", "()Z", "isKakaoTalkVisible$delegate", "Lkotlin/Lazy;", "isCopyUrlVisible", "isCopyUrlVisible$delegate", "isMoreVisible", "isMoreVisible$delegate", "setShareDialogResultListener", "listener", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "shareTo", "shareType", "Lnet/daum/android/cafe/activity/share/ShareType;", "ShareDialogResultListener", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class d extends e {
    public static final int $stable;
    public static final b Companion;
    public static String TAG;
    public c c;
    public final l d;
    public final l e;
    public final l f;

    static {
        d.Companion = new b(null);
        d.$stable = 8;
        String s = d.class.getSimpleName();
        A.checkNotNullExpressionValue(s, "getSimpleName(...)");
        d.TAG = s;
    }

    public d() {
        super();
        this.d = n.lazy(new a(this, 3));
        this.e = n.lazy(new a(this, 4));
        this.f = n.lazy(new a(this, 5));
    }

    public static final d newInstance() {
        return d.Companion.newInstance();
    }

    @Override  // androidx.fragment.app.J
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        View view0 = P2.inflate(layoutInflater0).getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // Id.e
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        P2 p20 = P2.bind(view0);
        A.checkNotNullExpressionValue(p20, "bind(...)");
        A.checkNotNullExpressionValue(p20.btnKakaotalk, "btnKakaotalk");
        int v = 8;
        int v1 = ((Boolean)this.d.getValue()).booleanValue() ? 0 : 8;
        p20.btnKakaotalk.setVisibility(v1);
        A.checkNotNullExpressionValue(p20.btnCopyUrl, "btnCopyUrl");
        int v2 = ((Boolean)this.e.getValue()).booleanValue() ? 0 : 8;
        p20.btnCopyUrl.setVisibility(v2);
        LinearLayout linearLayout0 = p20.btnMore;
        A.checkNotNullExpressionValue(linearLayout0, "btnMore");
        if(((Boolean)this.f.getValue()).booleanValue()) {
            v = 0;
        }
        linearLayout0.setVisibility(v);
        A.checkNotNullExpressionValue(p20.btnKakaotalk, "btnKakaotalk");
        a a0 = new a(this, 0);
        ViewKt.onClick$default(p20.btnKakaotalk, 0L, 0, false, false, false, a0, 0x1F, null);
        A.checkNotNullExpressionValue(p20.btnCopyUrl, "btnCopyUrl");
        a a1 = new a(this, 1);
        ViewKt.onClick$default(p20.btnCopyUrl, 0L, 0, false, false, false, a1, 0x1F, null);
        A.checkNotNullExpressionValue(p20.btnMore, "btnMore");
        a a2 = new a(this, 2);
        ViewKt.onClick$default(p20.btnMore, 0L, 0, false, false, false, a2, 0x1F, null);
    }

    public final d setShareDialogResultListener(c c0) {
        this.c = c0;
        return this;
    }
}

