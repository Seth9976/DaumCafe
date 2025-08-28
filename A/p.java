package a;

import D8.e;
import O.l;
import U7.t;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import com.kakao.kandinsky.KandinskyActivity;
import com.kakao.kandinsky.core.kdphoto.Blur;
import com.kakao.kandinsky.core.kdphoto.Decoration.Absolute;
import com.kakao.kandinsky.core.kdphoto.Decoration;
import com.kakao.kandinsky.core.kdphoto.Mosaic;
import com.kakao.kandinsky.core.kdphoto.Sticker;
import com.kakao.kandinsky.core.kdphoto.Text;
import com.kakao.kandinsky.decoration.DecorationStatus;
import com.kakao.kandinsky.mosaic.ui.MosaicDecorationKt;
import com.kakao.kandinsky.sticker.StickerViewModel;
import com.kakao.kandinsky.sticker.ui.StickerDecorationKt;
import com.kakao.kandinsky.text.TextViewModel;
import com.kakao.kandinsky.text.ui.TextDecorationKt;
import com.kakao.kandinsky.utils.MatrixValues;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class p extends Lambda implements t {
    public final KandinskyActivity a;

    public p(KandinskyActivity kandinskyActivity0) {
        this.a = kandinskyActivity0;
        super(6);
    }

    @Override  // U7.t
    public final Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5) {
        s s0;
        e e0 = ((MatrixValues)object1).unbox-impl();
        int v = ((Number)object5).intValue();
        A.checkNotNullParameter(((DecorationStatus)object0), "status");
        A.checkNotNullParameter(e0, "matrixValues");
        A.checkNotNullParameter(((Decoration)object2), "decoration");
        A.checkNotNullParameter(((l)object3), "displayRect");
        int v1 = (v & 14) == 0 ? (((s)(((o)object4))).changed(((DecorationStatus)object0)) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (((s)(((o)object4))).changed(e0) ? 0x20 : 16);
        }
        if((v & 0x380) == 0) {
            v1 |= (((s)(((o)object4))).changed(((Decoration)object2)) ? 0x100 : 0x80);
        }
        if((v & 0x1C00) == 0) {
            v1 |= (((s)(((o)object4))).changed(((l)object3)) ? 0x800 : 0x400);
        }
        StickerViewModel stickerViewModel0 = null;
        if((0xB6DB & v1) == 9362 && ((s)(((o)object4))).getSkipping()) {
            ((s)(((o)object4))).skipToGroupEnd();
            return L.INSTANCE;
        }
        if(((Decoration)object2) instanceof Sticker) {
            ((s)(((o)object4))).startReplaceGroup(0x8A315FBD);
            StickerViewModel stickerViewModel1 = this.a.g;
            if(stickerViewModel1 == null) {
                A.throwUninitializedPropertyAccessException("stickerViewModel");
            }
            else {
                stickerViewModel0 = stickerViewModel1;
            }
            StickerDecorationKt.StickerDecoration-BRlu0J8(((DecorationStatus)object0), e0, ((Sticker)(((Decoration)object2))), ((l)object3), stickerViewModel0.getController(), ((s)(((o)object4))), v1 & 7294);
            ((s)(((o)object4))).endReplaceGroup();
            return L.INSTANCE;
        }
        if(((Decoration)object2) instanceof Text) {
            s0 = (s)(((o)object4));
            s0.startReplaceGroup(0x8A316117);
            TextViewModel textViewModel0 = this.a.i;
            if(textViewModel0 == null) {
                A.throwUninitializedPropertyAccessException("textViewModel");
            }
            else {
                stickerViewModel0 = textViewModel0;
            }
            TextDecorationKt.TextDecoration-BRlu0J8(((DecorationStatus)object0), e0, ((Text)(((Decoration)object2))), ((l)object3), ((TextViewModel)stickerViewModel0).getController(), s0, v1 & 7294);
        }
        else if(!(((Decoration)object2) instanceof Mosaic) && !(((Decoration)object2) instanceof Blur)) {
            s0 = (s)(((o)object4));
            s0.startReplaceGroup(0x8A316428);
        }
        else {
            s0 = (s)(((o)object4));
            s0.startReplaceGroup(0x8A3162D3);
            MosaicDecorationKt.MosaicDecoration-w1lL6yk(((DecorationStatus)object0), e0, ((Absolute)(((Decoration)object2))), ((l)object3), this.a.b().getBitmapLoader(), this.a.b().getController(), s0, v1 & 7294);
        }
        s0.endReplaceGroup();
        return L.INSTANCE;
    }
}

