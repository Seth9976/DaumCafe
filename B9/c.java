package b9;

import A7.g;
import androidx.compose.animation.j0;
import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Articles;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.write.WritableBoardListResult;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class c implements g {
    public final int b;
    public final e c;

    public c(e e0, int v) {
        this.b = v;
        this.c = e0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        e e0 = this.c;
        switch(this.b) {
            case 0: {
                e0.i = (WritableBoardListResult)object0;
                ArrayList arrayList0 = e.a(e0.h, ((WritableBoardListResult)object0));
                e0.b.showBoardSelectDialog(arrayList0);
                return;
            }
            case 1: {
                e0.b.endLoading();
                List list0 = ((Articles)object0).getArticle();
                e0.b.onUpdateMoreData(list0);
                List list1 = ((Articles)object0).getArticle();
                if(list1.size() > 0) {
                    e0.e = (Article)j0.l(1, list1);
                }
                CafeInfo cafeInfo0 = e0.f.getCafeInfo();
                for(int v2 = 0; v2 < list1.size(); ++v2) {
                    ((Article)list1.get(v2)).setCafeInfo(cafeInfo0);
                }
                list1.addAll(0, e0.f.getArticle());
                e0.f = (Articles)object0;
                return;
            }
            case 2: {
                Throwable throwable0 = (Throwable)object0;
                e0.b.endLoading();
                e0.g = false;
                return;
            }
            case 3: {
                e9.g g0 = e0.b;
                g0.stopProgress();
                g0.endLoading();
                List list2 = ((Articles)object0).getArticle();
                CafeInfo cafeInfo1 = ((Articles)object0).getCafeInfo();
                for(int v = 0; v < list2.size(); ++v) {
                    ((Article)list2.get(v)).setCafeInfo(cafeInfo1);
                }
                if(list2.size() > 0) {
                    e0.e = (Article)j0.l(1, list2);
                }
                e0.f = (Articles)object0;
                g0.onUpdateData(list2);
                if(!list2.isEmpty()) {
                    e0.g = true;
                }
                return;
            }
            case 4: {
                e9.g g1 = e0.b;
                g1.stopProgress();
                g1.endLoading();
                e0.f = null;
                ExceptionCode exceptionCode0 = ExceptionCode.getExceptionCode(((Exception)(((Throwable)object0))));
                if(ExceptionCode.MCAFE_NOT_AUTHENTICATED.equals(exceptionCode0)) {
                    g1.showErrorLayout(ErrorLayoutType.BOARD_NOT_VALID);
                    return;
                }
                g1.showErrorLayout(exceptionCode0.getErrorLayoutType());
                return;
            }
            case 5: {
                e0.h.setFldid(((Article)object0).getBoard().getFldid());
                e0.h.setFldname(((Article)object0).getBoard().getName());
                e0.h.setDataid(((Article)object0).getDataid());
                e0.h.setUsername(((Article)object0).getUsername());
                e0.h.setAnonymous(((Article)object0).getBoard().isAnonymous());
                e0.h.setCommentCount(((Article)object0).getCommentCount());
                e0.h.setViewCount(((Article)object0).getViewCount());
                e0.b.moveArticle(e0.h);
                e0.b.showToast(Z0.toast_success_move_board);
                return;
            }
            default: {
                e0.getClass();
                String s = ((Throwable)object0) instanceof NestedCafeException ? ((NestedCafeException)(((Throwable)object0))).getNestException().getResultCode() : "";
                int v1 = Z0.toast_fail_move_board;
                s.getClass();
                if(s.equals("60083")) {
                    v1 = Z0.toast_fail_move_board_quota_exceeded;
                }
                else if(s.equals("60092")) {
                    v1 = Z0.toast_fail_move_board_banned_post;
                }
                e0.b.showToast(v1);
            }
        }
    }
}

