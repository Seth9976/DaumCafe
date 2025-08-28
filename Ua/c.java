package ua;

import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.myhome.adapter.MyBoardAdapter.Type;

public final class c {
    public c(s s0) {
        super();
    }

    public final MyBoardAdapter.Type getType(int v) {
        for(Object object0: MyBoardAdapter.Type.getEntries()) {
            MyBoardAdapter.Type myBoardAdapter$Type0 = (MyBoardAdapter.Type)object0;
            if(myBoardAdapter$Type0.ordinal() == v) {
                return myBoardAdapter$Type0;
            }
            if(false) {
                break;
            }
        }
        return MyBoardAdapter.Type.FavoriteFolderItem;
    }
}

