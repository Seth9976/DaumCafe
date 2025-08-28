package net.daum.android.cafe.activity.cafe.search;

import A7.g;
import androidx.fragment.app.O;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.N0;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.activity.cafe.i0;
import net.daum.android.cafe.activity.comment.CommentsActivity;
import net.daum.android.cafe.activity.comment.b;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Comment;

public final class i implements g {
    public final int b;
    public final SearchContentsFragment c;

    public i(SearchContentsFragment searchContentsFragment0, int v) {
        this.b = v;
        this.c = searchContentsFragment0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((Article)object0), "result");
                O o1 = this.c.getActivity();
                if(o1 != null) {
                    String s1 = ((Article)object0).getCafeInfo().getGrpcode();
                    A.checkNotNullExpressionValue(s1, "getGrpcode(...)");
                    List list0 = ((Article)object0).getComment();
                    A.checkNotNull(list0);
                    int v = ((Comment)list0.get(0)).seq;
                    o1.startActivityForResult(b.newIntent$default(CommentsActivity.Companion, o1, s1, ((Article)object0).getFldid(), ((Article)object0).getDataidToString(), ((Article)object0).getMode(), null, v, 0x20, null), RequestCode.COMMENT_ACTIVITY.getCode());
                }
                return;
            }
            case 1: {
                A.checkNotNullParameter(((Article)object0), "result");
                SearchContentsFragment searchContentsFragment0 = this.c;
                O o2 = searchContentsFragment0.getActivity();
                if((o2 instanceof CafeActivity ? ((CafeActivity)o2) : null) != null) {
                    SearchContentsFragment.access$getCafeActivityViewModel(searchContentsFragment0).cafeGoAction(new i0(((Article)object0)));
                }
                return;
            }
            default: {
                A.checkNotNullParameter(((Article)object0), "result");
                O o0 = this.c.getActivity();
                if(o0 != null) {
                    String s = ((Article)object0).getCafeInfo().getGrpcode();
                    A.checkNotNullExpressionValue(s, "getGrpcode(...)");
                    o0.startActivityForResult(b.newIntent$default(CommentsActivity.Companion, o0, s, ((Article)object0).getFldid(), ((Article)object0).getDataidToString(), ((Article)object0).getMode(), null, 0, 0x60, null), RequestCode.COMMENT_ACTIVITY.getCode());
                    o0.overridePendingTransition(N0.in_from_right, N0.out_to_left);
                }
            }
        }
    }
}

