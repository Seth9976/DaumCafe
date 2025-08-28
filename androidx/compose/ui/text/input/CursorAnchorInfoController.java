package androidx.compose.ui.text.input;

import U7.l;
import android.graphics.Matrix;
import android.view.inputmethod.CursorAnchorInfo.Builder;
import androidx.compose.ui.graphics.I0;
import androidx.compose.ui.graphics.n;
import androidx.compose.ui.input.pointer.N;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.text.a0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class CursorAnchorInfoController {
    public static final int $stable = 8;
    public final N a;
    public final x b;
    public final Object c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public Y j;
    public a0 k;
    public M l;
    public l m;
    public O.l n;
    public O.l o;
    public final CursorAnchorInfo.Builder p;
    public final float[] q;
    public final Matrix r;

    public CursorAnchorInfoController(N n0, x x0) {
        super();
        this.a = n0;
        this.b = x0;
        this.c = new Object();
        this.m = androidx.compose.ui.text.input.CursorAnchorInfoController.textFieldToRootTransform.1.INSTANCE;
        this.p = new CursorAnchorInfo.Builder();
        this.q = I0.constructor-impl$default(null, 1, null);
        this.r = new Matrix();

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/graphics/I0;", "it", "Lkotlin/L;", "invoke-58bKbWc", "([F)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.text.input.CursorAnchorInfoController.textFieldToRootTransform.1 extends Lambda implements l {
            public static final androidx.compose.ui.text.input.CursorAnchorInfoController.textFieldToRootTransform.1 INSTANCE;

            static {
                androidx.compose.ui.text.input.CursorAnchorInfoController.textFieldToRootTransform.1.INSTANCE = new androidx.compose.ui.text.input.CursorAnchorInfoController.textFieldToRootTransform.1();
            }

            public androidx.compose.ui.text.input.CursorAnchorInfoController.textFieldToRootTransform.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke-58bKbWc(((I0)object0).unbox-impl());
                return L.INSTANCE;
            }

            public final void invoke-58bKbWc(float[] arr_f) {
            }
        }

    }

    public final void a() {
        x x0 = this.b;
        if(!((InputMethodManagerImpl)x0).isActive()) {
            return;
        }
        this.m.invoke(I0.box-impl(this.q));
        ((AndroidComposeView)this.a).localToScreen-58bKbWc(this.q);
        n.setFrom-EL8BTi8(this.r, this.q);
        Y y0 = this.j;
        A.checkNotNull(y0);
        M m0 = this.l;
        A.checkNotNull(m0);
        a0 a00 = this.k;
        A.checkNotNull(a00);
        O.l l0 = this.n;
        A.checkNotNull(l0);
        O.l l1 = this.o;
        A.checkNotNull(l1);
        ((InputMethodManagerImpl)x0).updateCursorAnchorInfo(e.build(this.p, y0, m0, a00, this.r, l0, l1, this.f, this.g, this.h, this.i));
        this.e = false;
    }

    public final void invalidate() {
        __monitor_enter(this.c);
        this.j = null;
        this.l = null;
        this.k = null;
        this.m = androidx.compose.ui.text.input.CursorAnchorInfoController.invalidate.1.1.INSTANCE;
        this.n = null;
        this.o = null;
        __monitor_exit(this.c);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/graphics/I0;", "it", "Lkotlin/L;", "invoke-58bKbWc", "([F)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.text.input.CursorAnchorInfoController.invalidate.1.1 extends Lambda implements l {
            public static final androidx.compose.ui.text.input.CursorAnchorInfoController.invalidate.1.1 INSTANCE;

            static {
                androidx.compose.ui.text.input.CursorAnchorInfoController.invalidate.1.1.INSTANCE = new androidx.compose.ui.text.input.CursorAnchorInfoController.invalidate.1.1();
            }

            public androidx.compose.ui.text.input.CursorAnchorInfoController.invalidate.1.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke-58bKbWc(((I0)object0).unbox-impl());
                return L.INSTANCE;
            }

            public final void invoke-58bKbWc(float[] arr_f) {
            }
        }

    }

    public final void requestUpdate(boolean z, boolean z1, boolean z2, boolean z3, boolean z4, boolean z5) {
        Object object0 = this.c;
        __monitor_enter(object0);
        try {
            this.f = z2;
            this.g = z3;
            this.h = z4;
            this.i = z5;
            if(z) {
                this.e = true;
                if(this.j != null) {
                    this.a();
                }
            }
            this.d = z1;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    public final void updateTextLayoutResult(Y y0, M m0, a0 a00, l l0, O.l l1, O.l l2) {
        Object object0 = this.c;
        __monitor_enter(object0);
        try {
            this.j = y0;
            this.l = m0;
            this.k = a00;
            this.m = l0;
            this.n = l1;
            this.o = l2;
            if(this.e || this.d) {
                this.a();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }
}

