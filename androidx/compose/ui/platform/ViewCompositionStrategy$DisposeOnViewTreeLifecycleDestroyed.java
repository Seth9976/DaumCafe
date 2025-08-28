package androidx.compose.ui.platform;

import U7.a;
import androidx.lifecycle.F;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import kotlin.KotlinNothingValueException;
import kotlin.L;
import kotlin.jvm.internal.Ref.ObjectRef;

public final class ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed implements C1 {
    public static final int $stable;
    public static final ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed INSTANCE;

    static {
        ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE = new ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.compose.ui.platform.C1
    public a installFor(androidx.compose.ui.platform.a a0) {
        if(a0.isAttachedToWindow()) {
            F f0 = ViewTreeLifecycleOwner.get(a0);
            if(f0 != null) {
                return E1.access$installForLifecycle(a0, f0.getLifecycle());
            }
            W.a.throwIllegalStateExceptionForNullCheck(("View tree for " + a0 + " has no ViewTreeLifecycleOwner"));
            throw new KotlinNothingValueException();
        }
        Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
        B1 b10 = new B1(a0, ref$ObjectRef0);
        a0.addOnAttachStateChangeListener(b10);
        ref$ObjectRef0.element = new a(b10) {
            final B1 $listener;
            final androidx.compose.ui.platform.a $view;

            {
                this.$view = a0;
                this.$listener = b10;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                this.$view.removeOnAttachStateChangeListener(this.$listener);
            }
        };
        return new a() {
            final Ref.ObjectRef $disposer;

            {
                this.$disposer = ref$ObjectRef0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                ((a)this.$disposer.element).invoke();
            }
        };
    }
}

