package C9;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.Rolecode;
import xd.m;

public final class e implements Consumer {
    public final int b;
    public final i c;

    public e(i i0, int v) {
        this.b = v;
        this.c = i0;
        super();
    }

    @Override
    public final void accept(Object object0) {
        switch(this.b) {
            case 0: {
                i i0 = this.c;
                i0.getClass();
                ArrayList arrayList0 = new ArrayList();
                for(Object object1: ((List)object0)) {
                    arrayList0.add(i0.getString(Z0.open_chat_create_select_level, new Object[]{((Rolecode)object1).getCustomName()}));
                }
                new m(i0.getContext()).setTitle(Z0.open_chat_create_title_level).setItems(((String[])arrayList0.toArray(new String[0])), new f(i0, arrayList0, 1)).show();
                return;
            }
            case 1: {
                i i1 = this.c;
                i1.getClass();
                ArrayList arrayList1 = new ArrayList();
                for(Object object2: ((List)object0)) {
                    arrayList1.add(i1.getContext().getString(Z0.open_chat_create_select_max_join, new Object[]{String.valueOf(((int)(((Integer)object2))))}));
                }
                new m(i1.getContext()).setTitle(Z0.open_chat_create_title_max_join).setItems(((String[])arrayList1.toArray(new String[0])), new f(i1, arrayList1, 0)).show();
                return;
            }
            default: {
                Integer integer0 = (Integer)object0;
                this.c.v.setSelected(false);
                this.c.w.setVisibility(8);
            }
        }
    }
}

