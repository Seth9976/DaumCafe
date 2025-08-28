package androidx.compose.foundation.text;

import T.f;
import T.g;
import U7.l;
import android.view.KeyEvent;
import androidx.compose.foundation.text.selection.N;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.foundation.text.selection.V;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.input.M;
import androidx.compose.ui.text.input.Y;
import androidx.compose.ui.text.input.b;
import androidx.compose.ui.text.input.i;
import androidx.compose.ui.text.input.o;
import androidx.compose.ui.text.input.t;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.f0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.BooleanRef;

public final class TextFieldKeyInput {
    public static final int $stable = 8;
    public final LegacyTextFieldState a;
    public final TextFieldSelectionManager b;
    public final Y c;
    public final boolean d;
    public final boolean e;
    public final V f;
    public final M g;
    public final p0 h;
    public final n i;
    public final s j;
    public final l k;
    public final int l;

    public TextFieldKeyInput(LegacyTextFieldState legacyTextFieldState0, TextFieldSelectionManager textFieldSelectionManager0, Y y0, boolean z, boolean z1, V v0, M m0, p0 p00, n n0, s s0, l l0, int v1, int v2, kotlin.jvm.internal.s s1) {
        Y y1 = (v2 & 4) == 0 ? y0 : new Y(null, 0L, null, 7, null);
        M m1 = (v2 & 0x40) == 0 ? m0 : M.Companion.getIdentity();
        s s2 = (v2 & 0x200) == 0 ? s0 : x.getPlatformDefaultKeyMapping();
        l l1 = (v2 & 0x400) == 0 ? l0 : androidx.compose.foundation.text.TextFieldKeyInput.1.INSTANCE;
        this(legacyTextFieldState0, textFieldSelectionManager0, y1, ((v2 & 8) == 0 ? z : true), ((v2 & 16) == 0 ? z1 : false), v0, m1, ((v2 & 0x80) == 0 ? p00 : null), n0, s2, l1, v1, null);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/text/input/Y;", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/text/input/Y;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.text.TextFieldKeyInput.1 extends Lambda implements l {
            public static final androidx.compose.foundation.text.TextFieldKeyInput.1 INSTANCE;

            static {
                androidx.compose.foundation.text.TextFieldKeyInput.1.INSTANCE = new androidx.compose.foundation.text.TextFieldKeyInput.1();
            }

            public androidx.compose.foundation.text.TextFieldKeyInput.1() {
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

    public TextFieldKeyInput(LegacyTextFieldState legacyTextFieldState0, TextFieldSelectionManager textFieldSelectionManager0, Y y0, boolean z, boolean z1, V v0, M m0, p0 p00, n n0, s s0, l l0, int v1, kotlin.jvm.internal.s s1) {
        super();
        this.a = legacyTextFieldState0;
        this.b = textFieldSelectionManager0;
        this.c = y0;
        this.d = z;
        this.e = z1;
        this.f = v0;
        this.g = m0;
        this.h = p00;
        this.i = n0;
        this.j = s0;
        this.k = l0;
        this.l = v1;
    }

    public static final void access$apply(TextFieldKeyInput textFieldKeyInput0, i i0) {
        textFieldKeyInput0.getClass();
        List list0 = s0.toMutableList(f0.listOf(i0));
        list0.add(0, new o());
        Y y0 = textFieldKeyInput0.a.getProcessor().apply(list0);
        textFieldKeyInput0.k.invoke(y0);
    }

    public static final void access$apply(TextFieldKeyInput textFieldKeyInput0, List list0) {
        List list1 = s0.toMutableList(list0);
        list1.add(0, new o());
        Y y0 = textFieldKeyInput0.a.getProcessor().apply(list1);
        textFieldKeyInput0.k.invoke(y0);
    }

    public final boolean getEditable() {
        return this.d;
    }

    public final M getOffsetMapping() {
        return this.g;
    }

    public final V getPreparedSelectionState() {
        return this.f;
    }

    public final TextFieldSelectionManager getSelectionManager() {
        return this.b;
    }

    public final boolean getSingleLine() {
        return this.e;
    }

    public final LegacyTextFieldState getState() {
        return this.a;
    }

    public final p0 getUndoManager() {
        return this.h;
    }

    public final Y getValue() {
        return this.c;
    }

    public final boolean process-ZmokQxo(KeyEvent keyEvent0) {
        b b0 = null;
        if(androidx.compose.foundation.text.V.isTypedEvent-ZmokQxo(keyEvent0)) {
            Integer integer0 = this.i.consume-ZmokQxo(keyEvent0);
            if(integer0 != null) {
                b0 = new b(K.appendCodePointX(new StringBuilder(), ((int)integer0)).toString(), 1);
            }
        }
        l l0 = this.k;
        LegacyTextFieldState legacyTextFieldState0 = this.a;
        V v0 = this.f;
        boolean z = this.d;
        if(b0 != null) {
            if(z) {
                List list0 = s0.toMutableList(f0.listOf(b0));
                list0.add(0, new o());
                l0.invoke(legacyTextFieldState0.getProcessor().apply(list0));
                v0.resetCachedX();
                return true;
            }
            return false;
        }
        if(!f.equals-impl0(g.getType-ZmokQxo(keyEvent0), f.Companion.getKeyDown-CS__XNY())) {
            return false;
        }
        KeyCommand keyCommand0 = this.j.map-ZmokQxo(keyEvent0);
        if(keyCommand0 != null && (!keyCommand0.getEditsText() || z)) {
            Ref.BooleanRef ref$BooleanRef0 = new Ref.BooleanRef();
            ref$BooleanRef0.element = true;
            androidx.compose.foundation.text.TextFieldKeyInput.process.2 textFieldKeyInput$process$20 = new l(this, ref$BooleanRef0) {
                final KeyCommand $command;
                final Ref.BooleanRef $consumed;

                {
                    this.$command = keyCommand0;
                    TextFieldKeyInput.this = textFieldKeyInput0;
                    this.$consumed = ref$BooleanRef0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((N)object0));
                    return L.INSTANCE;
                }

                public final void invoke(N n0) {
                    switch(U.$EnumSwitchMapping$0[this.$command.ordinal()]) {
                        case 1: {
                            TextFieldKeyInput.this.getSelectionManager().copy$foundation_release(false);
                            return;
                        }
                        case 2: {
                            TextFieldKeyInput.this.getSelectionManager().paste$foundation_release();
                            return;
                        }
                        case 3: {
                            TextFieldKeyInput.this.getSelectionManager().cut$foundation_release();
                            return;
                        }
                        case 4: {
                            n0.collapseLeftOr(androidx.compose.foundation.text.TextFieldKeyInput.process.2.1.INSTANCE);
                            return;
                        }
                        case 5: {
                            n0.collapseRightOr(androidx.compose.foundation.text.TextFieldKeyInput.process.2.2.INSTANCE);
                            return;
                        }
                        case 6: {
                            n0.moveCursorLeftByWord();
                            return;
                        }
                        case 7: {
                            n0.moveCursorRightByWord();
                            return;
                        }
                        case 8: {
                            n0.moveCursorPrevByParagraph();
                            return;
                        }
                        case 9: {
                            n0.moveCursorNextByParagraph();
                            return;
                        }
                        case 10: {
                            n0.moveCursorUpByLine();
                            return;
                        }
                        case 11: {
                            n0.moveCursorDownByLine();
                            return;
                        }
                        case 12: {
                            n0.moveCursorUpByPage();
                            return;
                        }
                        case 13: {
                            n0.moveCursorDownByPage();
                            return;
                        }
                        case 14: {
                            n0.moveCursorToLineStart();
                            return;
                        }
                        case 15: {
                            n0.moveCursorToLineEnd();
                            return;
                        }
                        case 16: {
                            n0.moveCursorToLineLeftSide();
                            return;
                        }
                        case 17: {
                            n0.moveCursorToLineRightSide();
                            return;
                        }
                        case 18: {
                            n0.moveCursorToHome();
                            return;
                        }
                        case 19: {
                            n0.moveCursorToEnd();
                            return;
                        }
                        case 20: {
                            List list0 = n0.deleteIfSelectedOr(androidx.compose.foundation.text.TextFieldKeyInput.process.2.3.INSTANCE);
                            if(list0 != null) {
                                TextFieldKeyInput.access$apply(TextFieldKeyInput.this, list0);
                                return;
                            }
                            break;
                        }
                        case 21: {
                            List list1 = n0.deleteIfSelectedOr(androidx.compose.foundation.text.TextFieldKeyInput.process.2.4.INSTANCE);
                            if(list1 != null) {
                                TextFieldKeyInput.access$apply(TextFieldKeyInput.this, list1);
                                return;
                            }
                            break;
                        }
                        case 22: {
                            List list2 = n0.deleteIfSelectedOr(androidx.compose.foundation.text.TextFieldKeyInput.process.2.5.INSTANCE);
                            if(list2 != null) {
                                TextFieldKeyInput.access$apply(TextFieldKeyInput.this, list2);
                                return;
                            }
                            break;
                        }
                        case 23: {
                            List list3 = n0.deleteIfSelectedOr(androidx.compose.foundation.text.TextFieldKeyInput.process.2.6.INSTANCE);
                            if(list3 != null) {
                                TextFieldKeyInput.access$apply(TextFieldKeyInput.this, list3);
                                return;
                            }
                            break;
                        }
                        case 24: {
                            List list4 = n0.deleteIfSelectedOr(androidx.compose.foundation.text.TextFieldKeyInput.process.2.7.INSTANCE);
                            if(list4 != null) {
                                TextFieldKeyInput.access$apply(TextFieldKeyInput.this, list4);
                                return;
                            }
                            break;
                        }
                        case 25: {
                            List list5 = n0.deleteIfSelectedOr(androidx.compose.foundation.text.TextFieldKeyInput.process.2.8.INSTANCE);
                            if(list5 != null) {
                                TextFieldKeyInput.access$apply(TextFieldKeyInput.this, list5);
                                return;
                            }
                            break;
                        }
                        case 26: {
                            if(!TextFieldKeyInput.this.getSingleLine()) {
                                b b0 = new b("\n", 1);
                                TextFieldKeyInput.access$apply(TextFieldKeyInput.this, b0);
                                return;
                            }
                            TextFieldKeyInput.this.getState().getOnImeActionPerformed().invoke(t.box-impl(TextFieldKeyInput.this.l));
                            return;
                        }
                        case 27: {
                            if(!TextFieldKeyInput.this.getSingleLine()) {
                                b b1 = new b("\t", 1);
                                TextFieldKeyInput.access$apply(TextFieldKeyInput.this, b1);
                                return;
                            }
                            this.$consumed.element = false;
                            return;
                        }
                        case 28: {
                            n0.selectAll();
                            return;
                        }
                        case 29: {
                            ((N)n0.moveCursorLeft()).selectMovement();
                            return;
                        }
                        case 30: {
                            ((N)n0.moveCursorRight()).selectMovement();
                            return;
                        }
                        case 0x1F: {
                            ((N)n0.moveCursorLeftByWord()).selectMovement();
                            return;
                        }
                        case 0x20: {
                            ((N)n0.moveCursorRightByWord()).selectMovement();
                            return;
                        }
                        case 33: {
                            ((N)n0.moveCursorPrevByParagraph()).selectMovement();
                            return;
                        }
                        case 34: {
                            ((N)n0.moveCursorNextByParagraph()).selectMovement();
                            return;
                        }
                        case 35: {
                            ((N)n0.moveCursorToLineStart()).selectMovement();
                            return;
                        }
                        case 36: {
                            ((N)n0.moveCursorToLineEnd()).selectMovement();
                            return;
                        }
                        case 37: {
                            ((N)n0.moveCursorToLineLeftSide()).selectMovement();
                            return;
                        }
                        case 38: {
                            ((N)n0.moveCursorToLineRightSide()).selectMovement();
                            return;
                        }
                        case 39: {
                            ((N)n0.moveCursorUpByLine()).selectMovement();
                            return;
                        }
                        case 40: {
                            ((N)n0.moveCursorDownByLine()).selectMovement();
                            return;
                        }
                        case 41: {
                            n0.moveCursorUpByPage().selectMovement();
                            return;
                        }
                        case 42: {
                            n0.moveCursorDownByPage().selectMovement();
                            return;
                        }
                        case 43: {
                            ((N)n0.moveCursorToHome()).selectMovement();
                            return;
                        }
                        case 44: {
                            ((N)n0.moveCursorToEnd()).selectMovement();
                            return;
                        }
                        case 45: {
                            n0.deselect();
                            return;
                        }
                        case 46: {
                            p0 p00 = TextFieldKeyInput.this.getUndoManager();
                            if(p00 != null) {
                                p00.makeSnapshot(n0.getValue());
                            }
                            p0 p01 = TextFieldKeyInput.this.getUndoManager();
                            if(p01 != null) {
                                Y y0 = p01.undo();
                                if(y0 != null) {
                                    TextFieldKeyInput.this.k.invoke(y0);
                                    return;
                                }
                            }
                            break;
                        }
                        case 0x2F: {
                            p0 p02 = TextFieldKeyInput.this.getUndoManager();
                            if(p02 != null) {
                                Y y1 = p02.redo();
                                if(y1 != null) {
                                    TextFieldKeyInput.this.k.invoke(y1);
                                    return;
                                }
                            }
                            break;
                        }
                    }

                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/text/selection/N;", "Lkotlin/L;", "invoke", "(Landroidx/compose/foundation/text/selection/N;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                    final class androidx.compose.foundation.text.TextFieldKeyInput.process.2.1 extends Lambda implements l {
                        public static final androidx.compose.foundation.text.TextFieldKeyInput.process.2.1 INSTANCE;

                        static {
                            androidx.compose.foundation.text.TextFieldKeyInput.process.2.1.INSTANCE = new androidx.compose.foundation.text.TextFieldKeyInput.process.2.1();
                        }

                        public androidx.compose.foundation.text.TextFieldKeyInput.process.2.1() {
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((N)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(N n0) {
                            n0.moveCursorLeft();
                        }
                    }


                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/text/selection/N;", "Lkotlin/L;", "invoke", "(Landroidx/compose/foundation/text/selection/N;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                    final class androidx.compose.foundation.text.TextFieldKeyInput.process.2.2 extends Lambda implements l {
                        public static final androidx.compose.foundation.text.TextFieldKeyInput.process.2.2 INSTANCE;

                        static {
                            androidx.compose.foundation.text.TextFieldKeyInput.process.2.2.INSTANCE = new androidx.compose.foundation.text.TextFieldKeyInput.process.2.2();
                        }

                        public androidx.compose.foundation.text.TextFieldKeyInput.process.2.2() {
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((N)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(N n0) {
                            n0.moveCursorRight();
                        }
                    }


                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/text/selection/N;", "Landroidx/compose/ui/text/input/i;", "invoke", "(Landroidx/compose/foundation/text/selection/N;)Landroidx/compose/ui/text/input/i;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                    final class androidx.compose.foundation.text.TextFieldKeyInput.process.2.3 extends Lambda implements l {
                        public static final androidx.compose.foundation.text.TextFieldKeyInput.process.2.3 INSTANCE;

                        static {
                            androidx.compose.foundation.text.TextFieldKeyInput.process.2.3.INSTANCE = new androidx.compose.foundation.text.TextFieldKeyInput.process.2.3();
                        }

                        public androidx.compose.foundation.text.TextFieldKeyInput.process.2.3() {
                            super(1);
                        }

                        public final i invoke(N n0) {
                            return new androidx.compose.ui.text.input.g(h0.getEnd-impl(n0.getSelection-d9O1mEE()) - n0.getPrecedingCharacterIndex(), 0);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            return this.invoke(((N)object0));
                        }
                    }


                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/text/selection/N;", "Landroidx/compose/ui/text/input/i;", "invoke", "(Landroidx/compose/foundation/text/selection/N;)Landroidx/compose/ui/text/input/i;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                    final class androidx.compose.foundation.text.TextFieldKeyInput.process.2.4 extends Lambda implements l {
                        public static final androidx.compose.foundation.text.TextFieldKeyInput.process.2.4 INSTANCE;

                        static {
                            androidx.compose.foundation.text.TextFieldKeyInput.process.2.4.INSTANCE = new androidx.compose.foundation.text.TextFieldKeyInput.process.2.4();
                        }

                        public androidx.compose.foundation.text.TextFieldKeyInput.process.2.4() {
                            super(1);
                        }

                        public final i invoke(N n0) {
                            int v = n0.getNextCharacterIndex();
                            return v != -1 ? new androidx.compose.ui.text.input.g(0, v - h0.getEnd-impl(n0.getSelection-d9O1mEE())) : null;
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            return this.invoke(((N)object0));
                        }
                    }


                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/text/selection/N;", "Landroidx/compose/ui/text/input/i;", "invoke", "(Landroidx/compose/foundation/text/selection/N;)Landroidx/compose/ui/text/input/i;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                    final class androidx.compose.foundation.text.TextFieldKeyInput.process.2.5 extends Lambda implements l {
                        public static final androidx.compose.foundation.text.TextFieldKeyInput.process.2.5 INSTANCE;

                        static {
                            androidx.compose.foundation.text.TextFieldKeyInput.process.2.5.INSTANCE = new androidx.compose.foundation.text.TextFieldKeyInput.process.2.5();
                        }

                        public androidx.compose.foundation.text.TextFieldKeyInput.process.2.5() {
                            super(1);
                        }

                        public final i invoke(N n0) {
                            Integer integer0 = n0.getPreviousWordOffset();
                            return integer0 != null ? new androidx.compose.ui.text.input.g(h0.getEnd-impl(n0.getSelection-d9O1mEE()) - integer0.intValue(), 0) : null;
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            return this.invoke(((N)object0));
                        }
                    }


                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/text/selection/N;", "Landroidx/compose/ui/text/input/i;", "invoke", "(Landroidx/compose/foundation/text/selection/N;)Landroidx/compose/ui/text/input/i;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                    final class androidx.compose.foundation.text.TextFieldKeyInput.process.2.6 extends Lambda implements l {
                        public static final androidx.compose.foundation.text.TextFieldKeyInput.process.2.6 INSTANCE;

                        static {
                            androidx.compose.foundation.text.TextFieldKeyInput.process.2.6.INSTANCE = new androidx.compose.foundation.text.TextFieldKeyInput.process.2.6();
                        }

                        public androidx.compose.foundation.text.TextFieldKeyInput.process.2.6() {
                            super(1);
                        }

                        public final i invoke(N n0) {
                            Integer integer0 = n0.getNextWordOffset();
                            return integer0 != null ? new androidx.compose.ui.text.input.g(0, integer0.intValue() - h0.getEnd-impl(n0.getSelection-d9O1mEE())) : null;
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            return this.invoke(((N)object0));
                        }
                    }


                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/text/selection/N;", "Landroidx/compose/ui/text/input/i;", "invoke", "(Landroidx/compose/foundation/text/selection/N;)Landroidx/compose/ui/text/input/i;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                    final class androidx.compose.foundation.text.TextFieldKeyInput.process.2.7 extends Lambda implements l {
                        public static final androidx.compose.foundation.text.TextFieldKeyInput.process.2.7 INSTANCE;

                        static {
                            androidx.compose.foundation.text.TextFieldKeyInput.process.2.7.INSTANCE = new androidx.compose.foundation.text.TextFieldKeyInput.process.2.7();
                        }

                        public androidx.compose.foundation.text.TextFieldKeyInput.process.2.7() {
                            super(1);
                        }

                        public final i invoke(N n0) {
                            Integer integer0 = n0.getLineStartByOffset();
                            return integer0 != null ? new androidx.compose.ui.text.input.g(h0.getEnd-impl(n0.getSelection-d9O1mEE()) - integer0.intValue(), 0) : null;
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            return this.invoke(((N)object0));
                        }
                    }


                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/text/selection/N;", "Landroidx/compose/ui/text/input/i;", "invoke", "(Landroidx/compose/foundation/text/selection/N;)Landroidx/compose/ui/text/input/i;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                    final class androidx.compose.foundation.text.TextFieldKeyInput.process.2.8 extends Lambda implements l {
                        public static final androidx.compose.foundation.text.TextFieldKeyInput.process.2.8 INSTANCE;

                        static {
                            androidx.compose.foundation.text.TextFieldKeyInput.process.2.8.INSTANCE = new androidx.compose.foundation.text.TextFieldKeyInput.process.2.8();
                        }

                        public androidx.compose.foundation.text.TextFieldKeyInput.process.2.8() {
                            super(1);
                        }

                        public final i invoke(N n0) {
                            Integer integer0 = n0.getLineEndByOffset();
                            return integer0 != null ? new androidx.compose.ui.text.input.g(0, integer0.intValue() - h0.getEnd-impl(n0.getSelection-d9O1mEE())) : null;
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            return this.invoke(((N)object0));
                        }
                    }

                }
            };
            d0 d00 = legacyTextFieldState0.getLayoutResult();
            N n0 = new N(this.c, this.g, d00, v0);
            textFieldKeyInput$process$20.invoke(n0);
            if(!h0.equals-impl0(n0.getSelection-d9O1mEE(), this.c.getSelection-d9O1mEE()) || !A.areEqual(n0.getAnnotatedString(), this.c.getAnnotatedString())) {
                l0.invoke(n0.getValue());
            }
            p0 p00 = this.h;
            if(p00 != null) {
                p00.forceNextSnapshot();
            }
            return ref$BooleanRef0.element;
        }
        return false;
    }
}

