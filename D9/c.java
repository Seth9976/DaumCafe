package D9;

import android.view.View.OnClickListener;
import android.view.View;
import db.o;
import java.util.ArrayList;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.openchat.list.OpenChatRoom;
import xd.m;

public final class c implements View.OnClickListener {
    public final int b;
    public final e c;

    public c(e e0, int v) {
        this.b = v;
        this.c = e0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        e e0 = this.c;
        switch(this.b) {
            case 0: {
                int v1 = e0.k.findContainingViewHolder(view0).getAdapterPosition();
                OpenChatRoom openChatRoom0 = (OpenChatRoom)e0.l.e.get(v1);
                e0.t = openChatRoom0;
                e0.h.checkRoom(openChatRoom0);
                t.click(Section.cafe, Page.openchat_list, Layer.openchatroom_title);
                return;
            }
            case 1: {
                e0.getClass();
                int v2 = view0.getId();
                if(v2 == T0.error_layout_button_retry) {
                    e0.h.loadChatList();
                    return;
                }
                if(v2 == T0.error_layout_button_back) {
                    e0.j();
                }
                return;
            }
            case 2: {
                e0.h.loadChatDisplay();
                t.click(Section.cafe, Page.openchat_list, Layer.openchat_create_btn);
                return;
            }
            default: {
                m m0 = new m(e0.getContext()).setTitle(Z0.open_chat_list_order_by_title);
                ArrayList arrayList0 = e0.p;
                int v = (int)(((Integer)e0.o.getTag()));
                db.m m1 = new db.m();
                m1.initialize(e0.getContext(), o.getBuilder());
                m1.setItem(arrayList0);
                m1.setSelectedPosition(v);
                m0.setAdapter(m1, new a(e0, 1)).setCancelable(true).show();
            }
        }
    }
}

