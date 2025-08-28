package C9;

import android.view.View.OnClickListener;
import android.view.View;
import net.daum.android.cafe.Z0;
import xd.m;

public final class d implements View.OnClickListener {
    public final int b;
    public final i c;

    public d(i i0, int v) {
        this.b = v;
        this.c = i0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        switch(this.b) {
            case 0: {
                this.c.h.requestRoleList(new e(this.c, 0));
                return;
            }
            case 1: {
                this.c.h.requestParticipantsList(new e(this.c, 1));
                return;
            }
            case 2: {
                String[] arr_s = {this.c.getString(Z0.open_chat_create_select_secret_code_off), this.c.getString(Z0.open_chat_create_select_secret_code_on)};
                new m(this.c.getContext()).setTitle(Z0.open_chat_create_title_secret_code).setItems(arr_s, new Bb.m(2, this.c, arr_s)).show();
                return;
            }
            default: {
                Integer integer0 = view0.getId();
                this.c.x.onNext(integer0);
            }
        }
    }
}

