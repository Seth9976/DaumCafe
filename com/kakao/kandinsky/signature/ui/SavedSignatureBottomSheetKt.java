package com.kakao.kandinsky.signature.ui;

import B.e;
import B.j;
import B.k;
import U7.l;
import U7.p;
import U7.q;
import U7.r;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.D;
import androidx.compose.foundation.layout.E;
import androidx.compose.foundation.layout.G;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.p1;
import androidx.compose.foundation.layout.t;
import androidx.compose.foundation.layout.w1;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridIntervalContent;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.grid.LazyGridStateKt;
import androidx.compose.foundation.lazy.grid.c;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.W0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.I;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.draw.a;
import androidx.compose.ui.draw.f;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import com.google.common.base.z;
import com.kakao.kandinsky.base.ui.KDAsyncImageKt;
import com.kakao.kandinsky.core.kdphoto.Signature.Image;
import com.kakao.kandinsky.core.kdphoto.Signature.Text;
import com.kakao.kandinsky.core.kdphoto.Signature;
import com.kakao.kandinsky.core.kdphoto.TextData;
import com.kakao.kandinsky.designsystem.common.KDButtonKt;
import com.kakao.kandinsky.designsystem.theme.Orientation;
import com.kakao.kandinsky.designsystem.theme.OrientationKt;
import com.kakao.kandinsky.designsystem.theme.ThemeKt;
import com.kakao.kandinsky.designsystem.util.DpExtensionKt;
import com.kakao.kandinsky.signature.R.string;
import g0.m;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.V;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001A\u000F\u0010\u0001\u001A\u00020\u0000H\u0003¢\u0006\u0004\b\u0001\u0010\u0002\u001AY\u0010\f\u001A\u00020\u00002\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\u0012\u0010\u0007\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00000\u00062\u0012\u0010\t\u001A\u000E\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00000\u00062\u0012\u0010\u000B\u001A\u000E\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00000\u0006H\u0007¢\u0006\u0004\b\f\u0010\r\u001A\u001F\u0010\u0010\u001A\u00020\u00002\u000E\b\u0002\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u00000\u000EH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001AA\u0010\u0016\u001A\u00020\u00002\u0006\u0010\u0013\u001A\u00020\u00122\f\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\u00000\u000E2\f\u0010\t\u001A\b\u0012\u0004\u0012\u00020\u00000\u000E2\f\u0010\u0015\u001A\b\u0012\u0004\u0012\u00020\u00000\u000EH\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001A\u0017\u0010\u001A\u001A\u00020\u00002\u0006\u0010\u0019\u001A\u00020\u0018H\u0003¢\u0006\u0004\b\u001A\u0010\u001B\u001A\u0017\u0010\u001D\u001A\u00020\u00002\u0006\u0010\u0019\u001A\u00020\u001CH\u0003¢\u0006\u0004\b\u001D\u0010\u001E\u001A\u0017\u0010\u001F\u001A\u00020\u00002\u0006\u0010\u0019\u001A\u00020\u001CH\u0003¢\u0006\u0004\b\u001F\u0010\u001E¨\u0006 "}, d2 = {"Lkotlin/L;", "PreviewSavedSignatureBottomSheet", "(Landroidx/compose/runtime/o;I)V", "", "Lcom/kakao/kandinsky/core/kdphoto/Signature;", "histories", "Lkotlin/Function1;", "onSelect", "", "onClickDelete", "", "onDismiss", "SavedSignatureBottomSheet", "(Ljava/util/List;LU7/l;LU7/l;LU7/l;Landroidx/compose/runtime/o;I)V", "Lkotlin/Function0;", "onCancel", "TopBar", "(LU7/a;Landroidx/compose/runtime/o;II)V", "", "label", "onClick", "content", "SignatureContainer", "(Ljava/lang/String;LU7/a;LU7/a;LU7/p;Landroidx/compose/runtime/o;I)V", "Lcom/kakao/kandinsky/core/kdphoto/Signature$Image;", "signature", "ImageType", "(Lcom/kakao/kandinsky/core/kdphoto/Signature$Image;Landroidx/compose/runtime/o;I)V", "Lcom/kakao/kandinsky/core/kdphoto/Signature$Text;", "TextType", "(Lcom/kakao/kandinsky/core/kdphoto/Signature$Text;Landroidx/compose/runtime/o;I)V", "WatermarkType", "signature_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class SavedSignatureBottomSheetKt {
    private static final void ImageType(Image signature$Image0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xE9AD40F3);
        if((((v & 14) == 0 ? (((s)o1).changed(signature$Image0) ? 4 : 2) | v : v) & 11) != 2 || !((s)o1).getSkipping()) {
            KDAsyncImageKt.AsyncImage(signature$Image0.getUri(), false, null, SizeKt.fillMaxSize$default(PaddingKt.padding-VpY3zN4(a.alpha(w.Companion, signature$Image0.getAlpha() / 100.0f), 50.0f, 30.0f), 0.0f, 1, null), null, B.Companion.getFit(), o1, 0x30180, 18);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(signature$Image0, v) {
                final int $$changed;
                final Image $signature;

                {
                    this.$signature = signature$Image0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SavedSignatureBottomSheetKt.access$ImageType(this.$signature, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final void PreviewSavedSignatureBottomSheet(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x2820AE98);
        if(v != 0 || !((s)o1).getSkipping()) {
            ThemeKt.KandinskyTheme(ComposableSingletons.SavedSignatureBottomSheetKt.INSTANCE.getLambda-1$signature_release(), o1, 6);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v) {
                final int $$changed;

                {
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SavedSignatureBottomSheetKt.access$PreviewSavedSignatureBottomSheet(o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void SavedSignatureBottomSheet(List list0, l l0, l l1, l l2, o o0, int v) {
        A.checkNotNullParameter(list0, "histories");
        A.checkNotNullParameter(l0, "onSelect");
        A.checkNotNullParameter(l1, "onClickDelete");
        A.checkNotNullParameter(l2, "onDismiss");
        o o1 = ((s)o0).startRestartGroup(0xFDF371B1);
        Object object0 = ((s)o1).rememberedValue();
        if(object0 == o.Companion.getEmpty()) {
            object0 = e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, ((s)o1)), ((s)o1));
        }
        V v1 = ((I)object0).getCoroutineScope();
        SheetState sheetState0 = ModalBottomSheetKt.rememberModalBottomSheetState(true, null, ((s)o1), 6, 2);
        LazyGridState lazyGridState0 = LazyGridStateKt.rememberLazyGridState(0, 0, ((s)o1), 0, 3);
        int v2 = ((s)o1).consume(OrientationKt.getLocalOrientation()) == Orientation.Portrait ? 1 : 2;
        ((s)o1).startMovableGroup(0x573076A8, ((s)o1).consume(OrientationKt.getLocalOrientation()));
        long v3 = W0.INSTANCE.getColorScheme(((s)o1), W0.$stable).getScrim-0d7_KjU();
        long v4 = W0.INSTANCE.getColorScheme(((s)o1), W0.$stable).getInverseSurface-0d7_KjU();
        j j0 = k.RoundedCornerShape-a9UjIt4$default(12.0f, 12.0f, 0.0f, 0.0f, 12, null);
        com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.SavedSignatureBottomSheet.1 savedSignatureBottomSheetKt$SavedSignatureBottomSheet$10 = new U7.a(v1, sheetState0, l2) {
            final V $coroutine;
            final l $onDismiss;
            final SheetState $sheetState;

            {
                this.$coroutine = v0;
                this.$sheetState = sheetState0;
                this.$onDismiss = l0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                SavedSignatureBottomSheetKt.access$SavedSignatureBottomSheet$dismiss(this.$coroutine, this.$sheetState, this.$onDismiss, true);
            }
        };
        androidx.compose.runtime.internal.a a0 = b.rememberComposableLambda(0x221977B, true, new q(v2, lazyGridState0, v1, sheetState0, l2, list0, l1, l0) {
            final V $coroutine;
            final int $countPerRow;
            final LazyGridState $gridState;
            final List $histories;
            final l $onClickDelete;
            final l $onDismiss;
            final l $onSelect;
            final SheetState $sheetState;

            {
                this.$countPerRow = v;
                this.$gridState = lazyGridState0;
                this.$coroutine = v1;
                this.$sheetState = sheetState0;
                this.$onDismiss = l0;
                this.$histories = list0;
                this.$onClickDelete = l1;
                this.$onSelect = l2;
                super(3);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.invoke(((G)object0), ((o)object1), ((Number)object2).intValue());
                return L.INSTANCE;
            }

            public final void invoke(G g0, o o0, int v) {
                A.checkNotNullParameter(g0, "$this$ModalBottomSheet");
                if((((v & 14) == 0 ? v | (((s)o0).changed(g0) ? 4 : 2) : v) & 91) == 18 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                SavedSignatureBottomSheetKt.access$TopBar(new U7.a(this.$sheetState, this.$onDismiss) {
                    final V $coroutine;
                    final l $onDismiss;
                    final SheetState $sheetState;

                    {
                        this.$coroutine = v0;
                        this.$sheetState = sheetState0;
                        this.$onDismiss = l0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        SavedSignatureBottomSheetKt.access$SavedSignatureBottomSheet$dismiss(this.$coroutine, this.$sheetState, this.$onDismiss, true);
                    }
                }, o0, 0, 0);
                w w0 = G.weight$default(g0, PaddingKt.padding-qDBjuR0$default(w.Companion, 20.0f, 0.0f, 20.0f, 20.0f, 2, null), 1.0f, false, 2, null);
                t t0 = Arrangement.INSTANCE.spacedBy-0680j_4(8.0f);
                t t1 = Arrangement.INSTANCE.spacedBy-0680j_4(8.0f);
                c c0 = new c(this.$countPerRow);
                com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.SavedSignatureBottomSheet.3.2 savedSignatureBottomSheetKt$SavedSignatureBottomSheet$3$20 = new l(this.$onClickDelete, this.$onSelect, this.$coroutine, this.$sheetState, this.$onDismiss) {
                    final V $coroutine;
                    final List $histories;
                    final l $onClickDelete;
                    final l $onDismiss;
                    final l $onSelect;
                    final SheetState $sheetState;

                    {
                        this.$histories = list0;
                        this.$onClickDelete = l0;
                        this.$onSelect = l1;
                        this.$coroutine = v0;
                        this.$sheetState = sheetState0;
                        this.$onDismiss = l2;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((LazyGridScope)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(LazyGridScope lazyGridScope0) {
                        A.checkNotNullParameter(lazyGridScope0, "$this$LazyVerticalGrid");
                        com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.SavedSignatureBottomSheet.3.2.invoke..inlined.items.default.4 savedSignatureBottomSheetKt$SavedSignatureBottomSheet$3$2$invoke$$inlined$items$default$40 = new l(this.$histories) {
                            final l $contentType;
                            final List $items;

                            {
                                this.$contentType = l0;
                                this.$items = list0;
                                super(1);
                            }

                            public final Object invoke(int v) {
                                Object object0 = this.$items.get(v);
                                return this.$contentType.invoke(object0);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                return this.invoke(((Number)object0).intValue());
                            }
                        };
                        androidx.compose.runtime.internal.a a0 = b.composableLambdaInstance(0x29B3C0FE, true, new r(this.$onClickDelete, this.$onSelect, this.$coroutine, this.$sheetState, this.$onDismiss) {
                            final V $coroutine$inlined;
                            final List $items;
                            final l $onClickDelete$inlined;
                            final l $onDismiss$inlined;
                            final l $onSelect$inlined;
                            final SheetState $sheetState$inlined;

                            {
                                this.$items = list0;
                                this.$onClickDelete$inlined = l0;
                                this.$onSelect$inlined = l1;
                                this.$coroutine$inlined = v0;
                                this.$sheetState$inlined = sheetState0;
                                this.$onDismiss$inlined = l2;
                                super(4);
                            }

                            @Override  // U7.r
                            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                                this.invoke(((androidx.compose.foundation.lazy.grid.o)object0), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                                return L.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.lazy.grid.o o0, int v, o o1, int v1) {
                                int v3;
                                int v2 = (v1 & 6) == 0 ? (((s)o1).changed(o0) ? 4 : 2) | v1 : v1;
                                if((v1 & 0x30) == 0) {
                                    v2 |= (((s)o1).changed(v) ? 0x20 : 16);
                                }
                                if((v2 & 0x93) == 0x92 && ((s)o1).getSkipping()) {
                                    ((s)o1).skipToGroupEnd();
                                    return;
                                }
                                Signature signature0 = (Signature)this.$items.get(v);
                                if(signature0 instanceof Image) {
                                    v3 = string.saved_signature_image_type;
                                }
                                else if(signature0 instanceof Text) {
                                    v3 = string.saved_signature_text_type;
                                }
                                else {
                                    throw new NoWhenBranchMatchedException();
                                }
                                String s = Z.k.stringResource(v3, o1, 0);
                                com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.SavedSignatureBottomSheet.3.2.1.1 savedSignatureBottomSheetKt$SavedSignatureBottomSheet$3$2$1$10 = new com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.SavedSignatureBottomSheet.3.2.1.1(this.$onSelect$inlined, signature0, this.$coroutine$inlined, this.$sheetState$inlined, this.$onDismiss$inlined);
                                ((s)o1).startReplaceGroup(0xBD2F6A0C);
                                boolean z = ((s)o1).changed(this.$onClickDelete$inlined);
                                boolean z1 = ((s)o1).changed(signature0);
                                Object object0 = ((s)o1).rememberedValue();
                                if((z | z1) != 0 || object0 == o.Companion.getEmpty()) {
                                    object0 = new com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.SavedSignatureBottomSheet.3.2.1.2.1(this.$onClickDelete$inlined, signature0);
                                    ((s)o1).updateRememberedValue(object0);
                                }
                                ((s)o1).endReplaceGroup();
                                SavedSignatureBottomSheetKt.access$SignatureContainer(s, savedSignatureBottomSheetKt$SavedSignatureBottomSheet$3$2$1$10, ((U7.a)object0), b.rememberComposableLambda(0x66D41664, true, new com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.SavedSignatureBottomSheet.3.2.1.3(signature0), ((s)o1), 54), ((s)o1), 0xC00);
                            }
                        });
                        ((LazyGridIntervalContent)lazyGridScope0).items(this.$histories.size(), null, null, savedSignatureBottomSheetKt$SavedSignatureBottomSheet$3$2$invoke$$inlined$items$default$40, a0);

                        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                        final class com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.SavedSignatureBottomSheet.3.2.1.1 extends Lambda implements U7.a {
                            final V $coroutine;
                            final l $onDismiss;
                            final l $onSelect;
                            final SheetState $sheetState;
                            final Signature $signature;

                            public com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.SavedSignatureBottomSheet.3.2.1.1(l l0, Signature signature0, V v0, SheetState sheetState0, l l1) {
                                this.$onSelect = l0;
                                this.$signature = signature0;
                                this.$coroutine = v0;
                                this.$sheetState = sheetState0;
                                this.$onDismiss = l1;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                this.invoke();
                                return L.INSTANCE;
                            }

                            public final void invoke() {
                                this.$onSelect.invoke(this.$signature);
                                SavedSignatureBottomSheetKt.access$SavedSignatureBottomSheet$dismiss(this.$coroutine, this.$sheetState, this.$onDismiss, false);
                            }
                        }


                        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                        final class com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.SavedSignatureBottomSheet.3.2.1.2.1 extends Lambda implements U7.a {
                            final l $onClickDelete;
                            final Signature $signature;

                            public com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.SavedSignatureBottomSheet.3.2.1.2.1(l l0, Signature signature0) {
                                this.$onClickDelete = l0;
                                this.$signature = signature0;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                this.invoke();
                                return L.INSTANCE;
                            }

                            public final void invoke() {
                                Integer integer0 = this.$signature.getNo();
                                this.$onClickDelete.invoke(integer0);
                            }
                        }


                        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                        final class com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.SavedSignatureBottomSheet.3.2.1.3 extends Lambda implements p {
                            final Signature $signature;

                            public com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.SavedSignatureBottomSheet.3.2.1.3(Signature signature0) {
                                this.$signature = signature0;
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
                                Signature signature0 = this.$signature;
                                if(signature0 instanceof Image) {
                                    ((s)o0).startReplaceGroup(0xC07A5E74);
                                    SavedSignatureBottomSheetKt.access$ImageType(((Image)this.$signature), ((s)o0), 0);
                                    ((s)o0).endReplaceGroup();
                                    return;
                                }
                                if(signature0 instanceof Text && ((Text)signature0).getWatermark()) {
                                    ((s)o0).startReplaceGroup(0xC07A5EE7);
                                    SavedSignatureBottomSheetKt.access$WatermarkType(((Text)this.$signature), ((s)o0), 0);
                                    ((s)o0).endReplaceGroup();
                                    return;
                                }
                                if(this.$signature instanceof Text) {
                                    ((s)o0).startReplaceGroup(0xC07A5F47);
                                    SavedSignatureBottomSheetKt.access$TextType(((Text)this.$signature), ((s)o0), 0);
                                    ((s)o0).endReplaceGroup();
                                    return;
                                }
                                ((s)o0).startReplaceGroup(0xC07A5F80);
                                ((s)o0).endReplaceGroup();
                            }
                        }


                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0005\u0010\u0000\u001A\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "T", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "androidx/compose/foundation/lazy/grid/LazyGridDslKt$items$1"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
                        public final class com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.SavedSignatureBottomSheet.3.2.invoke..inlined.items.default.1 extends Lambda implements l {
                            public static final com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.SavedSignatureBottomSheet.3.2.invoke..inlined.items.default.1 INSTANCE;

                            static {
                                com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.SavedSignatureBottomSheet.3.2.invoke..inlined.items.default.1.INSTANCE = new com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.SavedSignatureBottomSheet.3.2.invoke..inlined.items.default.1();
                            }

                            public com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.SavedSignatureBottomSheet.3.2.invoke..inlined.items.default.1() {
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                return null;
                            }

                            public final Void invoke(Object object0) [...] // Inlined contents
                        }


                        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u00020\u0004H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "T", "index", "", "invoke", "androidx/compose/foundation/lazy/grid/LazyGridDslKt$items$2"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
                        public final class com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.SavedSignatureBottomSheet.3.2.invoke..inlined.items.default.2 extends Lambda implements l {
                            final List $items;
                            final l $key;

                            public com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.SavedSignatureBottomSheet.3.2.invoke..inlined.items.default.2(l l0, List list0) {
                                this.$key = l0;
                                this.$items = list0;
                                super(1);
                            }

                            public final Object invoke(int v) {
                                Object object0 = this.$items.get(v);
                                return this.$key.invoke(object0);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                return this.invoke(((Number)object0).intValue());
                            }
                        }


                        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\b\u001A\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "Landroidx/compose/foundation/lazy/grid/q;", "", "it", "Landroidx/compose/foundation/lazy/grid/e;", "invoke-_-orMbw", "(Landroidx/compose/foundation/lazy/grid/q;I)J", "androidx/compose/foundation/lazy/grid/LazyGridDslKt$items$3", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                        public final class com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.SavedSignatureBottomSheet.3.2.invoke..inlined.items.default.3 extends Lambda implements p {
                            final List $items;
                            final p $span;

                            public com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.SavedSignatureBottomSheet.3.2.invoke..inlined.items.default.3(p p0, List list0) {
                                this.$span = p0;
                                this.$items = list0;
                                super(2);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return androidx.compose.foundation.lazy.grid.e.box-impl(this.invoke-_-orMbw(((androidx.compose.foundation.lazy.grid.q)object0), ((Number)object1).intValue()));
                            }

                            public final long invoke-_-orMbw(androidx.compose.foundation.lazy.grid.q q0, int v) {
                                Object object0 = this.$items.get(v);
                                return ((androidx.compose.foundation.lazy.grid.e)this.$span.invoke(q0, object0)).unbox-impl();
                            }
                        }

                    }
                };
                LazyGridDslKt.LazyVerticalGrid(c0, w0, this.$gridState, null, false, t0, t1, null, false, savedSignatureBottomSheetKt$SavedSignatureBottomSheet$3$20, o0, 0x1B0000, 408);
            }
        }, ((s)o1), 54);
        ModalBottomSheetKt.ModalBottomSheet-dYc4hso(savedSignatureBottomSheetKt$SavedSignatureBottomSheet$10, null, sheetState0, 0.0f, j0, v4, 0L, 0.0f, v3, null, com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.SavedSignatureBottomSheet.2.INSTANCE, null, a0, ((s)o1), 0x30000000, 0x180, 2250);
        ((s)o1).endMovableGroup();
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(list0, l0, l1, l2, v) {
                final int $$changed;
                final List $histories;
                final l $onClickDelete;
                final l $onDismiss;
                final l $onSelect;

                {
                    this.$histories = list0;
                    this.$onSelect = l0;
                    this.$onClickDelete = l1;
                    this.$onDismiss = l2;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SavedSignatureBottomSheetKt.SavedSignatureBottomSheet(this.$histories, this.$onSelect, this.$onClickDelete, this.$onDismiss, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/foundation/layout/p1;", "invoke", "(Landroidx/compose/runtime/o;I)Landroidx/compose/foundation/layout/p1;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.SavedSignatureBottomSheet.2 extends Lambda implements p {
            public static final com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.SavedSignatureBottomSheet.2 INSTANCE;

            static {
                com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.SavedSignatureBottomSheet.2.INSTANCE = new com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.SavedSignatureBottomSheet.2();
            }

            public com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.SavedSignatureBottomSheet.2() {
                super(2);
            }

            public final p1 invoke(o o0, int v) {
                ((s)o0).startReplaceGroup(0xFD183347);
                p1 p10 = w1.getSafeDrawing(p1.Companion, ((s)o0), 8);
                ((s)o0).endReplaceGroup();
                return p10;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((o)object0), ((Number)object1).intValue());
            }
        }

    }

    private static final void SavedSignatureBottomSheet$dismiss(V v0, SheetState sheetState0, l l0, boolean z) {
        kotlinx.coroutines.l.launch$default(v0, null, null, new p(sheetState0, null) {
            final SheetState $sheetState;
            int label;

            {
                this.$sheetState = sheetState0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.SavedSignatureBottomSheet.dismiss.1(this.$sheetState, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.SavedSignatureBottomSheet.dismiss.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return this.$sheetState.hide(this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null).invokeOnCompletion(new l(sheetState0, l0, z) {
            final boolean $cancel;
            final l $onDismiss;
            final SheetState $sheetState;

            {
                this.$sheetState = sheetState0;
                this.$onDismiss = l0;
                this.$cancel = z;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                if(!this.$sheetState.isVisible()) {
                    this.$onDismiss.invoke(Boolean.valueOf(this.$cancel));
                }
            }
        });
    }

    private static final void SignatureContainer(String s, U7.a a0, U7.a a1, p p0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xC79FA39F);
        int v1 = (v & 14) == 0 ? (((s)o1).changed(s) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v & 0x380) == 0) {
            v1 |= (((s)o1).changedInstance(a1) ? 0x100 : 0x80);
        }
        if((v & 0x1C00) == 0) {
            v1 |= (((s)o1).changedInstance(p0) ? 0x800 : 0x400);
        }
        if((v1 & 5851) != 1170 || !((s)o1).getSkipping()) {
            androidx.compose.ui.t t0 = w.Companion;
            w w0 = ClickableKt.clickable-XHw0xAI$default(f.clip(SizeKt.fillMaxWidth$default(SizeKt.height-3ABfNKs(t0, 150.0f), 0.0f, 1, null), k.RoundedCornerShape-0680j_4(8.0f)), false, null, null, a0, 7, null);
            W0 w00 = W0.INSTANCE;
            int v2 = W0.$stable;
            w w1 = BackgroundKt.background-bw27NRU$default(w0, w00.getColorScheme(o1, v2).getTertiaryContainer-0d7_KjU(), null, 2, null);
            androidx.compose.ui.d d0 = g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getCenter(), false);
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(((s)o1), w1);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
            U7.a a2 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a2);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p1 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                z.w(v3, ((s)o2), v3, p1);
            }
            Updater.set-impl(((s)o2), w2, f1.getSetModifier());
            BoxScopeInstance boxScopeInstance0 = BoxScopeInstance.INSTANCE;
            p0.invoke(((s)o1), ((int)(v1 >> 9 & 14)));
            w w3 = PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.p.border-xT4_qwU(SizeKt.height-3ABfNKs(PaddingKt.padding-3ABfNKs(boxScopeInstance0.align(t0, d0.getTopStart()), 6.0f), 24.0f), 1.0f, w00.getColorScheme(((s)o1), v2).getOnTertiary-0d7_KjU(), k.RoundedCornerShape-0680j_4(4.0f)), 6.0f, 0.0f, 2, null);
            n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getCenter(), false);
            int v4 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((s)o1), 0);
            F f2 = ((s)o1).getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(((s)o1), w3);
            U7.a a3 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a3);
            }
            else {
                ((s)o1).useNode();
            }
            o o3 = Updater.constructor-impl(((s)o1));
            p p2 = z.e(f1, o3, n01, o3, f2);
            if(((s)o3).getInserting() || !A.areEqual(((s)o3).rememberedValue(), v4)) {
                z.w(v4, ((s)o3), v4, p2);
            }
            Updater.set-impl(((s)o3), w4, f1.getSetModifier());
            k0 k00 = w00.getTypography(((s)o1), v2).getBodySmall();
            TextKt.Text--4IGK_g(s, null, w00.getColorScheme(((s)o1), v2).getTertiary-0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k00, ((s)o1), v1 & 14, 0, 0xFFFA);
            ((s)o1).endNode();
            KDButtonKt.KDIconButton(a1, SizeKt.size-3ABfNKs(boxScopeInstance0.align(t0, d0.getTopEnd()), 36.0f), false, null, null, ComposableSingletons.SavedSignatureBottomSheetKt.INSTANCE.getLambda-3$signature_release(), ((s)o1), v1 >> 6 & 14 | 0x30000, 28);
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s, a0, a1, p0, v) {
                final int $$changed;
                final p $content;
                final String $label;
                final U7.a $onClick;
                final U7.a $onClickDelete;

                {
                    this.$label = s;
                    this.$onClick = a0;
                    this.$onClickDelete = a1;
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
                    SavedSignatureBottomSheetKt.access$SignatureContainer(this.$label, this.$onClick, this.$onClickDelete, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final void TextType(Text signature$Text0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(-248947015);
        if((((v & 14) == 0 ? (((s)o1).changed(signature$Text0) ? 4 : 2) | v : v) & 11) != 2 || !((s)o1).getSkipping()) {
            w w0 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null), 50.0f, 30.0f);
            androidx.compose.runtime.internal.a a0 = b.rememberComposableLambda(0x7F80130F, true, new q(signature$Text0) {
                final Text $signature;

                {
                    this.$signature = signature$Text0;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((D)object0), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(D d0, o o0, int v) {
                    A.checkNotNullParameter(d0, "$this$BoxWithConstraints");
                    if((((v & 14) == 0 ? v | (((s)o0).changed(d0) ? 4 : 2) : v) & 91) == 18 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    g0.e e0 = (g0.e)((s)o0).consume(CompositionLocalsKt.getLocalDensity());
                    long v1 = O.s.Size(e0.toPx-0680j_4(((E)d0).getMaxWidth-D9Ej5fM()), e0.toPx-0680j_4(((E)d0).getMaxHeight-D9Ej5fM()));
                    TextData textData0 = this.$signature.getTextData();
                    long v2 = O.r.div-7Ah8Wj8(v1, 0.5f);
                    TextData textData1 = O.r.getWidth-impl(textData0.getBoundsSize-NH-jbRc()) > O.r.getWidth-impl(v2) ? TextData.copy-A15cKkk$default(textData0, null, 0L, 0.0f, 0L, 0.0f, O.s.Size(O.r.getWidth-impl(v2) - O.r.getWidth-impl(textData0.getPadding-NH-jbRc()) * 2.0f, O.r.getHeight-impl(textData0.getContentSize-NH-jbRc()) * 2.0f), 0L, false, false, false, 0, null, 0.0f, 0.0f, 0x3FDF, null) : textData0;
                    ((s)o0).startReplaceGroup(0x7F99CBFA);
                    long v3 = O.r.times-7Ah8Wj8(textData1.getBoundsSize-NH-jbRc(), 0.5f);
                    long v4 = DpExtensionKt.toDpOffset-9KIMszo(O.j.Offset((O.r.getWidth-impl(v1) - O.r.getWidth-impl(v3)) / 2.0f, (O.r.getHeight-impl(v1) - O.r.getHeight-impl(v3)) / 2.0f), ((s)o0), 0);
                    ((s)o0).endReplaceGroup();
                    com.kakao.kandinsky.decoration.TextKt.Text(textData1, 0.5f, OffsetKt.offset-VpY3zN4(w.Companion, m.getX-D9Ej5fM(v4), m.getY-D9Ej5fM(v4)), ((s)o0), 0x30, 0);
                }
            }, o1, 54);
            BoxWithConstraintsKt.BoxWithConstraints(w0, g.Companion.getTopStart(), false, a0, o1, 0xC36, 4);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(signature$Text0, v) {
                final int $$changed;
                final Text $signature;

                {
                    this.$signature = signature$Text0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SavedSignatureBottomSheetKt.access$TextType(this.$signature, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final void TopBar(U7.a a0, o o0, int v, int v1) {
        U7.a a1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x5A0AE895);
        if((v1 & 1) == 0) {
            v2 = (v & 14) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v2 & 11) != 2 || !((s)o1).getSkipping()) {
            a1 = (v1 & 1) == 0 ? a0 : com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.TopBar.1.INSTANCE;
            androidx.compose.ui.t t0 = w.Companion;
            w w0 = SizeKt.fillMaxWidth$default(SizeKt.height-3ABfNKs(t0, 50.0f), 0.0f, 1, null);
            androidx.compose.ui.d d0 = g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(((s)o1), w0);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
            U7.a a2 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a2);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                z.w(v3, ((s)o2), v3, p0);
            }
            Updater.set-impl(((s)o2), w1, f1.getSetModifier());
            ButtonKt.TextButton(a1, PaddingKt.padding-qDBjuR0$default(BoxScopeInstance.INSTANCE.align(t0, d0.getCenterStart()), 4.0f, 0.0f, 0.0f, 0.0f, 14, null), false, null, null, null, null, null, null, ComposableSingletons.SavedSignatureBottomSheetKt.INSTANCE.getLambda-2$signature_release(), ((s)o1), v2 & 14 | 0x30000000, 508);
            w w2 = BoxScopeInstance.INSTANCE.align(t0, d0.getCenter());
            String s = Z.k.stringResource(string.saved_signature_title, ((s)o1), 0);
            k0 k00 = W0.INSTANCE.getTypography(((s)o1), W0.$stable).getHeadlineLarge();
            TextKt.Text--4IGK_g(s, w2, W0.INSTANCE.getColorScheme(((s)o1), W0.$stable).getInverseOnSurface-0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k00, ((s)o1), 0, 0, 0xFFF8);
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
            a1 = a0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a1, v, v1) {
                final int $$changed;
                final int $$default;
                final U7.a $onCancel;

                {
                    this.$onCancel = a0;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SavedSignatureBottomSheetKt.access$TopBar(this.$onCancel, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.TopBar.1 extends Lambda implements U7.a {
            public static final com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.TopBar.1 INSTANCE;

            static {
                com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.TopBar.1.INSTANCE = new com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.TopBar.1();
            }

            public com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt.TopBar.1() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }

    }

    private static final void WatermarkType(Text signature$Text0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x129834FE);
        if((((v & 14) == 0 ? (((s)o1).changed(signature$Text0) ? 4 : 2) | v : v) & 11) != 2 || !((s)o1).getSkipping()) {
            BoxWithConstraintsKt.BoxWithConstraints(f.clipToBounds(SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null)), null, false, b.rememberComposableLambda(-988625304, true, new q(signature$Text0) {
                final Text $signature;

                {
                    this.$signature = signature$Text0;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((D)object0), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(D d0, o o0, int v) {
                    A.checkNotNullParameter(d0, "$this$BoxWithConstraints");
                    if((v & 14) == 0) {
                        v |= (((s)o0).changed(d0) ? 4 : 2);
                    }
                    if((v & 91) == 18 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    g0.e e0 = (g0.e)((s)o0).consume(CompositionLocalsKt.getLocalDensity());
                    O.l l0 = new O.l(0.0f, 0.0f, e0.toPx-0680j_4(((E)d0).getMaxWidth-D9Ej5fM()), e0.toPx-0680j_4(((E)d0).getMaxHeight-D9Ej5fM()) * 2.0f);
                    SignatureDecorationKt.WatermarkSignatureContent(null, this.$signature, l0, ((s)o0), 0, 1);
                }
            }, o1, 54), o1, 0xC06, 6);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(signature$Text0, v) {
                final int $$changed;
                final Text $signature;

                {
                    this.$signature = signature$Text0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SavedSignatureBottomSheetKt.access$WatermarkType(this.$signature, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void access$ImageType(Image signature$Image0, o o0, int v) {
        SavedSignatureBottomSheetKt.ImageType(signature$Image0, o0, v);
    }

    public static final void access$PreviewSavedSignatureBottomSheet(o o0, int v) {
        SavedSignatureBottomSheetKt.PreviewSavedSignatureBottomSheet(o0, v);
    }

    public static final void access$SavedSignatureBottomSheet$dismiss(V v0, SheetState sheetState0, l l0, boolean z) {
        SavedSignatureBottomSheetKt.SavedSignatureBottomSheet$dismiss(v0, sheetState0, l0, z);
    }

    public static final void access$SignatureContainer(String s, U7.a a0, U7.a a1, p p0, o o0, int v) {
        SavedSignatureBottomSheetKt.SignatureContainer(s, a0, a1, p0, o0, v);
    }

    public static final void access$TextType(Text signature$Text0, o o0, int v) {
        SavedSignatureBottomSheetKt.TextType(signature$Text0, o0, v);
    }

    public static final void access$TopBar(U7.a a0, o o0, int v, int v1) {
        SavedSignatureBottomSheetKt.TopBar(a0, o0, v, v1);
    }

    public static final void access$WatermarkType(Text signature$Text0, o o0, int v) {
        SavedSignatureBottomSheetKt.WatermarkType(signature$Text0, o0, v);
    }
}

