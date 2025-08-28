package net.daum.android.cafe.db.history.visit;

import B1.d;
import Jb.a;
import Jb.c;
import androidx.room.m;
import java.time.LocalDate;
import kotlin.jvm.internal.A;

public final class f extends m {
    @Override  // androidx.room.m
    public final String a() {
        return "INSERT OR ABORT INTO `visitLog` (`userId`,`date`,`type`,`autoId`,`grpcode`,`fldid`,`dataid`,`tableid`,`postid`) VALUES (?,?,?,nullif(?, 0),?,?,?,?,?)";
    }

    @Override  // androidx.room.m
    public void bind(d d0, Object object0) {
        A.checkNotNullParameter(d0, "statement");
        A.checkNotNullParameter(((h)object0), "entity");
        d0.bindText(1, ((h)object0).getUserId());
        LocalDate localDate0 = ((h)object0).getDate();
        d0.bindText(2, a.INSTANCE.fromLocalDate(localDate0));
        VisitLogType visitLogType0 = ((h)object0).getType();
        String s = c.INSTANCE.fromLogType(visitLogType0);
        if(s == null) {
            d0.bindNull(3);
        }
        else {
            d0.bindText(3, s);
        }
        d0.bindLong(4, ((h)object0).getAutoId());
        String s1 = ((h)object0).getGrpcode();
        if(s1 == null) {
            d0.bindNull(5);
        }
        else {
            d0.bindText(5, s1);
        }
        String s2 = ((h)object0).getFldid();
        if(s2 == null) {
            d0.bindNull(6);
        }
        else {
            d0.bindText(6, s2);
        }
        String s3 = ((h)object0).getDataid();
        if(s3 == null) {
            d0.bindNull(7);
        }
        else {
            d0.bindText(7, s3);
        }
        Long long0 = ((h)object0).getTableid();
        if(long0 == null) {
            d0.bindNull(8);
        }
        else {
            d0.bindLong(8, ((long)long0));
        }
        String s4 = ((h)object0).getPostid();
        if(s4 == null) {
            d0.bindNull(9);
            return;
        }
        d0.bindText(9, s4);
    }
}

