package androidx.activity;

import U7.a;
import android.view.inputmethod.InputMethodManager;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/activity/D;", "invoke", "()Landroidx/activity/D;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ImmLeaksCleaner.Companion.cleaner.2 extends Lambda implements a {
    public static final ImmLeaksCleaner.Companion.cleaner.2 INSTANCE;

    static {
        ImmLeaksCleaner.Companion.cleaner.2.INSTANCE = new ImmLeaksCleaner.Companion.cleaner.2();
    }

    public ImmLeaksCleaner.Companion.cleaner.2() {
        super(0);
    }

    public final D invoke() {
        try {
            Field field0 = InputMethodManager.class.getDeclaredField("mServedView");
            field0.setAccessible(true);
            Field field1 = InputMethodManager.class.getDeclaredField("mNextServedView");
            field1.setAccessible(true);
            Field field2 = InputMethodManager.class.getDeclaredField("mH");
            field2.setAccessible(true);
            A.checkNotNullExpressionValue(field2, "hField");
            A.checkNotNullExpressionValue(field0, "servedViewField");
            A.checkNotNullExpressionValue(field1, "nextServedViewField");
            return new F(field2, field0, field1);
        }
        catch(NoSuchFieldException unused_ex) {
            return E.INSTANCE;
        }
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

