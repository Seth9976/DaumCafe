package Q9;

import android.view.View.OnLongClickListener;
import android.view.View;
import com.kakao.emoticon.model.EmoticonViewParam;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.Q;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter.e;

public final class g implements View.OnLongClickListener {
    public final int b;
    public final EmoticonViewParam c;
    public final Object d;

    public g(EmoticonViewParam emoticonViewParam0, k k0) {
        this.b = 0;
        super();
        this.c = emoticonViewParam0;
        this.d = k0;
    }

    public g(e e0, EmoticonViewParam emoticonViewParam0) {
        this.b = 1;
        super();
        this.d = e0;
        this.c = emoticonViewParam0;
    }

    @Override  // android.view.View$OnLongClickListener
    public final boolean onLongClick(View view0) {
        if(this.b != 0) {
            ((Q)((e)this.d).e).foldKeyboard();
            ((Q)((e)this.d).e).showEmoticonInfo(this.c);
            return true;
        }
        EmoticonViewParam emoticonViewParam0 = this.c;
        if(emoticonViewParam0 != null) {
            ((k)this.d).c.foldKeyboard();
            ((k)this.d).c.showEmoticonInfo(emoticonViewParam0);
        }
        return true;
    }
}

