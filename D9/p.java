package D9;

import A7.g;
import androidx.compose.animation.j0;
import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.model.openchat.list.OpenChatListRequestResult;
import net.daum.android.cafe.model.openchat.list.OpenChatRoom;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class p implements g {
    public final int b;
    public final s c;

    public p(s s0, int v) {
        this.b = v;
        this.c = s0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        switch(this.b) {
            case 0: {
                s s0 = this.c;
                s0.g = false;
                e e0 = s0.a;
                e0.setRoleNameForCreate(((OpenChatListRequestResult)object0).getOpenChat().getOpenRoleName());
                List list0 = ((OpenChatListRequestResult)object0).getOpenChat().getChatList();
                if(list0.size() != 0) {
                    s0.e = ((OpenChatRoom)j0.l(1, list0)).getLinkId();
                    e0.addItems(((ArrayList)list0));
                }
                if(((OpenChatListRequestResult)object0).getOpenChat().isEnd()) {
                    e0.showMoreLoading(false);
                }
                return;
            }
            case 1: {
                Throwable throwable1 = (Throwable)object0;
                this.c.g = false;
                this.c.a.showError(ErrorLayoutType.OPENCAHT_LOAD_ERROR);
                return;
            }
            case 2: {
                this.c.a.showErrorDialog(((Throwable)object0));
                return;
            }
            case 3: {
                this.c.a.showErrorDialog(((Throwable)object0));
                return;
            }
            case 4: {
                s s1 = this.c;
                s1.g = false;
                e e1 = s1.a;
                e1.setRoleNameForCreate(((OpenChatListRequestResult)object0).getOpenChat().getOpenRoleName());
                List list1 = ((OpenChatListRequestResult)object0).getOpenChat().getChatList();
                if(list1.size() == 0) {
                    e1.showMoreLoading(false);
                    e1.showError(ErrorLayoutType.OPENCAHT_EMPTY_LIST);
                    return;
                }
                s1.e = ((OpenChatRoom)j0.l(1, list1)).getLinkId();
                e1.setList(((ArrayList)list1), ((OpenChatListRequestResult)object0).getOpenChat().getTotalCount());
                if(((OpenChatListRequestResult)object0).getOpenChat().isEnd()) {
                    e1.showMoreLoading(false);
                }
                return;
            }
            case 5: {
                Throwable throwable2 = (Throwable)object0;
                this.c.g = false;
                this.c.a.showMoreLoading(false);
                this.c.a.showError(ErrorLayoutType.OPENCAHT_LOAD_ERROR);
                return;
            }
            case 6: {
                this.c.getClass();
                e e2 = this.c.a;
                e2.setRoleNameForCreate(((OpenChatListRequestResult)object0).getOpenChat().getOpenRoleName());
                List list2 = ((OpenChatListRequestResult)object0).getOpenChat().getChatList();
                if(list2.size() > 0) {
                    e2.setList(((ArrayList)list2), ((OpenChatListRequestResult)object0).getOpenChat().getTotalCount());
                    return;
                }
                e2.showError(ErrorLayoutType.OPENCAHT_EMPTY_LIST);
                return;
            }
            default: {
                Throwable throwable0 = (Throwable)object0;
                this.c.a.showError(ErrorLayoutType.OPENCAHT_LOAD_ERROR);
            }
        }
    }
}

