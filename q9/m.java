package Q9;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.Member;
import w0.t;

public abstract class m extends q {
    public static final int $stable = 8;

    public m(View view0, s s0) {
        super(view0, null);
    }

    public final void bindCommentHighlight(Comment comment0, Member member0, boolean z) {
        A.checkNotNullParameter(comment0, "comment");
        View view0 = this.getHighlight();
        Context context0 = view0.getContext();
        boolean z1 = A.areEqual(comment0.userid, (member0 == null ? null : member0.getUserid()));
        view0.setVisibility((z ? 0 : 8));
        view0.setBackgroundColor(t.getColor(context0.getResources(), (z1 ? Q0.bg_my_item : Q0.bg_2), context0.getTheme()));
        view0.setAlpha(0.0f);
        if(z) {
            A.checkNotNull(view0.animate().alpha(1.0f).setDuration(200L).setListener(new l(view0)));
            return;
        }
        view0.animate().setListener(null).cancel();
    }

    public abstract View getHighlight();
}

