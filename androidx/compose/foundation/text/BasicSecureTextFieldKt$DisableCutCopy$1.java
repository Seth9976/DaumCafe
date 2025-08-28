package androidx.compose.foundation.text;

import B.e;
import T.d;
import U7.l;
import U7.p;
import android.view.KeyEvent;
import androidx.compose.animation.j0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.g;
import androidx.compose.ui.input.key.a;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class BasicSecureTextFieldKt.DisableCutCopy.1 extends Lambda implements p {
    final p $content;

    public BasicSecureTextFieldKt.DisableCutCopy.1(p p0) {
        this.$content = p0;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        if((v & 3) == 2 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
            return;
        }
        w w0 = a.onPreviewKeyEvent(w.Companion, androidx.compose.foundation.text.BasicSecureTextFieldKt.DisableCutCopy.1.1.INSTANCE);
        p p0 = this.$content;
        n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
        int v1 = k.getCurrentCompositeKeyHash(o0, 0);
        F f0 = ((s)o0).getCurrentCompositionLocalMap();
        w w1 = n.materializeModifier(((s)o0), w0);
        f f1 = androidx.compose.ui.node.g.Companion;
        U7.a a0 = f1.getConstructor();
        if(((s)o0).getApplier() == null) {
            k.invalidApplier();
        }
        ((s)o0).startReusableNode();
        if(((s)o0).getInserting()) {
            ((s)o0).createNode(a0);
        }
        else {
            ((s)o0).useNode();
        }
        o o1 = Updater.constructor-impl(((s)o0));
        p p1 = z.e(f1, o1, n00, o1, f0);
        if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
            z.w(v1, ((s)o1), v1, p1);
        }
        boolean z = !j0.A(p0, ((s)o0), e.g(f1, ((s)o1), w1, 0));

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LT/d;", "keyEvent", "", "invoke-ZmokQxo", "(Landroid/view/KeyEvent;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.text.BasicSecureTextFieldKt.DisableCutCopy.1.1 extends Lambda implements l {
            public static final androidx.compose.foundation.text.BasicSecureTextFieldKt.DisableCutCopy.1.1 INSTANCE;

            static {
                androidx.compose.foundation.text.BasicSecureTextFieldKt.DisableCutCopy.1.1.INSTANCE = new androidx.compose.foundation.text.BasicSecureTextFieldKt.DisableCutCopy.1.1();
            }

            public androidx.compose.foundation.text.BasicSecureTextFieldKt.DisableCutCopy.1.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke-ZmokQxo(((d)object0).unbox-impl());
            }

            public final Boolean invoke-ZmokQxo(KeyEvent keyEvent0) {
                KeyCommand keyCommand0 = x.getPlatformDefaultKeyMapping().map-ZmokQxo(keyEvent0);
                return keyCommand0 == KeyCommand.COPY || keyCommand0 == KeyCommand.CUT;
            }
        }

    }
}

