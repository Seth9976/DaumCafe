package Lb;

import B1.d;
import Jb.b;
import androidx.room.m;
import kotlin.jvm.internal.A;

public final class i extends m {
    @Override  // androidx.room.m
    public final String a() {
        return "INSERT OR REPLACE INTO `otableReadUnreadHistory` (`autoId`,`tableId`,`postId`,`updateDate`,`postReadDate`,`latestReadCommentId`) VALUES (?,?,?,?,?,?)";
    }

    @Override  // androidx.room.m
    public void bind(d d0, Object object0) {
        A.checkNotNullParameter(d0, "statement");
        A.checkNotNullParameter(((l)object0), "entity");
        Long long0 = ((l)object0).getAutoId();
        if(long0 == null) {
            d0.bindNull(1);
        }
        else {
            d0.bindLong(1, ((long)long0));
        }
        d0.bindLong(2, ((l)object0).getTableId());
        d0.bindText(3, ((l)object0).getPostId());
        b b0 = b.INSTANCE;
        String s = b0.fromDateTime(((l)object0).getUpdateDate());
        if(s == null) {
            d0.bindNull(4);
        }
        else {
            d0.bindText(4, s);
        }
        String s1 = b0.fromDateTime(((l)object0).getPostReadDate());
        if(s1 == null) {
            d0.bindNull(5);
        }
        else {
            d0.bindText(5, s1);
        }
        d0.bindText(6, ((l)object0).getLatestReadCommentId());
    }
}

