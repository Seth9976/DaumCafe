package com.kakao.kandinsky.crop.ui;

import U7.l;
import U7.p;
import android.content.Context;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.kakao.kandinsky.crop.contract.CropRatioType;
import com.kakao.kandinsky.crop.contract.CropRatioTypeKt;
import com.kakao.kandinsky.designsystem.common.ItemSliderKt;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001A+\u0010\u0005\u001A\u00020\u00032\u0006\u0010\u0001\u001A\u00020\u00002\u0012\u0010\u0004\u001A\u000E\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/kandinsky/crop/contract/CropRatioType;", "currentCropRatioType", "Lkotlin/Function1;", "Lkotlin/L;", "onClickRatioType", "CropMenu", "(Lcom/kakao/kandinsky/crop/contract/CropRatioType;LU7/l;Landroidx/compose/runtime/o;I)V", "crop_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class CropMenuKt {
    public static final void CropMenu(CropRatioType cropRatioType0, l l0, o o0, int v) {
        A.checkNotNullParameter(cropRatioType0, "currentCropRatioType");
        A.checkNotNullParameter(l0, "onClickRatioType");
        o o1 = ((s)o0).startRestartGroup(1590567236);
        int v1 = (v & 14) == 0 ? (((s)o1).changed(cropRatioType0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v1 & 91) != 18 || !((s)o1).getSkipping()) {
            Context context0 = (Context)((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalContext());
            int v2 = CropRatioTypeKt.getCropRatioTypeList().size();
            int v3 = CropRatioTypeKt.getCropRatioTypeList().indexOf(cropRatioType0);
            ((s)o1).startReplaceGroup(0xD148AE2B);
            Object object0 = ((s)o1).rememberedValue();
            if((v1 & 0x70) == 0x20 || object0 == o.Companion.getEmpty()) {
                object0 = new p(l0) {
                    final l $onClickRatioType;

                    {
                        this.$onClickRatioType = l0;
                        super(2);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        this.invoke(((Boolean)object0).booleanValue(), ((Number)object1).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(boolean z, int v) {
                        if(!z) {
                            Object object0 = CropRatioTypeKt.getCropRatioTypeList().get(v);
                            this.$onClickRatioType.invoke(object0);
                        }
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
                    int v1 = ((CropRatioType)CropRatioTypeKt.getCropRatioTypeList().get(v)).getNameRes();
                    String s = this.$context.getString(v1);
                    A.checkNotNullExpressionValue(s, "getString(...)");
                    return s;
                }
            }, ComposableSingletons.CropMenuKt.INSTANCE.getLambda-1$crop_release(), null, ((s)o1), 0x30000, 65);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(cropRatioType0, l0, v) {
                final int $$changed;
                final CropRatioType $currentCropRatioType;
                final l $onClickRatioType;

                {
                    this.$currentCropRatioType = cropRatioType0;
                    this.$onClickRatioType = l0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    CropMenuKt.CropMenu(this.$currentCropRatioType, this.$onClickRatioType, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }
}

