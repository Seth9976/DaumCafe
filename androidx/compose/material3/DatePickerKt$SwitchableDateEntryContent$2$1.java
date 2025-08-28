package androidx.compose.material3;

import G.D;
import U7.l;
import U7.p;
import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.AnimatedContentTransitionScopeImpl;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.H;
import androidx.compose.animation.core.f;
import androidx.compose.animation.q;
import g0.A;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/animation/AnimatedContentTransitionScope;", "Landroidx/compose/material3/q0;", "Landroidx/compose/animation/q;", "invoke", "(Landroidx/compose/animation/AnimatedContentTransitionScope;)Landroidx/compose/animation/q;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class DatePickerKt.SwitchableDateEntryContent.2.1 extends Lambda implements l {
    final int $parallaxTarget;

    public DatePickerKt.SwitchableDateEntryContent.2.1(int v) {
        this.$parallaxTarget = v;
        super(1);
    }

    // 去混淆评级： 低(20)
    public final q invoke(AnimatedContentTransitionScope animatedContentTransitionScope0) {
        return q0.equals-impl0(((q0)((AnimatedContentTransitionScopeImpl)animatedContentTransitionScope0).getTargetState()).unbox-impl(), q0.Companion.getInput-jFl-4v0()) ? ((AnimatedContentTransitionScopeImpl)animatedContentTransitionScope0).using(AnimatedContentKt.togetherWith(EnterExitTransitionKt.slideInVertically$default(null, androidx.compose.material3.DatePickerKt.SwitchableDateEntryContent.2.1.1.INSTANCE, 1, null).plus(EnterExitTransitionKt.fadeIn$default(f.tween$default(100, 100, null, 4, null), 0.0f, 2, null)), EnterExitTransitionKt.fadeOut$default(f.tween$default(100, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.slideOutVertically$default(null, new l() {
            final int $parallaxTarget;

            {
                this.$parallaxTarget = v;
                super(1);
            }

            public final Integer invoke(int v) {
                return this.$parallaxTarget;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }, 1, null))), AnimatedContentKt.SizeTransform(true, androidx.compose.material3.DatePickerKt.SwitchableDateEntryContent.2.1.5.INSTANCE)) : ((AnimatedContentTransitionScopeImpl)animatedContentTransitionScope0).using(AnimatedContentKt.togetherWith(EnterExitTransitionKt.slideInVertically(f.tween$default(0, 50, null, 5, null), new l() {
            final int $parallaxTarget;

            {
                this.$parallaxTarget = v;
                super(1);
            }

            public final Integer invoke(int v) {
                return this.$parallaxTarget;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }).plus(EnterExitTransitionKt.fadeIn$default(f.tween$default(100, 100, null, 4, null), 0.0f, 2, null)), EnterExitTransitionKt.slideOutVertically$default(null, androidx.compose.material3.DatePickerKt.SwitchableDateEntryContent.2.1.4.INSTANCE, 1, null).plus(EnterExitTransitionKt.fadeOut$default(f.tween$default(100, 0, null, 6, null), 0.0f, 2, null))), AnimatedContentKt.SizeTransform(true, androidx.compose.material3.DatePickerKt.SwitchableDateEntryContent.2.1.5.INSTANCE));

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "height", "invoke", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.material3.DatePickerKt.SwitchableDateEntryContent.2.1.1 extends Lambda implements l {
            public static final androidx.compose.material3.DatePickerKt.SwitchableDateEntryContent.2.1.1 INSTANCE;

            static {
                androidx.compose.material3.DatePickerKt.SwitchableDateEntryContent.2.1.1.INSTANCE = new androidx.compose.material3.DatePickerKt.SwitchableDateEntryContent.2.1.1();
            }

            public androidx.compose.material3.DatePickerKt.SwitchableDateEntryContent.2.1.1() {
                super(1);
            }

            public final Integer invoke(int v) {
                return v;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }


        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "fullHeight", "invoke", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.material3.DatePickerKt.SwitchableDateEntryContent.2.1.4 extends Lambda implements l {
            public static final androidx.compose.material3.DatePickerKt.SwitchableDateEntryContent.2.1.4 INSTANCE;

            static {
                androidx.compose.material3.DatePickerKt.SwitchableDateEntryContent.2.1.4.INSTANCE = new androidx.compose.material3.DatePickerKt.SwitchableDateEntryContent.2.1.4();
            }

            public androidx.compose.material3.DatePickerKt.SwitchableDateEntryContent.2.1.4() {
                super(1);
            }

            public final Integer invoke(int v) {
                return v;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }


        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00000\u00032\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lg0/A;", "<anonymous parameter 0>", "<anonymous parameter 1>", "Landroidx/compose/animation/core/H;", "invoke-TemP2vQ", "(JJ)Landroidx/compose/animation/core/H;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.DatePickerKt.SwitchableDateEntryContent.2.1.5 extends Lambda implements p {
            public static final androidx.compose.material3.DatePickerKt.SwitchableDateEntryContent.2.1.5 INSTANCE;

            static {
                androidx.compose.material3.DatePickerKt.SwitchableDateEntryContent.2.1.5.INSTANCE = new androidx.compose.material3.DatePickerKt.SwitchableDateEntryContent.2.1.5();
            }

            public androidx.compose.material3.DatePickerKt.SwitchableDateEntryContent.2.1.5() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke-TemP2vQ(((A)object0).unbox-impl(), ((A)object1).unbox-impl());
            }

            public final H invoke-TemP2vQ(long v, long v1) {
                return f.tween$default(500, 0, D.INSTANCE.getEasingEmphasizedDecelerateCubicBezier(), 2, null);
            }
        }

    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((AnimatedContentTransitionScope)object0));
    }
}

