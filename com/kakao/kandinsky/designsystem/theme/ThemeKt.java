package com.kakao.kandinsky.designsystem.theme;

import U7.p;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.platform.CompositionLocalsKt;
import g0.e;
import g0.g;
import java.util.Arrays;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001A\u001D\u0010\u0003\u001A\u00020\u00012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lkotlin/Function0;", "Lkotlin/L;", "content", "KandinskyTheme", "(LU7/p;Landroidx/compose/runtime/o;I)V", "designsystem_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class ThemeKt {
    public static final void KandinskyTheme(p p0, o o0, int v) {
        A.checkNotNullParameter(p0, "content");
        o o1 = ((s)o0).startRestartGroup(2011058536);
        if((((v & 14) == 0 ? (((s)o1).changedInstance(p0) ? 4 : 2) | v : v) & 11) != 2 || !((s)o1).getSkipping()) {
            MaterialThemeKt.MaterialTheme(ColorKt.getKandinskyColorScheme(), null, TypeKt.getTypography(), b.rememberComposableLambda(-183007468, true, new p(p0) {
                final p $content;

                {
                    this.$content = p0;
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
                    a1[] arr_a1 = (a1[])h0.listOfNotNull(CompositionLocalsKt.getLocalDensity().provides(g.Density(((e)((s)o0).consume(CompositionLocalsKt.getLocalDensity())).getDensity(), 1.0f))).toArray(new a1[0]);
                    CompositionLocalKt.CompositionLocalProvider(((a1[])Arrays.copyOf(arr_a1, arr_a1.length)), this.$content, ((s)o0), a1.$stable);
                }
            }, o1, 54), o1, 0xD86, 2);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(p0, v) {
                final int $$changed;
                final p $content;

                {
                    this.$content = p0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ThemeKt.KandinskyTheme(this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }
}

