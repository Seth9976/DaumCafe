package Bd;

import Ab.k;
import S6.f;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.widget.commentwriter.CommentWriterView;

public final class l implements f {
    public final CommentWriterView b;

    public l(CommentWriterView commentWriterView0) {
        super();
        this.b = commentWriterView0;
    }

    @Override  // S6.f
    public void onEmoticonTabHidden() {
        this.b.h.setImageResource(S0.ico_56_emoticon_off);
    }

    @Override  // S6.f
    public void onEmoticonTabShown() {
        this.b.h.setImageResource(S0.ico_56_emoticon_on);
        k k0 = new k(this, 2);
        this.b.post(k0);
    }
}

