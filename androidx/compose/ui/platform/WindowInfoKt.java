package androidx.compose.ui.platform;

import U7.l;
import U7.p;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;

public abstract class WindowInfoKt {
    public static final void WindowFocusObserver(l l0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x79E8727);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(l0) ? 4 : 2) | v : v;
        if((v1 & 3) != 2 || !((s)o1).getSkipping()) {
            R1 r10 = (R1)((s)o1).consume(CompositionLocalsKt.getLocalWindowInfo());
            a2 a20 = N1.rememberUpdatedState(l0, ((s)o1), v1 & 14);
            boolean z = ((s)o1).changed(r10);
            boolean z1 = ((s)o1).changed(a20);
            Object object0 = ((s)o1).rememberedValue();
            if((z | z1) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new p(r10, a20, null) {
                    final a2 $callback;
                    final R1 $windowInfo;
                    int label;

                    {
                        this.$windowInfo = r10;
                        this.$callback = a20;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.ui.platform.WindowInfoKt.WindowFocusObserver.1.1(this.$windowInfo, this.$callback, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.compose.ui.platform.WindowInfoKt.WindowFocusObserver.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                h h0 = N1.snapshotFlow(new U7.a() {
                                    final R1 $windowInfo;

                                    {
                                        this.$windowInfo = r10;
                                        super(0);
                                    }

                                    public final Boolean invoke() {
                                        return Boolean.valueOf(((T1)this.$windowInfo).isWindowFocused());
                                    }

                                    @Override  // U7.a
                                    public Object invoke() {
                                        return this.invoke();
                                    }
                                });
                                U1 u10 = new U1(this.$callback);
                                this.label = 1;
                                return h0.collect(u10, this) == object1 ? object1 : L.INSTANCE;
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
                ((s)o1).updateRememberedValue(object0);
            }
            EffectsKt.LaunchedEffect(r10, ((p)object0), ((s)o1), 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(l0, v) {
                final int $$changed;
                final l $onWindowFocusChanged;

                {
                    this.$onWindowFocusChanged = l0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    WindowInfoKt.WindowFocusObserver(this.$onWindowFocusChanged, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }
}

