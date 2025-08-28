package ca;

import kotlin.Result;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;
import net.daum.android.cafe.activity.homemain.entity.NotificationType;

public final class a {
    public a(s s0) {
        super();
    }

    public final NotificationType valueOfOrDefault(U7.a a0, NotificationType notificationType0) {
        Object object0;
        NotificationType notificationType1;
        A.checkNotNullParameter(a0, "value");
        A.checkNotNullParameter(notificationType0, "default");
        try {
            String s = (String)a0.invoke();
            if(s == null) {
                notificationType1 = notificationType0;
            }
            else {
                notificationType1 = NotificationType.valueOf(s);
                if(notificationType1 == null) {
                    notificationType1 = notificationType0;
                }
            }
            object0 = notificationType1;
        }
        catch(Throwable throwable0) {
            object0 = Result.constructor-impl(r.createFailure(throwable0));
        }
        return !Result.isFailure-impl(object0) ? object0 : notificationType0;
    }
}

