package androidx.compose.foundation.text.input.internal;

import U7.a;
import U7.l;
import U7.p;
import android.content.ClipDescription;
import androidx.compose.ui.draganddrop.DragAndDropNodeKt;
import androidx.compose.ui.draganddrop.b;
import androidx.compose.ui.draganddrop.d;
import androidx.compose.ui.draganddrop.i;
import java.util.Collection;
import kotlin.jvm.internal.A;

public abstract class TextFieldDragAndDropNode_androidKt {
    public static final d textFieldDragAndDropNode(a a0, p p0, l l0, l l1, l l2, l l3, l l4, l l5, l l6) {
        return DragAndDropNodeKt.DragAndDropModifierNode(new l(a0) {
            final a $hintMediaTypes;

            {
                this.$hintMediaTypes = a0;
                super(1);
            }

            public final Boolean invoke(b b0) {
                ClipDescription clipDescription0 = i.toAndroidDragEvent(b0).getClipDescription();
                Iterable iterable0 = (Iterable)this.$hintMediaTypes.invoke();
                if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
                    for(Object object0: iterable0) {
                        if(A.areEqual(((androidx.compose.foundation.content.b)object0), androidx.compose.foundation.content.b.Companion.getAll()) || clipDescription0.hasMimeType(((androidx.compose.foundation.content.b)object0).getRepresentation())) {
                            return true;
                        }
                        if(false) {
                            break;
                        }
                    }
                }
                return false;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((b)object0));
            }
        }, new q0(l0, p0, l1, l2, l3, l5, l4, l6));
    }

    public static d textFieldDragAndDropNode$default(a a0, p p0, l l0, l l1, l l2, l l3, l l4, l l5, l l6, int v, Object object0) {
        l l7 = (v & 8) == 0 ? l1 : null;
        l l8 = (v & 16) == 0 ? l2 : null;
        l l9 = (v & 0x20) == 0 ? l3 : null;
        l l10 = (v & 0x40) == 0 ? l4 : null;
        l l11 = (v & 0x80) == 0 ? l5 : null;
        return (v & 0x100) == 0 ? TextFieldDragAndDropNode_androidKt.textFieldDragAndDropNode(a0, p0, l0, l7, l8, l9, l10, l11, l6) : TextFieldDragAndDropNode_androidKt.textFieldDragAndDropNode(a0, p0, l0, l7, l8, l9, l10, l11, null);
    }
}

