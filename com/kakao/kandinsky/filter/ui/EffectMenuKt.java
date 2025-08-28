package com.kakao.kandinsky.filter.ui;

import U7.l;
import U7.p;
import U7.r;
import W7.d;
import Z.g;
import android.content.Context;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.W0;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import com.kakao.kandinsky.core.kdphoto.Effect;
import com.kakao.kandinsky.designsystem.common.ItemSliderKt;
import com.kakao.kandinsky.filter.contract.EffectMenu;
import com.kakao.kandinsky.filter.contract.MenuKt;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001A5\u0010\u0007\u001A\u00020\u00052\u0006\u0010\u0001\u001A\u00020\u00002\b\u0010\u0003\u001A\u0004\u0018\u00010\u00022\u0012\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/Effect;", "effect", "Lcom/kakao/kandinsky/filter/contract/EffectMenu;", "selectedMenu", "Lkotlin/Function1;", "Lkotlin/L;", "onClickEffectMenu", "EffectMenu", "(Lcom/kakao/kandinsky/core/kdphoto/Effect;Lcom/kakao/kandinsky/filter/contract/EffectMenu;LU7/l;Landroidx/compose/runtime/o;I)V", "filter_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class EffectMenuKt {
    public static final void EffectMenu(Effect effect0, EffectMenu effectMenu0, l l0, o o0, int v) {
        A.checkNotNullParameter(effect0, "effect");
        A.checkNotNullParameter(l0, "onClickEffectMenu");
        o o1 = ((s)o0).startRestartGroup(1025395266);
        int v1 = (v & 14) == 0 ? (((s)o1).changed(effect0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (((s)o1).changed(effectMenu0) ? 0x20 : 16);
        }
        if((v & 0x380) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v1 & 731) != 0x92 || !((s)o1).getSkipping()) {
            Context context0 = (Context)((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalContext());
            int v2 = MenuKt.getEffectMenuList().size();
            int v3 = s0.indexOf(MenuKt.getEffectMenuList(), effectMenu0);
            ((s)o1).startReplaceGroup(0x3B6BBC8C);
            Object object0 = ((s)o1).rememberedValue();
            if((v1 & 0x380) == 0x100 || object0 == o.Companion.getEmpty()) {
                object0 = new p(l0) {
                    final l $onClickEffectMenu;

                    {
                        this.$onClickEffectMenu = l0;
                        super(2);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        this.invoke(((Boolean)object0).booleanValue(), ((Number)object1).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(boolean z, int v) {
                        Object object0 = MenuKt.getEffectMenuList().get(v);
                        this.$onClickEffectMenu.invoke(object0);
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            ((s)o1).endReplaceGroup();
            ItemSliderKt.ItemSlider(null, v2, v3, ((p)object0), new l(context0) {
                final Context $context;

                {
                    this.$context = context0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((Number)object0).intValue());
                }

                public final String invoke(int v) {
                    int v1 = ((EffectMenu)MenuKt.getEffectMenuList().get(v)).getTitle();
                    String s = this.$context.getString(v1);
                    A.checkNotNullExpressionValue(s, "getString(...)");
                    return s;
                }
            }, b.rememberComposableLambda(0xB82611B1, true, new r(effect0) {
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
                public final class WhenMappings {
                    public static final int[] $EnumSwitchMapping$0;

                    static {
                        int[] arr_v = new int[EffectMenu.values().length];
                        try {
                            arr_v[EffectMenu.Brightness.ordinal()] = 1;
                        }
                        catch(NoSuchFieldError unused_ex) {
                        }
                        try {
                            arr_v[EffectMenu.Contrast.ordinal()] = 2;
                        }
                        catch(NoSuchFieldError unused_ex) {
                        }
                        try {
                            arr_v[EffectMenu.Saturation.ordinal()] = 3;
                        }
                        catch(NoSuchFieldError unused_ex) {
                        }
                        try {
                            arr_v[EffectMenu.Temperature.ordinal()] = 4;
                        }
                        catch(NoSuchFieldError unused_ex) {
                        }
                        try {
                            arr_v[EffectMenu.Vignette.ordinal()] = 5;
                        }
                        catch(NoSuchFieldError unused_ex) {
                        }
                        WhenMappings.$EnumSwitchMapping$0 = arr_v;
                    }
                }

                final Effect $effect;

                {
                    this.$effect = effect0;
                    super(4);
                }

                @Override  // U7.r
                public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                    this.invoke(((Boolean)object0).booleanValue(), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(boolean z, int v, o o0, int v1) {
                    long v4;
                    float f;
                    int v2 = (v1 & 14) == 0 ? v1 | (((s)o0).changed(z) ? 4 : 2) : v1;
                    if((v1 & 0x70) == 0) {
                        v2 |= (((s)o0).changed(v) ? 0x20 : 16);
                    }
                    if((v2 & 731) == 0x92 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    EffectMenu effectMenu0 = (EffectMenu)MenuKt.getEffectMenuList().get(v);
                    int v3 = WhenMappings.$EnumSwitchMapping$0[effectMenu0.ordinal()];
                    switch(v3) {
                        case 1: {
                            f = this.$effect.getBrightness();
                            break;
                        }
                        case 2: {
                            f = this.$effect.getContrast();
                            break;
                        }
                        case 3: {
                            f = this.$effect.getSaturation();
                            break;
                        }
                        case 4: {
                            f = this.$effect.getTemperature();
                            break;
                        }
                        default: {
                            if(v3 != 5) {
                                throw new NoWhenBranchMatchedException();
                            }
                            f = this.$effect.getVignette();
                            break;
                        }
                    }
                    float f1 = ((Number)effectMenu0.getRange().getEndInclusive()).floatValue() * f;
                    if(z && f1 != 0.0f) {
                        ((s)o0).startReplaceGroup(0xE9B56052);
                        String s = String.valueOf(d.roundToInt(f1));
                        k0 k00 = W0.INSTANCE.getTypography(((s)o0), W0.$stable).getHeadlineMedium();
                        TextKt.Text--4IGK_g(s, null, W0.INSTANCE.getColorScheme(((s)o0), W0.$stable).getSecondary-0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k00, ((s)o0), 0, 0, 0xFFFA);
                        ((s)o0).endReplaceGroup();
                        return;
                    }
                    ((s)o0).startReplaceGroup(-373989034);
                    Painter painter0 = g.painterResource(effectMenu0.getIcon(), ((s)o0), 0);
                    w w0 = SizeKt.size-3ABfNKs(w.Companion, 28.0f);
                    if(f1 == 0.0f) {
                        ((s)o0).startReplaceGroup(0xE9B5624D);
                        v4 = W0.INSTANCE.getColorScheme(((s)o0), W0.$stable).getSecondary-0d7_KjU();
                    }
                    else {
                        ((s)o0).startReplaceGroup(0xE9B5628A);
                        v4 = W0.INSTANCE.getColorScheme(((s)o0), W0.$stable).getPrimary-0d7_KjU();
                    }
                    ((s)o0).endReplaceGroup();
                    IconKt.Icon-ww6aTOc(painter0, null, w0, v4, ((s)o0), 440, 0);
                    ((s)o0).endReplaceGroup();
                }
            }, ((s)o1), 54), null, ((s)o1), 0x30000, 65);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(effect0, effectMenu0, l0, v) {
                final int $$changed;
                final Effect $effect;
                final l $onClickEffectMenu;
                final EffectMenu $selectedMenu;

                {
                    this.$effect = effect0;
                    this.$selectedMenu = effectMenu0;
                    this.$onClickEffectMenu = l0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    EffectMenuKt.EffectMenu(this.$effect, this.$selectedMenu, this.$onClickEffectMenu, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }
}

