package a;

import O.l;
import U7.s;
import androidx.compose.runtime.o;
import com.kakao.kandinsky.KandinskyActivity;
import com.kakao.kandinsky.border.BorderDecorationKt;
import com.kakao.kandinsky.core.kdphoto.Border;
import com.kakao.kandinsky.core.kdphoto.Decoration.Relative;
import com.kakao.kandinsky.core.kdphoto.Signature;
import com.kakao.kandinsky.decoration.DecorationStatus;
import com.kakao.kandinsky.signature.SignatureVieModel;
import com.kakao.kandinsky.signature.ui.SignatureDecorationKt;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class q extends Lambda implements s {
    public final KandinskyActivity a;

    public q(KandinskyActivity kandinskyActivity0) {
        this.a = kandinskyActivity0;
        super(5);
    }

    @Override  // U7.s
    public final Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4) {
        androidx.compose.runtime.s s0;
        int v = ((Number)object4).intValue();
        A.checkNotNullParameter(((DecorationStatus)object0), "status");
        A.checkNotNullParameter(((Relative)object1), "decoration");
        A.checkNotNullParameter(((l)object2), "displayRect");
        int v1 = (v & 14) == 0 ? (((androidx.compose.runtime.s)(((o)object3))).changed(((DecorationStatus)object0)) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (((androidx.compose.runtime.s)(((o)object3))).changed(((Relative)object1)) ? 0x20 : 16);
        }
        if((v & 0x380) == 0) {
            v1 |= (((androidx.compose.runtime.s)(((o)object3))).changed(((l)object2)) ? 0x100 : 0x80);
        }
        if((v1 & 5851) == 1170 && ((androidx.compose.runtime.s)(((o)object3))).getSkipping()) {
            ((androidx.compose.runtime.s)(((o)object3))).skipToGroupEnd();
            return L.INSTANCE;
        }
        if(((Relative)object1) instanceof Border) {
            ((androidx.compose.runtime.s)(((o)object3))).startReplaceGroup(-1976474400);
            BorderDecorationKt.BorderDecoration(((Border)(((Relative)object1))), ((l)object2), ((DecorationStatus)object0) != DecorationStatus.Disabled, ((androidx.compose.runtime.s)(((o)object3))), v1 >> 3 & 0x70);
            ((androidx.compose.runtime.s)(((o)object3))).endReplaceGroup();
            return L.INSTANCE;
        }
        if(((Relative)object1) instanceof Signature) {
            s0 = (androidx.compose.runtime.s)(((o)object3));
            s0.startReplaceGroup(0x8A3165D3);
            SignatureVieModel signatureVieModel0 = this.a.f;
            if(signatureVieModel0 == null) {
                A.throwUninitializedPropertyAccessException("signatureViewModel");
                signatureVieModel0 = null;
            }
            SignatureDecorationKt.SignatureDecoration(((DecorationStatus)object0), ((l)object2), ((Signature)(((Relative)object1))), signatureVieModel0.getController(), s0, v1 & 14 | v1 >> 3 & 0x70);
        }
        else {
            s0 = (androidx.compose.runtime.s)(((o)object3));
            s0.startReplaceGroup(0x8A3166F4);
        }
        s0.endReplaceGroup();
        return L.INSTANCE;
    }
}

