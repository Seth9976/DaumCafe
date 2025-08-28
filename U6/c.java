package U6;

import B6.e;
import B6.f;
import V6.g;
import android.content.Context;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.kakao.emoticon.controller.i;
import com.kakao.emoticon.net.response.Emoticon;
import com.kakao.emoticon.ui.widget.EmoticonView;
import com.kakao.emoticon.util.ActionTracker;
import java.util.HashMap;
import kotlin.jvm.internal.A;

public final class c extends FrameLayout implements View.OnClickListener {
    public final Button b;
    public final Button c;
    public final Emoticon d;
    public final g e;
    public HashMap f;

    public c(Context context0, Emoticon emoticon0, g g0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(emoticon0, "emoticon");
        A.checkNotNullParameter(g0, "onItemRemoveListener");
        super(context0, null, 0);
        this.d = emoticon0;
        this.e = g0;
        View.inflate(context0, f.emoticon_expire_item, this);
        View view0 = this.findViewById(e.emoticon_view);
        A.checkNotNullExpressionValue(view0, "findViewById(R.id.emoticon_view)");
        TextView textView0 = (TextView)this.findViewById(e.tv_title);
        Button button0 = (Button)this.findViewById(e.btn_purchase);
        this.b = button0;
        if(button0 != null) {
            button0.setOnClickListener(this);
        }
        Button button1 = (Button)this.findViewById(e.btn_tab_remove);
        this.c = button1;
        if(button1 != null) {
            button1.setOnClickListener(this);
        }
        A.checkNotNullExpressionValue(textView0, "tvTitle");
        textView0.setText(emoticon0.getTitle());
        com.kakao.emoticon.controller.e.INSTANCE.loadTitle(((EmoticonView)view0), emoticon0);
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap0 = this.f;
        if(hashMap0 != null) {
            hashMap0.clear();
        }
    }

    public View _$_findCachedViewById(int v) {
        if(this.f == null) {
            this.f = new HashMap();
        }
        View view0 = (View)this.f.get(v);
        if(view0 == null) {
            view0 = this.findViewById(v);
            this.f.put(v, view0);
        }
        return view0;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        A.checkNotNullParameter(view0, "v");
        Emoticon emoticon0 = this.d;
        if(this.b == view0) {
            ActionTracker.pushLog$default("A001", "16", null, 4, null);
            Context context0 = this.getContext();
            A.checkNotNullExpressionValue(context0, "context");
            com.kakao.emoticon.util.e.goToEmoticonStoreAndShowItem(emoticon0.getId(), context0.getPackageName(), "expired");
            return;
        }
        if(this.c == view0) {
            ActionTracker.pushLog$default("A001", "15", null, 4, null);
            ((i)this.e).onRemove(emoticon0.getId());
        }
    }
}

