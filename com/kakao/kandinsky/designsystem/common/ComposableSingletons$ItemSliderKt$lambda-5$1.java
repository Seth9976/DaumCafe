package com.kakao.kandinsky.designsystem.common;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.A0;
import androidx.compose.runtime.D1;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class ComposableSingletons.ItemSliderKt.lambda-5.1 extends Lambda implements p {
    public static final ComposableSingletons.ItemSliderKt.lambda-5.1 INSTANCE;

    static {
        ComposableSingletons.ItemSliderKt.lambda-5.1.INSTANCE = new ComposableSingletons.ItemSliderKt.lambda-5.1();
    }

    public ComposableSingletons.ItemSliderKt.lambda-5.1() {
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        if((v & 11) == 2 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
            return;
        }
        w w0 = SizeKt.size-VpY3zN4(w.Companion, 200.0f, 300.0f);
        n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenter(), false);
        int v1 = k.getCurrentCompositeKeyHash(o0, 0);
        s s0 = (s)o0;
        F f0 = s0.getCurrentCompositionLocalMap();
        w w1 = n.materializeModifier(s0, w0);
        f f1 = androidx.compose.ui.node.g.Companion;
        a a0 = f1.getConstructor();
        if(s0.getApplier() == null) {
            k.invalidApplier();
        }
        s0.startReusableNode();
        if(s0.getInserting()) {
            s0.createNode(a0);
        }
        else {
            s0.useNode();
        }
        p p0 = z.e(f1, s0, n00, s0, f0);
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v1)) {
            z.w(v1, s0, v1, p0);
        }
        Updater.set-impl(s0, w1, f1.getSetModifier());
        s0.startReplaceGroup(22371010);
        Object object0 = s0.rememberedValue();
        androidx.compose.runtime.n n0 = o.Companion;
        if(object0 == n0.getEmpty()) {
            object0 = D1.mutableIntStateOf(0);
            s0.updateRememberedValue(object0);
        }
        s0.endReplaceGroup();
        int v2 = ComposableSingletons.ItemSliderKt.lambda-5.1.invoke$lambda$5$lambda$1(((A0)object0));
        s0.startReplaceGroup(0x1555B5E);
        Object object1 = s0.rememberedValue();
        if(object1 == n0.getEmpty()) {
            object1 = new p() {
                final A0 $selected$delegate;

                {
                    this.$selected$delegate = a00;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((Boolean)object0).booleanValue(), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(boolean z, int v) {
                    ComposableSingletons.ItemSliderKt.lambda-5.1.invoke$lambda$5$lambda$2(this.$selected$delegate, v);
                }
            };
            s0.updateRememberedValue(object1);
        }
        s0.endReplaceGroup();
        ComposableSingletons.ItemSliderKt composableSingletons$ItemSliderKt0 = ComposableSingletons.ItemSliderKt.INSTANCE;
        ItemSliderKt.ItemSlider(null, 10, v2, ((p)object1), com.kakao.kandinsky.designsystem.common.ComposableSingletons.ItemSliderKt.lambda-5.1.1.2.INSTANCE, composableSingletons$ItemSliderKt0.getLambda-1$designsystem_release(), composableSingletons$ItemSliderKt0.getLambda-2$designsystem_release(), s0, 0x1B6C30, 1);
        int v3 = ComposableSingletons.ItemSliderKt.lambda-5.1.invoke$lambda$5$lambda$1(((A0)object0));
        s0.startReplaceGroup(0x1555E49);
        Object object2 = s0.rememberedValue();
        if(object2 == n0.getEmpty()) {
            object2 = new p() {
                final A0 $selected$delegate;

                {
                    this.$selected$delegate = a00;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((Boolean)object0).booleanValue(), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(boolean z, int v) {
                    ComposableSingletons.ItemSliderKt.lambda-5.1.invoke$lambda$5$lambda$2(this.$selected$delegate, v);
                }
            };
            s0.updateRememberedValue(object2);
        }
        s0.endReplaceGroup();
        ItemSliderKt.ItemSlider(null, 10, v3, ((p)object2), com.kakao.kandinsky.designsystem.common.ComposableSingletons.ItemSliderKt.lambda-5.1.1.4.INSTANCE, composableSingletons$ItemSliderKt0.getLambda-3$designsystem_release(), composableSingletons$ItemSliderKt0.getLambda-4$designsystem_release(), s0, 0x1B6C30, 1);
        s0.endNode();

        @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kandinsky.designsystem.common.ComposableSingletons.ItemSliderKt.lambda-5.1.1.2 extends Lambda implements l {
            public static final com.kakao.kandinsky.designsystem.common.ComposableSingletons.ItemSliderKt.lambda-5.1.1.2 INSTANCE;

            static {
                com.kakao.kandinsky.designsystem.common.ComposableSingletons.ItemSliderKt.lambda-5.1.1.2.INSTANCE = new com.kakao.kandinsky.designsystem.common.ComposableSingletons.ItemSliderKt.lambda-5.1.1.2();
            }

            public com.kakao.kandinsky.designsystem.common.ComposableSingletons.ItemSliderKt.lambda-5.1.1.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }

            public final String invoke(int v) {
                switch(v) {
                    case 0: {
                        return "토스트";
                    }
                    case 1: {
                        return "테스트";
                    }
                    case 2: {
                        return "코스트";
                    }
                    default: {
                        return "고스트";
                    }
                }
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kandinsky.designsystem.common.ComposableSingletons.ItemSliderKt.lambda-5.1.1.4 extends Lambda implements l {
            public static final com.kakao.kandinsky.designsystem.common.ComposableSingletons.ItemSliderKt.lambda-5.1.1.4 INSTANCE;

            static {
                com.kakao.kandinsky.designsystem.common.ComposableSingletons.ItemSliderKt.lambda-5.1.1.4.INSTANCE = new com.kakao.kandinsky.designsystem.common.ComposableSingletons.ItemSliderKt.lambda-5.1.1.4();
            }

            public com.kakao.kandinsky.designsystem.common.ComposableSingletons.ItemSliderKt.lambda-5.1.1.4() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }

            public final String invoke(int v) {
                switch(v) {
                    case 0: {
                        return "토스트";
                    }
                    case 1: {
                        return "테스트";
                    }
                    case 2: {
                        return "코스트";
                    }
                    default: {
                        return "고스트";
                    }
                }
            }
        }

    }

    private static final int invoke$lambda$5$lambda$1(A0 a00) {
        return a00.getIntValue();
    }

    private static final void invoke$lambda$5$lambda$2(A0 a00, int v) {
        a00.setIntValue(v);
    }
}

