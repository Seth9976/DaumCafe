package com.kakao.kandinsky.designsystem.theme;

import U7.q;
import android.content.res.Configuration;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.Z0;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001A\u000F\u0010\u0001\u001A\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001A=\u0010\u0007\u001A\u00020\u0003*\u00020\u00032\u0014\b\u0002\u0010\u0005\u001A\u000E\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00042\u0014\b\u0002\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0004¢\u0006\u0004\b\u0007\u0010\b\"\u001D\u0010\n\u001A\b\u0012\u0004\u0012\u00020\u00000\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000B\u001A\u0004\b\f\u0010\r¨\u0006\u000E"}, d2 = {"Lcom/kakao/kandinsky/designsystem/theme/Orientation;", "getOrientation", "(Landroidx/compose/runtime/o;I)Lcom/kakao/kandinsky/designsystem/theme/Orientation;", "Landroidx/compose/ui/w;", "Lkotlin/Function1;", "portrait", "landscape", "byOrientation", "(Landroidx/compose/ui/w;LU7/q;LU7/q;)Landroidx/compose/ui/w;", "Landroidx/compose/runtime/Z0;", "LocalOrientation", "Landroidx/compose/runtime/Z0;", "getLocalOrientation", "()Landroidx/compose/runtime/Z0;", "designsystem_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class OrientationKt {
    private static final Z0 LocalOrientation;

    static {
        OrientationKt.LocalOrientation = CompositionLocalKt.compositionLocalOf$default(null, OrientationKt.LocalOrientation.1.INSTANCE, 1, null);
    }

    public static final w byOrientation(w w0, q q0, q q1) {
        A.checkNotNullParameter(w0, "<this>");
        A.checkNotNullParameter(q0, "portrait");
        A.checkNotNullParameter(q1, "landscape");
        return n.composed$default(w0, null, new q(q0, q1) {
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
            public final class WhenMappings {
                public static final int[] $EnumSwitchMapping$0;

                static {
                    int[] arr_v = new int[Orientation.values().length];
                    try {
                        arr_v[Orientation.Portrait.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError unused_ex) {
                    }
                    try {
                        arr_v[Orientation.Landscape.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError unused_ex) {
                    }
                    WhenMappings.$EnumSwitchMapping$0 = arr_v;
                }
            }

            final q $landscape;
            final q $portrait;

            {
                this.$portrait = q0;
                this.$landscape = q1;
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                w w1;
                A.checkNotNullParameter(w0, "$this$composed");
                ((s)o0).startReplaceGroup(0x340526ED);
                switch(WhenMappings.$EnumSwitchMapping$0[((Orientation)((s)o0).consume(OrientationKt.getLocalOrientation())).ordinal()]) {
                    case 1: {
                        ((s)o0).startReplaceGroup(0x4833EF9D);
                        w1 = (w)this.$portrait.invoke(w0, ((s)o0), ((int)(v & 14)));
                        ((s)o0).endReplaceGroup();
                        break;
                    }
                    case 2: {
                        ((s)o0).startReplaceGroup(0x4833EFCE);
                        w1 = (w)this.$landscape.invoke(w0, ((s)o0), ((int)(v & 14)));
                        ((s)o0).endReplaceGroup();
                        break;
                    }
                    default: {
                        ((s)o0).startReplaceGroup(0x4833EBF7);
                        ((s)o0).endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                }
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }, 1, null);
    }

    public static w byOrientation$default(w w0, q q0, q q1, int v, Object object0) {
        if((v & 1) != 0) {
            q0 = com.kakao.kandinsky.designsystem.theme.OrientationKt.byOrientation.1.INSTANCE;
        }
        if((v & 2) != 0) {
            q1 = com.kakao.kandinsky.designsystem.theme.OrientationKt.byOrientation.2.INSTANCE;
        }
        return OrientationKt.byOrientation(w0, q0, q1);

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000*\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/w;", "invoke", "(Landroidx/compose/ui/w;Landroidx/compose/runtime/o;I)Landroidx/compose/ui/w;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.designsystem.theme.OrientationKt.byOrientation.1 extends Lambda implements q {
            public static final com.kakao.kandinsky.designsystem.theme.OrientationKt.byOrientation.1 INSTANCE;

            static {
                com.kakao.kandinsky.designsystem.theme.OrientationKt.byOrientation.1.INSTANCE = new com.kakao.kandinsky.designsystem.theme.OrientationKt.byOrientation.1();
            }

            public com.kakao.kandinsky.designsystem.theme.OrientationKt.byOrientation.1() {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                A.checkNotNullParameter(w0, "$this$null");
                ((s)o0).startReplaceGroup(0x198E6894);
                ((s)o0).endReplaceGroup();
                return w0;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000*\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/w;", "invoke", "(Landroidx/compose/ui/w;Landroidx/compose/runtime/o;I)Landroidx/compose/ui/w;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.designsystem.theme.OrientationKt.byOrientation.2 extends Lambda implements q {
            public static final com.kakao.kandinsky.designsystem.theme.OrientationKt.byOrientation.2 INSTANCE;

            static {
                com.kakao.kandinsky.designsystem.theme.OrientationKt.byOrientation.2.INSTANCE = new com.kakao.kandinsky.designsystem.theme.OrientationKt.byOrientation.2();
            }

            public com.kakao.kandinsky.designsystem.theme.OrientationKt.byOrientation.2() {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                A.checkNotNullParameter(w0, "$this$null");
                ((s)o0).startReplaceGroup(0xCEF33BDE);
                ((s)o0).endReplaceGroup();
                return w0;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }

    }

    public static final Z0 getLocalOrientation() {
        return OrientationKt.LocalOrientation;
    }

    public static final Orientation getOrientation(o o0, int v) {
        Orientation orientation0;
        ((s)o0).startReplaceGroup(0x37721C50);
        switch(((Configuration)((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalConfiguration())).orientation) {
            case 1: {
                orientation0 = Orientation.Portrait;
                break;
            }
            case 2: {
                orientation0 = Orientation.Landscape;
                break;
            }
            default: {
                orientation0 = Orientation.Landscape;
            }
        }
        ((s)o0).endReplaceGroup();
        return orientation0;
    }
}

