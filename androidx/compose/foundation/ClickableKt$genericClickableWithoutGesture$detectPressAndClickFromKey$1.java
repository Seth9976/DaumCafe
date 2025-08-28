package androidx.compose.foundation;

import O.i;
import T.c;
import T.d;
import T.g;
import U7.a;
import U7.l;
import U7.p;
import android.view.KeyEvent;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.interaction.r;
import androidx.compose.foundation.interaction.s;
import androidx.compose.runtime.a2;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.V;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LT/d;", "keyEvent", "", "invoke-ZmokQxo", "(Landroid/view/KeyEvent;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ClickableKt.genericClickableWithoutGesture.detectPressAndClickFromKey.1 extends Lambda implements l {
    final Map $currentKeyPressInteractions;
    final boolean $enabled;
    final V $indicationScope;
    final o $interactionSource;
    final a2 $keyClickOffset;
    final a $onClick;

    public ClickableKt.genericClickableWithoutGesture.detectPressAndClickFromKey.1(boolean z, Map map0, a2 a20, V v0, a a0, o o0) {
        this.$enabled = z;
        this.$currentKeyPressInteractions = map0;
        this.$keyClickOffset = a20;
        this.$indicationScope = v0;
        this.$onClick = a0;
        this.$interactionSource = o0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke-ZmokQxo(((d)object0).unbox-impl());
    }

    public final Boolean invoke-ZmokQxo(KeyEvent keyEvent0) {
        if(this.$enabled && v.isPress-ZmokQxo(keyEvent0)) {
            c c0 = c.box-impl(g.getKey-ZmokQxo(keyEvent0));
            if(!this.$currentKeyPressInteractions.containsKey(c0)) {
                r r0 = new r(((i)this.$keyClickOffset.getValue()).unbox-impl(), null);
                c c1 = c.box-impl(g.getKey-ZmokQxo(keyEvent0));
                this.$currentKeyPressInteractions.put(c1, r0);
                androidx.compose.foundation.ClickableKt.genericClickableWithoutGesture.detectPressAndClickFromKey.1.1 clickableKt$genericClickableWithoutGesture$detectPressAndClickFromKey$1$10 = new p(r0, null) {
                    final o $interactionSource;
                    final r $press;
                    int label;

                    {
                        this.$interactionSource = o0;
                        this.$press = r0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        return new androidx.compose.foundation.ClickableKt.genericClickableWithoutGesture.detectPressAndClickFromKey.1.1(this.$interactionSource, this.$press, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(V v0, kotlin.coroutines.d d0) {
                        return ((androidx.compose.foundation.ClickableKt.genericClickableWithoutGesture.detectPressAndClickFromKey.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                kotlin.r.throwOnFailure(object0);
                                this.label = 1;
                                return this.$interactionSource.emit(this.$press, this) == object1 ? object1 : L.INSTANCE;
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
                kotlinx.coroutines.l.launch$default(this.$indicationScope, null, null, clickableKt$genericClickableWithoutGesture$detectPressAndClickFromKey$1$10, 3, null);
                return true;
            }
        }
        else if(this.$enabled && v.isClick-ZmokQxo(keyEvent0)) {
            c c2 = c.box-impl(g.getKey-ZmokQxo(keyEvent0));
            r r1 = (r)this.$currentKeyPressInteractions.remove(c2);
            if(r1 != null) {
                androidx.compose.foundation.ClickableKt.genericClickableWithoutGesture.detectPressAndClickFromKey.1.2.1 clickableKt$genericClickableWithoutGesture$detectPressAndClickFromKey$1$2$10 = new p(r1, null) {
                    final o $interactionSource;
                    final r $it;
                    int label;

                    {
                        this.$interactionSource = o0;
                        this.$it = r0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        return new androidx.compose.foundation.ClickableKt.genericClickableWithoutGesture.detectPressAndClickFromKey.1.2.1(this.$interactionSource, this.$it, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(V v0, kotlin.coroutines.d d0) {
                        return ((androidx.compose.foundation.ClickableKt.genericClickableWithoutGesture.detectPressAndClickFromKey.1.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                kotlin.r.throwOnFailure(object0);
                                s s0 = new s(this.$it);
                                this.label = 1;
                                return this.$interactionSource.emit(s0, this) == object1 ? object1 : L.INSTANCE;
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
                kotlinx.coroutines.l.launch$default(this.$indicationScope, null, null, clickableKt$genericClickableWithoutGesture$detectPressAndClickFromKey$1$2$10, 3, null);
            }
            this.$onClick.invoke();
            return true;
        }
        return false;
    }
}

