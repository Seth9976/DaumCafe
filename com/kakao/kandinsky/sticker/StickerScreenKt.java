package com.kakao.kandinsky.sticker;

import D8.e;
import U7.a;
import U7.l;
import U7.p;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.lifecycle.compose.FlowExtKt;
import com.kakao.kandinsky.base.ConsumeKDEventKt;
import com.kakao.kandinsky.designsystem.common.RotatableScreenKt;
import com.kakao.kandinsky.sticker.contract.StickerGroup;
import com.kakao.kandinsky.sticker.contract.StickerUiModel;
import com.kakao.kandinsky.sticker.ui.StickerListKt;
import com.kakao.kandinsky.sticker.ui.StickerTabBarKt;
import com.kakao.kdtracker.KDTracker;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001A9\u0010\b\u001A\u00020\u00042\u0006\u0010\u0001\u001A\u00020\u00002\u0012\u0010\u0005\u001A\u000E\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\f²\u0006\f\u0010\u000B\u001A\u00020\n8\nX\u008A\u0084\u0002"}, d2 = {"Lcom/kakao/kandinsky/sticker/StickerViewModel;", "viewModel", "Lkotlin/Function1;", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "Lkotlin/L;", "onConfirm", "Lkotlin/Function0;", "goHomeState", "StickerScreen", "(Lcom/kakao/kandinsky/sticker/StickerViewModel;LU7/l;LU7/a;Landroidx/compose/runtime/o;I)V", "Lcom/kakao/kandinsky/sticker/contract/StickerUiModel;", "uiState", "sticker_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class StickerScreenKt {
    public static final void StickerScreen(StickerViewModel stickerViewModel0, l l0, a a0, o o0, int v) {
        A.checkNotNullParameter(stickerViewModel0, "viewModel");
        A.checkNotNullParameter(l0, "onConfirm");
        A.checkNotNullParameter(a0, "goHomeState");
        o o1 = ((s)o0).startRestartGroup(-1021851481);
        int v1 = (v & 14) == 0 ? (((s)o1).changed(stickerViewModel0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v & 0x380) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v1 & 731) != 0x92 || !((s)o1).getSkipping()) {
            a2 a20 = FlowExtKt.collectAsStateWithLifecycle(stickerViewModel0.getUiState(), null, null, null, o1, 8, 7);
            ((s)o1).startReplaceGroup(0x9243E06);
            boolean z = ((s)o1).changed(a20);
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new a(a20) {
                    final a2 $uiState$delegate;

                    {
                        this.$uiState$delegate = a20;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        StickerScreenKt.access$StickerScreen$lambda$0(this.$uiState$delegate).getOnFinish().invoke();
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            ((s)o1).endReplaceGroup();
            BackHandlerKt.BackHandler(false, ((a)object0), ((s)o1), 0, 1);
            RotatableScreenKt.RotatableScreen-FHprtrg(null, null, StickerScreenKt.StickerScreen$lambda$0(a20).getOnChangedContentBounds(), null, 0L, b.rememberComposableLambda(0xEA170CC7, true, new p(a20) {
                final a2 $uiState$delegate;

                {
                    this.$uiState$delegate = a20;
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
                    e e0 = StickerScreenKt.access$StickerScreen$lambda$0(this.$uiState$delegate).getGroupList();
                    StickerGroup stickerGroup0 = StickerScreenKt.access$StickerScreen$lambda$0(this.$uiState$delegate).getSelectStickerGroup();
                    ((s)o0).startReplaceGroup(0xE0D31454);
                    boolean z = ((s)o0).changed(this.$uiState$delegate);
                    a2 a20 = this.$uiState$delegate;
                    Object object0 = ((s)o0).rememberedValue();
                    if(z || object0 == o.Companion.getEmpty()) {
                        object0 = new l() {
                            final a2 $uiState$delegate;

                            {
                                this.$uiState$delegate = a20;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((StickerGroup)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(StickerGroup stickerGroup0) {
                                A.checkNotNullParameter(stickerGroup0, "it");
                                String s = stickerGroup0.getName();
                                KDTracker.clickEvent$default(KDTracker.INSTANCE, "sticker-tab", s, null, null, 12, null);
                                StickerScreenKt.access$StickerScreen$lambda$0(this.$uiState$delegate).getOnSelectStickerGroup().invoke(stickerGroup0);
                            }
                        };
                        ((s)o0).updateRememberedValue(object0);
                    }
                    ((s)o0).endReplaceGroup();
                    ((s)o0).startReplaceGroup(0xE0D31567);
                    boolean z1 = ((s)o0).changed(this.$uiState$delegate);
                    a2 a21 = this.$uiState$delegate;
                    Object object1 = ((s)o0).rememberedValue();
                    if(z1 || object1 == o.Companion.getEmpty()) {
                        object1 = new a() {
                            final a2 $uiState$delegate;

                            {
                                this.$uiState$delegate = a20;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                this.invoke();
                                return L.INSTANCE;
                            }

                            public final void invoke() {
                                KDTracker.clickEvent$default(KDTracker.INSTANCE, "sticker-tab", "removeall", null, null, 12, null);
                                StickerScreenKt.access$StickerScreen$lambda$0(this.$uiState$delegate).getOnClickRemoveAll().invoke();
                            }
                        };
                        ((s)o0).updateRememberedValue(object1);
                    }
                    ((s)o0).endReplaceGroup();
                    ((s)o0).startReplaceGroup(0xE0D31630);
                    boolean z2 = ((s)o0).changed(this.$uiState$delegate);
                    a2 a22 = this.$uiState$delegate;
                    Object object2 = ((s)o0).rememberedValue();
                    if(z2 || object2 == o.Companion.getEmpty()) {
                        object2 = new a() {
                            final a2 $uiState$delegate;

                            {
                                this.$uiState$delegate = a20;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                this.invoke();
                                return L.INSTANCE;
                            }

                            public final void invoke() {
                                KDTracker.clickEvent$default(KDTracker.INSTANCE, "footer", "complete-sticker", null, null, 12, null);
                                StickerScreenKt.access$StickerScreen$lambda$0(this.$uiState$delegate).getOnFinish().invoke();
                            }
                        };
                        ((s)o0).updateRememberedValue(object2);
                    }
                    ((s)o0).endReplaceGroup();
                    StickerTabBarKt.StickerTabBar(e0, stickerGroup0, ((l)object0), ((a)object1), ((a)object2), ((s)o0), 0);
                    StickerListKt.StickerList(StickerScreenKt.access$StickerScreen$lambda$0(this.$uiState$delegate).getItemList(), StickerScreenKt.access$StickerScreen$lambda$0(this.$uiState$delegate).getSelectStickerGroup().getSizeType(), StickerScreenKt.access$StickerScreen$lambda$0(this.$uiState$delegate).getAddSticker(), ((s)o0), 0);
                }
            }, ((s)o1), 54), ((s)o1), 0x30000, 27);
            ConsumeKDEventKt.ConsumeEvent(stickerViewModel0.getEvent(), l0, a0, ((s)o1), v1 & 0x70 | 8 | v1 & 0x380);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(stickerViewModel0, l0, a0, v) {
                final int $$changed;
                final a $goHomeState;
                final l $onConfirm;
                final StickerViewModel $viewModel;

                {
                    this.$viewModel = stickerViewModel0;
                    this.$onConfirm = l0;
                    this.$goHomeState = a0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    StickerScreenKt.StickerScreen(this.$viewModel, this.$onConfirm, this.$goHomeState, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final StickerUiModel StickerScreen$lambda$0(a2 a20) {
        return (StickerUiModel)a20.getValue();
    }

    public static final StickerUiModel access$StickerScreen$lambda$0(a2 a20) {
        return StickerScreenKt.StickerScreen$lambda$0(a20);
    }
}

