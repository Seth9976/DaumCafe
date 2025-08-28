package androidx.compose.foundation.text.selection;

import U7.a;
import U7.l;
import androidx.compose.foundation.Z;
import androidx.compose.foundation.contextmenu.ContextMenuScope;
import androidx.compose.foundation.contextmenu.i;
import androidx.compose.foundation.contextmenu.j;
import androidx.compose.foundation.p0;
import androidx.compose.foundation.text.TextContextMenuItems;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.input.pointer.m;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.q;
import androidx.compose.ui.platform.x0;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.input.P;
import androidx.compose.ui.text.input.k0;
import androidx.compose.ui.w;
import g0.A;
import g0.B;
import g0.e;
import kotlin.L;

public abstract class TextFieldSelectionManager_androidKt {
    public static final l contextMenuBuilder(TextFieldSelectionManager textFieldSelectionManager0, i i0) {
        return new l(textFieldSelectionManager0, i0) {
            final i $contextMenuState;
            final TextFieldSelectionManager $this_contextMenuBuilder;

            {
                this.$this_contextMenuBuilder = textFieldSelectionManager0;
                this.$contextMenuState = i0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((ContextMenuScope)object0));
                return L.INSTANCE;
            }

            public final void invoke(ContextMenuScope contextMenuScope0) {
                boolean z2;
                k0 k00 = this.$this_contextMenuBuilder.getVisualTransformation$foundation_release();
                boolean z = h0.getCollapsed-impl(this.$this_contextMenuBuilder.getValue$foundation_release().getSelection-d9O1mEE());
                boolean z1 = !z && this.$this_contextMenuBuilder.getEditable() && !(k00 instanceof P);
                ContextMenuScope.item$default(contextMenuScope0, new androidx.compose.foundation.text.ContextMenu_androidKt.TextItem.1(TextContextMenuItems.Cut), null, z1, null, new a(this.$this_contextMenuBuilder) {
                    final i $state;
                    final TextFieldSelectionManager $this_contextMenuBuilder$inlined;

                    {
                        this.$state = i0;
                        this.$this_contextMenuBuilder$inlined = textFieldSelectionManager0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        this.$this_contextMenuBuilder$inlined.cut$foundation_release();
                        j.close(this.$state);
                    }
                }, 10, null);
                ContextMenuScope.item$default(contextMenuScope0, new androidx.compose.foundation.text.ContextMenu_androidKt.TextItem.1(TextContextMenuItems.Copy), null, !z && !(k00 instanceof P), null, new a(this.$this_contextMenuBuilder) {
                    final i $state;
                    final TextFieldSelectionManager $this_contextMenuBuilder$inlined;

                    {
                        this.$state = i0;
                        this.$this_contextMenuBuilder$inlined = textFieldSelectionManager0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        this.$this_contextMenuBuilder$inlined.copy$foundation_release(false);
                        j.close(this.$state);
                    }
                }, 10, null);
                i i0 = this.$contextMenuState;
                TextContextMenuItems textContextMenuItems0 = TextContextMenuItems.Paste;
                if(this.$this_contextMenuBuilder.getEditable()) {
                    x0 x00 = this.$this_contextMenuBuilder.getClipboardManager$foundation_release();
                    z2 = x00 == null || !((q)x00).hasText() ? false : true;
                }
                else {
                    z2 = false;
                }
                ContextMenuScope.item$default(contextMenuScope0, new androidx.compose.foundation.text.ContextMenu_androidKt.TextItem.1(textContextMenuItems0), null, z2, null, new a(this.$this_contextMenuBuilder) {
                    final i $state;
                    final TextFieldSelectionManager $this_contextMenuBuilder$inlined;

                    {
                        this.$state = i0;
                        this.$this_contextMenuBuilder$inlined = textFieldSelectionManager0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        this.$this_contextMenuBuilder$inlined.paste$foundation_release();
                        j.close(this.$state);
                    }
                }, 10, null);
                boolean z3 = h0.getLength-impl(this.$this_contextMenuBuilder.getValue$foundation_release().getSelection-d9O1mEE()) != this.$this_contextMenuBuilder.getValue$foundation_release().getText().length();
                ContextMenuScope.item$default(contextMenuScope0, new androidx.compose.foundation.text.ContextMenu_androidKt.TextItem.1(TextContextMenuItems.SelectAll), null, z3, null, new a(this.$this_contextMenuBuilder) {
                    final i $state;
                    final TextFieldSelectionManager $this_contextMenuBuilder$inlined;

                    {
                        this.$state = i0;
                        this.$this_contextMenuBuilder$inlined = textFieldSelectionManager0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        this.$this_contextMenuBuilder$inlined.selectAll$foundation_release();
                        j.close(this.$state);
                    }
                }, 10, null);
            }
        };
    }

    public static final boolean isShiftPressed(m m0) [...] // Inlined contents

    public static final w textFieldMagnifier(w w0, TextFieldSelectionManager textFieldSelectionManager0) {
        return Z.isPlatformMagnifierSupported$default(0, 1, null) ? n.composed$default(w0, null, new U7.q(textFieldSelectionManager0) {
            final TextFieldSelectionManager $manager;

            {
                this.$manager = textFieldSelectionManager0;
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(1980580247);
                e e0 = (e)((s)o0).consume(CompositionLocalsKt.getLocalDensity());
                Object object0 = ((s)o0).rememberedValue();
                androidx.compose.runtime.n n0 = o.Companion;
                if(object0 == n0.getEmpty()) {
                    object0 = S1.mutableStateOf$default(A.box-impl(A.Companion.getZero-YbymL2g()), null, 2, null);
                    ((s)o0).updateRememberedValue(object0);
                }
                boolean z = ((s)o0).changedInstance(this.$manager);
                TextFieldSelectionManager textFieldSelectionManager0 = this.$manager;
                Object object1 = ((s)o0).rememberedValue();
                if(z || object1 == n0.getEmpty()) {
                    object1 = new a(((D0)object0)) {
                        final D0 $magnifierSize$delegate;
                        final TextFieldSelectionManager $manager;

                        {
                            this.$manager = textFieldSelectionManager0;
                            this.$magnifierSize$delegate = d00;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            return O.i.box-impl(this.invoke-F1C5BW0());
                        }

                        public final long invoke-F1C5BW0() {
                            long v = androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt.textFieldMagnifier.1.invoke$lambda$1(this.$magnifierSize$delegate);
                            return TextFieldSelectionManagerKt.calculateSelectionMagnifierCenterAndroid-O0kMr_c(this.$manager, v);
                        }
                    };
                    ((s)o0).updateRememberedValue(object1);
                }
                boolean z1 = ((s)o0).changed(e0);
                Object object2 = ((s)o0).rememberedValue();
                if(z1 || object2 == n0.getEmpty()) {
                    object2 = new l(((D0)object0)) {
                        final e $density;
                        final D0 $magnifierSize$delegate;

                        {
                            this.$density = e0;
                            this.$magnifierSize$delegate = d00;
                            super(1);
                        }

                        public final w invoke(a a0) {
                            androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt.textFieldMagnifier.1.2.1.1 textFieldSelectionManager_androidKt$textFieldMagnifier$1$2$1$10 = new l() {
                                final a $center;

                                {
                                    this.$center = a0;
                                    super(1);
                                }

                                @Override  // U7.l
                                public Object invoke(Object object0) {
                                    return O.i.box-impl(this.invoke-tuRUvjQ(((e)object0)));
                                }

                                public final long invoke-tuRUvjQ(e e0) {
                                    return ((O.i)this.$center.invoke()).unbox-impl();
                                }
                            };
                            androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt.textFieldMagnifier.1.2.1.2 textFieldSelectionManager_androidKt$textFieldMagnifier$1$2$1$20 = new l(this.$magnifierSize$delegate) {
                                final e $density;
                                final D0 $magnifierSize$delegate;

                                {
                                    this.$density = e0;
                                    this.$magnifierSize$delegate = d00;
                                    super(1);
                                }

                                @Override  // U7.l
                                public Object invoke(Object object0) {
                                    this.invoke-EaSLcWc(((g0.q)object0).unbox-impl());
                                    return L.INSTANCE;
                                }

                                public final void invoke-EaSLcWc(long v) {
                                    long v1 = B.IntSize(this.$density.roundToPx-0680j_4(g0.q.getWidth-D9Ej5fM(v)), this.$density.roundToPx-0680j_4(g0.q.getHeight-D9Ej5fM(v)));
                                    androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt.textFieldMagnifier.1.invoke$lambda$2(this.$magnifierSize$delegate, v1);
                                }
                            };
                            p0 p00 = p0.Companion.getForCurrentPlatform();
                            return Z.magnifier-jPUL71Q$default(w.Companion, textFieldSelectionManager_androidKt$textFieldMagnifier$1$2$1$10, null, textFieldSelectionManager_androidKt$textFieldMagnifier$1$2$1$20, 0.0f, true, 0L, 0.0f, 0.0f, false, p00, 490, null);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            return this.invoke(((a)object0));
                        }
                    };
                    ((s)o0).updateRememberedValue(object2);
                }
                w w1 = SelectionMagnifierKt.animatedSelectionMagnifier(w0, ((a)object1), ((l)object2));
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }

            private static final long invoke$lambda$1(D0 d00) {
                return ((A)d00.getValue()).unbox-impl();
            }

            private static final void invoke$lambda$2(D0 d00, long v) {
                d00.setValue(A.box-impl(v));
            }
        }, 1, null) : w0;
    }
}

