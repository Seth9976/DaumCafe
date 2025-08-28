package U6;

import B6.e;
import B6.f;
import S6.d;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.kakao.emoticon.util.j;
import java.util.HashMap;
import kotlin.jvm.internal.A;

public final class r extends FrameLayout {
    public final d b;
    public HashMap c;

    public r(Context context0, String s, String s1, d d0) {
        A.checkNotNullParameter(context0, "context");
        super(context0, null, 0);
        this.b = d0;
        this.removeAllViews();
        View.inflate(context0, f.emoticon_login_item, this);
        if(j.isNotBlank(s)) {
            View view0 = this.findViewById(e.tv_login_msg);
            if(view0 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
            }
            ((TextView)view0).setText(s);
        }
        if(j.isNotBlank(s1)) {
            View view1 = this.findViewById(e.com_kakao_login_btn);
            if(view1 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
            }
            ((TextView)view1).setText(s1);
        }
        this.findViewById(e.btn_login).setOnClickListener(new q(this));
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap0 = this.c;
        if(hashMap0 != null) {
            hashMap0.clear();
        }
    }

    public View _$_findCachedViewById(int v) {
        if(this.c == null) {
            this.c = new HashMap();
        }
        View view0 = (View)this.c.get(v);
        if(view0 == null) {
            view0 = this.findViewById(v);
            this.c.put(v, view0);
        }
        return view0;
    }

    public static final d access$getLoginClickListener$p(r r0) {
        return r0.b;
    }
}

