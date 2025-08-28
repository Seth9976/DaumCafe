package com.kakao.kandinsky;

import B.e;
import G0.k;
import U7.a;
import U7.l;
import U7.p;
import a.a0;
import a.b1;
import a.c1;
import a.e1;
import a.f0;
import a.g1;
import a.h1;
import a.i2;
import a.j1;
import a.k0;
import a.l0;
import a.l1;
import a.m1;
import a.n1;
import a.p0;
import a.p1;
import a.q0;
import a.q1;
import a.q;
import a.r0;
import a.s0;
import a.t0;
import a.t;
import a.u;
import a.v0;
import a.v;
import a.w0;
import a.w;
import a.x0;
import a.x;
import a.z0;
import a2.i;
import android.content.ContentResolver;
import android.content.Context;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.view.View;
import android.view.WindowInsetsController;
import androidx.activity.ComponentActivity;
import androidx.activity.W;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.animation.TransitionKt;
import androidx.compose.animation.core.H0;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.N;
import androidx.compose.animation.core.o0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.W0;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.I;
import androidx.compose.runtime.MovableContentKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.view.S1;
import androidx.lifecycle.E0;
import com.google.common.base.z;
import com.kakao.kandinsky.base.ConsumeDialogKt;
import com.kakao.kandinsky.bitmap.usecase.GetBitmapSizeUseCase;
import com.kakao.kandinsky.bitmap.usecase.GetBitmapUseCase;
import com.kakao.kandinsky.border.BorderScreenKt;
import com.kakao.kandinsky.border.BorderViewModel;
import com.kakao.kandinsky.core.filter.repository.FilterRepository;
import com.kakao.kandinsky.core.filter.usecase.DeleteBitmapFilterEngineUseCase;
import com.kakao.kandinsky.core.filter.usecase.GetFilterListUseCase;
import com.kakao.kandinsky.core.filter.usecase.GetFilteredBitmapUseCase;
import com.kakao.kandinsky.core.filter.usecase.GetViewFilterEngineUseCase;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.crop.CropScreenKt;
import com.kakao.kandinsky.crop.CropViewModel;
import com.kakao.kandinsky.delegate.ImageLibraryKt;
import com.kakao.kandinsky.designsystem.common.FunctionStateKt;
import com.kakao.kandinsky.designsystem.theme.OrientationKt;
import com.kakao.kandinsky.filter.FilterScreenKt;
import com.kakao.kandinsky.filter.FilterViewModel;
import com.kakao.kandinsky.filter.contract.FilterIntent.OnActivityDestroy;
import com.kakao.kandinsky.history.KPhotoKey;
import com.kakao.kandinsky.home.HomeScreenKt;
import com.kakao.kandinsky.launcher.Kandinsky;
import com.kakao.kandinsky.launcher.KandinskyInput;
import com.kakao.kandinsky.mosaic.MosaicAndBlurBitmapLoader;
import com.kakao.kandinsky.mosaic.MosaicScreenKt;
import com.kakao.kandinsky.mosaic.MosaicViewModel;
import com.kakao.kandinsky.preview.ImagePreviewKt;
import com.kakao.kandinsky.preview.PreviewAnimator;
import com.kakao.kandinsky.preview.PreviewGestureController;
import com.kakao.kandinsky.preview.PreviewUiState;
import com.kakao.kandinsky.preview.ui.PreviewTextureLoader;
import com.kakao.kandinsky.resize.ReSizeScreenKt;
import com.kakao.kandinsky.resize.ResizeViewModel;
import com.kakao.kandinsky.resize.contract.ResizeIntent.Init;
import com.kakao.kandinsky.selector.MultipleImageSelectorKt;
import com.kakao.kandinsky.selector.SelectorEvent.MultipleSelector;
import com.kakao.kandinsky.selector.SelectorEvent.SingleSelector;
import com.kakao.kandinsky.selector.SelectorEvent;
import com.kakao.kandinsky.selector.SelectorImageDate;
import com.kakao.kandinsky.selector.SingleImageSelectorKt;
import com.kakao.kandinsky.signature.SignatureScreenKt;
import com.kakao.kandinsky.signature.SignatureVieModel;
import com.kakao.kandinsky.signature.database.SignatureDao;
import com.kakao.kandinsky.sticker.StickerScreenKt;
import com.kakao.kandinsky.sticker.StickerViewModel;
import com.kakao.kandinsky.text.TextScreenKt;
import com.kakao.kandinsky.text.TextViewModel;
import com.kakao.kdtracker.KDTracker;
import d.g;
import d.j;
import dagger.internal.d;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.A;
import kotlin.reflect.h;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.e0;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u000E²\u0006\f\u0010\u0005\u001A\u00020\u00048\nX\u008A\u0084\u0002²\u0006\f\u0010\u0007\u001A\u00020\u00068\nX\u008A\u0084\u0002²\u0006\f\u0010\t\u001A\u00020\b8\nX\u008A\u0084\u0002²\u0006\f\u0010\u000B\u001A\u00020\n8\nX\u008A\u0084\u0002²\u0006\f\u0010\r\u001A\u00020\f8\nX\u008A\u0084\u0002"}, d2 = {"Lcom/kakao/kandinsky/KandinskyActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "La2/b;", "uiState", "Lcom/kakao/kandinsky/preview/PreviewUiState;", "previewUiState", "Lb/s;", "screen", "Lg0/j;", "offsetY", "Landroidx/compose/ui/graphics/b0;", "color", "kandinsky_release"}, k = 1, mv = {1, 9, 0})
public final class KandinskyActivity extends ComponentActivity {
    public b a;
    public PreviewTextureLoader b;
    public ResizeViewModel c;
    public CropViewModel d;
    public FilterViewModel e;
    public SignatureVieModel f;
    public StickerViewModel g;
    public MosaicViewModel h;
    public TextViewModel i;
    public BorderViewModel j;
    public String k;
    public static final int l;

    public KandinskyActivity() {
        super();
    }

    public static final void a(l l0, a2.b b0, l l1) {
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(b0.f, 10));
        int v = 0;
        for(Object object0: b0.f) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            arrayList0.add(new SelectorImageDate(v, ((KDPhoto)object0).getOriginalUri(), ((KDPhoto)object0).isEdited()));
            ++v;
        }
        n1 n10 = new n1(b0, l1);
        l0.invoke(new MultipleSelector(arrayList0, b0.g, n10));
    }

    public static final void a(KandinskyActivity kandinskyActivity0, C c0, a2.b b0, l l0, PreviewAnimator previewAnimator0, o o0, int v) {
        BorderViewModel borderViewModel1;
        SignatureVieModel signatureVieModel1;
        FilterViewModel filterViewModel1;
        CropViewModel cropViewModel1;
        ResizeViewModel resizeViewModel1;
        kandinskyActivity0.getClass();
        s s0 = (s)((s)o0).startRestartGroup(0xFB7F99A8);
        Object object0 = s0.rememberedValue();
        n n0 = o.Companion;
        if(object0 == n0.getEmpty()) {
            object0 = e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, s0), s0);
        }
        V v1 = ((I)object0).getCoroutineScope();
        a a0 = FunctionStateKt.skippableLambda(new m1(b0), s0, 0);
        boolean z = true;
        ScrollState scrollState0 = ScrollKt.rememberScrollState(0, s0, 0, 1);
        StickerViewModel stickerViewModel0 = null;
        switch(b0.a.ordinal()) {
            case 0: {
                s0.startReplaceGroup(0x5CA09657);
                a a1 = FunctionStateKt.skippableLambda(new x0(b0), s0, 0);
                l l1 = FunctionStateKt.skippableLambda(new z0(kandinskyActivity0, b0), s0, 0);
                a a2 = FunctionStateKt.skippableLambda(new b1(kandinskyActivity0, l0, b0), s0, 0);
                HomeScreenKt.HomeScreen(scrollState0, b0.g, b0.p, b0.b, b0.m, a1, l1, a2, b0.d, s0, 0x1000, 0);
                BackHandlerKt.BackHandler(false, new c1(b0), s0, 0, 1);
                kandinskyActivity0.a(kandinskyActivity0.a().getEvent(), s0, 72);
                s0.endReplaceGroup();
                break;
            }
            case 1: {
                s0.startReplaceGroup(1554030241);
                ResizeViewModel resizeViewModel0 = kandinskyActivity0.c;
                if(resizeViewModel0 == null) {
                    A.throwUninitializedPropertyAccessException("resizeViewModel");
                    resizeViewModel1 = null;
                }
                else {
                    resizeViewModel1 = resizeViewModel0;
                }
                e1 e10 = new e1(v1, previewAnimator0);
                g1 g10 = new g1(kandinskyActivity0, l0, b0);
                ReSizeScreenKt.ResizeScreen(resizeViewModel1, e10, b0.i, g10, a0, s0, ResizeViewModel.$stable);
                s0.endReplaceGroup();
                break;
            }
            case 2: {
                s0.startReplaceGroup(1554030986);
                CropViewModel cropViewModel0 = kandinskyActivity0.d;
                if(cropViewModel0 == null) {
                    A.throwUninitializedPropertyAccessException("cropViewModel");
                    cropViewModel1 = null;
                }
                else {
                    cropViewModel1 = cropViewModel0;
                }
                l l2 = b0.i;
                s0.startReplaceGroup(0x5CA0A22A);
                if(((v & 0x1C00 ^ 0xC00) <= 0x800 || !s0.changed(previewAnimator0)) && (v & 0xC00) != 0x800) {
                    z = false;
                }
                Object object1 = s0.rememberedValue();
                if(z || object1 == n0.getEmpty()) {
                    object1 = new h1(previewAnimator0);
                    s0.updateRememberedValue(object1);
                }
                s0.endReplaceGroup();
                CropScreenKt.CropScreen(c0, cropViewModel1, l2, FunctionStateKt.skippableLambda(((l)(((h)object1))), s0, 0), a0, s0, v & 14 | CropViewModel.$stable << 3);
                s0.endReplaceGroup();
                break;
            }
            case 3: {
                s0.startReplaceGroup(0x5CA0A2A0);
                FilterViewModel filterViewModel0 = kandinskyActivity0.e;
                if(filterViewModel0 == null) {
                    A.throwUninitializedPropertyAccessException("filterViewModel");
                    filterViewModel1 = null;
                }
                else {
                    filterViewModel1 = filterViewModel0;
                }
                j1 j10 = new j1(kandinskyActivity0, l0, b0);
                FilterScreenKt.FilterScreen(filterViewModel1, b0.i, j10, a0, s0, FilterViewModel.$stable);
                s0.endReplaceGroup();
                break;
            }
            case 4: {
                s0.startReplaceGroup(0x5CA0A517);
                SignatureVieModel signatureVieModel0 = kandinskyActivity0.f;
                if(signatureVieModel0 == null) {
                    A.throwUninitializedPropertyAccessException("signatureViewModel");
                    signatureVieModel1 = null;
                }
                else {
                    signatureVieModel1 = signatureVieModel0;
                }
                l1 l10 = new l1(kandinskyActivity0, l0, b0);
                SignatureScreenKt.SignatureScreen(signatureVieModel1, b0.i, l10, a0, s0, SignatureVieModel.$stable);
                s0.endReplaceGroup();
                break;
            }
            case 5: {
                s0.startReplaceGroup(0x5CA0A6E5);
                StickerViewModel stickerViewModel1 = kandinskyActivity0.g;
                if(stickerViewModel1 == null) {
                    A.throwUninitializedPropertyAccessException("stickerViewModel");
                }
                else {
                    stickerViewModel0 = stickerViewModel1;
                }
                StickerScreenKt.StickerScreen(stickerViewModel0, b0.i, a0, s0, StickerViewModel.$stable);
                s0.endReplaceGroup();
                break;
            }
            case 6: {
                s0.startReplaceGroup(0x5CA0A7AE);
                MosaicScreenKt.MosaicScreen(kandinskyActivity0.b(), b0.i, a0, s0, MosaicViewModel.$stable);
                s0.endReplaceGroup();
                break;
            }
            case 7: {
                s0.startReplaceGroup(0x5CA0A872);
                TextViewModel textViewModel0 = kandinskyActivity0.i;
                if(textViewModel0 == null) {
                    A.throwUninitializedPropertyAccessException("textViewModel");
                }
                else {
                    stickerViewModel0 = textViewModel0;
                }
                TextScreenKt.TextScreen(((TextViewModel)stickerViewModel0), b0.i, a0, s0, TextViewModel.$stable);
                s0.endReplaceGroup();
                break;
            }
            case 8: {
                s0.startReplaceGroup(0x5CA0A934);
                BorderViewModel borderViewModel0 = kandinskyActivity0.j;
                if(borderViewModel0 == null) {
                    A.throwUninitializedPropertyAccessException("borderViewModel");
                    borderViewModel1 = null;
                }
                else {
                    borderViewModel1 = borderViewModel0;
                }
                p p0 = FunctionStateKt.skippableLambda(new v0(kandinskyActivity0, l0, b0), s0, 0);
                BorderScreenKt.BorderScreen(borderViewModel1, b0.i, p0, a0, s0, BorderViewModel.$stable);
                s0.endReplaceGroup();
                break;
            }
            default: {
                s0.startReplaceGroup(0x5CA0AAEC);
                s0.endReplaceGroup();
            }
        }
        u1 u10 = s0.endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new w0(kandinskyActivity0, c0, b0, l0, previewAnimator0, v));
        }
    }

    public static final void a(KandinskyActivity kandinskyActivity0, o o0, int v) {
        kandinskyActivity0.getClass();
        o o1 = ((s)o0).startRestartGroup(2023036513);
        CompositionLocalKt.CompositionLocalProvider(new a1[]{ImageLibraryKt.getLocalImageLibrary().provides(Kandinsky.INSTANCE.getImageLibrary$kandinsky_release()), OrientationKt.getLocalOrientation().provides(OrientationKt.getOrientation(o1, 0))}, androidx.compose.runtime.internal.b.rememberComposableLambda(0x48A849A1, true, new a0(kandinskyActivity0), o1, 54), o1, a1.$stable | 0x30);
        f0 f00 = new f0(kandinskyActivity0, null);
        EffectsKt.LaunchedEffect(L.INSTANCE, f00, o1, 70);
        k0 k00 = new k0(kandinskyActivity0, ((Context)((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalContext())), null);
        EffectsKt.LaunchedEffect(L.INSTANCE, k00, ((s)o1), 70);
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new l0(kandinskyActivity0, v));
        }
    }

    public static final void a(KandinskyActivity kandinskyActivity0, PreviewAnimator previewAnimator0, PreviewGestureController previewGestureController0, b.s s0, o o0, int v) {
        e0 e00;
        kandinskyActivity0.getClass();
        o o1 = ((s)o0).startRestartGroup(0x8DB4FBF3);
        ((s)o1).startReplaceGroup(0x5D5A1D5E);
        boolean z = (v & 0x380 ^ 0x180) > 0x100 && ((s)o1).changed(s0) || (v & 0x180) == 0x100;
        Object object0 = ((s)o1).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            switch(s0.ordinal()) {
                case 0: {
                    e00 = kandinskyActivity0.a().getUiState();
                    break;
                }
                case 1: {
                    b b0 = kandinskyActivity0.c;
                    if(b0 == null) {
                        A.throwUninitializedPropertyAccessException("resizeViewModel");
                        b0 = null;
                    }
                    e00 = b0.getUiState();
                    break;
                }
                case 2: {
                    CropViewModel cropViewModel0 = kandinskyActivity0.d;
                    if(cropViewModel0 == null) {
                        A.throwUninitializedPropertyAccessException("cropViewModel");
                        cropViewModel0 = null;
                    }
                    e00 = cropViewModel0.getUiState();
                    break;
                }
                case 3: {
                    FilterViewModel filterViewModel0 = kandinskyActivity0.e;
                    if(filterViewModel0 == null) {
                        A.throwUninitializedPropertyAccessException("filterViewModel");
                        filterViewModel0 = null;
                    }
                    e00 = filterViewModel0.getUiState();
                    break;
                }
                case 4: {
                    SignatureVieModel signatureVieModel0 = kandinskyActivity0.f;
                    if(signatureVieModel0 == null) {
                        A.throwUninitializedPropertyAccessException("signatureViewModel");
                        signatureVieModel0 = null;
                    }
                    e00 = signatureVieModel0.getUiState();
                    break;
                }
                case 5: {
                    StickerViewModel stickerViewModel0 = kandinskyActivity0.g;
                    if(stickerViewModel0 == null) {
                        A.throwUninitializedPropertyAccessException("stickerViewModel");
                        stickerViewModel0 = null;
                    }
                    e00 = stickerViewModel0.getUiState();
                    break;
                }
                case 6: {
                    e00 = kandinskyActivity0.b().getUiState();
                    break;
                }
                case 7: {
                    MosaicViewModel mosaicViewModel0 = kandinskyActivity0.i;
                    if(mosaicViewModel0 == null) {
                        A.throwUninitializedPropertyAccessException("textViewModel");
                        mosaicViewModel0 = null;
                    }
                    e00 = mosaicViewModel0.getUiState();
                    break;
                }
                case 8: {
                    BorderViewModel borderViewModel0 = kandinskyActivity0.j;
                    if(borderViewModel0 == null) {
                        A.throwUninitializedPropertyAccessException("borderViewModel");
                        borderViewModel0 = null;
                    }
                    e00 = borderViewModel0.getUiState();
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            object0 = e00;
            ((s)o1).updateRememberedValue(object0);
        }
        ((s)o1).endReplaceGroup();
        PreviewUiState previewUiState0 = new PreviewUiState();
        int v1 = PreviewUiState.$stable;
        a2 a20 = N1.collectAsState(((e0)object0), previewUiState0, null, ((s)o1), v1 << 3 | 8, 2);
        a2 a21 = N1.rememberUpdatedState(s0, ((s)o1), v >> 6 & 14);
        PreviewTextureLoader previewTextureLoader0 = kandinskyActivity0.b;
        if(previewTextureLoader0 == null) {
            A.throwUninitializedPropertyAccessException("previewTextureLoader");
            previewTextureLoader0 = null;
        }
        ((s)o1).startReplaceGroup(0x5D5A2090);
        boolean z1 = ((s)o1).changed(previewTextureLoader0);
        Object object1 = ((s)o1).rememberedValue();
        if(z1 || object1 == o.Companion.getEmpty()) {
            PreviewTextureLoader previewTextureLoader1 = kandinskyActivity0.b;
            if(previewTextureLoader1 == null) {
                A.throwUninitializedPropertyAccessException("previewTextureLoader");
                previewTextureLoader1 = null;
            }
            ((s)o1).updateRememberedValue(previewTextureLoader1);
            object1 = previewTextureLoader1;
        }
        ((s)o1).endReplaceGroup();
        int v2 = 1;
        ImagePreviewKt.ImagePreview(((PreviewUiState)a20.getValue()), previewAnimator0, ((PreviewTextureLoader)object1), ((b.s)a21.getValue()).a, ((b.s)a21.getValue()).b, previewGestureController0, androidx.compose.runtime.internal.b.rememberComposableLambda(0x40729CFE, true, new a.p(kandinskyActivity0), ((s)o1), 54), androidx.compose.runtime.internal.b.rememberComposableLambda(0x35F23C0C, true, new q(kandinskyActivity0), ((s)o1), 54), FunctionStateKt.skippableLambda(new a.s(kandinskyActivity0, a20, a21), ((s)o1), 0), ((s)o1), v1 | 0xD80000 | v << 3 & 0x70 | v << 12 & 0x70000, 0);
        Integer integer0 = ((View)((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalView())).getWidth();
        Integer integer1 = ((View)((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalView())).getHeight();
        ((s)o1).startReplaceGroup(1566190507);
        int v3 = ((v & 0x70 ^ 0x30) <= 0x20 || !((s)o1).changed(previewGestureController0)) && (v & 0x30) != 0x20 ? 0 : 1;
        if(((v & 14 ^ 6) <= 4 || !((s)o1).changed(previewAnimator0)) && (v & 6) != 4) {
            v2 = 0;
        }
        Object object2 = ((s)o1).rememberedValue();
        if((v3 | v2) != 0 || object2 == o.Companion.getEmpty()) {
            object2 = new t(previewGestureController0, previewAnimator0, null);
            ((s)o1).updateRememberedValue(object2);
        }
        ((s)o1).endReplaceGroup();
        EffectsKt.LaunchedEffect(integer0, integer1, ((p)object2), ((s)o1), 0x200);
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new u(kandinskyActivity0, previewAnimator0, previewGestureController0, s0, v));
        }
    }

    public static final void a(KandinskyActivity kandinskyActivity0, SelectorEvent selectorEvent0, a a0, o o0, int v) {
        s s0;
        kandinskyActivity0.getClass();
        o o1 = ((s)o0).startRestartGroup(2116305503);
        if(selectorEvent0 != null) {
            if(selectorEvent0 instanceof SingleSelector) {
                s0 = (s)o1;
                s0.startReplaceGroup(0x1D06DA34);
                SingleImageSelectorKt.SingleImageSelector(((SingleSelector)selectorEvent0).getSelectItems(), ((SingleSelector)selectorEvent0).getSelectedIndex(), new v(selectorEvent0), a0, s0, v << 6 & 0x1C00 | 8);
            }
            else if(selectorEvent0 instanceof MultipleSelector) {
                s0 = (s)o1;
                s0.startReplaceGroup(0x1D06DB9D);
                MultipleImageSelectorKt.MultipleImageSelector(((MultipleSelector)selectorEvent0).getSelectItems(), ((MultipleSelector)selectorEvent0).getFixedIndex(), kandinskyActivity0.k, new w(selectorEvent0), a0, s0, v << 9 & 0xE000 | 8, 0);
            }
            else {
                s0 = (s)o1;
                s0.startReplaceGroup(0x1D06DD02);
            }
            s0.endReplaceGroup();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new x(kandinskyActivity0, selectorEvent0, a0, v));
        }
    }

    public static final void a(KandinskyActivity kandinskyActivity0, boolean z) {
        kandinskyActivity0.getClass();
        if(Build.VERSION.SDK_INT < 30) {
            S1 s10 = new S1(kandinskyActivity0.getWindow(), kandinskyActivity0.getWindow().getDecorView());
            s10.setSystemBarsBehavior(2);
            if(z) {
                s10.hide(7);
                return;
            }
            s10.show(7);
            return;
        }
        WindowInsetsController windowInsetsController0 = kandinskyActivity0.getWindow().getInsetsController();
        if(windowInsetsController0 != null) {
            k.t(windowInsetsController0);
            if(z) {
                windowInsetsController0.hide(7);
                return;
            }
            windowInsetsController0.show(7);
        }
    }

    public final b a() {
        b b0 = this.a;
        if(b0 != null) {
            return b0;
        }
        A.throwUninitializedPropertyAccessException("kandinskyViewModel");
        return null;
    }

    public final void a(kotlinx.coroutines.flow.h h0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(-1120741600);
        ConsumeDialogKt.ConsumeDialog(new j(new g(h0)), o1, 8);
        EffectsKt.LaunchedEffect(h0, new a.n(h0, this, null), o1, 72);
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new a.o(this, h0, v));
        }
    }

    public static final void b(KandinskyActivity kandinskyActivity0, o o0, int v) {
        kandinskyActivity0.getClass();
        o o1 = ((s)o0).startRestartGroup(0x12D30E70);
        SurfaceKt.Surface-T9BRK9s(WindowInsetsPadding_androidKt.safeDrawingPadding(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(androidx.compose.ui.w.Companion, 0.0f, 1, null), W0.INSTANCE.getColorScheme(o1, W0.$stable).getBackground-0d7_KjU(), null, 2, null)), null, W0.INSTANCE.getColorScheme(o1, W0.$stable).getBackground-0d7_KjU(), 0L, 0.0f, 0.0f, null, androidx.compose.runtime.internal.b.rememberComposableLambda(1638035915, true, new p0(kandinskyActivity0), o1, 54), o1, 0xC00000, 0x7A);
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new q0(kandinskyActivity0, v));
        }
    }

    public final MosaicViewModel b() {
        MosaicViewModel mosaicViewModel0 = this.h;
        if(mosaicViewModel0 != null) {
            return mosaicViewModel0;
        }
        A.throwUninitializedPropertyAccessException("mosaicViewModel");
        return null;
    }

    public static final void c(KandinskyActivity kandinskyActivity0, o o0, int v) {
        kandinskyActivity0.getClass();
        o o1 = ((s)o0).startRestartGroup(1785180888);
        if((v & 1) != 0 || !((s)o1).getSkipping()) {
            androidx.compose.ui.w w0 = SizeKt.size-3ABfNKs(androidx.compose.ui.w.Companion, 42.0f);
            n0 n00 = androidx.compose.foundation.layout.W0.rowMeasurePolicy(Arrangement.INSTANCE.getSpaceBetween(), androidx.compose.ui.g.Companion.getCenterVertically(), o1, 54);
            int v1 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            androidx.compose.ui.w w1 = androidx.compose.ui.n.materializeModifier(((s)o1), w0);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a0);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v1)) {
                z.w(v1, ((s)o2), v1, p0);
            }
            Updater.set-impl(((s)o2), w1, f1.getSetModifier());
            InfiniteTransition infiniteTransition0 = InfiniteTransitionKt.rememberInfiniteTransition("loading animation", ((s)o1), 6, 0);
            androidx.compose.animation.core.V v2 = androidx.compose.animation.core.f.keyframes(r0.a);
            androidx.compose.animation.core.V v3 = androidx.compose.animation.core.f.keyframes(s0.a);
            ((s)o1).startReplaceGroup(0xCC01ECC4);
            for(int v4 = 0; v4 < 3; ++v4) {
                long v5 = o0.constructor-impl$default(v4 * 0x7D - 375, 0, 2, null);
                N n0 = androidx.compose.animation.core.f.infiniteRepeatable-9IiC70o$default(v2, null, v5, 2, null);
                a2 a20 = InfiniteTransitionKt.animateValue(infiniteTransition0, g0.j.box-impl(0.0f), g0.j.box-impl(0.0f), H0.getVectorConverter(g0.j.Companion), n0, "offsetY", ((s)o1), 0x311B0 | InfiniteTransition.$stable | N.$stable << 12, 0);
                a2 a21 = TransitionKt.animateColor-DTcfvLk(infiniteTransition0, b0.Companion.getBlack-0d7_KjU(), b0.Companion.getBlack-0d7_KjU(), androidx.compose.animation.core.f.infiniteRepeatable-9IiC70o$default(v3, null, v5, 2, null), "color", ((s)o1), InfiniteTransition.$stable | 25008 | N.$stable << 9, 0);
                BoxKt.Box(BackgroundKt.background-bw27NRU(OffsetKt.offset-VpY3zN4$default(SizeKt.size-3ABfNKs(androidx.compose.ui.w.Companion, 10.0f), 0.0f, ((g0.j)a20.getValue()).unbox-impl(), 1, null), ((b0)a21.getValue()).unbox-impl(), B.k.getCircleShape()), ((s)o1), 0);
            }
            boolean z = !z.B(((s)o1));
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new t0(kandinskyActivity0, v));
        }
    }

    @Override  // androidx.activity.ComponentActivity
    public final void onCreate(Bundle bundle0) {
        androidx.activity.u.enable(this, W.Companion.dark(0xFF000000), W.Companion.dark(0xFF000000));
        super.onCreate(bundle0);
        g7.b b0 = (g7.b)d.checkNotNull(new g7.b(this));
        g7.a a0 = (g7.a)d.checkNotNull(new g7.a(Kandinsky.INSTANCE.getBitmapLoader$kandinsky_release()));
        Context context0 = this.getApplicationContext();
        A.checkNotNullExpressionValue(context0, "getApplicationContext(...)");
        g7.h h0 = (g7.h)d.checkNotNull(new g7.h(context0));
        d.checkBuilderRequirement(b0, g7.b.class);
        d.checkBuilderRequirement(a0, g7.a.class);
        d.checkBuilderRequirement(h0, g7.h.class);
        g7.f f0 = new g7.f(b0, a0, h0);
        this.a = new b(new u7.b(((Context)d.checkNotNullFromProvides(b0.a)), ((ContentResolver)f0.c.get()), ((File)f0.d.get()), new u7.a(), new GetBitmapUseCase(f0.a()), new GetFilteredBitmapUseCase(((FilterRepository)f0.e.get())), new t7.n(((t7.b)f0.f.get()))), new GetBitmapSizeUseCase(f0.a()), new t7.n(((t7.b)f0.f.get())));
        this.b = new PreviewTextureLoader(new GetBitmapUseCase(f0.a()), new GetViewFilterEngineUseCase(((FilterRepository)f0.e.get())));
        this.c = new ResizeViewModel();
        this.d = new CropViewModel();
        this.e = new FilterViewModel(new GetFilterListUseCase(((FilterRepository)f0.e.get())), new GetBitmapUseCase(f0.a()), new GetFilteredBitmapUseCase(((FilterRepository)f0.e.get())), new DeleteBitmapFilterEngineUseCase(((FilterRepository)f0.e.get())));
        this.f = new SignatureVieModel(((SignatureDao)f0.g.get()), new GetBitmapSizeUseCase(f0.a()));
        this.g = new StickerViewModel();
        this.h = new MosaicViewModel(new MosaicAndBlurBitmapLoader(new GetBitmapUseCase(f0.a()), new GetFilteredBitmapUseCase(((FilterRepository)f0.e.get()))));
        this.i = new TextViewModel();
        this.j = new BorderViewModel();
        boolean z = false;
        String s = this.getIntent().getStringExtra("INPUT");
        if(s == null) {
            this.finish();
        }
        else {
            kotlinx.serialization.json.b.Default.getSerializersModule();
            KandinskyInput kandinskyInput0 = (KandinskyInput)kotlinx.serialization.json.b.Default.decodeFromString(KandinskyInput.Companion.serializer(), s);
            if(kandinskyInput0 == null) {
                this.finish();
            }
            else {
                if(kandinskyInput0.getSelectedItems().size() == 1) {
                    z = true;
                }
                Context context1 = this.getApplicationContext();
                A.checkNotNullExpressionValue(context1, "getApplicationContext(...)");
                KDTracker.INSTANCE.register(context1, kandinskyInput0.getReferrer());
                this.a().sendIntent(new i(kandinskyInput0, bundle0 != null));
                ResizeViewModel resizeViewModel0 = this.c;
                if(resizeViewModel0 == null) {
                    A.throwUninitializedPropertyAccessException("resizeViewModel");
                    resizeViewModel0 = null;
                }
                resizeViewModel0.sendIntent(new Init(z));
                CropViewModel cropViewModel0 = this.d;
                if(cropViewModel0 == null) {
                    A.throwUninitializedPropertyAccessException("cropViewModel");
                    cropViewModel0 = null;
                }
                cropViewModel0.sendIntent(com.kakao.kandinsky.crop.contract.CropIntent.Init.INSTANCE);
                FilterViewModel filterViewModel0 = this.e;
                if(filterViewModel0 == null) {
                    A.throwUninitializedPropertyAccessException("filterViewModel");
                    filterViewModel0 = null;
                }
                filterViewModel0.sendIntent(new com.kakao.kandinsky.filter.contract.FilterIntent.Init(z));
                SignatureVieModel signatureVieModel0 = this.f;
                if(signatureVieModel0 == null) {
                    A.throwUninitializedPropertyAccessException("signatureViewModel");
                    signatureVieModel0 = null;
                }
                signatureVieModel0.sendIntent(new com.kakao.kandinsky.signature.contract.SignatureIntent.Init(z, kandinskyInput0.getDefaultSignature(), kandinskyInput0.getAllowSystemFont(), kandinskyInput0.getFontResources()));
                this.b().sendIntent(com.kakao.kandinsky.mosaic.contract.MosaicIntent.Init.INSTANCE);
                TextViewModel textViewModel0 = this.i;
                if(textViewModel0 == null) {
                    A.throwUninitializedPropertyAccessException("textViewModel");
                    textViewModel0 = null;
                }
                textViewModel0.sendIntent(new com.kakao.kandinsky.text.contract.TextIntent.Init(kandinskyInput0.getAllowSystemFont(), kandinskyInput0.getFontResources()));
                BorderViewModel borderViewModel0 = this.j;
                if(borderViewModel0 == null) {
                    A.throwUninitializedPropertyAccessException("borderViewModel");
                    borderViewModel0 = null;
                }
                borderViewModel0.sendIntent(new com.kakao.kandinsky.border.contract.BorderIntent.Init(z));
            }
        }
        androidx.activity.compose.f.setContent$default(this, null, androidx.compose.runtime.internal.b.composableLambdaInstance(0x12D040E4, true, new p1(MovableContentKt.movableContentOf(androidx.compose.runtime.internal.b.composableLambdaInstance(-1315304085, true, new q1(this))))), 1, null);
    }

    @Override  // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        FilterViewModel filterViewModel0 = this.e;
        if(filterViewModel0 == null) {
            A.throwUninitializedPropertyAccessException("filterViewModel");
            filterViewModel0 = null;
        }
        filterViewModel0.sendIntent(OnActivityDestroy.INSTANCE);
        KDTracker.INSTANCE.unRegister();
    }

    @Override  // android.app.Activity
    public final void onRestoreInstanceState(Bundle bundle0) {
        A.checkNotNullParameter(bundle0, "savedInstanceState");
        b b0 = this.a();
        b0.getClass();
        A.checkNotNullParameter(bundle0, "saved");
        Serializable serializable0 = bundle0.getSerializable("KEY_SCREEN");
        b.s s0 = serializable0 instanceof b.s ? ((b.s)serializable0) : null;
        if(s0 == null) {
            s0 = b.s.d;
        }
        int v = bundle0.getInt("KEY_SELECTED_INDEX");
        String s1 = bundle0.getString("KEY_PHOTO_LIST");
        if(s1 != null) {
            d.q.b.getSerializersModule();
            kotlinx.serialization.internal.f f0 = new kotlinx.serialization.internal.f(KPhotoKey.Companion.serializer());
            List list0 = (List)d.q.b.decodeFromString(f0, s1);
            if(list0 != null) {
                b0.sendIntent(new a2.k(s0, v));
                kotlinx.coroutines.l.launch$default(E0.getViewModelScope(b0), null, null, new i2(b0, list0, null), 3, null);
            }
        }
        super.onRestoreInstanceState(bundle0);
        bundle0.clear();
    }

    @Override  // androidx.activity.ComponentActivity
    public final void onSaveInstanceState(Bundle bundle0) {
        A.checkNotNullParameter(bundle0, "outState");
        bundle0.clear();
        b b0 = this.a();
        b0.getClass();
        A.checkNotNullParameter(bundle0, "out");
        a2.b b1 = (a2.b)b0.getUiState().getValue();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(b1.f, 10));
        for(Object object0: b1.f) {
            arrayList0.add(new KPhotoKey(((KDPhoto)object0).getOriginalUri(), ((KDPhoto)object0).getId()));
        }
        bundle0.putSerializable("KEY_SCREEN", b1.a);
        bundle0.putInt("KEY_SELECTED_INDEX", b1.g);
        kotlinx.serialization.json.b.Default.getSerializersModule();
        kotlinx.serialization.internal.f f0 = new kotlinx.serialization.internal.f(KPhotoKey.Companion.serializer());
        bundle0.putString("KEY_PHOTO_LIST", kotlinx.serialization.json.b.Default.encodeToString(f0, arrayList0));
        super.onSaveInstanceState(bundle0);
    }
}

