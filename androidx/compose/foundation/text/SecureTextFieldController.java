package androidx.compose.foundation.text;

import U7.l;
import androidx.compose.foundation.text.input.internal.p;
import androidx.compose.runtime.a2;
import androidx.compose.ui.focus.D;
import androidx.compose.ui.focus.b;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.coroutines.d;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.channels.k;
import kotlinx.coroutines.channels.n;
import kotlinx.coroutines.channels.r;
import kotlinx.coroutines.flow.j;

public final class SecureTextFieldController {
    public static final int $stable = 8;
    public final a2 a;
    public final H b;
    public final a c;
    public final w d;
    public final k e;

    public SecureTextFieldController(a2 a20) {
        super();
        this.a = a20;
        this.b = new H(new U7.a() {
            {
                super(0, object0, SecureTextFieldController.class, "scheduleHide", "scheduleHide()V", 0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                SecureTextFieldController.access$scheduleHide(((SecureTextFieldController)this.receiver));
            }
        });
        this.c = new a(this, 1);
        androidx.compose.foundation.text.SecureTextFieldController.focusChangeModifier.1 secureTextFieldController$focusChangeModifier$10 = new l() {
            {
                SecureTextFieldController.this = secureTextFieldController0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((D)object0));
                return L.INSTANCE;
            }

            public final void invoke(D d0) {
                if(!d0.isFocused()) {
                    SecureTextFieldController.this.getPasswordInputTransformation().hide();
                }
            }
        };
        this.d = b.onFocusChanged(w.Companion, secureTextFieldController$focusChangeModifier$10);
        this.e = n.Channel$default(0x7FFFFFFF, null, null, 6, null);
    }

    public static final void access$scheduleHide(SecureTextFieldController secureTextFieldController0) {
        if(r.isFailure-impl(secureTextFieldController0.e.trySend-JP2dKIU(L.INSTANCE))) {
            secureTextFieldController0.b.hide();
        }
    }

    public final p getCodepointTransformation() {
        return this.c;
    }

    public final w getFocusChangeModifier() {
        return this.d;
    }

    public final H getPasswordInputTransformation() {
        return this.b;
    }

    public final Object observeHideEvents(d d0) {
        Object object0 = j.collectLatest(j.consumeAsFlow(this.e), new U7.p(null) {
            int label;

            {
                SecureTextFieldController.this = secureTextFieldController0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.foundation.text.SecureTextFieldController.observeHideEvents.2(SecureTextFieldController.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((L)object0), ((d)object1));
            }

            public final Object invoke(L l0, d d0) {
                return ((androidx.compose.foundation.text.SecureTextFieldController.observeHideEvents.2)this.create(l0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        if(DelayKt.delay(1500L, this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                SecureTextFieldController.this.getPasswordInputTransformation().hide();
                return L.INSTANCE;
            }
        }, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

