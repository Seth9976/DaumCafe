package androidx.compose.material3;

import O.i;
import U7.a;
import U7.l;
import U7.p;
import androidx.compose.runtime.D0;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlinx.coroutines.V;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TimePickerKt.ClockText.2.1 extends Lambda implements l {
    final boolean $autoSwitchToMinute;
    final D0 $center$delegate;
    final float $maxDist;
    final D0 $parentCenter$delegate;
    final V $scope;
    final boolean $selected;
    final AnalogTimePickerState $state;

    public TimePickerKt.ClockText.2.1(boolean z, V v0, AnalogTimePickerState analogTimePickerState0, float f, boolean z1, D0 d00, D0 d01) {
        this.$selected = z;
        this.$scope = v0;
        this.$state = analogTimePickerState0;
        this.$maxDist = f;
        this.$autoSwitchToMinute = z1;
        this.$center$delegate = d00;
        this.$parentCenter$delegate = d01;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((w)object0));
        return L.INSTANCE;
    }

    public final void invoke(w w0) {
        SemanticsPropertiesKt.onClick$default(w0, null, new a(this.$state, this.$maxDist, this.$autoSwitchToMinute, this.$center$delegate, this.$parentCenter$delegate) {
            final boolean $autoSwitchToMinute;
            final D0 $center$delegate;
            final float $maxDist;
            final D0 $parentCenter$delegate;
            final V $scope;
            final AnalogTimePickerState $state;

            {
                this.$scope = v0;
                this.$state = analogTimePickerState0;
                this.$maxDist = f;
                this.$autoSwitchToMinute = z;
                this.$center$delegate = d00;
                this.$parentCenter$delegate = d01;
                super(0);
            }

            public final Boolean invoke() {
                androidx.compose.material3.TimePickerKt.ClockText.2.1.1.1 timePickerKt$ClockText$2$1$1$10 = new p(this.$maxDist, this.$autoSwitchToMinute, this.$center$delegate, this.$parentCenter$delegate, null) {
                    final boolean $autoSwitchToMinute;
                    final D0 $center$delegate;
                    final float $maxDist;
                    final D0 $parentCenter$delegate;
                    final AnalogTimePickerState $state;
                    int label;

                    {
                        this.$state = analogTimePickerState0;
                        this.$maxDist = f;
                        this.$autoSwitchToMinute = z;
                        this.$center$delegate = d00;
                        this.$parentCenter$delegate = d01;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.material3.TimePickerKt.ClockText.2.1.1.1(this.$state, this.$maxDist, this.$autoSwitchToMinute, this.$center$delegate, this.$parentCenter$delegate, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.compose.material3.TimePickerKt.ClockText.2.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                float f = i.getX-impl(TimePickerKt.access$ClockText$lambda$29(this.$center$delegate));
                                float f1 = i.getY-impl(TimePickerKt.access$ClockText$lambda$29(this.$center$delegate));
                                long v = TimePickerKt.access$ClockText$lambda$32(this.$parentCenter$delegate);
                                this.label = 1;
                                return TimePickerKt.access$onTap-rOwcSBo(this.$state, f, f1, this.$maxDist, this.$autoSwitchToMinute, v, this) == object1 ? object1 : L.INSTANCE;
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
                kotlinx.coroutines.l.launch$default(this.$scope, null, null, timePickerKt$ClockText$2$1$1$10, 3, null);
                return true;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, 1, null);
        SemanticsPropertiesKt.setSelected(w0, this.$selected);
    }
}

