package D9;

import Ab.f;
import android.view.View.OnLongClickListener;
import android.view.View;
import com.kakao.emoticon.ui.widget.EmoticonView;
import com.kakao.emoticon.ui.widget.j;
import com.kakao.emoticon.util.ActionTracker;
import com.kakao.emoticon.util.i;
import java.util.Locale;
import l.w;
import l9.h;
import la.c;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.articlelist.q;
import net.daum.android.cafe.activity.setting.history.article.g;
import org.json.JSONException;
import org.json.JSONObject;
import xd.m;

public final class b implements View.OnLongClickListener {
    public final int b;
    public final Object c;

    public b(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // android.view.View$OnLongClickListener
    public final boolean onLongClick(View view0) {
        switch(this.b) {
            case 0: {
                e e0 = (e)this.c;
                if(!e0.s) {
                    return false;
                }
                new m(e0.getContext()).setTitle(Z0.open_chat_list_exclude_chatroom).setNegativeButton(Z0.AlertDialog_select_button_no, new f(9)).setPositiveButton(Z0.AlertDialog_select_button_yes, new Bb.m(3, e0, view0)).setCancelable(true).show();
                return true;
            }
            case 1: {
                View.OnLongClickListener view$OnLongClickListener0 = (View.OnLongClickListener)this.c;
                return view$OnLongClickListener0 == null ? false : view$OnLongClickListener0.onLongClick(view0);
            }
            case 2: {
                EmoticonView emoticonView0 = (EmoticonView)this.c;
                if(emoticonView0.B == null) {
                    return false;
                }
                i.hideSoftInput(emoticonView0.getContext(), emoticonView0);
                JSONObject jSONObject0 = new JSONObject();
                try {
                    jSONObject0.put("id", String.format(Locale.US, "%s_%03d", emoticonView0.B.getEmoticonId(), emoticonView0.B.getResourceId()));
                    jSONObject0.put("t", emoticonView0.B.getEmoticonType().getType());
                }
                catch(JSONException jSONException0) {
                    jSONException0.printStackTrace();
                }
                ActionTracker.pushLog("A003", "02", jSONObject0);
                if(emoticonView0.getContext() instanceof w) {
                    j j0 = (j)j.getInstance(emoticonView0.B);
                    if(j0 != null) {
                        j0.show(((w)emoticonView0.getContext()).getSupportFragmentManager(), "EmoticonInfoDialogFragment");
                    }
                }
                return true;
            }
            case 3: {
                h h0 = (h)this.c;
                if(!h0.e && !h0.g && !h0.f) {
                    return false;
                }
                ((q)h0.c).onLongClick(view0, h0.d);
                return true;
            }
            case 4: {
                int v1 = ((c)this.c).getBindingAdapterPosition();
                ((c)this.c).c.onLongClick(v1);
                return true;
            }
            default: {
                int v = ((g)this.c).getBindingAdapterPosition();
                ((net.daum.android.cafe.activity.setting.history.article.e)((g)this.c).c).onLongClick(v);
                return true;
            }
        }
    }
}

