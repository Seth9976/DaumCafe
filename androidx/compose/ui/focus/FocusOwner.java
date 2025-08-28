package androidx.compose.ui.focus;

import O.l;
import U7.a;
import V.c;
import android.view.KeyEvent;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public interface FocusOwner extends m {
    @Override  // androidx.compose.ui.focus.m
    void clearFocus(boolean arg1);

    boolean clearFocus-I7lrPNg(boolean arg1, boolean arg2, boolean arg3, int arg4);

    boolean dispatchInterceptedSoftKeyboardEvent-ZmokQxo(KeyEvent arg1);

    boolean dispatchKeyEvent-YhN2O0w(KeyEvent arg1, a arg2);

    static boolean dispatchKeyEvent-YhN2O0w$default(FocusOwner focusOwner0, KeyEvent keyEvent0, a a0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dispatchKeyEvent-YhN2O0w");
        }
        if((v & 2) != 0) {
            a0 = androidx.compose.ui.focus.FocusOwner.dispatchKeyEvent.1.INSTANCE;
        }
        return ((FocusOwnerImpl)focusOwner0).dispatchKeyEvent-YhN2O0w(keyEvent0, a0);

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.ui.focus.FocusOwner.dispatchKeyEvent.1 extends Lambda implements a {
            public static final androidx.compose.ui.focus.FocusOwner.dispatchKeyEvent.1 INSTANCE;

            static {
                androidx.compose.ui.focus.FocusOwner.dispatchKeyEvent.1.INSTANCE = new androidx.compose.ui.focus.FocusOwner.dispatchKeyEvent.1();
            }

            public androidx.compose.ui.focus.FocusOwner.dispatchKeyEvent.1() {
                super(0);
            }

            public final Boolean invoke() {
                return false;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }

    }

    boolean dispatchRotaryEvent(c arg1);

    Boolean focusSearch-ULY8qGw(int arg1, l arg2, U7.l arg3);

    l getFocusRect();

    J getFocusTransactionManager();

    w getModifier();

    D getRootState();

    @Override  // androidx.compose.ui.focus.m
    boolean moveFocus-3ESFkO8(int arg1);

    void releaseFocus();

    boolean requestFocusForOwner-7o62pno(e arg1, l arg2);

    void scheduleInvalidation(FocusTargetNode arg1);

    void scheduleInvalidation(f arg1);

    void scheduleInvalidation(u arg1);

    boolean takeFocus-aToIllA(int arg1, l arg2);
}

