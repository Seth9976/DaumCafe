package androidx.compose.foundation.text.input.internal;

import T.h;
import U7.a;
import U7.p;
import U7.q;
import android.view.KeyEvent;
import androidx.compose.foundation.content.internal.b;
import androidx.compose.foundation.content.internal.e;
import androidx.compose.foundation.interaction.i;
import androidx.compose.foundation.interaction.j;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.text.D;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.handwriting.StylusHandwritingNode;
import androidx.compose.foundation.text.input.d;
import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.foundation.text.input.internal.selection.TextToolbarState;
import androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.foundation.text.input.u;
import androidx.compose.ui.focus.B;
import androidx.compose.ui.focus.FocusRequesterModifierNodeKt;
import androidx.compose.ui.focus.f;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.Q;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.input.pointer.T;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.modifier.c;
import androidx.compose.ui.modifier.g;
import androidx.compose.ui.node.F;
import androidx.compose.ui.node.N0;
import androidx.compose.ui.node.O0;
import androidx.compose.ui.node.c1;
import androidx.compose.ui.node.f1;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.node.m;
import androidx.compose.ui.node.t;
import androidx.compose.ui.platform.A0;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.R1;
import androidx.compose.ui.platform.T1;
import androidx.compose.ui.platform.a1;
import androidx.compose.ui.platform.r1;
import androidx.compose.ui.platform.v0;
import androidx.compose.ui.platform.w0;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.w;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.i0;
import androidx.compose.ui.text.input.C;
import androidx.compose.ui.text.input.s;
import java.util.List;
import java.util.Set;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.O;
import kotlinx.coroutines.flow.Y;
import kotlinx.coroutines.l;

public final class TextFieldDecoratorModifierNode extends m implements h, B, f, g, F, N0, c1, f1, androidx.compose.ui.node.h, t, a1 {
    public static final int $stable = 8;
    public final StylusHandwritingNode A;
    public i B;
    public D C;
    public boolean D;
    public R1 E;
    public kotlinx.coroutines.N0 F;
    public final TextFieldKeyEventHandler G;
    public final p0 H;
    public kotlinx.coroutines.N0 I;
    public final a J;
    public TransformedTextFieldState q;
    public TextLayoutState r;
    public TextFieldSelectionState s;
    public d t;
    public boolean u;
    public boolean v;
    public boolean w;
    public o x;
    public O y;
    public final T z;

    public TextFieldDecoratorModifierNode(TransformedTextFieldState transformedTextFieldState0, TextLayoutState textLayoutState0, TextFieldSelectionState textFieldSelectionState0, d d0, boolean z, boolean z1, D d1, androidx.compose.foundation.text.input.g g0, boolean z2, o o0) {
        super();
        this.q = transformedTextFieldState0;
        this.r = textLayoutState0;
        this.s = textFieldSelectionState0;
        this.t = d0;
        this.u = z;
        this.v = z1;
        this.w = z2;
        this.x = o0;
        D d2 = null;
        this.z = (T)this.b(Q.SuspendingPointerInputModifierNode(new p(null) {
            private Object L$0;
            int label;

            {
                TextFieldDecoratorModifierNode.this = textFieldDecoratorModifierNode0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode.pointerInputNode.1(TextFieldDecoratorModifierNode.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(H h0, kotlin.coroutines.d d0) {
                return ((androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode.pointerInputNode.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((H)object0), ((kotlin.coroutines.d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode.pointerInputNode.1.1 textFieldDecoratorModifierNode$pointerInputNode$1$10 = new p(((H)this.L$0), null) {
                            final H $$this$SuspendingPointerInputModifierNode;
                            private Object L$0;
                            int label;

                            {
                                TextFieldDecoratorModifierNode.this = textFieldDecoratorModifierNode0;
                                this.$$this$SuspendingPointerInputModifierNode = h0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                kotlin.coroutines.d d1 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode.pointerInputNode.1.1(TextFieldDecoratorModifierNode.this, this.$$this$SuspendingPointerInputModifierNode, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                                return ((androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode.pointerInputNode.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                r.throwOnFailure(object0);
                                V v0 = (V)this.L$0;
                                TextFieldSelectionState textFieldSelectionState0 = TextFieldDecoratorModifierNode.this.getTextFieldSelectionState();
                                androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode.pointerInputNode.1.1.1.requestFocus.1 textFieldDecoratorModifierNode$pointerInputNode$1$1$1$requestFocus$10 = new a(TextFieldDecoratorModifierNode.this) {
                                    final TextFieldSelectionState $this_with;

                                    {
                                        this.$this_with = textFieldSelectionState0;
                                        TextFieldDecoratorModifierNode.this = textFieldDecoratorModifierNode0;
                                        super(0);
                                    }

                                    @Override  // U7.a
                                    public Object invoke() {
                                        this.invoke();
                                        return L.INSTANCE;
                                    }

                                    public final void invoke() {
                                        if(!this.$this_with.isFocused()) {
                                            FocusRequesterModifierNodeKt.requestFocus(TextFieldDecoratorModifierNode.this);
                                        }
                                    }
                                };
                                androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode.pointerInputNode.1.1.1.1 textFieldDecoratorModifierNode$pointerInputNode$1$1$1$10 = new p(this.$$this$SuspendingPointerInputModifierNode, null) {
                                    final H $$this$SuspendingPointerInputModifierNode;
                                    final TextFieldSelectionState $this_with;
                                    int label;

                                    {
                                        this.$this_with = textFieldSelectionState0;
                                        this.$$this$SuspendingPointerInputModifierNode = h0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                        return new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode.pointerInputNode.1.1.1.1(this.$this_with, this.$$this$SuspendingPointerInputModifierNode, d0);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                                    }

                                    public final Object invoke(V v0, kotlin.coroutines.d d0) {
                                        return ((androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode.pointerInputNode.1.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                        switch(this.label) {
                                            case 0: {
                                                r.throwOnFailure(object0);
                                                this.label = 1;
                                                return this.$this_with.detectTouchMode(this.$$this$SuspendingPointerInputModifierNode, this) == object1 ? object1 : L.INSTANCE;
                                            }
                                            case 1: {
                                                r.throwOnFailure(object0);
                                                return L.INSTANCE;
                                            }
                                            default: {
                                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                            }
                                        }
                                    }
                                };
                                l.launch$default(v0, null, CoroutineStart.UNDISPATCHED, textFieldDecoratorModifierNode$pointerInputNode$1$1$1$10, 1, null);
                                androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode.pointerInputNode.1.1.1.2 textFieldDecoratorModifierNode$pointerInputNode$1$1$1$20 = new p(textFieldSelectionState0, this.$$this$SuspendingPointerInputModifierNode, textFieldDecoratorModifierNode$pointerInputNode$1$1$1$requestFocus$10, null) {
                                    final H $$this$SuspendingPointerInputModifierNode;
                                    final a $requestFocus;
                                    final TextFieldSelectionState $this_with;
                                    int label;

                                    {
                                        TextFieldDecoratorModifierNode.this = textFieldDecoratorModifierNode0;
                                        this.$this_with = textFieldSelectionState0;
                                        this.$$this$SuspendingPointerInputModifierNode = h0;
                                        this.$requestFocus = a0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                        return new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode.pointerInputNode.1.1.1.2(TextFieldDecoratorModifierNode.this, this.$this_with, this.$$this$SuspendingPointerInputModifierNode, this.$requestFocus, d0);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                                    }

                                    public final Object invoke(V v0, kotlin.coroutines.d d0) {
                                        return ((androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode.pointerInputNode.1.1.1.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                        switch(this.label) {
                                            case 0: {
                                                r.throwOnFailure(object0);
                                                androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode.pointerInputNode.1.1.1.2.1 textFieldDecoratorModifierNode$pointerInputNode$1$1$1$2$10 = new a() {
                                                    {
                                                        TextFieldDecoratorModifierNode.this = textFieldDecoratorModifierNode0;
                                                        super(0);
                                                    }

                                                    @Override  // U7.a
                                                    public Object invoke() {
                                                        this.invoke();
                                                        return L.INSTANCE;
                                                    }

                                                    public final void invoke() {
                                                        if(TextFieldDecoratorModifierNode.access$getInputSessionJob$p(TextFieldDecoratorModifierNode.this) != null) {
                                                            ((A0)TextFieldDecoratorModifierNode.access$requireKeyboardController(TextFieldDecoratorModifierNode.this)).show();
                                                            return;
                                                        }
                                                        TextFieldDecoratorModifierNode.access$startInputSession(TextFieldDecoratorModifierNode.this, true);
                                                    }
                                                };
                                                this.label = 1;
                                                return this.$this_with.detectTextFieldTapGestures(this.$$this$SuspendingPointerInputModifierNode, TextFieldDecoratorModifierNode.this.getInteractionSource(), this.$requestFocus, textFieldDecoratorModifierNode$pointerInputNode$1$1$1$2$10, this) == object1 ? object1 : L.INSTANCE;
                                            }
                                            case 1: {
                                                r.throwOnFailure(object0);
                                                return L.INSTANCE;
                                            }
                                            default: {
                                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                            }
                                        }
                                    }
                                };
                                l.launch$default(v0, null, CoroutineStart.UNDISPATCHED, textFieldDecoratorModifierNode$pointerInputNode$1$1$1$20, 1, null);
                                androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode.pointerInputNode.1.1.1.3 textFieldDecoratorModifierNode$pointerInputNode$1$1$1$30 = new p(this.$$this$SuspendingPointerInputModifierNode, textFieldDecoratorModifierNode$pointerInputNode$1$1$1$requestFocus$10, null) {
                                    final H $$this$SuspendingPointerInputModifierNode;
                                    final a $requestFocus;
                                    final TextFieldSelectionState $this_with;
                                    int label;

                                    {
                                        this.$this_with = textFieldSelectionState0;
                                        this.$$this$SuspendingPointerInputModifierNode = h0;
                                        this.$requestFocus = a0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                        return new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode.pointerInputNode.1.1.1.3(this.$this_with, this.$$this$SuspendingPointerInputModifierNode, this.$requestFocus, d0);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                                    }

                                    public final Object invoke(V v0, kotlin.coroutines.d d0) {
                                        return ((androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode.pointerInputNode.1.1.1.3)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                        switch(this.label) {
                                            case 0: {
                                                r.throwOnFailure(object0);
                                                this.label = 1;
                                                return this.$this_with.textFieldSelectionGestures(this.$$this$SuspendingPointerInputModifierNode, this.$requestFocus, this) == object1 ? object1 : L.INSTANCE;
                                            }
                                            case 1: {
                                                r.throwOnFailure(object0);
                                                return L.INSTANCE;
                                            }
                                            default: {
                                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                            }
                                        }
                                    }
                                };
                                l.launch$default(v0, null, CoroutineStart.UNDISPATCHED, textFieldDecoratorModifierNode$pointerInputNode$1$1$1$30, 1, null);
                                return L.INSTANCE;
                            }
                        };
                        this.label = 1;
                        return W.coroutineScope(textFieldDecoratorModifierNode$pointerInputNode$1$10, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }));
        this.A = (StylusHandwritingNode)this.b(new StylusHandwritingNode(new a(d1) {
            final D $keyboardOptions;

            {
                TextFieldDecoratorModifierNode.this = textFieldDecoratorModifierNode0;
                this.$keyboardOptions = d0;
                super(0);
            }

            public final Boolean invoke() {
                if(!TextFieldDecoratorModifierNode.access$isFocused(TextFieldDecoratorModifierNode.this)) {
                    FocusRequesterModifierNodeKt.requestFocus(TextFieldDecoratorModifierNode.this);
                }
                if(!C.equals-impl0(this.$keyboardOptions.getKeyboardType-PjHm6EE(), C.Companion.getPassword-PjHm6EE()) && !C.equals-impl0(this.$keyboardOptions.getKeyboardType-PjHm6EE(), C.Companion.getNumberPassword-PjHm6EE())) {
                    O o0 = TextFieldDecoratorModifierNode.access$getStylusHandwritingTrigger(TextFieldDecoratorModifierNode.this);
                    if(o0 != null) {
                        o0.tryEmit(L.INSTANCE);
                    }
                }
                return true;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }));
        androidx.compose.ui.draganddrop.d d3 = (androidx.compose.ui.draganddrop.d)this.b(TextFieldDragAndDropNode_androidKt.textFieldDragAndDropNode$default(new a() {
            {
                TextFieldDecoratorModifierNode.this = textFieldDecoratorModifierNode0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Set invoke() {
                return androidx.compose.foundation.content.internal.g.getReceiveContentConfiguration(TextFieldDecoratorModifierNode.this) == null ? o0.access$getMediaTypesText$p() : o0.access$getMediaTypesAll$p();
            }
        }, new p() {
            {
                TextFieldDecoratorModifierNode.this = textFieldDecoratorModifierNode0;
                super(2);
            }

            public final Boolean invoke(v0 v00, w0 w00) {
                String s1;
                TextFieldDecoratorModifierNode.access$emitDragExitEvent(TextFieldDecoratorModifierNode.this);
                TextFieldDecoratorModifierNode.this.getTextFieldSelectionState().clearHandleDragging();
                String s = androidx.compose.foundation.content.h.readPlainText(v00);
                e e0 = androidx.compose.foundation.content.internal.g.getReceiveContentConfiguration(TextFieldDecoratorModifierNode.this);
                if(e0 != null) {
                    androidx.compose.foundation.content.g g0 = new androidx.compose.foundation.content.g(v00, w00, androidx.compose.foundation.content.f.Companion.getDragAndDrop-kB6V9T0(), null, 8, null);
                    androidx.compose.foundation.content.g g1 = ((b)e0.getReceiveContentListener()).onReceive(g0);
                    if(g1 == null) {
                        s1 = null;
                    }
                    else {
                        v0 v01 = g1.getClipEntry();
                        s1 = v01 == null ? null : androidx.compose.foundation.content.h.readPlainText(v01);
                    }
                    s = s1;
                }
                if(s != null) {
                    TransformedTextFieldState.replaceSelectedText$default(TextFieldDecoratorModifierNode.this.getTextFieldState(), s, false, null, 6, null);
                }
                return true;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((v0)object0), ((w0)object1));
            }
        }, new U7.l() {
            {
                TextFieldDecoratorModifierNode.this = textFieldDecoratorModifierNode0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.draganddrop.b)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.draganddrop.b b0) {
                if(androidx.compose.foundation.content.internal.g.getReceiveContentConfiguration(TextFieldDecoratorModifierNode.this) != null) {
                    androidx.compose.foundation.content.internal.a.dragAndDropRequestPermission(TextFieldDecoratorModifierNode.this, b0);
                }
            }
        }, null, new U7.l() {
            {
                TextFieldDecoratorModifierNode.this = textFieldDecoratorModifierNode0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.draganddrop.b)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.draganddrop.b b0) {
                i i0 = new i();
                TextFieldDecoratorModifierNode.this.getInteractionSource().tryEmit(i0);
                TextFieldDecoratorModifierNode.access$setDragEnterEvent$p(TextFieldDecoratorModifierNode.this, i0);
                e e0 = androidx.compose.foundation.content.internal.g.getReceiveContentConfiguration(TextFieldDecoratorModifierNode.this);
                if(e0 != null) {
                    androidx.compose.foundation.content.d d0 = e0.getReceiveContentListener();
                    if(d0 != null) {
                        ((b)d0).onDragEnter();
                    }
                }
            }
        }, new U7.l() {
            {
                TextFieldDecoratorModifierNode.this = textFieldDecoratorModifierNode0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke-k-4lQ0M(((O.i)object0).unbox-impl());
                return L.INSTANCE;
            }

            public final void invoke-k-4lQ0M(long v) {
                long v1 = C0.fromWindowToDecoration-Uv8p0NA(TextFieldDecoratorModifierNode.this.getTextLayoutState(), v);
                long v2 = i0.TextRange(TextLayoutState.getOffsetForPosition-3MmeM6k$default(TextFieldDecoratorModifierNode.this.getTextLayoutState(), v1, false, 2, null));
                TextFieldDecoratorModifierNode.this.getTextFieldState().selectCharsIn-5zc-tL8(v2);
                TextFieldDecoratorModifierNode.this.getTextFieldSelectionState().updateHandleDragging-Uv8p0NA(Handle.Cursor, v1);
            }
        }, null, new U7.l() {
            {
                TextFieldDecoratorModifierNode.this = textFieldDecoratorModifierNode0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.draganddrop.b)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.draganddrop.b b0) {
                TextFieldDecoratorModifierNode.access$emitDragExitEvent(TextFieldDecoratorModifierNode.this);
                TextFieldDecoratorModifierNode.this.getTextFieldSelectionState().clearHandleDragging();
                e e0 = androidx.compose.foundation.content.internal.g.getReceiveContentConfiguration(TextFieldDecoratorModifierNode.this);
                if(e0 != null) {
                    androidx.compose.foundation.content.d d0 = e0.getReceiveContentListener();
                    if(d0 != null) {
                        ((b)d0).onDragExit();
                    }
                }
            }
        }, new U7.l() {
            {
                TextFieldDecoratorModifierNode.this = textFieldDecoratorModifierNode0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.draganddrop.b)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.draganddrop.b b0) {
                TextFieldDecoratorModifierNode.access$emitDragExitEvent(TextFieldDecoratorModifierNode.this);
            }
        }, 72, null));
        d d4 = this.t;
        if(d4 != null) {
            d2 = d4.getKeyboardOptions();
        }
        this.C = d1.fillUnspecifiedValuesWith$foundation_release(d2);
        this.G = s0.createTextFieldKeyEventHandler();
        this.H = new p0(this);
        this.J = new a() {
            {
                TextFieldDecoratorModifierNode.this = textFieldDecoratorModifierNode0;
                super(0);
            }

            public final e invoke() {
                return androidx.compose.foundation.content.internal.g.getReceiveContentConfiguration(TextFieldDecoratorModifierNode.this);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
    }

    public static final void access$emitDragExitEvent(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode0) {
        i i0 = textFieldDecoratorModifierNode0.B;
        if(i0 != null) {
            textFieldDecoratorModifierNode0.x.tryEmit(new j(i0));
            textFieldDecoratorModifierNode0.B = null;
        }
    }

    public static final kotlinx.coroutines.N0 access$getInputSessionJob$p(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode0) {
        return textFieldDecoratorModifierNode0.I;
    }

    public static final p0 access$getKeyboardActionScope$p(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode0) {
        return textFieldDecoratorModifierNode0.H;
    }

    public static final O access$getStylusHandwritingTrigger(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode0) {
        O o0 = textFieldDecoratorModifierNode0.y;
        if(o0 == null) {
            if(!androidx.compose.foundation.text.handwriting.b.isStylusHandwritingSupported()) {
                return null;
            }
            o0 = Y.MutableSharedFlow$default(1, 0, BufferOverflow.DROP_LATEST, 2, null);
            textFieldDecoratorModifierNode0.y = o0;
        }
        return o0;
    }

    public static final void access$onImeActionPerformed-KlQnJC8(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode0, int v) {
        textFieldDecoratorModifierNode0.getClass();
        s s0 = androidx.compose.ui.text.input.t.Companion;
        if(!androidx.compose.ui.text.input.t.equals-impl0(v, s0.getNone-eUduSuo())) {
            s0.getDefault-eUduSuo();
        }
        textFieldDecoratorModifierNode0.H.defaultKeyboardAction-KlQnJC8(v);
    }

    public static final r1 access$requireKeyboardController(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode0) {
        textFieldDecoratorModifierNode0.getClass();
        r1 r10 = (r1)androidx.compose.ui.node.i.currentValueOf(textFieldDecoratorModifierNode0, CompositionLocalsKt.getLocalSoftwareKeyboardController());
        if(r10 == null) {
            throw new IllegalStateException("No software keyboard controller");
        }
        return r10;
    }

    public static final void access$setDragEnterEvent$p(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode0, i i0) {
        textFieldDecoratorModifierNode0.B = i0;
    }

    public static final void access$startInputSession(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode0, boolean z) {
        textFieldDecoratorModifierNode0.i(z);
    }

    @Override  // androidx.compose.ui.node.f1
    public void applySemantics(w w0) {
        androidx.compose.foundation.text.input.l l0 = this.q.getOutputText();
        long v = l0.getSelection-d9O1mEE();
        SemanticsPropertiesKt.setEditableText(w0, new androidx.compose.ui.text.i(l0.toString(), null, null, 6, null));
        SemanticsPropertiesKt.setTextSelectionRange-FDrldGo(w0, v);
        if(!this.u) {
            SemanticsPropertiesKt.disabled(w0);
        }
        SemanticsPropertiesKt.setEditable(w0, this.f());
        SemanticsPropertiesKt.getTextLayoutResult$default(w0, null, new U7.l() {
            {
                TextFieldDecoratorModifierNode.this = textFieldDecoratorModifierNode0;
                super(1);
            }

            public final Boolean invoke(List list0) {
                a0 a00 = TextFieldDecoratorModifierNode.this.getTextLayoutState().getLayoutResult();
                return a00 == null ? false : Boolean.valueOf(list0.add(a00));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((List)object0));
            }
        }, 1, null);
        if(this.f()) {
            SemanticsPropertiesKt.setText$default(w0, null, new U7.l() {
                {
                    TextFieldDecoratorModifierNode.this = textFieldDecoratorModifierNode0;
                    super(1);
                }

                public final Boolean invoke(androidx.compose.ui.text.i i0) {
                    if(!TextFieldDecoratorModifierNode.this.f()) {
                        return false;
                    }
                    TextFieldDecoratorModifierNode.this.getTextFieldState().replaceAll(i0);
                    return true;
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((androidx.compose.ui.text.i)object0));
                }
            }, 1, null);
            SemanticsPropertiesKt.insertTextAtCursor$default(w0, null, new U7.l() {
                {
                    TextFieldDecoratorModifierNode.this = textFieldDecoratorModifierNode0;
                    super(1);
                }

                public final Boolean invoke(androidx.compose.ui.text.i i0) {
                    if(!TextFieldDecoratorModifierNode.this.f()) {
                        return false;
                    }
                    TransformedTextFieldState.replaceSelectedText$default(TextFieldDecoratorModifierNode.this.getTextFieldState(), i0, true, null, 4, null);
                    return true;
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((androidx.compose.ui.text.i)object0));
                }
            }, 1, null);
        }
        SemanticsPropertiesKt.setSelection$default(w0, null, new q() {
            {
                TextFieldDecoratorModifierNode.this = textFieldDecoratorModifierNode0;
                super(3);
            }

            public final Boolean invoke(int v, int v1, boolean z) {
                androidx.compose.foundation.text.input.l l0 = z ? TextFieldDecoratorModifierNode.this.getTextFieldState().getUntransformedText() : TextFieldDecoratorModifierNode.this.getTextFieldState().getVisualText();
                long v2 = l0.getSelection-d9O1mEE();
                if(TextFieldDecoratorModifierNode.this.getEnabled() && Math.min(v, v1) >= 0 && Math.max(v, v1) <= l0.length()) {
                    if(v == h0.getStart-impl(v2) && v1 == h0.getEnd-impl(v2)) {
                        return true;
                    }
                    long v3 = i0.TextRange(v, v1);
                    if(z || v == v1) {
                        TextFieldDecoratorModifierNode.this.getTextFieldSelectionState().updateTextToolbarState(TextToolbarState.None);
                    }
                    else {
                        TextFieldDecoratorModifierNode.this.getTextFieldSelectionState().updateTextToolbarState(TextToolbarState.Selection);
                    }
                    if(z) {
                        TextFieldDecoratorModifierNode.this.getTextFieldState().selectUntransformedCharsIn-5zc-tL8(v3);
                        return true;
                    }
                    TextFieldDecoratorModifierNode.this.getTextFieldState().selectCharsIn-5zc-tL8(v3);
                    return true;
                }
                return false;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((Number)object0).intValue(), ((Number)object1).intValue(), ((Boolean)object2).booleanValue());
            }
        }, 1, null);
        int v1 = this.C.getImeActionOrDefault-eUduSuo$foundation_release();
        SemanticsPropertiesKt.onImeAction-9UiTYpY$default(w0, v1, null, new a(v1) {
            final int $effectiveImeAction;

            {
                TextFieldDecoratorModifierNode.this = textFieldDecoratorModifierNode0;
                this.$effectiveImeAction = v;
                super(0);
            }

            public final Boolean invoke() {
                TextFieldDecoratorModifierNode.access$onImeActionPerformed-KlQnJC8(TextFieldDecoratorModifierNode.this, this.$effectiveImeAction);
                return true;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, 2, null);
        SemanticsPropertiesKt.onClick$default(w0, null, new a() {
            {
                TextFieldDecoratorModifierNode.this = textFieldDecoratorModifierNode0;
                super(0);
            }

            public final Boolean invoke() {
                if(!TextFieldDecoratorModifierNode.this.g()) {
                    FocusRequesterModifierNodeKt.requestFocus(TextFieldDecoratorModifierNode.this);
                    return true;
                }
                if(!TextFieldDecoratorModifierNode.this.getReadOnly()) {
                    ((A0)TextFieldDecoratorModifierNode.access$requireKeyboardController(TextFieldDecoratorModifierNode.this)).show();
                }
                return true;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, 1, null);
        SemanticsPropertiesKt.onLongClick$default(w0, null, new a() {
            {
                TextFieldDecoratorModifierNode.this = textFieldDecoratorModifierNode0;
                super(0);
            }

            public final Boolean invoke() {
                if(!TextFieldDecoratorModifierNode.this.g()) {
                    FocusRequesterModifierNodeKt.requestFocus(TextFieldDecoratorModifierNode.this);
                }
                TextFieldDecoratorModifierNode.this.getTextFieldSelectionState().updateTextToolbarState(TextToolbarState.Selection);
                return true;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, 1, null);
        if(!h0.getCollapsed-impl(v)) {
            SemanticsPropertiesKt.copyText$default(w0, null, new a() {
                {
                    TextFieldDecoratorModifierNode.this = textFieldDecoratorModifierNode0;
                    super(0);
                }

                public final Boolean invoke() {
                    TextFieldSelectionState.copy$default(TextFieldDecoratorModifierNode.this.getTextFieldSelectionState(), false, 1, null);
                    return true;
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            }, 1, null);
            if(this.u && !this.v) {
                SemanticsPropertiesKt.cutText$default(w0, null, new a() {
                    {
                        TextFieldDecoratorModifierNode.this = textFieldDecoratorModifierNode0;
                        super(0);
                    }

                    public final Boolean invoke() {
                        TextFieldDecoratorModifierNode.this.getTextFieldSelectionState().cut();
                        return true;
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                }, 1, null);
            }
        }
        if(this.f()) {
            SemanticsPropertiesKt.pasteText$default(w0, null, new a() {
                {
                    TextFieldDecoratorModifierNode.this = textFieldDecoratorModifierNode0;
                    super(0);
                }

                public final Boolean invoke() {
                    TextFieldDecoratorModifierNode.this.getTextFieldSelectionState().paste();
                    return true;
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            }, 1, null);
        }
        d d0 = this.t;
        if(d0 != null) {
            d0.applySemantics(w0);
        }
    }

    public final void e() {
        kotlinx.coroutines.N0 n00 = this.I;
        O o0 = null;
        if(n00 != null) {
            L0.cancel$default(n00, null, 1, null);
        }
        this.I = null;
        O o1 = this.y;
        if(o1 != null) {
            o0 = o1;
        }
        else if(androidx.compose.foundation.text.handwriting.b.isStylusHandwritingSupported()) {
            o0 = Y.MutableSharedFlow$default(1, 0, BufferOverflow.DROP_LATEST, 2, null);
            this.y = o0;
        }
        if(o0 != null) {
            o0.resetReplayCache();
        }
    }

    // 去混淆评级： 低(20)
    public final boolean f() {
        return this.u && !this.v;
    }

    public final boolean g() {
        boolean z = this.E != null && ((T1)this.E).isWindowFocused();
        return this.D && z;
    }

    @Override  // androidx.compose.ui.modifier.g
    public Object getCurrent(c c0) {
        return g.super.getCurrent(c0);
    }

    public final boolean getEnabled() {
        return this.u;
    }

    public final d getFilter() {
        return this.t;
    }

    public final o getInteractionSource() {
        return this.x;
    }

    public final androidx.compose.foundation.text.input.g getKeyboardActionHandler() {
        return null;
    }

    public final D getKeyboardOptions() {
        return this.C;
    }

    @Override  // androidx.compose.ui.modifier.g
    public androidx.compose.ui.modifier.f getProvidedValues() {
        return g.super.getProvidedValues();
    }

    public final boolean getReadOnly() {
        return this.v;
    }

    @Override  // androidx.compose.ui.node.f1
    public boolean getShouldClearDescendantSemantics() {
        return f1.super.getShouldClearDescendantSemantics();
    }

    @Override  // androidx.compose.ui.node.f1
    public boolean getShouldMergeDescendantSemantics() {
        return true;
    }

    public final boolean getSingleLine() {
        return this.w;
    }

    public final TextFieldSelectionState getTextFieldSelectionState() {
        return this.s;
    }

    public final TransformedTextFieldState getTextFieldState() {
        return this.q;
    }

    public final TextLayoutState getTextLayoutState() {
        return this.r;
    }

    public final void h() {
        this.s.setFocused(this.g());
        if(this.g() && this.F == null) {
            this.F = l.launch$default(this.getCoroutineScope(), null, null, new TextFieldDecoratorModifierNode.onFocusChange.1(this, null), 3, null);
            return;
        }
        if(!this.g()) {
            kotlinx.coroutines.N0 n00 = this.F;
            if(n00 != null) {
                L0.cancel$default(n00, null, 1, null);
            }
            this.F = null;
        }
    }

    public final void i(boolean z) {
        if(!z && !this.C.getShowKeyboardOnFocusOrDefault$foundation_release()) {
            return;
        }
        e e0 = androidx.compose.foundation.content.internal.g.getReceiveContentConfiguration(this);
        this.I = l.launch$default(this.getCoroutineScope(), null, null, new TextFieldDecoratorModifierNode.startInputSession.1(this, e0, null), 3, null);
    }

    @Override  // androidx.compose.ui.node.c1
    public boolean interceptOutOfBoundsChildEvents() {
        return c1.super.interceptOutOfBoundsChildEvents();
    }

    @Override  // androidx.compose.ui.v
    public void onAttach() {
        this.onObservedReadsChanged();
        this.s.setReceiveContentConfiguration(this.J);
    }

    @Override  // androidx.compose.ui.node.c1
    public void onCancelPointerInput() {
        this.A.onCancelPointerInput();
        ((SuspendingPointerInputModifierNodeImpl)this.z).onCancelPointerInput();
    }

    @Override  // androidx.compose.ui.node.c1
    public void onDensityChange() {
        c1.super.onDensityChange();
    }

    @Override  // androidx.compose.ui.v
    public void onDetach() {
        this.e();
        this.s.setReceiveContentConfiguration(null);
    }

    @Override  // androidx.compose.ui.focus.f
    public void onFocusEvent(androidx.compose.ui.focus.D d0) {
        if(this.D == d0.isFocused()) {
            return;
        }
        this.D = d0.isFocused();
        this.h();
        if(!d0.isFocused()) {
            this.e();
            u u0 = TransformedTextFieldState.access$getTextFieldState$p(this.q);
            d d1 = TransformedTextFieldState.access$getInputTransformation$p(this.q);
            u0.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
            androidx.compose.foundation.text.input.internal.D.finishComposingText(u0.getMainBuffer$foundation_release());
            u.access$commitEditAsUser(u0, d1, true, TextFieldEditUndoBehavior.MergeIfPossible);
            this.q.collapseSelectionToMax();
        }
        else if(this.f()) {
            this.i(false);
        }
        this.A.onFocusEvent(d0);
    }

    @Override  // androidx.compose.ui.node.t
    public void onGloballyPositioned(N n0) {
        this.r.setDecoratorNodeCoordinates(n0);
    }

    @Override  // T.h
    public boolean onKeyEvent-ZmokQxo(KeyEvent keyEvent0) {
        TransformedTextFieldState transformedTextFieldState0 = this.q;
        TextLayoutState textLayoutState0 = this.r;
        TextFieldSelectionState textFieldSelectionState0 = this.s;
        boolean z = this.u && !this.v;
        boolean z1 = this.w;
        androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode.onKeyEvent.1 textFieldDecoratorModifierNode$onKeyEvent$10 = new a() {
            {
                TextFieldDecoratorModifierNode.this = textFieldDecoratorModifierNode0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                int v = TextFieldDecoratorModifierNode.this.getKeyboardOptions().getImeActionOrDefault-eUduSuo$foundation_release();
                TextFieldDecoratorModifierNode.access$onImeActionPerformed-KlQnJC8(TextFieldDecoratorModifierNode.this, v);
            }
        };
        return this.G.onKeyEvent-6ptp14s(keyEvent0, transformedTextFieldState0, textLayoutState0, textFieldSelectionState0, z, z1, textFieldDecoratorModifierNode$onKeyEvent$10);
    }

    @Override  // androidx.compose.ui.node.N0
    public void onObservedReadsChanged() {
        O0.observeReads(this, new a() {
            {
                TextFieldDecoratorModifierNode.this = textFieldDecoratorModifierNode0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                R1 r10 = (R1)androidx.compose.ui.node.i.currentValueOf(TextFieldDecoratorModifierNode.this, CompositionLocalsKt.getLocalWindowInfo());
                TextFieldDecoratorModifierNode.this.E = r10;
                TextFieldDecoratorModifierNode.this.h();
            }
        });
    }

    @Override  // androidx.compose.ui.node.F
    public void onPlaced(N n0) {
        F.super.onPlaced(n0);
    }

    @Override  // androidx.compose.ui.node.c1
    public void onPointerEvent-H0pRuoY(androidx.compose.ui.input.pointer.m m0, PointerEventPass pointerEventPass0, long v) {
        this.A.onPointerEvent-H0pRuoY(m0, pointerEventPass0, v);
        ((SuspendingPointerInputModifierNodeImpl)this.z).onPointerEvent-H0pRuoY(m0, pointerEventPass0, v);
    }

    @Override  // T.h
    public boolean onPreKeyEvent-ZmokQxo(KeyEvent keyEvent0) {
        TransformedTextFieldState transformedTextFieldState0 = this.q;
        TextFieldSelectionState textFieldSelectionState0 = this.s;
        Object object0 = androidx.compose.ui.node.i.currentValueOf(this, CompositionLocalsKt.getLocalFocusManager());
        Object object1 = androidx.compose.ui.node.i.currentValueOf(this, CompositionLocalsKt.getLocalSoftwareKeyboardController());
        if(((r1)object1) == null) {
            throw new IllegalStateException("No software keyboard controller");
        }
        return this.G.onPreKeyEvent-MyFupTE(keyEvent0, transformedTextFieldState0, textFieldSelectionState0, ((androidx.compose.ui.focus.m)object0), ((r1)object1));
    }

    @Override  // androidx.compose.ui.node.F
    public void onRemeasured-ozmzZPI(long v) {
        F.super.onRemeasured-ozmzZPI(v);
    }

    @Override  // androidx.compose.ui.node.c1
    public void onViewConfigurationChange() {
        c1.super.onViewConfigurationChange();
    }

    @Override  // androidx.compose.ui.modifier.g
    public void provide(c c0, Object object0) {
        g.super.provide(c0, object0);
    }

    public final void setEnabled(boolean z) {
        this.u = z;
    }

    public final void setFilter(d d0) {
        this.t = d0;
    }

    public final void setInteractionSource(o o0) {
        this.x = o0;
    }

    public final void setKeyboardActionHandler(androidx.compose.foundation.text.input.g g0) {
    }

    public final void setReadOnly(boolean z) {
        this.v = z;
    }

    public final void setSingleLine(boolean z) {
        this.w = z;
    }

    public final void setTextFieldSelectionState(TextFieldSelectionState textFieldSelectionState0) {
        this.s = textFieldSelectionState0;
    }

    public final void setTextFieldState(TransformedTextFieldState transformedTextFieldState0) {
        this.q = transformedTextFieldState0;
    }

    public final void setTextLayoutState(TextLayoutState textLayoutState0) {
        this.r = textLayoutState0;
    }

    @Override  // androidx.compose.ui.node.c1
    public boolean sharePointerInputWithSiblings() {
        return c1.super.sharePointerInputWithSiblings();
    }

    public final void updateNode(TransformedTextFieldState transformedTextFieldState0, TextLayoutState textLayoutState0, TextFieldSelectionState textFieldSelectionState0, d d0, boolean z, boolean z1, D d1, androidx.compose.foundation.text.input.g g0, boolean z2, o o0) {
        boolean z3 = this.u;
        int v = 1;
        int v1 = !z3 || this.v ? 0 : 1;
        if(!z || z1) {
            v = 0;
        }
        TransformedTextFieldState transformedTextFieldState1 = this.q;
        D d2 = this.C;
        TextFieldSelectionState textFieldSelectionState1 = this.s;
        o o1 = this.x;
        this.q = transformedTextFieldState0;
        this.r = textLayoutState0;
        this.s = textFieldSelectionState0;
        this.t = d0;
        this.u = z;
        this.v = z1;
        this.C = d1.fillUnspecifiedValuesWith$foundation_release((d0 == null ? null : d0.getKeyboardOptions()));
        this.w = z2;
        this.x = o0;
        if(v != v1 || !A.areEqual(transformedTextFieldState0, transformedTextFieldState1) || !A.areEqual(this.C, d2)) {
            if(v != 0 && this.g()) {
                this.i(false);
            }
            else if(v == 0) {
                this.e();
            }
        }
        if(z3 != z) {
            g1.invalidateSemantics(this);
        }
        boolean z4 = A.areEqual(textFieldSelectionState0, textFieldSelectionState1);
        StylusHandwritingNode stylusHandwritingNode0 = this.A;
        T t0 = this.z;
        if(!z4) {
            ((SuspendingPointerInputModifierNodeImpl)t0).resetPointerInputHandler();
            stylusHandwritingNode0.resetPointerInputHandler();
            if(this.isAttached()) {
                textFieldSelectionState0.setReceiveContentConfiguration(this.J);
            }
        }
        if(!A.areEqual(o0, o1)) {
            ((SuspendingPointerInputModifierNodeImpl)t0).resetPointerInputHandler();
            stylusHandwritingNode0.resetPointerInputHandler();
        }
    }
}

