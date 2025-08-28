package com.kakao.kandinsky.signature;

import O.j;
import O.l;
import U7.a;
import U7.p;
import android.graphics.Matrix;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.e0;
import androidx.lifecycle.E0;
import com.kakao.kandinsky.base.KDMviViewModel;
import com.kakao.kandinsky.base.contract.Destination;
import com.kakao.kandinsky.base.contract.DialogUiState;
import com.kakao.kandinsky.bitmap.usecase.GetBitmapSizeUseCase;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.core.kdphoto.Signature.Image;
import com.kakao.kandinsky.core.kdphoto.Signature.Text;
import com.kakao.kandinsky.core.kdphoto.Signature;
import com.kakao.kandinsky.core.kdphoto.SignatureMetaData;
import com.kakao.kandinsky.core.kdphoto.TextData;
import com.kakao.kandinsky.decoration.DecorationControllerInterface.DefaultImpls;
import com.kakao.kandinsky.decoration.DecorationControllerInterface;
import com.kakao.kandinsky.designsystem.util.MatrixTransformKt;
import com.kakao.kandinsky.designsystem.util.SizeExtensionKt;
import com.kakao.kandinsky.signature.contract.SignatureEvent.Go;
import com.kakao.kandinsky.signature.contract.SignatureEvent.ShowDialog;
import com.kakao.kandinsky.signature.contract.SignatureEvent.ShowHistory;
import com.kakao.kandinsky.signature.contract.SignatureEvent.ShowImageSelector;
import com.kakao.kandinsky.signature.contract.SignatureEvent.UpdateConfirm;
import com.kakao.kandinsky.signature.contract.SignatureEvent.UpdateMultipleConfirm;
import com.kakao.kandinsky.signature.contract.SignatureIntent.Cancel;
import com.kakao.kandinsky.signature.contract.SignatureIntent.ChangeSignature;
import com.kakao.kandinsky.signature.contract.SignatureIntent.DeleteHistory;
import com.kakao.kandinsky.signature.contract.SignatureIntent.EditSignature;
import com.kakao.kandinsky.signature.contract.SignatureIntent.Init;
import com.kakao.kandinsky.signature.contract.SignatureIntent.MoveSignature;
import com.kakao.kandinsky.signature.contract.SignatureIntent.OnChangeImageSignatureAlpha;
import com.kakao.kandinsky.signature.contract.SignatureIntent.OnClickConfirm;
import com.kakao.kandinsky.signature.contract.SignatureIntent.OnClickMenuImage;
import com.kakao.kandinsky.signature.contract.SignatureIntent.OnClickMenuText;
import com.kakao.kandinsky.signature.contract.SignatureIntent.OnClickMultipleConfirm;
import com.kakao.kandinsky.signature.contract.SignatureIntent.OnTextEditorClose;
import com.kakao.kandinsky.signature.contract.SignatureIntent.RemoveSignature;
import com.kakao.kandinsky.signature.contract.SignatureIntent.ScaleNRotateSelectSignature;
import com.kakao.kandinsky.signature.contract.SignatureIntent.UpdateContentBounds;
import com.kakao.kandinsky.signature.contract.SignatureIntent.UpdateImageSignature;
import com.kakao.kandinsky.signature.contract.SignatureIntent.UpdatePhoto;
import com.kakao.kandinsky.signature.contract.SignatureIntent.UpdateTextSignature;
import com.kakao.kandinsky.signature.contract.SignatureIntent;
import com.kakao.kandinsky.signature.contract.SignatureState.None;
import com.kakao.kandinsky.signature.contract.SignatureState.TextEditor;
import com.kakao.kandinsky.signature.contract.SignatureUiState;
import com.kakao.kandinsky.signature.database.SignatureDao;
import com.kakao.kandinsky.signature.database.SignatureEntity;
import com.kakao.kandinsky.signature.database.SignatureEntityKt;
import com.kakao.kandinsky.textedit.contract.FontData;
import com.kakao.kdtracker.KDTracker;
import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.f0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlin.text.T;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.j0;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ1\u0010\u0010\u001A\u00020\u000E2\b\u0010\f\u001A\u0004\u0018\u00010\u000B2\u0016\b\u0002\u0010\u000F\u001A\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000B\u0012\u0004\u0012\u00020\u000E0\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001F\u0010\u0014\u001A\u00020\u00022\u0006\u0010\u0012\u001A\u00020\u00022\u0006\u0010\u0013\u001A\u00020\u0003H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0006\u001A\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0016R\u0014\u0010\b\u001A\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0017R\u001D\u0010\u0019\u001A\b\u0012\u0004\u0012\u00020\u000B0\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001A\u001A\u0004\b\u001B\u0010\u001C¨\u0006\u001D"}, d2 = {"Lcom/kakao/kandinsky/signature/SignatureVieModel;", "Lcom/kakao/kandinsky/base/KDMviViewModel;", "Lcom/kakao/kandinsky/signature/contract/SignatureUiState;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent;", "Lcom/kakao/kandinsky/signature/contract/SignatureEvent;", "Lcom/kakao/kandinsky/signature/database/SignatureDao;", "dao", "Lcom/kakao/kandinsky/bitmap/usecase/GetBitmapSizeUseCase;", "getBitmapSizeUseCase", "<init>", "(Lcom/kakao/kandinsky/signature/database/SignatureDao;Lcom/kakao/kandinsky/bitmap/usecase/GetBitmapSizeUseCase;)V", "Lcom/kakao/kandinsky/core/kdphoto/Signature;", "signature", "Lkotlin/Function1;", "Lkotlin/L;", "onComplete", "saveSignature", "(Lcom/kakao/kandinsky/core/kdphoto/Signature;LU7/l;)V", "current", "intent", "handleIntent", "(Lcom/kakao/kandinsky/signature/contract/SignatureUiState;Lcom/kakao/kandinsky/signature/contract/SignatureIntent;)Lcom/kakao/kandinsky/signature/contract/SignatureUiState;", "Lcom/kakao/kandinsky/signature/database/SignatureDao;", "Lcom/kakao/kandinsky/bitmap/usecase/GetBitmapSizeUseCase;", "Lcom/kakao/kandinsky/decoration/DecorationControllerInterface;", "controller", "Lcom/kakao/kandinsky/decoration/DecorationControllerInterface;", "getController", "()Lcom/kakao/kandinsky/decoration/DecorationControllerInterface;", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class SignatureVieModel extends KDMviViewModel {
    public static final int $stable = 8;
    private final DecorationControllerInterface controller;
    private final SignatureDao dao;
    private final GetBitmapSizeUseCase getBitmapSizeUseCase;

    public SignatureVieModel(SignatureDao signatureDao0, GetBitmapSizeUseCase getBitmapSizeUseCase0) {
        A.checkNotNullParameter(signatureDao0, "dao");
        A.checkNotNullParameter(getBitmapSizeUseCase0, "getBitmapSizeUseCase");
        super(new SignatureUiState(null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFFFF, null));
        this.dao = signatureDao0;
        this.getBitmapSizeUseCase = getBitmapSizeUseCase0;
        this.controller = new DecorationControllerInterface() {
            {
                SignatureVieModel.this = signatureVieModel0;
                super();
            }

            @Override  // com.kakao.kandinsky.decoration.DecorationControllerInterface
            public boolean isInDisplayRect-v05aCt0(long v, l l0, Matrix matrix0, long v1) {
                return DefaultImpls.isInDisplayRect-v05aCt0(this, v, l0, matrix0, v1);
            }

            @Override  // com.kakao.kandinsky.decoration.DecorationControllerInterface
            public void onClickEmptyArea-k-4lQ0M(long v) {
            }

            public void onDelete(Signature signature0) {
                A.checkNotNullParameter(signature0, "decoration");
                SignatureVieModel.this.sendIntent(RemoveSignature.INSTANCE);
            }

            @Override  // com.kakao.kandinsky.decoration.DecorationControllerInterface
            public void onDelete(Object object0) {
                this.onDelete(((Signature)object0));
            }

            public void onDrag-Uv8p0NA(Signature signature0, long v) {
                A.checkNotNullParameter(signature0, "decoration");
                MoveSignature signatureIntent$MoveSignature0 = new MoveSignature(v, null);
                SignatureVieModel.this.sendIntent(signatureIntent$MoveSignature0);
            }

            @Override  // com.kakao.kandinsky.decoration.DecorationControllerInterface
            public void onDrag-Uv8p0NA(Object object0, long v) {
                this.onDrag-Uv8p0NA(((Signature)object0), v);
            }

            public void onOutOfImage(Signature signature0) {
                A.checkNotNullParameter(signature0, "decoration");
                this.onDelete(signature0);
            }

            @Override  // com.kakao.kandinsky.decoration.DecorationControllerInterface
            public void onOutOfImage(Object object0) {
                this.onOutOfImage(((Signature)object0));
            }

            public void onPress(Signature signature0) {
            }

            @Override  // com.kakao.kandinsky.decoration.DecorationControllerInterface
            public void onPress(Object object0) {
                this.onPress(((Signature)object0));
            }

            public void onScaleAndRotate-12SF9DM(Signature signature0, long v, Matrix matrix0) {
                A.checkNotNullParameter(signature0, "decoration");
                A.checkNotNullParameter(matrix0, "matrix");
                ScaleNRotateSelectSignature signatureIntent$ScaleNRotateSelectSignature0 = new ScaleNRotateSelectSignature(v, matrix0, null);
                SignatureVieModel.this.sendIntent(signatureIntent$ScaleNRotateSelectSignature0);
            }

            @Override  // com.kakao.kandinsky.decoration.DecorationControllerInterface
            public void onScaleAndRotate-12SF9DM(Object object0, long v, Matrix matrix0) {
                this.onScaleAndRotate-12SF9DM(((Signature)object0), v, matrix0);
            }

            public void onTap(Signature signature0) {
                A.checkNotNullParameter(signature0, "decoration");
                EditSignature signatureIntent$EditSignature0 = new EditSignature(signature0);
                SignatureVieModel.this.sendIntent(signatureIntent$EditSignature0);
            }

            @Override  // com.kakao.kandinsky.decoration.DecorationControllerInterface
            public void onTap(Object object0) {
                this.onTap(((Signature)object0));
            }
        };
    }

    public final DecorationControllerInterface getController() {
        return this.controller;
    }

    public SignatureUiState handleIntent(SignatureUiState signatureUiState0, SignatureIntent signatureIntent0) {
        SignatureUiState signatureUiState1;
        Image signature$Image4;
        SignatureMetaData signatureMetaData1;
        Integer integer0 = null;
        A.checkNotNullParameter(signatureUiState0, "current");
        A.checkNotNullParameter(signatureIntent0, "intent");
        if(signatureIntent0 instanceof Init) {
            List list0 = f0.createListBuilder();
            if(((Init)signatureIntent0).getAllowSystemFont()) {
                list0.add(FontData.Companion.getSYSTEM_FONT());
            }
            Map map0 = ((Init)signatureIntent0).getFontResources();
            ArrayList arrayList0 = new ArrayList(map0.size());
            for(Object object0: map0.entrySet()) {
                arrayList0.add(new FontData(((String)((Map.Entry)object0).getKey()), ((Integer)((Map.Entry)object0).getValue())));
            }
            list0.addAll(arrayList0);
            List list1 = f0.build(list0);
            boolean z = ((Init)signatureIntent0).isSingleImage();
            String s = ((Init)signatureIntent0).getDefaultSignature();
            return SignatureUiState.copy$default(signatureUiState0, null, null, null, new U7.l() {
                {
                    SignatureVieModel.this = signatureVieModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((l)object0));
                    return L.INSTANCE;
                }

                public final void invoke(l l0) {
                    A.checkNotNullParameter(l0, "it");
                    UpdateContentBounds signatureIntent$UpdateContentBounds0 = new UpdateContentBounds(l0);
                    SignatureVieModel.this.sendIntent(signatureIntent$UpdateContentBounds0);
                }
            }, z, s, list1, null, null, null, new a() {
                {
                    SignatureVieModel.this = signatureVieModel0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    SignatureVieModel.this.sendIntent(OnClickMenuText.INSTANCE);
                }
            }, new a() {
                {
                    SignatureVieModel.this = signatureVieModel0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    SignatureVieModel.this.sendIntent(OnClickMenuImage.INSTANCE);
                }
            }, new a(this) {
                final List $fonts;

                {
                    this.$fonts = list0;
                    SignatureVieModel.this = signatureVieModel0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    KDTracker.clickEvent$default(KDTracker.INSTANCE, "sign-tab", "history-tab", null, null, 12, null);
                    ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.$fonts, 10));
                    for(Object object0: this.$fonts) {
                        arrayList0.add(((FontData)object0).getResource());
                    }
                    ShowHistory signatureEvent$ShowHistory0 = new ShowHistory(new h(arrayList0) {
                        final List $fontResIds$inlined;
                        final h $this_unsafeTransform$inlined;

                        {
                            this.$this_unsafeTransform$inlined = h0;
                            this.$fontResIds$inlined = list0;
                            super();
                        }

                        @Override  // kotlinx.coroutines.flow.h
                        public Object collect(i i0, d d0) {
                            com.kakao.kandinsky.signature.SignatureVieModel.handleIntent.4.invoke..inlined.map.1.2 signatureVieModel$handleIntent$4$invoke$$inlined$map$1$20 = new i(this.$fontResIds$inlined) {
                                final List $fontResIds$inlined;
                                final i $this_unsafeFlow;

                                {
                                    this.$this_unsafeFlow = i0;
                                    this.$fontResIds$inlined = list0;
                                    super();
                                }

                                @Override  // kotlinx.coroutines.flow.i
                                public final Object emit(Object object0, d d0) {
                                    com.kakao.kandinsky.signature.SignatureVieModel.handleIntent.4.invoke..inlined.map.1.2.1 signatureVieModel$handleIntent$4$invoke$$inlined$map$1$2$10;
                                    if(d0 instanceof com.kakao.kandinsky.signature.SignatureVieModel.handleIntent.4.invoke..inlined.map.1.2.1) {
                                        signatureVieModel$handleIntent$4$invoke$$inlined$map$1$2$10 = (com.kakao.kandinsky.signature.SignatureVieModel.handleIntent.4.invoke..inlined.map.1.2.1)d0;
                                        int v = signatureVieModel$handleIntent$4$invoke$$inlined$map$1$2$10.label;
                                        if((v & 0x80000000) == 0) {
                                            signatureVieModel$handleIntent$4$invoke$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                                                Object L$0;
                                                int label;
                                                Object result;

                                                {
                                                    com.kakao.kandinsky.signature.SignatureVieModel.handleIntent.4.invoke..inlined.map.1.2.this = signatureVieModel$handleIntent$4$invoke$$inlined$map$1$20;
                                                    super(d0);
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object object0) {
                                                    this.result = object0;
                                                    this.label |= 0x80000000;
                                                    return com.kakao.kandinsky.signature.SignatureVieModel.handleIntent.4.invoke..inlined.map.1.2.this.emit(null, this);
                                                }
                                            };
                                        }
                                        else {
                                            signatureVieModel$handleIntent$4$invoke$$inlined$map$1$2$10.label = v ^ 0x80000000;
                                        }
                                    }
                                    else {
                                        signatureVieModel$handleIntent$4$invoke$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                                            Object L$0;
                                            int label;
                                            Object result;

                                            {
                                                com.kakao.kandinsky.signature.SignatureVieModel.handleIntent.4.invoke..inlined.map.1.2.this = signatureVieModel$handleIntent$4$invoke$$inlined$map$1$20;
                                                super(d0);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                this.result = object0;
                                                this.label |= 0x80000000;
                                                return com.kakao.kandinsky.signature.SignatureVieModel.handleIntent.4.invoke..inlined.map.1.2.this.emit(null, this);
                                            }
                                        };
                                    }
                                    Object object1 = signatureVieModel$handleIntent$4$invoke$$inlined$map$1$2$10.result;
                                    Object object2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                    switch(signatureVieModel$handleIntent$4$invoke$$inlined$map$1$2$10.label) {
                                        case 0: {
                                            r.throwOnFailure(object1);
                                            i i0 = this.$this_unsafeFlow;
                                            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(((List)object0), 10));
                                            for(Object object3: ((List)object0)) {
                                                arrayList0.add(SignatureEntityKt.toSignature(((SignatureEntity)object3), this.$fontResIds$inlined));
                                            }
                                            signatureVieModel$handleIntent$4$invoke$$inlined$map$1$2$10.label = 1;
                                            return i0.emit(arrayList0, signatureVieModel$handleIntent$4$invoke$$inlined$map$1$2$10) == object2 ? object2 : L.INSTANCE;
                                        }
                                        case 1: {
                                            r.throwOnFailure(object1);
                                            return L.INSTANCE;
                                        }
                                        default: {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                    }
                                }
                            };
                            Object object0 = this.$this_unsafeTransform$inlined.collect(signatureVieModel$handleIntent$4$invoke$$inlined$map$1$20, d0);
                            return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
                        }
                    });
                    SignatureVieModel.this.sendEvent(signatureEvent$ShowHistory0);
                }
            }, null, new a() {
                {
                    SignatureVieModel.this = signatureVieModel0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    SignatureVieModel.this.sendIntent(Cancel.INSTANCE);
                }
            }, new a() {
                {
                    SignatureVieModel.this = signatureVieModel0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    SignatureVieModel.this.sendIntent(OnClickConfirm.INSTANCE);
                }
            }, new a() {
                {
                    SignatureVieModel.this = signatureVieModel0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    SignatureVieModel.this.sendIntent(OnClickMultipleConfirm.INSTANCE);
                }
            }, new U7.l() {
                {
                    SignatureVieModel.this = signatureVieModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Number)object0).floatValue());
                    return L.INSTANCE;
                }

                public final void invoke(float f) {
                    OnChangeImageSignatureAlpha signatureIntent$OnChangeImageSignatureAlpha0 = new OnChangeImageSignatureAlpha(f);
                    SignatureVieModel.this.sendIntent(signatureIntent$OnChangeImageSignatureAlpha0);
                }
            }, new U7.l() {
                {
                    SignatureVieModel.this = signatureVieModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((String)object0));
                    return L.INSTANCE;
                }

                public final void invoke(String s) {
                    A.checkNotNullParameter(s, "it");
                    UpdateImageSignature signatureIntent$UpdateImageSignature0 = new UpdateImageSignature(s);
                    SignatureVieModel.this.sendIntent(signatureIntent$UpdateImageSignature0);
                }
            }, new U7.l() {
                {
                    SignatureVieModel.this = signatureVieModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Signature)object0));
                    return L.INSTANCE;
                }

                public final void invoke(Signature signature0) {
                    A.checkNotNullParameter(signature0, "it");
                    ChangeSignature signatureIntent$ChangeSignature0 = new ChangeSignature(signature0);
                    SignatureVieModel.this.sendIntent(signatureIntent$ChangeSignature0);
                }
            }, new U7.l() {
                {
                    SignatureVieModel.this = signatureVieModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Number)object0).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(int v) {
                    DeleteHistory signatureIntent$DeleteHistory0 = new DeleteHistory(v);
                    SignatureVieModel.this.sendIntent(signatureIntent$DeleteHistory0);
                }
            }, 9095, null);
        }
        if(signatureIntent0 instanceof UpdatePhoto) {
            Signature signature0 = ((UpdatePhoto)signatureIntent0).getPhoto().getSignature();
            KDPhoto kDPhoto0 = ((UpdatePhoto)signatureIntent0).getPhoto();
            KDPhoto kDPhoto1 = ((UpdatePhoto)signatureIntent0).getPhoto();
            Text signature$Text0 = signature0 instanceof Text ? ((Text)signature0) : null;
            Image signature$Image0 = signature0 instanceof Image ? ((Image)signature0) : null;
            if(signature0 instanceof Text) {
                return SignatureUiState.copy$default(signatureUiState0, kDPhoto0, kDPhoto1, null, null, false, null, null, com.kakao.kandinsky.signature.contract.SignatureState.Text.INSTANCE, signature$Image0, signature$Text0, null, null, null, null, null, null, null, null, null, null, null, 0x1FFC7C, null);
            }
            return signature0 instanceof Image ? SignatureUiState.copy$default(signatureUiState0, kDPhoto0, kDPhoto1, null, null, false, null, null, com.kakao.kandinsky.signature.contract.SignatureState.Image.INSTANCE, signature$Image0, signature$Text0, null, null, null, null, null, null, null, null, null, null, null, 0x1FFC7C, null) : SignatureUiState.copy$default(signatureUiState0, kDPhoto0, kDPhoto1, null, null, false, null, null, None.INSTANCE, signature$Image0, signature$Text0, null, null, null, null, null, null, null, null, null, null, null, 0x1FFC7C, null);
        }
        if(signatureIntent0 instanceof UpdateContentBounds) {
            return SignatureUiState.copy$default(signatureUiState0, null, null, ((UpdateContentBounds)signatureIntent0).getBounds(), null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFFFB, null);
        }
        if(A.areEqual(signatureIntent0, OnClickMenuText.INSTANCE)) {
            KDTracker.clickEvent$default(KDTracker.INSTANCE, "sign-tab", "text-tab", null, null, 12, null);
            if(signatureUiState0.getSavedTextSignature() == null) {
                String s1 = signatureUiState0.getDefaultSignature();
                FontData fontData0 = (FontData)s0.firstOrNull(signatureUiState0.getFonts());
                if(fontData0 != null) {
                    integer0 = fontData0.getResource();
                }
                return SignatureUiState.copy$default(signatureUiState0, null, null, null, null, false, null, null, new TextEditor(new TextData(s1, b0.Companion.getWhite-0d7_KjU(), 100.0f, e0.Color(0xFF171717L), 20.0f, 0L, 0L, false, false, false, 0, integer0, 0.0f, 0.0f, 0x37E0, null), false, new a(signatureUiState0) {
                    final SignatureUiState $current;

                    {
                        SignatureVieModel.this = signatureVieModel0;
                        this.$current = signatureUiState0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        OnTextEditorClose signatureIntent$OnTextEditorClose0 = new OnTextEditorClose(this.$current.getState());
                        SignatureVieModel.this.sendIntent(signatureIntent$OnTextEditorClose0);
                    }
                }, new p() {
                    {
                        SignatureVieModel.this = signatureVieModel0;
                        super(2);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        this.invoke(((TextData)object0), ((Boolean)object1).booleanValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(TextData textData0, boolean z) {
                        A.checkNotNullParameter(textData0, "textData");
                        UpdateTextSignature signatureIntent$UpdateTextSignature0 = new UpdateTextSignature(true, textData0, z);
                        SignatureVieModel.this.sendIntent(signatureIntent$UpdateTextSignature0);
                    }
                }), null, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFF7F, null);
            }
            return A.areEqual(signatureUiState0.getState(), com.kakao.kandinsky.signature.contract.SignatureState.Text.INSTANCE) ? SignatureUiState.copy$default(signatureUiState0, null, null, null, null, false, null, null, new TextEditor(signatureUiState0.getSavedTextSignature().getEditTextData(), signatureUiState0.getSavedTextSignature().getWatermark(), new a(signatureUiState0) {
                final SignatureUiState $current;

                {
                    SignatureVieModel.this = signatureVieModel0;
                    this.$current = signatureUiState0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    OnTextEditorClose signatureIntent$OnTextEditorClose0 = new OnTextEditorClose(this.$current.getState());
                    SignatureVieModel.this.sendIntent(signatureIntent$OnTextEditorClose0);
                }
            }, new p() {
                {
                    SignatureVieModel.this = signatureVieModel0;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((TextData)object0), ((Boolean)object1).booleanValue());
                    return L.INSTANCE;
                }

                public final void invoke(TextData textData0, boolean z) {
                    A.checkNotNullParameter(textData0, "textData");
                    UpdateTextSignature signatureIntent$UpdateTextSignature0 = new UpdateTextSignature(false, textData0, z);
                    SignatureVieModel.this.sendIntent(signatureIntent$UpdateTextSignature0);
                }
            }), null, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFF7F, null) : SignatureUiState.copy$default(signatureUiState0, KDPhoto.copy-2Ycw6ww$default(signatureUiState0.getPhoto(), null, 0, null, 0L, false, 0, null, 0L, null, 0.0f, null, null, null, signatureUiState0.getSavedTextSignature(), 0x1FFF, null), null, null, null, false, null, null, com.kakao.kandinsky.signature.contract.SignatureState.Text.INSTANCE, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFF7E, null);
        }
        if(A.areEqual(signatureIntent0, OnClickMenuImage.INSTANCE)) {
            KDTracker.clickEvent$default(KDTracker.INSTANCE, "sign-tab", "image-tab", null, null, 12, null);
            if(signatureUiState0.getSavedImageSignature() != null) {
                com.kakao.kandinsky.signature.contract.SignatureState.Image signatureState$Image0 = com.kakao.kandinsky.signature.contract.SignatureState.Image.INSTANCE;
                if(!A.areEqual(signatureUiState0.getState(), signatureState$Image0)) {
                    return SignatureUiState.copy$default(signatureUiState0, KDPhoto.copy-2Ycw6ww$default(signatureUiState0.getPhoto(), null, 0, null, 0L, false, 0, null, 0L, null, 0.0f, null, null, null, signatureUiState0.getSavedImageSignature(), 0x1FFF, null), null, null, null, false, null, null, signatureState$Image0, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFF7E, null);
                }
            }
            this.sendEvent(ShowImageSelector.INSTANCE);
            return signatureUiState0;
        }
        if(signatureIntent0 instanceof OnChangeImageSignatureAlpha) {
            Image signature$Image1 = signatureUiState0.getSavedImageSignature();
            if(signature$Image1 != null) {
                Image signature$Image2 = Image.copy$default(signature$Image1, 0, null, ((OnChangeImageSignatureAlpha)signatureIntent0).getAlpha(), null, 11, null);
                return SignatureUiState.copy$default(signatureUiState0, KDPhoto.copy-2Ycw6ww$default(signatureUiState0.getPhoto(), null, 0, null, 0L, false, 0, null, 0L, null, 0.0f, null, null, null, signature$Image2, 0x1FFF, null), null, null, null, false, null, null, null, signature$Image2, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFEFE, null);
            }
            return SignatureUiState.copy$default(signatureUiState0, KDPhoto.copy-2Ycw6ww$default(signatureUiState0.getPhoto(), null, 0, null, 0L, false, 0, null, 0L, null, 0.0f, null, null, null, null, 0x1FFF, null), null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFEFE, null);
        }
        if(signatureIntent0 instanceof OnTextEditorClose) {
            Text signature$Text1 = signatureUiState0.getSavedTextSignature();
            if(signature$Text1 != null) {
                TextData textData0 = signature$Text1.getTextData();
                if(textData0 != null) {
                    String s2 = textData0.getText();
                    if(s2 != null && !T.isBlank(s2) == 1) {
                        return SignatureUiState.copy$default(signatureUiState0, null, null, null, null, false, null, null, com.kakao.kandinsky.signature.contract.SignatureState.Text.INSTANCE, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFF7F, null);
                    }
                }
            }
            return A.areEqual(((OnTextEditorClose)signatureIntent0).getState(), com.kakao.kandinsky.signature.contract.SignatureState.Text.INSTANCE) ? SignatureUiState.copy$default(signatureUiState0, null, null, null, null, false, null, null, None.INSTANCE, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFD7F, null) : SignatureUiState.copy$default(signatureUiState0, null, null, null, null, false, null, null, ((OnTextEditorClose)signatureIntent0).getState(), null, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFD7F, null);
        }
        if(signatureIntent0 instanceof UpdateTextSignature) {
            TextData textData1 = ((UpdateTextSignature)signatureIntent0).getTextData();
            boolean z1 = ((UpdateTextSignature)signatureIntent0).getWatermark();
            if(((UpdateTextSignature)signatureIntent0).getNew() || signatureUiState0.getSavedTextSignature() == null) {
                long v = textData1.getBoundsSize-NH-jbRc();
                long v1 = signatureUiState0.getDisplayCropRect().getSize-NH-jbRc();
                signatureMetaData1 = MetaDataConverter.INSTANCE.createTextInitMetaData-iLBOSCw(v, v1);
            }
            else {
                SignatureMetaData signatureMetaData0 = signatureUiState0.getSavedTextSignature().getMetaData();
                float f = O.r.getWidth-impl(textData1.getBoundsSize-NH-jbRc());
                float f1 = O.r.getWidth-impl(signatureMetaData0.getOriginalSize-NH-jbRc());
                signatureMetaData1 = SignatureMetaData.copy-_93gMUo$default(signatureMetaData0, textData1.getBoundsSize-NH-jbRc(), f * signatureMetaData0.getWidthRatio() / f1, 0.0f, 0.0f, 0.0f, 28, null);
            }
            Text signature$Text2 = new Text(0, textData1, z1, signatureMetaData1, 1, null);
            return SignatureUiState.copy$default(signatureUiState0, KDPhoto.copy-2Ycw6ww$default(signatureUiState0.getPhoto(), null, 0, null, 0L, false, 0, null, 0L, null, 0.0f, null, null, null, signature$Text2, 0x1FFF, null), null, null, null, false, null, null, null, null, signature$Text2, null, null, null, null, null, null, null, null, null, null, null, 0x1FFDFE, null);
        }
        if(signatureIntent0 instanceof UpdateImageSignature) {
            String s3 = ((UpdateImageSignature)signatureIntent0).getUri();
            long v2 = SizeExtensionKt.toComposeSize(this.getBitmapSizeUseCase.invoke(s3));
            Image signature$Image3 = signatureUiState0.getSavedImageSignature();
            if(signature$Image3 != null) {
                signature$Image4 = Image.copy$default(signature$Image3, 0, ((UpdateImageSignature)signatureIntent0).getUri(), 0.0f, SignatureMetaData.copy-_93gMUo$default(signatureUiState0.getSavedImageSignature().getMetaData(), v2, 0.0f, 0.0f, 0.0f, 0.0f, 30, null), 5, null);
                if(signature$Image4 != null) {
                    return SignatureUiState.copy$default(signatureUiState0, KDPhoto.copy-2Ycw6ww$default(signatureUiState0.getPhoto(), null, 0, null, 0L, false, 0, null, 0L, null, 0.0f, null, null, null, signature$Image4, 0x1FFF, null), null, null, null, false, null, null, com.kakao.kandinsky.signature.contract.SignatureState.Image.INSTANCE, signature$Image4, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFE7E, null);
                }
            }
            String s4 = ((UpdateImageSignature)signatureIntent0).getUri();
            long v3 = signatureUiState0.getDisplayCropRect().getSize-NH-jbRc();
            signature$Image4 = new Image(0, s4, 0.0f, MetaDataConverter.INSTANCE.createImageInitMetaData-iLBOSCw(v2, v3), 4, null);
            return SignatureUiState.copy$default(signatureUiState0, KDPhoto.copy-2Ycw6ww$default(signatureUiState0.getPhoto(), null, 0, null, 0L, false, 0, null, 0L, null, 0.0f, null, null, null, signature$Image4, 0x1FFF, null), null, null, null, false, null, null, com.kakao.kandinsky.signature.contract.SignatureState.Image.INSTANCE, signature$Image4, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFE7E, null);
        }
        if(signatureIntent0 instanceof MoveSignature) {
            Signature signature1 = signatureUiState0.getSelectedSignature();
            if(signature1 == null) {
                return signatureUiState0;
            }
            long v4 = j.Offset(O.i.getX-impl(((MoveSignature)signatureIntent0).getOffset-F1C5BW0()) / O.r.getWidth-impl(signatureUiState0.getDisplayCropRect().getSize-NH-jbRc()), O.i.getY-impl(((MoveSignature)signatureIntent0).getOffset-F1C5BW0()) / O.r.getWidth-impl(signatureUiState0.getDisplayCropRect().getSize-NH-jbRc()));
            if(signature1 instanceof Image) {
                Image signature$Image5 = Image.copy$default(((Image)signature1), 0, null, 0.0f, SignatureMetaData.copy-_93gMUo$default(signature1.getMetaData(), 0L, 0.0f, 0.0f, signature1.getMetaData().getHorizontalPaddingRatio() - O.i.getX-impl(v4), signature1.getMetaData().getVerticalPaddingRatio() - O.i.getY-impl(v4), 7, null), 7, null);
                signatureUiState1 = SignatureUiState.copy$default(signatureUiState0, KDPhoto.copy-2Ycw6ww$default(signatureUiState0.getPhoto(), null, 0, null, 0L, false, 0, null, 0L, null, 0.0f, null, null, null, signature$Image5, 0x1FFF, null), null, null, null, false, null, null, null, signature$Image5, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFEFE, null);
                return signatureUiState1 == null ? signatureUiState0 : signatureUiState1;
            }
            if(!(signature1 instanceof Text)) {
                throw new NoWhenBranchMatchedException();
            }
            Text signature$Text3 = Text.copy$default(((Text)signature1), 0, null, false, SignatureMetaData.copy-_93gMUo$default(signature1.getMetaData(), 0L, 0.0f, 0.0f, signature1.getMetaData().getHorizontalPaddingRatio() - O.i.getX-impl(v4), signature1.getMetaData().getVerticalPaddingRatio() - O.i.getY-impl(v4), 7, null), 7, null);
            signatureUiState1 = SignatureUiState.copy$default(signatureUiState0, KDPhoto.copy-2Ycw6ww$default(signatureUiState0.getPhoto(), null, 0, null, 0L, false, 0, null, 0L, null, 0.0f, null, null, null, signature$Text3, 0x1FFF, null), null, null, null, false, null, null, null, null, signature$Text3, null, null, null, null, null, null, null, null, null, null, null, 0x1FFDFE, null);
            return signatureUiState1 == null ? signatureUiState0 : signatureUiState1;
        }
        if(signatureIntent0 instanceof ScaleNRotateSelectSignature) {
            Signature signature2 = signatureUiState0.getSelectedSignature();
            if(signature2 == null) {
                return signatureUiState0;
            }
            float f2 = O.r.getWidth-impl(((ScaleNRotateSelectSignature)signatureIntent0).getSize-NH-jbRc());
            float f3 = O.r.getWidth-impl(signatureUiState0.getDisplayCropRect().getSize-NH-jbRc());
            SignatureMetaData signatureMetaData2 = signature2.getMetaData();
            SignatureMetaData signatureMetaData3 = SignatureMetaData.copy-_93gMUo$default(signatureMetaData2, 0L, f2 / f3, MatrixTransformKt.getTransform(((ScaleNRotateSelectSignature)signatureIntent0).getMatrix()).getRotateZ(), 0.0f, 0.0f, 25, null);
            long v5 = signatureUiState0.getDisplayCropRect().getSize-NH-jbRc();
            long v6 = MetaDataConverter.INSTANCE.calculatePaddingDiff-jT60Xlo(v5, signatureMetaData2, signatureMetaData3);
            SignatureMetaData signatureMetaData4 = SignatureMetaData.copy-_93gMUo$default(signatureMetaData3, 0L, 0.0f, 0.0f, signatureMetaData2.getHorizontalPaddingRatio() - O.i.getX-impl(v6), signatureMetaData2.getVerticalPaddingRatio() - O.i.getY-impl(v6), 7, null);
            if(signature2 instanceof Image) {
                KDTracker.clickEvent$default(KDTracker.INSTANCE, "sign-tab", "image-tab", "image-resize", null, 8, null);
                Image signature$Image6 = Image.copy$default(((Image)signature2), 0, null, 0.0f, signatureMetaData4, 7, null);
                signatureUiState1 = SignatureUiState.copy$default(signatureUiState0, KDPhoto.copy-2Ycw6ww$default(signatureUiState0.getPhoto(), null, 0, null, 0L, false, 0, null, 0L, null, 0.0f, null, null, null, signature$Image6, 0x1FFF, null), null, null, null, false, null, null, null, signature$Image6, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFEFE, null);
                return signatureUiState1 == null ? signatureUiState0 : signatureUiState1;
            }
            if(!(signature2 instanceof Text)) {
                throw new NoWhenBranchMatchedException();
            }
            KDTracker.clickEvent$default(KDTracker.INSTANCE, "sign-tab", "text-tab", "text-resize", null, 8, null);
            Text signature$Text4 = Text.copy$default(((Text)signature2), 0, null, false, signatureMetaData4, 7, null);
            signatureUiState1 = SignatureUiState.copy$default(signatureUiState0, KDPhoto.copy-2Ycw6ww$default(signatureUiState0.getPhoto(), null, 0, null, 0L, false, 0, null, 0L, null, 0.0f, null, null, null, signature$Text4, 0x1FFF, null), null, null, null, false, null, null, null, null, signature$Text4, null, null, null, null, null, null, null, null, null, null, null, 0x1FFDFE, null);
            return signatureUiState1 == null ? signatureUiState0 : signatureUiState1;
        }
        if(A.areEqual(signatureIntent0, RemoveSignature.INSTANCE)) {
            String s5 = signatureUiState0.getSelectedSignature() instanceof Text ? "text-tab" : "image_tab";
            KDTracker.clickEvent$default(KDTracker.INSTANCE, "sign-tab", s5, "deletesign", null, 8, null);
            Signature signature3 = signatureUiState0.getPhoto().getSignature();
            if(signature3 instanceof Image) {
                return SignatureUiState.copy$default(SignatureUiState.copy$default(signatureUiState0, null, null, null, null, false, null, null, None.INSTANCE, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFE7F, null), KDPhoto.copy-2Ycw6ww$default(signatureUiState0.getPhoto(), null, 0, null, 0L, false, 0, null, 0L, null, 0.0f, null, null, null, null, 0x1FFF, null), null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFFFE, null);
            }
            if(signature3 instanceof Text) {
                return SignatureUiState.copy$default(SignatureUiState.copy$default(signatureUiState0, null, null, null, null, false, null, null, None.INSTANCE, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFD7F, null), KDPhoto.copy-2Ycw6ww$default(signatureUiState0.getPhoto(), null, 0, null, 0L, false, 0, null, 0L, null, 0.0f, null, null, null, null, 0x1FFF, null), null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFFFE, null);
            }
            if(signature3 != null) {
                throw new NoWhenBranchMatchedException();
            }
            return SignatureUiState.copy$default(signatureUiState0, KDPhoto.copy-2Ycw6ww$default(signatureUiState0.getPhoto(), null, 0, null, 0L, false, 0, null, 0L, null, 0.0f, null, null, null, null, 0x1FFF, null), null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFFFE, null);
        }
        if(signatureIntent0 instanceof EditSignature) {
            Signature signature4 = ((EditSignature)signatureIntent0).getSignature();
            if(signature4 instanceof Text) {
                return SignatureUiState.copy$default(signatureUiState0, null, null, null, null, false, null, null, new TextEditor(((Text)signature4).getEditTextData(), ((Text)signature4).getWatermark(), new a(signatureUiState0) {
                    final SignatureUiState $current;

                    {
                        SignatureVieModel.this = signatureVieModel0;
                        this.$current = signatureUiState0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        OnTextEditorClose signatureIntent$OnTextEditorClose0 = new OnTextEditorClose(this.$current.getState());
                        SignatureVieModel.this.sendIntent(signatureIntent$OnTextEditorClose0);
                    }
                }, new p() {
                    {
                        SignatureVieModel.this = signatureVieModel0;
                        super(2);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        this.invoke(((TextData)object0), ((Boolean)object1).booleanValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(TextData textData0, boolean z) {
                        A.checkNotNullParameter(textData0, "textData");
                        UpdateTextSignature signatureIntent$UpdateTextSignature0 = new UpdateTextSignature(false, textData0, z);
                        SignatureVieModel.this.sendIntent(signatureIntent$UpdateTextSignature0);
                    }
                }), null, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFF7F, null);
            }
            if(signature4 instanceof Image) {
                this.sendEvent(ShowImageSelector.INSTANCE);
            }
            return signatureUiState0;
        }
        if(signatureIntent0 instanceof ChangeSignature) {
            Signature signature5 = ((ChangeSignature)signatureIntent0).getSignature();
            if(signature5 instanceof Image) {
                KDPhoto kDPhoto2 = KDPhoto.copy-2Ycw6ww$default(signatureUiState0.getPhoto(), null, 0, null, 0L, false, 0, null, 0L, null, 0.0f, null, null, null, ((ChangeSignature)signatureIntent0).getSignature(), 0x1FFF, null);
                Signature signature6 = ((ChangeSignature)signatureIntent0).getSignature();
                return SignatureUiState.copy$default(signatureUiState0, kDPhoto2, null, null, null, false, null, null, com.kakao.kandinsky.signature.contract.SignatureState.Image.INSTANCE, ((Image)signature6), null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFE7E, null);
            }
            if(!(signature5 instanceof Text)) {
                throw new NoWhenBranchMatchedException();
            }
            KDPhoto kDPhoto3 = KDPhoto.copy-2Ycw6ww$default(signatureUiState0.getPhoto(), null, 0, null, 0L, false, 0, null, 0L, null, 0.0f, null, null, null, ((ChangeSignature)signatureIntent0).getSignature(), 0x1FFF, null);
            Signature signature7 = ((ChangeSignature)signatureIntent0).getSignature();
            return SignatureUiState.copy$default(signatureUiState0, kDPhoto3, null, null, null, false, null, null, com.kakao.kandinsky.signature.contract.SignatureState.Text.INSTANCE, null, ((Text)signature7), null, null, null, null, null, null, null, null, null, null, null, 0x1FFD7E, null);
        }
        if(signatureIntent0 instanceof DeleteHistory) {
            kotlinx.coroutines.l.launch$default(E0.getViewModelScope(this), j0.getIO(), null, new p(signatureIntent0, null) {
                final SignatureIntent $intent;
                int label;

                {
                    SignatureVieModel.this = signatureVieModel0;
                    this.$intent = signatureIntent0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new com.kakao.kandinsky.signature.SignatureVieModel.handleIntent.19(SignatureVieModel.this, this.$intent, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((com.kakao.kandinsky.signature.SignatureVieModel.handleIntent.19)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    if(this.label != 0) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                    r.throwOnFailure(object0);
                    int v = ((DeleteHistory)this.$intent).getId();
                    SignatureVieModel.this.dao.delete(v);
                    return L.INSTANCE;
                }
            }, 2, null);
            return signatureUiState0;
        }
        if(A.areEqual(signatureIntent0, Cancel.INSTANCE)) {
            com.kakao.kandinsky.signature.SignatureVieModel.handleIntent.sendGoHomeEvent.1 signatureVieModel$handleIntent$sendGoHomeEvent$10 = new a() {
                {
                    SignatureVieModel.this = signatureVieModel0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    Go signatureEvent$Go0 = new Go(Destination.HOME);
                    SignatureVieModel.this.sendEvent(signatureEvent$Go0);
                }
            };
            if(signatureUiState0.getChanged()) {
                this.sendEvent(new ShowDialog(new DialogUiState(0, 0, signatureVieModel$handleIntent$sendGoHomeEvent$10, 3, null)));
                return signatureUiState0;
            }
            signatureVieModel$handleIntent$sendGoHomeEvent$10.invoke();
            return signatureUiState0;
        }
        if(A.areEqual(signatureIntent0, OnClickConfirm.INSTANCE)) {
            this.saveSignature(signatureUiState0.getSelectedSignature(), new U7.l(signatureUiState0) {
                final SignatureUiState $current;

                {
                    SignatureVieModel.this = signatureVieModel0;
                    this.$current = signatureUiState0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Signature)object0));
                    return L.INSTANCE;
                }

                public final void invoke(Signature signature0) {
                    UpdateConfirm signatureEvent$UpdateConfirm0 = new UpdateConfirm(KDPhoto.copy-2Ycw6ww$default(this.$current.getPhoto(), null, 0, null, 0L, false, 0, null, 0L, null, 0.0f, null, null, null, signature0, 0x1FFF, null));
                    SignatureVieModel.this.sendEvent(signatureEvent$UpdateConfirm0);
                }
            });
            return signatureUiState0;
        }
        if(!A.areEqual(signatureIntent0, OnClickMultipleConfirm.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        this.saveSignature(signatureUiState0.getSelectedSignature(), new U7.l(signatureUiState0) {
            final SignatureUiState $current;

            {
                SignatureVieModel.this = signatureVieModel0;
                this.$current = signatureUiState0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Signature)object0));
                return L.INSTANCE;
            }

            public final void invoke(Signature signature0) {
                UpdateMultipleConfirm signatureEvent$UpdateMultipleConfirm0 = new UpdateMultipleConfirm(KDPhoto.copy-2Ycw6ww$default(this.$current.getPhoto(), null, 0, null, 0L, false, 0, null, 0L, null, 0.0f, null, null, null, signature0, 0x1FFF, null));
                SignatureVieModel.this.sendEvent(signatureEvent$UpdateMultipleConfirm0);
            }
        });
        return signatureUiState0;
    }

    @Override  // com.kakao.kandinsky.base.KDMviViewModel
    public Object handleIntent(Object object0, Object object1) {
        return this.handleIntent(((SignatureUiState)object0), ((SignatureIntent)object1));
    }

    private final void saveSignature(Signature signature0, U7.l l0) {
        kotlinx.coroutines.l.launch$default(E0.getViewModelScope(this), j0.getIO(), null, new p(l0, this, null) {
            final U7.l $onComplete;
            final Signature $signature;
            int label;

            {
                this.$signature = signature0;
                this.$onComplete = l0;
                SignatureVieModel.this = signatureVieModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.kandinsky.signature.SignatureVieModel.saveSignature.2(this.$signature, this.$onComplete, SignatureVieModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.signature.SignatureVieModel.saveSignature.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                L l1;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                Signature signature0 = this.$signature;
                if(signature0 == null) {
                    l1 = null;
                }
                else {
                    U7.l l0 = this.$onComplete;
                    int v = SignatureVieModel.this.dao.insertOrUpdate(SignatureEntityKt.toEntity(signature0));
                    if(signature0 instanceof Image) {
                        l0.invoke(Image.copy$default(((Image)signature0), v, null, 0.0f, null, 14, null));
                    }
                    else {
                        if(!(signature0 instanceof Text)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        l0.invoke(Text.copy$default(((Text)signature0), v, null, false, null, 14, null));
                    }
                    l1 = L.INSTANCE;
                }
                if(l1 == null) {
                    this.$onComplete.invoke(null);
                }
                return L.INSTANCE;
            }
        }, 2, null);
    }

    public static void saveSignature$default(SignatureVieModel signatureVieModel0, Signature signature0, U7.l l0, int v, Object object0) {
        if((v & 2) != 0) {
            l0 = com.kakao.kandinsky.signature.SignatureVieModel.saveSignature.1.INSTANCE;
        }
        signatureVieModel0.saveSignature(signature0, l0);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\b\u0010\u0001\u001A\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/Signature;", "it", "Lkotlin/L;", "invoke", "(Lcom/kakao/kandinsky/core/kdphoto/Signature;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.signature.SignatureVieModel.saveSignature.1 extends Lambda implements U7.l {
            public static final com.kakao.kandinsky.signature.SignatureVieModel.saveSignature.1 INSTANCE;

            static {
                com.kakao.kandinsky.signature.SignatureVieModel.saveSignature.1.INSTANCE = new com.kakao.kandinsky.signature.SignatureVieModel.saveSignature.1();
            }

            public com.kakao.kandinsky.signature.SignatureVieModel.saveSignature.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Signature)object0));
                return L.INSTANCE;
            }

            public final void invoke(Signature signature0) {
            }
        }

    }
}

