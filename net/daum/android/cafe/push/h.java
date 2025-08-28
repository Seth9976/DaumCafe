package net.daum.android.cafe.push;

import java.util.List;
import kotlin.coroutines.d;
import net.daum.android.cafe.model.push.PushGroup;

public interface h {
    Object delete(int arg1, d arg2);

    Object delete(PushGroup arg1, d arg2);

    Object deleteAll(d arg1);

    List getAll();

    List getAll(int arg1);

    int getAllCount();

    int getCount(int arg1);

    List getGroup(PushGroup arg1);

    f getLast();

    Object insert(f arg1, d arg2);

    int removePrev(int arg1);
}

