package com.kakao.kandinsky.signature.ui;

import U7.p;
import Z.g;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.w;
import com.kakao.kandinsky.signature.R.drawable;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class ComposableSingletons.SavedSignatureBottomSheetKt.lambda-3.1 extends Lambda implements p {
    public static final ComposableSingletons.SavedSignatureBottomSheetKt.lambda-3.1 INSTANCE;

    static {
        ComposableSingletons.SavedSignatureBottomSheetKt.lambda-3.1.INSTANCE = new ComposableSingletons.SavedSignatureBottomSheetKt.lambda-3.1();
    }

    public ComposableSingletons.SavedSignatureBottomSheetKt.lambda-3.1() {
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        if((v & 11) == 2 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
            return;
        }
        w w0 = SizeKt.size-3ABfNKs(w.Companion, 24.0f);
        IconKt.Icon-ww6aTOc(g.painterResource(drawable.icon_signature_delete, o0, 0), null, w0, b0.Companion.getUnspecified-0d7_KjU(), o0, 0xDB8, 0);
    }
}

