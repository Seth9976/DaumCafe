package S8;

import U8.l;
import androidx.fragment.app.O;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.util.p0;
import net.daum.android.cafe.util.x0;

public final class g extends f {
    public static final int $stable;

    public g() {
        super();
    }

    @Override  // S8.f
    public void doAction(O o0, Article article0, l l0) {
        A.checkNotNullParameter(o0, "activity");
        A.checkNotNullParameter(l0, "listener");
        if(article0 == null) {
            return;
        }
        if(LoginFacade.INSTANCE.isLoggedIn() && !article0.getMember().isGuest()) {
            if(p0.hasRole(article0.getBoard().getShrtcmtwPerm(), article0.getMember().getRolecode())) {
                if(!article0.getHidden() || article0.getMember().isAdmin()) {
                    l0.showCommentWriteView();
                    return;
                }
                String s = article0.getMember().getRolecode();
                A.checkNotNullExpressionValue(s, "getRolecode(...)");
                if(Integer.parseInt(s) >= 0x1F && A.areEqual(article0.getMember().getUserid(), article0.getBoard().getUserid()) || A.areEqual(article0.getUserid(), article0.getMember().getUserid())) {
                    l0.showCommentWriteView();
                    return;
                }
            }
            x0.showToast(o0, Z0.WriteCommentTabBarItemExecutor_toast_no_perm);
            return;
        }
        x0.showToast(o0, Z0.FavoriteActionTemplateForFriend_toast_failed_not_member);
    }
}

