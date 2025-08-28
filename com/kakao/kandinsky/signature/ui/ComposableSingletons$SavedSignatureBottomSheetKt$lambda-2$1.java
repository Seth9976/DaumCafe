package com.kakao.kandinsky.signature.ui;

import U7.q;
import Z.k;
import androidx.compose.foundation.layout.X0;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.W0;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.text.k0;
import com.kakao.kandinsky.signature.R.string;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\u000B¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/layout/X0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/foundation/layout/X0;Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class ComposableSingletons.SavedSignatureBottomSheetKt.lambda-2.1 extends Lambda implements q {
    public static final ComposableSingletons.SavedSignatureBottomSheetKt.lambda-2.1 INSTANCE;

    static {
        ComposableSingletons.SavedSignatureBottomSheetKt.lambda-2.1.INSTANCE = new ComposableSingletons.SavedSignatureBottomSheetKt.lambda-2.1();
    }

    public ComposableSingletons.SavedSignatureBottomSheetKt.lambda-2.1() {
        super(3);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        this.invoke(((X0)object0), ((o)object1), ((Number)object2).intValue());
        return L.INSTANCE;
    }

    public final void invoke(X0 x00, o o0, int v) {
        A.checkNotNullParameter(x00, "$this$TextButton");
        if((v & 81) == 16 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
            return;
        }
        String s = k.stringResource(string.saved_signature_cancel, o0, 0);
        k0 k00 = W0.INSTANCE.getTypography(o0, W0.$stable).getHeadlineSmall();
        TextKt.Text--4IGK_g(s, null, W0.INSTANCE.getColorScheme(o0, W0.$stable).getOnSecondaryContainer-0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k00, o0, 0, 0, 0xFFFA);
    }
}

