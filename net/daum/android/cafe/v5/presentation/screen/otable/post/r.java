package net.daum.android.cafe.v5.presentation.screen.otable.post;

import U7.a;
import kotlin.L;

public final class r implements a {
    public final int b;
    public final v c;

    public r(v v0, int v1) {
        this.b = v1;
        this.c = v0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                v v1 = this.c;
                t t1 = v1.f;
                if(t1 != null) {
                    ((Y)t1).onClickProfileSuspend(v1.e.getPostWriterSuspended().toggle());
                }
                v1.dismiss();
                return L.INSTANCE;
            }
            case 1: {
                v v2 = this.c;
                t t2 = v2.f;
                if(t2 != null) {
                    ((Y)t2).onClickNotice(v2.e.getPostNoticeStatus());
                }
                v2.dismiss();
                return L.INSTANCE;
            }
            case 2: {
                v v3 = this.c;
                t t3 = v3.f;
                if(t3 != null) {
                    ((Y)t3).onClickCommentInputChanged(v3.e.getCommentInputStatus().toggle());
                }
                v3.dismiss();
                return L.INSTANCE;
            }
            case 3: {
                v v4 = this.c;
                t t4 = v4.f;
                if(t4 != null) {
                    ((Y)t4).onClickEdit();
                }
                v4.dismiss();
                return L.INSTANCE;
            }
            case 4: {
                v v5 = this.c;
                t t5 = v5.f;
                if(t5 != null) {
                    ((Y)t5).onClickDelete();
                }
                v5.dismiss();
                return L.INSTANCE;
            }
            case 5: {
                v v6 = this.c;
                t t6 = v6.f;
                if(t6 != null) {
                    ((Y)t6).onClickReport();
                }
                v6.dismiss();
                return L.INSTANCE;
            }
            case 6: {
                v v7 = this.c;
                t t7 = v7.f;
                if(t7 != null) {
                    ((Y)t7).onClickBlock();
                }
                v7.dismiss();
                return L.INSTANCE;
            }
            default: {
                v v0 = this.c;
                t t0 = v0.f;
                if(t0 != null) {
                    ((Y)t0).onClickMode();
                }
                v0.dismiss();
                return L.INSTANCE;
            }
        }
    }
}

