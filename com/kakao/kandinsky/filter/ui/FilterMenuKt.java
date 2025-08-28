package com.kakao.kandinsky.filter.ui;

import U7.l;
import U7.p;
import U7.q;
import U7.r;
import W7.d;
import android.graphics.Bitmap;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.W0;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.ProduceStateScopeImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Y0;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.m;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import com.kakao.kandinsky.core.kdphoto.Filter;
import com.kakao.kandinsky.designsystem.common.FunctionStateKt;
import com.kakao.kandinsky.designsystem.common.ItemSliderKt;
import g0.e;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000<\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001Am\u0010\u000F\u001A\u00020\r2\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001A\u00020\u00012\u0006\u0010\u0005\u001A\u00020\u00042*\u0010\u000B\u001A&\b\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00062\u0012\u0010\u000E\u001A\u000E\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\r0\fH\u0001¢\u0006\u0004\b\u000F\u0010\u0010¨\u0006\u0013²\u0006\f\u0010\u0012\u001A\u00020\u00118\nX\u008A\u0084\u0002"}, d2 = {"", "Lcom/kakao/kandinsky/core/kdphoto/Filter;", "filterList", "currentFilter", "", "intensity", "Lkotlin/Function3;", "", "Lkotlin/coroutines/d;", "Landroid/graphics/Bitmap;", "", "getThumbnailBitmap", "Lkotlin/Function1;", "Lkotlin/L;", "onClickFilter", "FilterMenu", "(Ljava/util/List;Lcom/kakao/kandinsky/core/kdphoto/Filter;FLU7/q;LU7/l;Landroidx/compose/runtime/o;I)V", "Lcom/kakao/kandinsky/filter/ui/ImageState;", "imageState", "filter_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class FilterMenuKt {
    public static final void FilterMenu(List list0, Filter filter0, float f, q q0, l l0, o o0, int v) {
        A.checkNotNullParameter(list0, "filterList");
        A.checkNotNullParameter(filter0, "currentFilter");
        A.checkNotNullParameter(q0, "getThumbnailBitmap");
        A.checkNotNullParameter(l0, "onClickFilter");
        o o1 = ((s)o0).startRestartGroup(0xD06262F1);
        ItemSliderKt.ItemSlider(null, list0.size(), list0.indexOf(filter0), FunctionStateKt.skippableLambda(new p(l0, list0) {
            final List $filterList;
            final l $onClickFilter;

            {
                this.$onClickFilter = l0;
                this.$filterList = list0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((Boolean)object0).booleanValue(), ((Number)object1).intValue());
                return L.INSTANCE;
            }

            public final void invoke(boolean z, int v) {
                Object object0 = this.$filterList.get(v);
                this.$onClickFilter.invoke(object0);
            }
        }, o1, 0), FunctionStateKt.skippableReturnLambda(new l(list0) {
            final List $filterList;

            {
                this.$filterList = list0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }

            public final String invoke(int v) {
                return ((Filter)this.$filterList.get(v)).getAlias();
            }
        }, o1, 0), b.rememberComposableLambda(-2042460318, true, new r(f) {
            final float $intensity;

            {
                this.$intensity = f;
                super(4);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                this.invoke(((Boolean)object0).booleanValue(), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                return L.INSTANCE;
            }

            public final void invoke(boolean z, int v, o o0, int v1) {
                int v2 = (v1 & 14) == 0 ? v1 | (((s)o0).changed(z) ? 4 : 2) : v1;
                if((v1 & 0x70) == 0) {
                    v2 |= (((s)o0).changed(v) ? 0x20 : 16);
                }
                if((v2 & 731) == 0x92 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                if(z && v != 0) {
                    String s = String.valueOf(d.roundToInt(this.$intensity * 100.0f));
                    k0 k00 = W0.INSTANCE.getTypography(o0, W0.$stable).getHeadlineMedium();
                    TextKt.Text--4IGK_g(s, null, W0.INSTANCE.getColorScheme(o0, W0.$stable).getSecondary-0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k00, o0, 0, 0, 0xFFFA);
                }
            }
        }, o1, 54), b.rememberComposableLambda(804500131, true, new r(list0, q0) {
            final List $filterList;
            final q $getThumbnailBitmap;

            {
                this.$filterList = list0;
                this.$getThumbnailBitmap = q0;
                super(4);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                this.invoke(((Boolean)object0).booleanValue(), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                return L.INSTANCE;
            }

            public final void invoke(boolean z, int v, o o0, int v1) {
                int v2 = (v1 & 14) == 0 ? v1 | (((s)o0).changed(z) ? 4 : 2) : v1;
                if((v1 & 0x70) == 0) {
                    v2 |= (((s)o0).changed(v) ? 0x20 : 16);
                }
                if((v2 & 731) == 0x92 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                Filter filter0 = (Filter)this.$filterList.get(v);
                int v3 = ((e)((s)o0).consume(CompositionLocalsKt.getLocalDensity())).roundToPx-0680j_4(64.0f);
                com.kakao.kandinsky.filter.ui.FilterMenuKt.FilterMenu.4.imageState.2 filterMenuKt$FilterMenu$4$imageState$20 = new p(filter0, v3, null) {
                    final Filter $filter;
                    final q $getThumbnailBitmap;
                    final int $thumbnailPxSize;
                    private Object L$0;
                    int label;

                    {
                        this.$getThumbnailBitmap = q0;
                        this.$filter = filter0;
                        this.$thumbnailPxSize = v;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new com.kakao.kandinsky.filter.ui.FilterMenuKt.FilterMenu.4.imageState.2(this.$getThumbnailBitmap, this.$filter, this.$thumbnailPxSize, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    public final Object invoke(Y0 y00, kotlin.coroutines.d d0) {
                        return ((com.kakao.kandinsky.filter.ui.FilterMenuKt.FilterMenu.4.imageState.2)this.create(y00, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((Y0)object0), ((kotlin.coroutines.d)object1));
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Y0 y01;
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                kotlin.r.throwOnFailure(object0);
                                Y0 y00 = (Y0)this.L$0;
                                this.L$0 = y00;
                                this.label = 1;
                                Object object2 = this.$getThumbnailBitmap.invoke(this.$filter, O7.a.boxInt(this.$thumbnailPxSize), this);
                                if(object2 == object1) {
                                    return object1;
                                }
                                y01 = y00;
                                object0 = object2;
                                break;
                            }
                            case 1: {
                                y01 = (Y0)this.L$0;
                                kotlin.r.throwOnFailure(object0);
                                break;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        Failed imageState$Failed0 = ((Bitmap)object0) == null ? Failed.INSTANCE : new Success(((Bitmap)object0));
                        ((ProduceStateScopeImpl)y01).setValue(imageState$Failed0);
                        return L.INSTANCE;
                    }
                };
                a2 a20 = N1.produceState(Loading.INSTANCE, filter0, filterMenuKt$FilterMenu$4$imageState$20, ((s)o0), 0x206);
                ((s)o0).startReplaceGroup(0xB7BA7BDD);
                ImageState imageState0 = com.kakao.kandinsky.filter.ui.FilterMenuKt.FilterMenu.4.invoke$lambda$1(a20);
                ((s)o0).startReplaceGroup(0xB7BA7BF8);
                if(imageState0 instanceof Success) {
                    ImageKt.Image-5h-nEew(m.asImageBitmap(((Success)imageState0).getBitmap()), null, SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null), null, B.Companion.getCrop(), 0.0f, null, 0, ((s)o0), 25016, 0xE8);
                }
                ((s)o0).endReplaceGroup();
                ((s)o0).endReplaceGroup();
                if(z) {
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null), b0.copy-wmQWz5c$default(W0.INSTANCE.getColorScheme(((s)o0), W0.$stable).getScrim-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), ((s)o0), 0);
                }
            }

            private static final ImageState invoke$lambda$1(a2 a20) {
                return (ImageState)a20.getValue();
            }
        }, o1, 54), o1, 0x1B0000, 1);
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(list0, filter0, f, q0, l0, v) {
                final int $$changed;
                final Filter $currentFilter;
                final List $filterList;
                final q $getThumbnailBitmap;
                final float $intensity;
                final l $onClickFilter;

                {
                    this.$filterList = list0;
                    this.$currentFilter = filter0;
                    this.$intensity = f;
                    this.$getThumbnailBitmap = q0;
                    this.$onClickFilter = l0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    FilterMenuKt.FilterMenu(this.$filterList, this.$currentFilter, this.$intensity, this.$getThumbnailBitmap, this.$onClickFilter, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }
}

