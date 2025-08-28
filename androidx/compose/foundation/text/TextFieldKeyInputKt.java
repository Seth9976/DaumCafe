package androidx.compose.foundation.text;

import T.d;
import U7.l;
import U7.q;
import android.view.KeyEvent;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.foundation.text.selection.V;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.input.key.a;
import androidx.compose.ui.n;
import androidx.compose.ui.t;
import androidx.compose.ui.text.input.M;
import androidx.compose.ui.text.input.Y;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.h;

public abstract class TextFieldKeyInputKt {
    public static final w textFieldKeyInput-2WJ9YEU(w w0, LegacyTextFieldState legacyTextFieldState0, TextFieldSelectionManager textFieldSelectionManager0, Y y0, l l0, boolean z, boolean z1, M m0, p0 p00, int v) {
        return n.composed$default(w0, null, new q(legacyTextFieldState0, textFieldSelectionManager0, y0, z, z1, m0, p00, l0, v) {
            final boolean $editable;
            final int $imeAction;
            final TextFieldSelectionManager $manager;
            final M $offsetMapping;
            final l $onValueChange;
            final boolean $singleLine;
            final LegacyTextFieldState $state;
            final p0 $undoManager;
            final Y $value;

            {
                this.$state = legacyTextFieldState0;
                this.$manager = textFieldSelectionManager0;
                this.$value = y0;
                this.$editable = z;
                this.$singleLine = z1;
                this.$offsetMapping = m0;
                this.$undoManager = p00;
                this.$onValueChange = l0;
                this.$imeAction = v;
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(851809892);
                Object object0 = ((s)o0).rememberedValue();
                androidx.compose.runtime.n n0 = o.Companion;
                if(object0 == n0.getEmpty()) {
                    object0 = new V();
                    ((s)o0).updateRememberedValue(object0);
                }
                Object object1 = ((s)o0).rememberedValue();
                if(object1 == n0.getEmpty()) {
                    object1 = new androidx.compose.foundation.text.n();
                    ((s)o0).updateRememberedValue(object1);
                }
                TextFieldKeyInput textFieldKeyInput0 = new TextFieldKeyInput(this.$state, this.$manager, this.$value, this.$editable, this.$singleLine, ((V)object0), this.$offsetMapping, this.$undoManager, ((androidx.compose.foundation.text.n)object1), null, this.$onValueChange, this.$imeAction, 0x200, null);
                t t0 = w.Companion;
                boolean z = ((s)o0).changedInstance(textFieldKeyInput0);
                Object object2 = ((s)o0).rememberedValue();
                if(z || object2 == n0.getEmpty()) {
                    object2 = new l() {
                        {
                            super(1, object0, TextFieldKeyInput.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            return this.invoke-ZmokQxo(((d)object0).unbox-impl());
                        }

                        public final Boolean invoke-ZmokQxo(KeyEvent keyEvent0) {
                            return Boolean.valueOf(((TextFieldKeyInput)this.receiver).process-ZmokQxo(keyEvent0));
                        }
                    };
                    ((s)o0).updateRememberedValue(object2);
                }
                w w1 = a.onKeyEvent(t0, ((l)(((h)object2))));
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }, 1, null);
    }

    public static w textFieldKeyInput-2WJ9YEU$default(w w0, LegacyTextFieldState legacyTextFieldState0, TextFieldSelectionManager textFieldSelectionManager0, Y y0, l l0, boolean z, boolean z1, M m0, p0 p00, int v, int v1, Object object0) {
        return (v1 & 8) == 0 ? TextFieldKeyInputKt.textFieldKeyInput-2WJ9YEU(w0, legacyTextFieldState0, textFieldSelectionManager0, y0, l0, z, z1, m0, p00, v) : TextFieldKeyInputKt.textFieldKeyInput-2WJ9YEU(w0, legacyTextFieldState0, textFieldSelectionManager0, y0, androidx.compose.foundation.text.TextFieldKeyInputKt.textFieldKeyInput.1.INSTANCE, z, z1, m0, p00, v);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/text/input/Y;", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/text/input/Y;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.text.TextFieldKeyInputKt.textFieldKeyInput.1 extends Lambda implements l {
            public static final androidx.compose.foundation.text.TextFieldKeyInputKt.textFieldKeyInput.1 INSTANCE;

            static {
                androidx.compose.foundation.text.TextFieldKeyInputKt.textFieldKeyInput.1.INSTANCE = new androidx.compose.foundation.text.TextFieldKeyInputKt.textFieldKeyInput.1();
            }

            public androidx.compose.foundation.text.TextFieldKeyInputKt.textFieldKeyInput.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Y)object0));
                return L.INSTANCE;
            }

            public final void invoke(Y y0) {
            }
        }

    }
}

