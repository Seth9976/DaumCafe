package com.kakao.kandinsky.text;

import O.i;
import O.j;
import O.l;
import O.r;
import O.s;
import U7.a;
import android.graphics.Matrix;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.e0;
import com.kakao.kandinsky.base.KDMviViewModel;
import com.kakao.kandinsky.base.contract.Destination;
import com.kakao.kandinsky.base.contract.KDEvent.Go;
import com.kakao.kandinsky.base.contract.KDEvent.UpdateConfirm;
import com.kakao.kandinsky.core.kdphoto.Decoration.Absolute;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.core.kdphoto.KDPhotoKt;
import com.kakao.kandinsky.core.kdphoto.Text;
import com.kakao.kandinsky.core.kdphoto.TextData;
import com.kakao.kandinsky.decoration.DecorationControllerInterface.DefaultImpls;
import com.kakao.kandinsky.decoration.DecorationControllerInterface;
import com.kakao.kandinsky.designsystem.util.MatrixTransformKt;
import com.kakao.kandinsky.designsystem.util.OffsetExtensionKt;
import com.kakao.kandinsky.designsystem.util.Transform;
import com.kakao.kandinsky.text.contract.TextIntent.Cancel;
import com.kakao.kandinsky.text.contract.TextIntent.ChangeModeToControl;
import com.kakao.kandinsky.text.contract.TextIntent.ChangeModeToInput;
import com.kakao.kandinsky.text.contract.TextIntent.Confirm;
import com.kakao.kandinsky.text.contract.TextIntent.Init;
import com.kakao.kandinsky.text.contract.TextIntent.MoveSelectDeco;
import com.kakao.kandinsky.text.contract.TextIntent.RemoveAllDeco;
import com.kakao.kandinsky.text.contract.TextIntent.RemoveSelectDeco;
import com.kakao.kandinsky.text.contract.TextIntent.ScaleNRotateSelectDeco;
import com.kakao.kandinsky.text.contract.TextIntent.SelectDecoText;
import com.kakao.kandinsky.text.contract.TextIntent.UpdateContentBounds;
import com.kakao.kandinsky.text.contract.TextIntent.UpdatePhoto;
import com.kakao.kandinsky.text.contract.TextIntent.UpdateTextData;
import com.kakao.kandinsky.text.contract.TextIntent;
import com.kakao.kandinsky.text.contract.TextMode.Control;
import com.kakao.kandinsky.text.contract.TextMode.Input;
import com.kakao.kandinsky.text.contract.TextUiState;
import com.kakao.kandinsky.textedit.contract.FontData;
import com.kakao.kandinsky.utils.Logger;
import com.kakao.kandinsky.utils.MatrixExtensionKt;
import com.kakao.kandinsky.utils.MatrixValues;
import com.kakao.kandinsky.utils.MatrixValuesKt;
import com.kakao.kdtracker.KDTracker;
import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.f0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\b\u0007¢\u0006\u0002\u0010\u0005J\u0010\u0010\u000B\u001A\u00020\f2\u0006\u0010\r\u001A\u00020\u000EH\u0002J\u0018\u0010\u000F\u001A\u00020\b2\u0006\u0010\r\u001A\u00020\u000E2\u0006\u0010\u0010\u001A\u00020\u0011H\u0002J\u0018\u0010\u0012\u001A\u00020\u00022\u0006\u0010\u0013\u001A\u00020\u00022\u0006\u0010\u0014\u001A\u00020\u0003H\u0014J\f\u0010\u0015\u001A\u00020\u0011*\u00020\u0002H\u0002R\u0017\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/kakao/kandinsky/text/TextViewModel;", "Lcom/kakao/kandinsky/base/KDMviViewModel;", "Lcom/kakao/kandinsky/text/contract/TextUiState;", "Lcom/kakao/kandinsky/text/contract/TextIntent;", "Lcom/kakao/kandinsky/base/contract/KDEvent;", "()V", "controller", "Lcom/kakao/kandinsky/decoration/DecorationControllerInterface;", "Lcom/kakao/kandinsky/core/kdphoto/Text;", "getController", "()Lcom/kakao/kandinsky/decoration/DecorationControllerInterface;", "getInitMatrix", "Landroid/graphics/Matrix;", "photo", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "getInitTextDecoration", "textData", "Lcom/kakao/kandinsky/core/kdphoto/TextData;", "handleIntent", "current", "intent", "getDefaultFontData", "text_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class TextViewModel extends KDMviViewModel {
    public static final int $stable;
    private final DecorationControllerInterface controller;

    public TextViewModel() {
        super(new TextUiState(null, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFF, null));
        this.controller = new DecorationControllerInterface() {
            {
                TextViewModel.this = textViewModel0;
                super();
            }

            @Override  // com.kakao.kandinsky.decoration.DecorationControllerInterface
            public boolean isInDisplayRect-v05aCt0(long v, l l0, Matrix matrix0, long v1) {
                return DefaultImpls.isInDisplayRect-v05aCt0(this, v, l0, matrix0, v1);
            }

            @Override  // com.kakao.kandinsky.decoration.DecorationControllerInterface
            public void onClickEmptyArea-k-4lQ0M(long v) {
            }

            public void onDelete(Text text0) {
                A.checkNotNullParameter(text0, "decoration");
                RemoveSelectDeco textIntent$RemoveSelectDeco0 = new RemoveSelectDeco(text0);
                TextViewModel.this.sendIntent(textIntent$RemoveSelectDeco0);
            }

            @Override  // com.kakao.kandinsky.decoration.DecorationControllerInterface
            public void onDelete(Object object0) {
                this.onDelete(((Text)object0));
            }

            public void onDrag-Uv8p0NA(Text text0, long v) {
                A.checkNotNullParameter(text0, "decoration");
                MoveSelectDeco textIntent$MoveSelectDeco0 = new MoveSelectDeco(text0, v, null);
                TextViewModel.this.sendIntent(textIntent$MoveSelectDeco0);
            }

            @Override  // com.kakao.kandinsky.decoration.DecorationControllerInterface
            public void onDrag-Uv8p0NA(Object object0, long v) {
                this.onDrag-Uv8p0NA(((Text)object0), v);
            }

            public void onOutOfImage(Text text0) {
                A.checkNotNullParameter(text0, "decoration");
                this.onDelete(text0);
            }

            @Override  // com.kakao.kandinsky.decoration.DecorationControllerInterface
            public void onOutOfImage(Object object0) {
                this.onOutOfImage(((Text)object0));
            }

            public void onPress(Text text0) {
                SelectDecoText textIntent$SelectDecoText0 = new SelectDecoText(text0);
                TextViewModel.this.sendIntent(textIntent$SelectDecoText0);
            }

            @Override  // com.kakao.kandinsky.decoration.DecorationControllerInterface
            public void onPress(Object object0) {
                this.onPress(((Text)object0));
            }

            public void onScaleAndRotate-12SF9DM(Text text0, long v, Matrix matrix0) {
                A.checkNotNullParameter(text0, "decoration");
                A.checkNotNullParameter(matrix0, "matrix");
                ScaleNRotateSelectDeco textIntent$ScaleNRotateSelectDeco0 = new ScaleNRotateSelectDeco(text0, v, matrix0, null);
                TextViewModel.this.sendIntent(textIntent$ScaleNRotateSelectDeco0);
            }

            @Override  // com.kakao.kandinsky.decoration.DecorationControllerInterface
            public void onScaleAndRotate-12SF9DM(Object object0, long v, Matrix matrix0) {
                this.onScaleAndRotate-12SF9DM(((Text)object0), v, matrix0);
            }

            public void onTap(Text text0) {
                A.checkNotNullParameter(text0, "decoration");
                ChangeModeToInput textIntent$ChangeModeToInput0 = new ChangeModeToInput(false);
                TextViewModel.this.sendIntent(textIntent$ChangeModeToInput0);
            }

            @Override  // com.kakao.kandinsky.decoration.DecorationControllerInterface
            public void onTap(Object object0) {
                this.onTap(((Text)object0));
            }
        };
    }

    public final DecorationControllerInterface getController() {
        return this.controller;
    }

    private final TextData getDefaultFontData(TextUiState textUiState0) {
        FontData fontData0 = (FontData)s0.firstOrNull(textUiState0.getFonts());
        return fontData0 == null ? new TextData("", b0.Companion.getWhite-0d7_KjU(), 100.0f, e0.Color(0xFF171717L), 0.0f, 0L, 0L, false, false, false, 0, null, 0.0f, 0.0f, 0x37E0, null) : new TextData("", b0.Companion.getWhite-0d7_KjU(), 100.0f, e0.Color(0xFF171717L), 0.0f, 0L, 0L, false, false, false, 0, fontData0.getResource(), 0.0f, 0.0f, 0x37E0, null);
    }

    private final Matrix getInitMatrix(KDPhoto kDPhoto0) {
        long v = kDPhoto0.getCropCenter-F1C5BW0();
        Matrix matrix0 = kDPhoto0.getMatrix();
        matrix0.postTranslate(-i.getX-impl(v), -i.getY-impl(v));
        Matrix matrix1 = new Matrix();
        matrix0.invert(matrix1);
        return matrix1;
    }

    private final Text getInitTextDecoration(KDPhoto kDPhoto0, TextData textData0) {
        float f = r.getWidth-impl(kDPhoto0.getCropSize-NH-jbRc());
        return new Text(kDPhoto0.getNewDecoNo(), MatrixValuesKt.getMatrixValues(this.getInitMatrix(kDPhoto0)), r.times-7Ah8Wj8(textData0.getBoundsSize-NH-jbRc(), f / 1000.0f), textData0, null);
    }

    public TextUiState handleIntent(TextUiState textUiState0, TextIntent textIntent0) {
        Text text2;
        Text text0;
        Object object0 = null;
        A.checkNotNullParameter(textUiState0, "current");
        A.checkNotNullParameter(textIntent0, "intent");
        if(textIntent0 instanceof Init) {
            List list0 = f0.createListBuilder();
            if(((Init)textIntent0).getAllowSystemFont()) {
                list0.add(FontData.Companion.getSYSTEM_FONT());
            }
            Map map0 = ((Init)textIntent0).getFontResources();
            ArrayList arrayList0 = new ArrayList(map0.size());
            for(Object object1: map0.entrySet()) {
                arrayList0.add(new FontData(((String)((Map.Entry)object1).getKey()), ((Integer)((Map.Entry)object1).getValue())));
            }
            list0.addAll(arrayList0);
            List list1 = f0.build(list0);
            return TextUiState.copy$default(textUiState0, null, null, null, null, new U7.l() {
                {
                    TextViewModel.this = textViewModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((l)object0));
                    return L.INSTANCE;
                }

                public final void invoke(l l0) {
                    A.checkNotNullParameter(l0, "it");
                    UpdateContentBounds textIntent$UpdateContentBounds0 = new UpdateContentBounds(l0);
                    TextViewModel.this.sendIntent(textIntent$UpdateContentBounds0);
                }
            }, list1, null, new U7.l() {
                {
                    TextViewModel.this = textViewModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Boolean)object0).booleanValue());
                    return L.INSTANCE;
                }

                public final void invoke(boolean z) {
                    ChangeModeToInput textIntent$ChangeModeToInput0 = new ChangeModeToInput(z);
                    TextViewModel.this.sendIntent(textIntent$ChangeModeToInput0);
                }
            }, new a() {
                {
                    TextViewModel.this = textViewModel0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    TextViewModel.this.sendIntent(ChangeModeToControl.INSTANCE);
                }
            }, new U7.l() {
                {
                    TextViewModel.this = textViewModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((TextData)object0));
                    return L.INSTANCE;
                }

                public final void invoke(TextData textData0) {
                    UpdateTextData textIntent$UpdateTextData0 = new UpdateTextData(textData0);
                    TextViewModel.this.sendIntent(textIntent$UpdateTextData0);
                }
            }, new a() {
                {
                    TextViewModel.this = textViewModel0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    TextViewModel.this.sendIntent(RemoveAllDeco.INSTANCE);
                }
            }, new a() {
                {
                    TextViewModel.this = textViewModel0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    SelectDecoText textIntent$SelectDecoText0 = new SelectDecoText(null);
                    TextViewModel.this.sendIntent(textIntent$SelectDecoText0);
                    TextViewModel.this.sendIntent(Cancel.INSTANCE);
                }
            }, new a() {
                {
                    TextViewModel.this = textViewModel0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    SelectDecoText textIntent$SelectDecoText0 = new SelectDecoText(null);
                    TextViewModel.this.sendIntent(textIntent$SelectDecoText0);
                    TextViewModel.this.sendIntent(Confirm.INSTANCE);
                }
            }, 0x4F, null);
        }
        if(textIntent0 instanceof UpdatePhoto) {
            for(Object object2: ((UpdatePhoto)textIntent0).getPhoto().getDecorationList()) {
                if(((Absolute)object2) instanceof Text) {
                    object0 = object2;
                    break;
                }
                if(false) {
                    break;
                }
            }
            KDPhoto kDPhoto0 = ((UpdatePhoto)textIntent0).getPhoto();
            KDPhoto kDPhoto1 = ((UpdatePhoto)textIntent0).getPhoto();
            return object0 == null ? TextUiState.copy$default(textUiState0, kDPhoto0, null, kDPhoto1, null, null, null, Control.INSTANCE, null, null, null, null, null, null, 0x1FBA, null) : TextUiState.copy$default(textUiState0, kDPhoto0, null, kDPhoto1, null, null, null, new Input(this.getDefaultFontData(textUiState0)), null, null, null, null, null, null, 0x1FBA, null);
        }
        if(textIntent0 instanceof UpdateContentBounds) {
            return TextUiState.copy$default(textUiState0, null, null, null, ((UpdateContentBounds)textIntent0).getBounds(), null, null, null, null, null, null, null, null, null, 0x1FF7, null);
        }
        if(textIntent0 instanceof ChangeModeToInput) {
            String s = ((ChangeModeToInput)textIntent0).getNew() ? "addtext" : "text-edit";
            KDTracker.clickEvent$default(KDTracker.INSTANCE, "text-tab", s, null, null, 12, null);
            if(((ChangeModeToInput)textIntent0).getNew()) {
                text0 = null;
            }
            else {
                text0 = textUiState0.getSelectedText();
                if(text0 == null) {
                    ArrayList arrayList1 = new ArrayList();
                    for(Object object3: textUiState0.getPhoto().getDecorationList()) {
                        if(object3 instanceof Text) {
                            arrayList1.add(object3);
                        }
                    }
                    text0 = (Text)s0.lastOrNull(arrayList1);
                }
            }
            Integer integer0 = text0 == null ? null : text0.getNo();
            if(text0 != null) {
                TextData textData0 = text0.getTextData();
                return textData0 == null ? TextUiState.copy$default(textUiState0, null, integer0, null, null, null, null, new Input(this.getDefaultFontData(textUiState0)), null, null, null, null, null, null, 0x1FBD, null) : TextUiState.copy$default(textUiState0, null, integer0, null, null, null, null, new Input(textData0), null, null, null, null, null, null, 0x1FBD, null);
            }
            return TextUiState.copy$default(textUiState0, null, integer0, null, null, null, null, new Input(this.getDefaultFontData(textUiState0)), null, null, null, null, null, null, 0x1FBD, null);
        }
        if(textIntent0 instanceof ChangeModeToControl) {
            return TextUiState.copy$default(textUiState0, null, null, null, null, null, null, Control.INSTANCE, null, null, null, null, null, null, 0x1FBF, null);
        }
        if(textIntent0 instanceof UpdateTextData) {
            TextData textData1 = ((UpdateTextData)textIntent0).getData();
            Logger.INSTANCE.log("update text data " + textData1);
            TextData textData2 = ((UpdateTextData)textIntent0).getData();
            Text text1 = textUiState0.getSelectedText();
            if(text1 != null && textData2 != null) {
                float f = r.getWidth-impl(text1.getSize-NH-jbRc());
                float f1 = r.getWidth-impl(text1.getTextData().getBoundsSize-NH-jbRc());
                text2 = Text.copy-FXPwcMo$default(text1, 0, null, r.times-7Ah8Wj8(textData2.getBoundsSize-NH-jbRc(), f / f1), textData2, 3, null);
            }
            else if(text1 != null) {
                text2 = null;
            }
            else if(textData2 != null) {
                text2 = this.getInitTextDecoration(textUiState0.getPhoto(), textData2);
            }
            else {
                text2 = null;
            }
            KDPhoto kDPhoto2 = KDPhotoKt.updateDecoration(textUiState0.getPhoto(), (text2 == null ? null : text2.getNo()), text2);
            return text2 == null ? TextUiState.copy$default(textUiState0, kDPhoto2, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFC, null) : TextUiState.copy$default(textUiState0, kDPhoto2, text2.getNo(), null, null, null, null, null, null, null, null, null, null, null, 0x1FFC, null);
        }
        if(textIntent0 instanceof SelectDecoText) {
            Text text3 = ((SelectDecoText)textIntent0).getText();
            KDPhoto kDPhoto3 = KDPhotoKt.updateDecoration(textUiState0.getPhoto(), (text3 == null ? null : text3.getNo()), ((SelectDecoText)textIntent0).getText());
            Text text4 = ((SelectDecoText)textIntent0).getText();
            return text4 == null ? TextUiState.copy$default(textUiState0, kDPhoto3, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFC, null) : TextUiState.copy$default(textUiState0, kDPhoto3, text4.getNo(), null, null, null, null, null, null, null, null, null, null, null, 0x1FFC, null);
        }
        if(textIntent0 instanceof RemoveSelectDeco) {
            KDTracker.clickEvent$default(KDTracker.INSTANCE, "text-tab", "deletetext", null, null, 12, null);
            return TextUiState.copy$default(textUiState0, KDPhotoKt.updateDecoration(textUiState0.getPhoto(), ((RemoveSelectDeco)textIntent0).getText().getNo(), null), null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFE, null);
        }
        if(textIntent0 instanceof MoveSelectDeco) {
            Text text5 = ((MoveSelectDeco)textIntent0).getText();
            long v = ((MoveSelectDeco)textIntent0).getOffset-F1C5BW0();
            return TextUiState.copy$default(textUiState0, KDPhotoKt.updateDecoration(textUiState0.getPhoto(), text5.getNo(), Text.copy-FXPwcMo$default(text5, 0, MatrixValuesKt.getMatrixValues(MatrixExtensionKt.buildMatrix(text5.getMatrix(), new U7.l() {
                final long $offset;

                {
                    this.$offset = v;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Matrix)object0));
                    return L.INSTANCE;
                }

                public final void invoke(Matrix matrix0) {
                    A.checkNotNullParameter(matrix0, "$this$buildMatrix");
                    matrix0.postTranslate(i.getX-impl(this.$offset), i.getY-impl(this.$offset));
                }
            })), 0L, null, 13, null)), null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFE, null);
        }
        if(textIntent0 instanceof ScaleNRotateSelectDeco) {
            KDTracker.clickEvent$default(KDTracker.INSTANCE, "text-tab", "text-resize", null, null, 12, null);
            Text text6 = ((ScaleNRotateSelectDeco)textIntent0).getText();
            Matrix matrix0 = ((ScaleNRotateSelectDeco)textIntent0).getMatrix();
            long v1 = s.Size(i.getDistance-impl(OffsetExtensionKt.mapVector-Uv8p0NA(matrix0, j.Offset(r.getWidth-impl(((ScaleNRotateSelectDeco)textIntent0).getSize-NH-jbRc()), 0.0f))), i.getDistance-impl(OffsetExtensionKt.mapVector-Uv8p0NA(matrix0, j.Offset(0.0f, r.getHeight-impl(((ScaleNRotateSelectDeco)textIntent0).getSize-NH-jbRc())))));
            Transform transform0 = MatrixTransformKt.getTransform(matrix0);
            Text text7 = Text.copy-FXPwcMo$default(text6, 0, MatrixValuesKt.getMatrixValues(Transform.copy$default(transform0, ((float)MatrixValues.get-impl(text6.getMatrixValues-pp_Gbr8(), 2)), ((float)MatrixValues.get-impl(text6.getMatrixValues-pp_Gbr8(), 5)), 0.0f, (Float.compare(transform0.getScaleX(), 0.0f) >= 0 ? 1.0f : -1.0f), (transform0.getScaleY() < 0.0f ? -1.0f : 1.0f), 4, null).getMatrix()), v1, null, 9, null);
            return TextUiState.copy$default(textUiState0, KDPhotoKt.updateDecoration(textUiState0.getPhoto(), text7.getNo(), text7), text7.getNo(), null, null, null, null, null, null, null, null, null, null, null, 0x1FFC, null);
        }
        if(A.areEqual(textIntent0, RemoveAllDeco.INSTANCE)) {
            KDTracker.clickEvent$default(KDTracker.INSTANCE, "text-tab", "removeall", null, null, 12, null);
            KDPhoto kDPhoto4 = textUiState0.getPhoto();
            ArrayList arrayList2 = new ArrayList();
            for(Object object4: kDPhoto4.getDecorationList()) {
                if(!(((Absolute)object4) instanceof Text)) {
                    arrayList2.add(object4);
                }
            }
            return TextUiState.copy$default(textUiState0, KDPhoto.copy-2Ycw6ww$default(kDPhoto4, null, 0, null, 0L, false, 0, null, 0L, null, 0.0f, null, D8.a.toPersistentList(arrayList2), null, null, 0x37FF, null), null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFC, null);
        }
        if(A.areEqual(textIntent0, Cancel.INSTANCE)) {
            this.cancel(this, textUiState0.getChanged());
            return textUiState0;
        }
        if(!(textIntent0 instanceof Confirm)) {
            throw new NoWhenBranchMatchedException();
        }
        this.sendEvent(new UpdateConfirm(textUiState0.getPhoto()));
        this.sendEvent(new Go(Destination.HOME));
        return textUiState0;
    }

    @Override  // com.kakao.kandinsky.base.KDMviViewModel
    public Object handleIntent(Object object0, Object object1) {
        return this.handleIntent(((TextUiState)object0), ((TextIntent)object1));
    }
}

