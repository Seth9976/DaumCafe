package net.daum.android.cafe.activity.notice.chat;

import M7.e;
import java.util.Comparator;
import net.daum.android.cafe.model.chat.ChatInfo;
import net.daum.android.cafe.model.chat.Message;

public final class t implements Comparator {
    public t() {
        super();
    }

    @Override
    public final int compare(Object object0, Object object1) {
        Long long0;
        Comparable comparable0 = null;
        if(((ChatInfo)object1) == null) {
            long0 = null;
        }
        else {
            Message message0 = ((ChatInfo)object1).getLastMsg();
            long0 = message0 == null ? null : message0.getRegdt();
        }
        if(((ChatInfo)object0) != null) {
            Message message1 = ((ChatInfo)object0).getLastMsg();
            if(message1 != null) {
                comparable0 = message1.getRegdt();
            }
        }
        return e.compareValues(long0, comparable0);
    }
}

