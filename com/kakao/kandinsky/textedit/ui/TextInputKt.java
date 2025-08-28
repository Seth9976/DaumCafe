package com.kakao.kandinsky.textedit.ui;

import O.c;
import O.l;
import O.r;
import T.g;
import U7.a;
import U7.p;
import U7.q;
import android.view.KeyEvent;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.B;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.z;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.m;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.input.key.b;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.i0;
import androidx.compose.ui.text.input.Y;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import com.kakao.kandinsky.designsystem.util.RectExtensionKt;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.A0;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;

@Metadata(d1 = {"\u0000\\\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001A\u0094\u0001\u0010\u0017\u001A\u00020\u000B2\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\t\u001A\u00020\b2\u0012\u0010\f\u001A\u000E\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000B0\n2\u0012\u0010\r\u001A\u000E\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000B0\n2\f\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u000B0\u000E2\u0006\u0010\u0011\u001A\u00020\u00102\u0006\u0010\u0013\u001A\u00020\u00122\u0012\u0010\u0014\u001A\u000E\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000B0\nH\u0001ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001A*\u0010\u001E\u001A\u00020\u000B2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0019\u001A\u00020\u00182\u0006\u0010\u001B\u001A\u00020\u001AH\u0003ø\u0001\u0000¢\u0006\u0004\b\u001C\u0010\u001D\u001A\u0013\u0010 \u001A\u00020\u0018*\u00020\u001FH\u0002¢\u0006\u0004\b \u0010!\u0082\u0002\u0007\n\u0005\b¡\u001E0\u0001¨\u0006%²\u0006\f\u0010\"\u001A\u00020\b8\nX\u008A\u0084\u0002²\u0006\u000E\u0010$\u001A\u00020#8\n@\nX\u008A\u008E\u0002²\u0006\u000E\u0010\u0019\u001A\u00020\u00188\n@\nX\u008A\u008E\u0002"}, d2 = {"", "text", "Landroidx/compose/ui/text/k0;", "style", "Landroidx/compose/ui/graphics/b0;", "backgroundColor", "LO/r;", "padding", "", "singleLine", "Lkotlin/Function1;", "Lkotlin/L;", "onTextChange", "onSizeChange", "Lkotlin/Function0;", "onBackKeyEvent", "Landroidx/compose/ui/focus/FocusRequester;", "focusRequester", "Landroidx/compose/ui/focus/m;", "focusManager", "onKeyboardVisibleChanged", "TextInput-ca1Bfew", "(Ljava/lang/String;Landroidx/compose/ui/text/k0;JJZLU7/l;LU7/l;LU7/a;Landroidx/compose/ui/focus/FocusRequester;Landroidx/compose/ui/focus/m;LU7/l;Landroidx/compose/runtime/o;II)V", "TextInput", "LO/l;", "textBounds", "Lg0/j;", "inputPadding", "DrawBackground-cq6XJ1M", "(JLO/l;FLandroidx/compose/runtime/o;I)V", "DrawBackground", "Landroidx/compose/ui/text/a0;", "getTextBounds", "(Landroidx/compose/ui/text/a0;)LO/l;", "isFocused", "Landroidx/compose/ui/text/input/Y;", "textFieldValue", "textedit_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class TextInputKt {
    private static final void DrawBackground-cq6XJ1M(long v, l l0, float f, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(0xDE3F0C6B);
        int v2 = (v1 & 14) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v1 : v1;
        if((v1 & 0x70) == 0) {
            v2 |= (((s)o1).changed(l0) ? 0x20 : 16);
        }
        if((v1 & 0x380) == 0) {
            v2 |= (((s)o1).changed(f) ? 0x100 : 0x80);
        }
        if((v2 & 731) != 0x92 || !((s)o1).getSkipping()) {
            int v3 = 1;
            w w0 = SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null);
            ((s)o1).startReplaceGroup(0x152CECD1);
            if((v2 & 14) != 4) {
                v3 = 0;
            }
            Object object0 = ((s)o1).rememberedValue();
            if((((v2 & 0x70) == 0x20 ? 1 : 0) | ((v2 & 0x380) == 0x100 ? 1 : 0) | v3) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new U7.l(f, l0, v) {
                    final long $backgroundColor;
                    final float $inputPadding;
                    final l $textBounds;

                    {
                        this.$inputPadding = f;
                        this.$textBounds = l0;
                        this.$backgroundColor = v;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((DrawScope)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(DrawScope drawScope0) {
                        A.checkNotNullParameter(drawScope0, "$this$Canvas");
                        float f = drawScope0.toPx-0680j_4(this.$inputPadding);
                        float f1 = r.getWidth-impl(drawScope0.getSize-NH-jbRc());
                        l l0 = this.$textBounds.intersect(-f, this.$textBounds.getTop(), f1 + f, this.$textBounds.getHeight());
                        float f2 = r.getMinDimension-impl(l0.getSize-NH-jbRc());
                        long v = l0.getSize-NH-jbRc();
                        DrawScope.drawRoundRect-u-Aw5IA$default(drawScope0, this.$backgroundColor, l0.getTopLeft-F1C5BW0(), v, c.CornerRadius$default(f2 * 8.0f / 100.0f, 0.0f, 2, null), null, 0.0f, null, 0, 0xF0, null);
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            ((s)o1).endReplaceGroup();
            CanvasKt.Canvas(w0, ((U7.l)object0), ((s)o1), 6);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v, l0, f, v1) {
                final int $$changed;
                final long $backgroundColor;
                final float $inputPadding;
                final l $textBounds;

                {
                    this.$backgroundColor = v;
                    this.$textBounds = l0;
                    this.$inputPadding = f;
                    this.$$changed = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    TextInputKt.access$DrawBackground-cq6XJ1M(this.$backgroundColor, this.$textBounds, this.$inputPadding, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void TextInput-ca1Bfew(String s, k0 k00, long v, long v1, boolean z, U7.l l0, U7.l l1, a a0, FocusRequester focusRequester0, m m0, U7.l l2, o o0, int v2, int v3) {
        A.checkNotNullParameter(s, "text");
        A.checkNotNullParameter(k00, "style");
        A.checkNotNullParameter(l0, "onTextChange");
        A.checkNotNullParameter(l1, "onSizeChange");
        A.checkNotNullParameter(a0, "onBackKeyEvent");
        A.checkNotNullParameter(focusRequester0, "focusRequester");
        A.checkNotNullParameter(m0, "focusManager");
        A.checkNotNullParameter(l2, "onKeyboardVisibleChanged");
        s s1 = (s)((s)o0).startRestartGroup(763969850);
        s1.startReplaceGroup(0x5D2F0429);
        Object object0 = s1.rememberedValue();
        n n0 = o.Companion;
        if(object0 == n0.getEmpty()) {
            object0 = androidx.compose.foundation.interaction.n.MutableInteractionSource();
            s1.updateRememberedValue(object0);
        }
        s1.endReplaceGroup();
        a2 a20 = FocusInteractionKt.collectIsFocusedAsState(((androidx.compose.foundation.interaction.o)object0), s1, 6);
        s1.startReplaceGroup(0x5D2F04C0);
        boolean z1 = s1.changed(a20);
        boolean z2 = false;
        boolean z3 = (v3 & 14 ^ 6) > 4 && s1.changed(l2) || (v3 & 6) == 4;
        Object object1 = s1.rememberedValue();
        if((z3 | z1) != 0 || object1 == n0.getEmpty()) {
            object1 = new p(a20, l2, null) {
                final a2 $isFocused$delegate;
                final U7.l $onKeyboardVisibleChanged;
                int label;

                {
                    this.$isFocused$delegate = a20;
                    this.$onKeyboardVisibleChanged = l0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new com.kakao.kandinsky.textedit.ui.TextInputKt.TextInput.1.1(this.$isFocused$delegate, this.$onKeyboardVisibleChanged, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((com.kakao.kandinsky.textedit.ui.TextInputKt.TextInput.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            kotlin.r.throwOnFailure(object0);
                            h h0 = j.distinctUntilChanged(j.drop(N1.snapshotFlow(new a() {
                                final a2 $isFocused$delegate;

                                {
                                    this.$isFocused$delegate = a20;
                                    super(0);
                                }

                                public final Boolean invoke() {
                                    return Boolean.valueOf(TextInputKt.access$TextInput_ca1Bfew$lambda$1(this.$isFocused$delegate));
                                }

                                @Override  // U7.a
                                public Object invoke() {
                                    return this.invoke();
                                }
                            }), 1));
                            com.kakao.kandinsky.textedit.ui.TextInputKt.TextInput.1.1.2 textInputKt$TextInput$1$1$20 = new i() {
                                final U7.l $onKeyboardVisibleChanged;

                                {
                                    this.$onKeyboardVisibleChanged = l0;
                                    super();
                                }

                                @Override  // kotlinx.coroutines.flow.i
                                public Object emit(Object object0, d d0) {
                                    return this.emit(((Boolean)object0).booleanValue(), d0);
                                }

                                public final Object emit(boolean z, d d0) {
                                    this.$onKeyboardVisibleChanged.invoke(O7.a.boxBoolean(z));
                                    return L.INSTANCE;
                                }
                            };
                            this.label = 1;
                            return h0.collect(textInputKt$TextInput$1$1$20, this) == object1 ? object1 : L.INSTANCE;
                        }
                        case 1: {
                            kotlin.r.throwOnFailure(object0);
                            return L.INSTANCE;
                        }
                        default: {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                    }
                }
            };
            s1.updateRememberedValue(object1);
        }
        s1.endReplaceGroup();
        EffectsKt.LaunchedEffect(((androidx.compose.foundation.interaction.o)object0), ((p)object1), s1, 70);
        s1.startReplaceGroup(0x5D2F0591);
        Object object2 = s1.rememberedValue();
        if(object2 == n0.getEmpty()) {
            object2 = S1.mutableStateOf$default(new Y(null, 0L, null, 7, null), null, 2, null);
            s1.updateRememberedValue(object2);
        }
        s1.endReplaceGroup();
        s1.startReplaceGroup(0x5D2F05DF);
        boolean z4 = (v2 & 14 ^ 6) > 4 && s1.changed(s) || (v2 & 6) == 4;
        Object object3 = s1.rememberedValue();
        if(z4 || object3 == n0.getEmpty()) {
            object3 = new p(s, ((D0)object2), null) {
                final String $text;
                final D0 $textFieldValue$delegate;
                int label;

                {
                    this.$text = s;
                    this.$textFieldValue$delegate = d00;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new com.kakao.kandinsky.textedit.ui.TextInputKt.TextInput.2.1(this.$text, this.$textFieldValue$delegate, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((com.kakao.kandinsky.textedit.ui.TextInputKt.TextInput.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    if(this.label != 0) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                    kotlin.r.throwOnFailure(object0);
                    if(!A.areEqual(TextInputKt.access$TextInput_ca1Bfew$lambda$4(this.$textFieldValue$delegate).getText(), this.$text)) {
                        Y y0 = TextInputKt.access$TextInput_ca1Bfew$lambda$4(this.$textFieldValue$delegate);
                        long v = i0.TextRange(this.$text.length());
                        Y y1 = Y.copy-3r_uNRQ$default(y0, this.$text, v, null, 4, null);
                        TextInputKt.access$TextInput_ca1Bfew$lambda$5(this.$textFieldValue$delegate, y1);
                    }
                    return L.INSTANCE;
                }
            };
            s1.updateRememberedValue(object3);
        }
        s1.endReplaceGroup();
        EffectsKt.LaunchedEffect(s, ((p)object3), s1, v2 & 14 | 0x40);
        s1.startReplaceGroup(0x5D2F06C2);
        Object object4 = s1.rememberedValue();
        if(object4 == n0.getEmpty()) {
            object4 = S1.mutableStateOf$default(l.Companion.getZero(), null, 2, null);
            s1.updateRememberedValue(object4);
        }
        s1.endReplaceGroup();
        Y y0 = TextInputKt.TextInput_ca1Bfew$lambda$4(((D0)object2));
        w w0 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(androidx.compose.ui.focus.A.focusRequester(w.Companion, focusRequester0), 0.0f, 1, null), 20.0f, 0.0f, 2, null);
        s1.startReplaceGroup(0x5D2F0864);
        boolean z5 = (0x1C00000 & v2 ^ 0xC00000) > 0x800000 && s1.changed(a0) || (v2 & 0xC00000) == 0x800000;
        Object object5 = s1.rememberedValue();
        if(z5 || object5 == n0.getEmpty()) {
            object5 = new U7.l(a0) {
                final a $onBackKeyEvent;

                {
                    this.$onBackKeyEvent = a0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke-ZmokQxo(((T.d)object0).unbox-impl());
                }

                public final Boolean invoke-ZmokQxo(KeyEvent keyEvent0) {
                    A.checkNotNullParameter(keyEvent0, "it");
                    if(T.c.equals-impl0(g.getKey-ZmokQxo(keyEvent0), T.c.Companion.getBack-EK5gGoQ())) {
                        this.$onBackKeyEvent.invoke();
                        return true;
                    }
                    return false;
                }
            };
            s1.updateRememberedValue(object5);
        }
        s1.endReplaceGroup();
        w w1 = b.onInterceptKeyBeforeSoftKeyboard(w0, ((U7.l)object5));
        B b0 = new B(new U7.l(m0) {
            final m $focusManager;

            {
                this.$focusManager = m0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((z)object0));
                return L.INSTANCE;
            }

            public final void invoke(z z0) {
                A.checkNotNullParameter(z0, "$this$$receiver");
                m.clearFocus$default(this.$focusManager, false, 1, null);
            }
        }, null, null, null, null, null, 62, null);
        x1 x10 = new x1(k00.getColor-0d7_KjU(), null);
        s1.startReplaceGroup(0x5D2F0753);
        boolean z6 = (0x70000 & v2 ^ 0x30000) > 0x20000 && s1.changed(l0) || (v2 & 0x30000) == 0x20000;
        Object object6 = s1.rememberedValue();
        if(z6 || object6 == n0.getEmpty()) {
            object6 = new U7.l(l0, ((D0)object2)) {
                final U7.l $onTextChange;
                final D0 $textFieldValue$delegate;

                {
                    this.$onTextChange = l0;
                    this.$textFieldValue$delegate = d00;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Y)object0));
                    return L.INSTANCE;
                }

                public final void invoke(Y y0) {
                    A.checkNotNullParameter(y0, "it");
                    TextInputKt.access$TextInput_ca1Bfew$lambda$5(this.$textFieldValue$delegate, y0);
                    String s = y0.getText();
                    this.$onTextChange.invoke(s);
                }
            };
            s1.updateRememberedValue(object6);
        }
        s1.endReplaceGroup();
        s1.startReplaceGroup(0x5D2F0A26);
        if((0x380000 & v2 ^ 0x180000) > 0x100000 && s1.changed(l1) || (0x180000 & v2) == 0x100000) {
            z2 = true;
        }
        Object object7 = s1.rememberedValue();
        if(z2 || object7 == n0.getEmpty()) {
            object7 = new U7.l(l1, ((D0)object4)) {
                final U7.l $onSizeChange;
                final D0 $textBounds$delegate;

                {
                    this.$onSizeChange = l0;
                    this.$textBounds$delegate = d00;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((a0)object0));
                    return L.INSTANCE;
                }

                public final void invoke(a0 a00) {
                    A.checkNotNullParameter(a00, "it");
                    l l0 = TextInputKt.access$getTextBounds(a00);
                    TextInputKt.access$TextInput_ca1Bfew$lambda$9(this.$textBounds$delegate, l0);
                    r r0 = r.box-impl(TextInputKt.access$TextInput_ca1Bfew$lambda$8(this.$textBounds$delegate).getSize-NH-jbRc());
                    this.$onSizeChange.invoke(r0);
                }
            };
            s1.updateRememberedValue(object7);
        }
        s1.endReplaceGroup();
        BasicTextFieldKt.BasicTextField(y0, ((U7.l)object6), w1, false, false, k00, null, b0, z, 0, 0, null, ((U7.l)object7), ((androidx.compose.foundation.interaction.o)object0), x10, androidx.compose.runtime.internal.b.rememberComposableLambda(-372629008, true, new q(v, v1, 20.0f, ((D0)object4)) {
            final long $backgroundColor;
            final float $inputPadding;
            final long $padding;
            final D0 $textBounds$delegate;

            {
                this.$backgroundColor = v;
                this.$padding = v1;
                this.$inputPadding = f;
                this.$textBounds$delegate = d00;
                super(3);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.invoke(((p)object0), ((o)object1), ((Number)object2).intValue());
                return L.INSTANCE;
            }

            public final void invoke(p p0, o o0, int v) {
                A.checkNotNullParameter(p0, "innerTextField");
                if((v & 14) == 0) {
                    v |= (((s)o0).changedInstance(p0) ? 4 : 2);
                }
                if((v & 91) == 18 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                l l0 = TextInputKt.access$TextInput_ca1Bfew$lambda$8(this.$textBounds$delegate);
                float f = r.getHeight-impl(this.$padding);
                l l1 = RectExtensionKt.inflate(l0, r.getWidth-impl(this.$padding), f);
                TextInputKt.access$DrawBackground-cq6XJ1M(this.$backgroundColor, l1, this.$inputPadding, o0, 0x180);
                boolean z = !com.google.common.base.z.A(p0, o0, v & 14);
            }
        }, s1, 54), s1, v2 << 12 & 0xE070000, 0x30C00, 0xE58);
        u1 u10 = s1.endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s, k00, v, v1, z, l0, l1, a0, focusRequester0, m0, l2, v2, v3) {
                final int $$changed;
                final int $$changed1;
                final long $backgroundColor;
                final m $focusManager;
                final FocusRequester $focusRequester;
                final a $onBackKeyEvent;
                final U7.l $onKeyboardVisibleChanged;
                final U7.l $onSizeChange;
                final U7.l $onTextChange;
                final long $padding;
                final boolean $singleLine;
                final k0 $style;
                final String $text;

                {
                    this.$text = s;
                    this.$style = k00;
                    this.$backgroundColor = v;
                    this.$padding = v1;
                    this.$singleLine = z;
                    this.$onTextChange = l0;
                    this.$onSizeChange = l1;
                    this.$onBackKeyEvent = a0;
                    this.$focusRequester = focusRequester0;
                    this.$focusManager = m0;
                    this.$onKeyboardVisibleChanged = l2;
                    this.$$changed = v2;
                    this.$$changed1 = v3;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    TextInputKt.TextInput-ca1Bfew(this.$text, this.$style, this.$backgroundColor, this.$padding, this.$singleLine, this.$onTextChange, this.$onSizeChange, this.$onBackKeyEvent, this.$focusRequester, this.$focusManager, this.$onKeyboardVisibleChanged, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1));
                }
            });
        }
    }

    private static final boolean TextInput_ca1Bfew$lambda$1(a2 a20) {
        return ((Boolean)a20.getValue()).booleanValue();
    }

    private static final Y TextInput_ca1Bfew$lambda$4(D0 d00) {
        return (Y)d00.getValue();
    }

    private static final void TextInput_ca1Bfew$lambda$5(D0 d00, Y y0) {
        d00.setValue(y0);
    }

    private static final l TextInput_ca1Bfew$lambda$8(D0 d00) {
        return (l)d00.getValue();
    }

    private static final void TextInput_ca1Bfew$lambda$9(D0 d00, l l0) {
        d00.setValue(l0);
    }

    public static final void access$DrawBackground-cq6XJ1M(long v, l l0, float f, o o0, int v1) {
        TextInputKt.DrawBackground-cq6XJ1M(v, l0, f, o0, v1);
    }

    public static final boolean access$TextInput_ca1Bfew$lambda$1(a2 a20) {
        return TextInputKt.TextInput_ca1Bfew$lambda$1(a20);
    }

    public static final Y access$TextInput_ca1Bfew$lambda$4(D0 d00) {
        return TextInputKt.TextInput_ca1Bfew$lambda$4(d00);
    }

    public static final void access$TextInput_ca1Bfew$lambda$5(D0 d00, Y y0) {
        TextInputKt.TextInput_ca1Bfew$lambda$5(d00, y0);
    }

    public static final l access$TextInput_ca1Bfew$lambda$8(D0 d00) {
        return TextInputKt.TextInput_ca1Bfew$lambda$8(d00);
    }

    public static final void access$TextInput_ca1Bfew$lambda$9(D0 d00, l l0) {
        TextInputKt.TextInput_ca1Bfew$lambda$9(d00, l0);
    }

    public static final l access$getTextBounds(a0 a00) {
        return TextInputKt.getTextBounds(a00);
    }

    private static final l getTextBounds(a0 a00) {
        Iterator iterator0 = Z7.B.until(0, a00.getLineCount()).iterator();
        if(!iterator0.hasNext()) {
            throw new NoSuchElementException();
        }
        float f;
        for(f = a00.getLineLeft(((A0)iterator0).nextInt()); iterator0.hasNext(); f = Math.min(f, a00.getLineLeft(((A0)iterator0).nextInt()))) {
        }
        Iterator iterator1 = Z7.B.until(0, a00.getLineCount()).iterator();
        if(!iterator1.hasNext()) {
            throw new NoSuchElementException();
        }
        float f1;
        for(f1 = a00.getLineRight(((A0)iterator1).nextInt()); iterator1.hasNext(); f1 = Math.max(f1, a00.getLineRight(((A0)iterator1).nextInt()))) {
        }
        return new l(f, a00.getLineTop(0), f1, a00.getLineBottom(a00.getLineCount() - 1));
    }
}

