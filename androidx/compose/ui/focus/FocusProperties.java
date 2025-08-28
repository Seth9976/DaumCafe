package androidx.compose.ui.focus;

import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public interface FocusProperties {
    boolean getCanFocus();

    default FocusRequester getDown() {
        return FocusRequester.Companion.getDefault();
    }

    default FocusRequester getEnd() {
        return FocusRequester.Companion.getDefault();
    }

    default l getEnter() {
        return androidx.compose.ui.focus.FocusProperties.enter.1.INSTANCE;

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/focus/e;", "it", "Landroidx/compose/ui/focus/FocusRequester;", "invoke-3ESFkO8", "(I)Landroidx/compose/ui/focus/FocusRequester;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.focus.FocusProperties.enter.1 extends Lambda implements l {
            public static final androidx.compose.ui.focus.FocusProperties.enter.1 INSTANCE;

            static {
                androidx.compose.ui.focus.FocusProperties.enter.1.INSTANCE = new androidx.compose.ui.focus.FocusProperties.enter.1();
            }

            public androidx.compose.ui.focus.FocusProperties.enter.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke-3ESFkO8(((e)object0).unbox-impl());
            }

            public final FocusRequester invoke-3ESFkO8(int v) {
                return FocusRequester.Companion.getDefault();
            }
        }

    }

    static void getEnter$annotations() {
    }

    default l getExit() {
        return androidx.compose.ui.focus.FocusProperties.exit.1.INSTANCE;

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/focus/e;", "it", "Landroidx/compose/ui/focus/FocusRequester;", "invoke-3ESFkO8", "(I)Landroidx/compose/ui/focus/FocusRequester;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.focus.FocusProperties.exit.1 extends Lambda implements l {
            public static final androidx.compose.ui.focus.FocusProperties.exit.1 INSTANCE;

            static {
                androidx.compose.ui.focus.FocusProperties.exit.1.INSTANCE = new androidx.compose.ui.focus.FocusProperties.exit.1();
            }

            public androidx.compose.ui.focus.FocusProperties.exit.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke-3ESFkO8(((e)object0).unbox-impl());
            }

            public final FocusRequester invoke-3ESFkO8(int v) {
                return FocusRequester.Companion.getDefault();
            }
        }

    }

    static void getExit$annotations() {
    }

    default FocusRequester getLeft() {
        return FocusRequester.Companion.getDefault();
    }

    default FocusRequester getNext() {
        return FocusRequester.Companion.getDefault();
    }

    default FocusRequester getPrevious() {
        return FocusRequester.Companion.getDefault();
    }

    default FocusRequester getRight() {
        return FocusRequester.Companion.getDefault();
    }

    default FocusRequester getStart() {
        return FocusRequester.Companion.getDefault();
    }

    default FocusRequester getUp() {
        return FocusRequester.Companion.getDefault();
    }

    void setCanFocus(boolean arg1);

    default void setDown(FocusRequester focusRequester0) {
    }

    default void setEnd(FocusRequester focusRequester0) {
    }

    default void setEnter(l l0) {
    }

    default void setExit(l l0) {
    }

    default void setLeft(FocusRequester focusRequester0) {
    }

    default void setNext(FocusRequester focusRequester0) {
    }

    default void setPrevious(FocusRequester focusRequester0) {
    }

    default void setRight(FocusRequester focusRequester0) {
    }

    default void setStart(FocusRequester focusRequester0) {
    }

    default void setUp(FocusRequester focusRequester0) {
    }
}

