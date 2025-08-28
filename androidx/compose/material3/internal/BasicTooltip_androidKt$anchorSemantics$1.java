package androidx.compose.material3.internal;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.material3.S2;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlinx.coroutines.V;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class BasicTooltip_androidKt.anchorSemantics.1 extends Lambda implements l {
    final String $label;
    final V $scope;
    final S2 $state;

    public BasicTooltip_androidKt.anchorSemantics.1(String s, V v0, S2 s20) {
        this.$label = s;
        this.$scope = v0;
        this.$state = s20;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((w)object0));
        return L.INSTANCE;
    }

    public final void invoke(w w0) {
        androidx.compose.material3.internal.BasicTooltip_androidKt.anchorSemantics.1.1 basicTooltip_androidKt$anchorSemantics$1$10 = new a(this.$state) {
            final V $scope;
            final S2 $state;

            {
                this.$scope = v0;
                this.$state = s20;
                super(0);
            }

            public final Boolean invoke() {
                androidx.compose.material3.internal.BasicTooltip_androidKt.anchorSemantics.1.1.1 basicTooltip_androidKt$anchorSemantics$1$1$10 = new p(null) {
                    final S2 $state;
                    int label;

                    {
                        this.$state = s20;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.material3.internal.BasicTooltip_androidKt.anchorSemantics.1.1.1(this.$state, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.compose.material3.internal.BasicTooltip_androidKt.anchorSemantics.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                this.label = 1;
                                return S2.show$default(this.$state, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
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
                kotlinx.coroutines.l.launch$default(this.$scope, null, null, basicTooltip_androidKt$anchorSemantics$1$1$10, 3, null);
                return true;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        SemanticsPropertiesKt.onLongClick(w0, this.$label, basicTooltip_androidKt$anchorSemantics$1$10);
    }
}

