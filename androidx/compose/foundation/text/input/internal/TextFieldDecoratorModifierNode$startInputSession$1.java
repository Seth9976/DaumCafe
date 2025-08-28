package androidx.compose.foundation.text.input.internal;

import O7.d;
import U7.l;
import U7.p;
import androidx.compose.foundation.content.internal.e;
import androidx.compose.ui.node.i;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.F1;
import androidx.compose.ui.platform.PlatformTextInputModifierNodeKt;
import androidx.compose.ui.platform.c1;
import androidx.compose.ui.text.input.t;
import androidx.compose.ui.text.input.v;
import kotlin.KotlinNothingValueException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.O;

@d(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1", f = "TextFieldDecoratorModifier.kt", i = {}, l = {707}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 8, 0})
final class TextFieldDecoratorModifierNode.startInputSession.1 extends SuspendLambda implements p {
    final e $receiveContentConfiguration;
    int label;

    public TextFieldDecoratorModifierNode.startInputSession.1(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode0, e e0, kotlin.coroutines.d d0) {
        TextFieldDecoratorModifierNode.this = textFieldDecoratorModifierNode0;
        this.$receiveContentConfiguration = e0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new TextFieldDecoratorModifierNode.startInputSession.1(TextFieldDecoratorModifierNode.this, this.$receiveContentConfiguration, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((TextFieldDecoratorModifierNode.startInputSession.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode.startInputSession.1.1 textFieldDecoratorModifierNode$startInputSession$1$10 = new p(this.$receiveContentConfiguration, null) {
                    final e $receiveContentConfiguration;
                    private Object L$0;
                    int label;

                    {
                        TextFieldDecoratorModifierNode.this = textFieldDecoratorModifierNode0;
                        this.$receiveContentConfiguration = e0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode.startInputSession.1.1(TextFieldDecoratorModifierNode.this, this.$receiveContentConfiguration, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    public final Object invoke(c1 c10, kotlin.coroutines.d d0) {
                        return ((androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode.startInputSession.1.1)this.create(c10, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((c1)object0), ((kotlin.coroutines.d)object1));
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                c1 c10 = (c1)this.L$0;
                                v v0 = TextFieldDecoratorModifierNode.this.getKeyboardOptions().toImeOptions$foundation_release(TextFieldDecoratorModifierNode.this.getSingleLine());
                                androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode.startInputSession.1.1.1 textFieldDecoratorModifierNode$startInputSession$1$1$10 = new l() {
                                    {
                                        super(1, object0, TextFieldDecoratorModifierNode.class, "onImeActionPerformed", "onImeActionPerformed-KlQnJC8(I)V", 0);
                                    }

                                    @Override  // U7.l
                                    public Object invoke(Object object0) {
                                        this.invoke-KlQnJC8(((t)object0).unbox-impl());
                                        return L.INSTANCE;
                                    }

                                    public final void invoke-KlQnJC8(int v) {
                                        TextFieldDecoratorModifierNode.access$onImeActionPerformed-KlQnJC8(((TextFieldDecoratorModifierNode)this.receiver), v);
                                    }
                                };
                                O o0 = TextFieldDecoratorModifierNode.access$getStylusHandwritingTrigger(TextFieldDecoratorModifierNode.this);
                                Object object2 = i.currentValueOf(TextFieldDecoratorModifierNode.this, CompositionLocalsKt.getLocalViewConfiguration());
                                this.label = 1;
                                if(AndroidTextInputSession_androidKt.platformSpecificTextInputSession(c10, TextFieldDecoratorModifierNode.this.getTextFieldState(), TextFieldDecoratorModifierNode.this.getTextLayoutState(), v0, this.$receiveContentConfiguration, textFieldDecoratorModifierNode$startInputSession$1$1$10, o0, ((F1)object2), this) == object1) {
                                    return object1;
                                }
                                break;
                            }
                            case 1: {
                                r.throwOnFailure(object0);
                                break;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        throw new KotlinNothingValueException();
                    }
                };
                this.label = 1;
                if(PlatformTextInputModifierNodeKt.establishTextInputSession(TextFieldDecoratorModifierNode.this, textFieldDecoratorModifierNode$startInputSession$1$10, this) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        throw new KotlinNothingValueException();
    }
}

