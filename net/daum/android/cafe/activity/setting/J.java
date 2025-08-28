package net.daum.android.cafe.activity.setting;

import A7.g;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.model.chat.BlockCafeList;
import net.daum.android.cafe.model.chat.BlockUserList;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class j implements g {
    public final int b;
    public final p c;

    public j(p p0, int v) {
        this.b = v;
        this.c = p0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        boolean z = false;
        p p0 = this.c;
        switch(this.b) {
            case 0: {
                p0.k.endLoading();
                p0.j.dismiss();
                p0.l(((BlockCafeList)object0).getBlockCafeList());
                int v = ((BlockCafeList)object0).getPage();
                int v1 = ((BlockCafeList)object0).getPageCount();
                p0.s = v + 1;
                if(v < v1) {
                    z = true;
                }
                p0.q = z;
                if(z) {
                    p0.l.showFooterView();
                }
                else {
                    p0.l.hideFooterView();
                }
                p0.l.endLoading();
                return;
            }
            case 1: {
                p0.k.endLoading();
                p0.j.dismiss();
                p0.m(ExceptionCode.getExceptionCode(((Throwable)object0)).getErrorLayoutType());
                return;
            }
            case 2: {
                p0.k.endLoading();
                p0.j.dismiss();
                p0.l(((BlockUserList)object0).getBlockUserList());
                int v2 = ((BlockUserList)object0).getPage();
                int v3 = ((BlockUserList)object0).getPageCount();
                p0.s = v2 + 1;
                if(v2 < v3) {
                    z = true;
                }
                p0.q = z;
                if(z) {
                    p0.l.showFooterView();
                }
                else {
                    p0.l.hideFooterView();
                }
                p0.l.endLoading();
                return;
            }
            case 3: {
                p0.k.endLoading();
                p0.j.dismiss();
                p0.m(ExceptionCode.getExceptionCode(((Throwable)object0)).getErrorLayoutType());
                return;
            }
            case 4: {
                RequestResult requestResult0 = (RequestResult)object0;
                p0.n.remove(p0.r);
                p0.r = null;
                if(p0.n.getCount() == 0) {
                    p0.m((p0.h ? ErrorLayoutType.EMPTY_CHAT_BLOCK_USER : ErrorLayoutType.EMPTY_CHAT_BLOCK_CAFE));
                }
                return;
            }
            default: {
                p0.getClass();
                String s = ((Throwable)object0) instanceof NestedCafeException ? ((NestedCafeException)(((Throwable)object0))).getInternalResultMessage() : p0.getString(Z0.ChatBlockSettingFragment_chat_unblock_fail);
                x0.showToast(p0.requireContext(), s);
            }
        }
    }
}

