package net.daum.android.cafe.activity.notice;

import U7.a;
import kotlin.L;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.external.tiara.Layer;

public final class u implements a {
    public final int b;
    public final MyNoticeFragment c;

    public u(MyNoticeFragment myNoticeFragment0, int v) {
        this.b = v;
        this.c = myNoticeFragment0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        MyNoticeFragment myNoticeFragment0 = this.c;
        switch(this.b) {
            case 0: {
                h0 h01 = myNoticeFragment0.p();
                if(h01 != null) {
                    h01.onClickEdit(false);
                }
                myNoticeFragment0.n().setEditMode(false);
                myNoticeFragment0.m();
                return L.INSTANCE;
            }
            case 1: {
                h0 h02 = myNoticeFragment0.p();
                if(h02 != null) {
                    h02.onClickEdit(true);
                }
                myNoticeFragment0.n().setEditMode(true);
                return L.INSTANCE;
            }
            case 2: {
                MyNoticeFragment myNoticeFragment2 = this.c;
                h0 h03 = myNoticeFragment2.p();
                if(h03 != null) {
                    h03.onClickSelectAll();
                }
                CafeBaseFragment.clickCode$default(myNoticeFragment2, Layer.all_select_btn, null, null, null, 14, null);
                return L.INSTANCE;
            }
            default: {
                MyNoticeFragment myNoticeFragment1 = this.c;
                h0 h00 = myNoticeFragment1.p();
                if(h00 != null) {
                    h00.onClickDelete();
                }
                CafeBaseFragment.clickCode$default(myNoticeFragment1, Layer.delete_btn, null, null, null, 14, null);
                return L.INSTANCE;
            }
        }
    }
}

