package androidx.compose.ui.focus;

import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public final class FocusPropertiesImpl implements FocusProperties {
    public static final int $stable = 8;
    public boolean a;
    public FocusRequester b;
    public FocusRequester c;
    public FocusRequester d;
    public FocusRequester e;
    public FocusRequester f;
    public FocusRequester g;
    public FocusRequester h;
    public FocusRequester i;
    public l j;
    public l k;

    public FocusPropertiesImpl() {
        super();
        this.a = true;
        this.b = FocusRequester.Companion.getDefault();
        this.c = FocusRequester.Companion.getDefault();
        this.d = FocusRequester.Companion.getDefault();
        this.e = FocusRequester.Companion.getDefault();
        this.f = FocusRequester.Companion.getDefault();
        this.g = FocusRequester.Companion.getDefault();
        this.h = FocusRequester.Companion.getDefault();
        this.i = FocusRequester.Companion.getDefault();
        this.j = androidx.compose.ui.focus.FocusPropertiesImpl.enter.1.INSTANCE;
        this.k = androidx.compose.ui.focus.FocusPropertiesImpl.exit.1.INSTANCE;

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/focus/e;", "it", "Landroidx/compose/ui/focus/FocusRequester;", "invoke-3ESFkO8", "(I)Landroidx/compose/ui/focus/FocusRequester;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.focus.FocusPropertiesImpl.enter.1 extends Lambda implements l {
            public static final androidx.compose.ui.focus.FocusPropertiesImpl.enter.1 INSTANCE;

            static {
                androidx.compose.ui.focus.FocusPropertiesImpl.enter.1.INSTANCE = new androidx.compose.ui.focus.FocusPropertiesImpl.enter.1();
            }

            public androidx.compose.ui.focus.FocusPropertiesImpl.enter.1() {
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


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/focus/e;", "it", "Landroidx/compose/ui/focus/FocusRequester;", "invoke-3ESFkO8", "(I)Landroidx/compose/ui/focus/FocusRequester;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.focus.FocusPropertiesImpl.exit.1 extends Lambda implements l {
            public static final androidx.compose.ui.focus.FocusPropertiesImpl.exit.1 INSTANCE;

            static {
                androidx.compose.ui.focus.FocusPropertiesImpl.exit.1.INSTANCE = new androidx.compose.ui.focus.FocusPropertiesImpl.exit.1();
            }

            public androidx.compose.ui.focus.FocusPropertiesImpl.exit.1() {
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

    @Override  // androidx.compose.ui.focus.FocusProperties
    public boolean getCanFocus() {
        return this.a;
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public FocusRequester getDown() {
        return this.e;
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public FocusRequester getEnd() {
        return this.i;
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public l getEnter() {
        return this.j;
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public static void getEnter$annotations() {
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public l getExit() {
        return this.k;
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public static void getExit$annotations() {
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public FocusRequester getLeft() {
        return this.f;
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public FocusRequester getNext() {
        return this.b;
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public FocusRequester getPrevious() {
        return this.c;
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public FocusRequester getRight() {
        return this.g;
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public FocusRequester getStart() {
        return this.h;
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public FocusRequester getUp() {
        return this.d;
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public void setCanFocus(boolean z) {
        this.a = z;
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public void setDown(FocusRequester focusRequester0) {
        this.e = focusRequester0;
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public void setEnd(FocusRequester focusRequester0) {
        this.i = focusRequester0;
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public void setEnter(l l0) {
        this.j = l0;
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public void setExit(l l0) {
        this.k = l0;
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public void setLeft(FocusRequester focusRequester0) {
        this.f = focusRequester0;
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public void setNext(FocusRequester focusRequester0) {
        this.b = focusRequester0;
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public void setPrevious(FocusRequester focusRequester0) {
        this.c = focusRequester0;
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public void setRight(FocusRequester focusRequester0) {
        this.g = focusRequester0;
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public void setStart(FocusRequester focusRequester0) {
        this.h = focusRequester0;
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public void setUp(FocusRequester focusRequester0) {
        this.d = focusRequester0;
    }
}

