package ua;

import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.myhome.adapter.MyFriendAdapter.Type;

public final class l {
    public l(s s0) {
        super();
    }

    public final MyFriendAdapter.Type getType(int v) {
        for(Object object0: MyFriendAdapter.Type.getEntries()) {
            MyFriendAdapter.Type myFriendAdapter$Type0 = (MyFriendAdapter.Type)object0;
            if(myFriendAdapter$Type0.ordinal() == v) {
                return myFriendAdapter$Type0;
            }
            if(false) {
                break;
            }
        }
        return MyFriendAdapter.Type.FavoriteFolderItem;
    }
}

