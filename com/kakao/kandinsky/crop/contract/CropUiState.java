package com.kakao.kandinsky.crop.contract;

import B.e;
import O.i;
import O.l;
import U7.a;
import U7.p;
import android.graphics.Matrix;
import androidx.compose.animation.j0;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.designsystem.util.RectExtensionKt;
import com.kakao.kandinsky.preview.PreviewUiState;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u000B\b\u0087\b\u0018\u00002\u00020\u0001B\u00F3\u0002\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002\u0012\u0014\b\u0002\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\b\u001A\u00020\u0007\u0012\b\b\u0002\u0010\t\u001A\u00020\u0007\u0012\b\b\u0002\u0010\u000B\u001A\u00020\n\u0012\u0014\b\u0002\u0010\f\u001A\u000E\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\u000E\u001A\u00020\r\u0012\u0014\b\u0002\u0010\u000F\u001A\u000E\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\u0010\u001A\u00020\r\u0012\n\b\u0002\u0010\u0011\u001A\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0013\u001A\u00020\u0012\u0012\b\b\u0002\u0010\u0014\u001A\u00020\u0012\u0012\u0014\b\u0002\u0010\u0016\u001A\u000E\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0014\b\u0002\u0010\u0018\u001A\u000E\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0014\b\u0002\u0010\u0019\u001A\u000E\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0014\b\u0002\u0010\u001B\u001A\u000E\u0012\u0004\u0012\u00020\u001A\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u001A\b\u0002\u0010\u001E\u001A\u0014\u0012\u0004\u0012\u00020\u001A\u0012\u0004\u0012\u00020\u001D\u0012\u0004\u0012\u00020\u00050\u001C\u0012\u000E\b\u0002\u0010 \u001A\b\u0012\u0004\u0012\u00020\u00050\u001F\u0012\b\b\u0002\u0010\"\u001A\u00020!\u0012\u0014\b\u0002\u0010#\u001A\u000E\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010$\u001A\u00020\n\u0012\u000E\b\u0002\u0010%\u001A\b\u0012\u0004\u0012\u00020\u00050\u001F\u0012\u000E\b\u0002\u0010&\u001A\b\u0012\u0004\u0012\u00020\u00050\u001F\u00A2\u0006\u0004\b\'\u0010(J\u0010\u0010)\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b)\u0010*J\u001C\u0010+\u001A\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004H\u00C6\u0003\u00A2\u0006\u0004\b+\u0010,J\u0010\u0010-\u001A\u00020\u0007H\u00C6\u0003\u00A2\u0006\u0004\b-\u0010.J\u0010\u0010/\u001A\u00020\nH\u00C6\u0003\u00A2\u0006\u0004\b/\u00100J\u001C\u00101\u001A\u000E\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0004H\u00C6\u0003\u00A2\u0006\u0004\b1\u0010,J\u0010\u00102\u001A\u00020\rH\u00C6\u0003\u00A2\u0006\u0004\b2\u00103J\u001C\u00104\u001A\u000E\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u0004H\u00C6\u0003\u00A2\u0006\u0004\b4\u0010,J\u0010\u00105\u001A\u00020\rH\u00C6\u0003\u00A2\u0006\u0004\b5\u00103J\u0012\u00106\u001A\u0004\u0018\u00010\rH\u00C6\u0003\u00A2\u0006\u0004\b6\u00103J\u0010\u00107\u001A\u00020\u0012H\u00C6\u0003\u00A2\u0006\u0004\b7\u00108J\u0010\u00109\u001A\u00020\u0012H\u00C6\u0003\u00A2\u0006\u0004\b9\u00108J\u001C\u0010:\u001A\u000E\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u0004H\u00C6\u0003\u00A2\u0006\u0004\b:\u0010,J\u001C\u0010;\u001A\u000E\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00050\u0004H\u00C6\u0003\u00A2\u0006\u0004\b;\u0010,J\u001C\u0010<\u001A\u000E\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0004H\u00C6\u0003\u00A2\u0006\u0004\b<\u0010,J\u001C\u0010=\u001A\u000E\u0012\u0004\u0012\u00020\u001A\u0012\u0004\u0012\u00020\u00050\u0004H\u00C6\u0003\u00A2\u0006\u0004\b=\u0010,J\"\u0010>\u001A\u0014\u0012\u0004\u0012\u00020\u001A\u0012\u0004\u0012\u00020\u001D\u0012\u0004\u0012\u00020\u00050\u001CH\u00C6\u0003\u00A2\u0006\u0004\b>\u0010?J\u0016\u0010@\u001A\b\u0012\u0004\u0012\u00020\u00050\u001FH\u00C6\u0003\u00A2\u0006\u0004\b@\u0010AJ\u0010\u0010B\u001A\u00020!H\u00C6\u0003\u00A2\u0006\u0004\bB\u0010CJ\u001C\u0010D\u001A\u000E\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00050\u0004H\u00C6\u0003\u00A2\u0006\u0004\bD\u0010,J\u0010\u0010E\u001A\u00020\nH\u00C6\u0003\u00A2\u0006\u0004\bE\u00100J\u0016\u0010F\u001A\b\u0012\u0004\u0012\u00020\u00050\u001FH\u00C6\u0003\u00A2\u0006\u0004\bF\u0010AJ\u0016\u0010G\u001A\b\u0012\u0004\u0012\u00020\u00050\u001FH\u00C6\u0003\u00A2\u0006\u0004\bG\u0010AJ\u00FC\u0002\u0010H\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\u0014\b\u0002\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001A\u00020\u00072\b\b\u0002\u0010\t\u001A\u00020\u00072\b\b\u0002\u0010\u000B\u001A\u00020\n2\u0014\b\u0002\u0010\f\u001A\u000E\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u000E\u001A\u00020\r2\u0014\b\u0002\u0010\u000F\u001A\u000E\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0010\u001A\u00020\r2\n\b\u0002\u0010\u0011\u001A\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0013\u001A\u00020\u00122\b\b\u0002\u0010\u0014\u001A\u00020\u00122\u0014\b\u0002\u0010\u0016\u001A\u000E\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u00042\u0014\b\u0002\u0010\u0018\u001A\u000E\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00050\u00042\u0014\b\u0002\u0010\u0019\u001A\u000E\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u00042\u0014\b\u0002\u0010\u001B\u001A\u000E\u0012\u0004\u0012\u00020\u001A\u0012\u0004\u0012\u00020\u00050\u00042\u001A\b\u0002\u0010\u001E\u001A\u0014\u0012\u0004\u0012\u00020\u001A\u0012\u0004\u0012\u00020\u001D\u0012\u0004\u0012\u00020\u00050\u001C2\u000E\b\u0002\u0010 \u001A\b\u0012\u0004\u0012\u00020\u00050\u001F2\b\b\u0002\u0010\"\u001A\u00020!2\u0014\b\u0002\u0010#\u001A\u000E\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010$\u001A\u00020\n2\u000E\b\u0002\u0010%\u001A\b\u0012\u0004\u0012\u00020\u00050\u001F2\u000E\b\u0002\u0010&\u001A\b\u0012\u0004\u0012\u00020\u00050\u001FH\u00C6\u0001\u00A2\u0006\u0004\bH\u0010IJ\u0010\u0010K\u001A\u00020JH\u00D6\u0001\u00A2\u0006\u0004\bK\u0010LJ\u0010\u0010N\u001A\u00020MH\u00D6\u0001\u00A2\u0006\u0004\bN\u0010OJ\u001A\u0010R\u001A\u00020\u00122\b\u0010Q\u001A\u0004\u0018\u00010PH\u00D6\u0003\u00A2\u0006\u0004\bR\u0010SJ\u0010\u0010T\u001A\u00020\u0007H\u00C2\u0003\u00A2\u0006\u0004\bT\u0010.R\u0017\u0010\u0003\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u0010U\u001A\u0004\bV\u0010*R#\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00048\u0006\u00A2\u0006\f\n\u0004\b\u0006\u0010W\u001A\u0004\bX\u0010,R\u001A\u0010\b\u001A\u00020\u00078\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\b\u0010Y\u001A\u0004\bZ\u0010.R\u0014\u0010\t\u001A\u00020\u00078\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\t\u0010YR\u0017\u0010\u000B\u001A\u00020\n8\u0006\u00A2\u0006\f\n\u0004\b\u000B\u0010[\u001A\u0004\b\\\u00100R#\u0010\f\u001A\u000E\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u00048\u0006\u00A2\u0006\f\n\u0004\b\f\u0010W\u001A\u0004\b]\u0010,R\u001A\u0010\u000E\u001A\u00020\r8\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\u000E\u0010^\u001A\u0004\b_\u00103R#\u0010\u000F\u001A\u000E\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u00048\u0006\u00A2\u0006\f\n\u0004\b\u000F\u0010W\u001A\u0004\b`\u0010,R\u0017\u0010\u0010\u001A\u00020\r8\u0006\u00A2\u0006\f\n\u0004\b\u0010\u0010^\u001A\u0004\ba\u00103R\u0019\u0010\u0011\u001A\u0004\u0018\u00010\r8\u0006\u00A2\u0006\f\n\u0004\b\u0011\u0010^\u001A\u0004\bb\u00103R\u0017\u0010\u0013\u001A\u00020\u00128\u0006\u00A2\u0006\f\n\u0004\b\u0013\u0010c\u001A\u0004\bd\u00108R\u0017\u0010\u0014\u001A\u00020\u00128\u0006\u00A2\u0006\f\n\u0004\b\u0014\u0010c\u001A\u0004\be\u00108R#\u0010\u0016\u001A\u000E\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u00048\u0006\u00A2\u0006\f\n\u0004\b\u0016\u0010W\u001A\u0004\bf\u0010,R#\u0010\u0018\u001A\u000E\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00050\u00048\u0006\u00A2\u0006\f\n\u0004\b\u0018\u0010W\u001A\u0004\bg\u0010,R#\u0010\u0019\u001A\u000E\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u00048\u0006\u00A2\u0006\f\n\u0004\b\u0019\u0010W\u001A\u0004\bh\u0010,R#\u0010\u001B\u001A\u000E\u0012\u0004\u0012\u00020\u001A\u0012\u0004\u0012\u00020\u00050\u00048\u0006\u00A2\u0006\f\n\u0004\b\u001B\u0010W\u001A\u0004\bi\u0010,R)\u0010\u001E\u001A\u0014\u0012\u0004\u0012\u00020\u001A\u0012\u0004\u0012\u00020\u001D\u0012\u0004\u0012\u00020\u00050\u001C8\u0006\u00A2\u0006\f\n\u0004\b\u001E\u0010j\u001A\u0004\bk\u0010?R\u001D\u0010 \u001A\b\u0012\u0004\u0012\u00020\u00050\u001F8\u0006\u00A2\u0006\f\n\u0004\b \u0010l\u001A\u0004\bm\u0010AR\u0017\u0010\"\u001A\u00020!8\u0006\u00A2\u0006\f\n\u0004\b\"\u0010n\u001A\u0004\bo\u0010CR#\u0010#\u001A\u000E\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00050\u00048\u0006\u00A2\u0006\f\n\u0004\b#\u0010W\u001A\u0004\bp\u0010,R\u0017\u0010$\u001A\u00020\n8\u0006\u00A2\u0006\f\n\u0004\b$\u0010[\u001A\u0004\bq\u00100R\u001D\u0010%\u001A\b\u0012\u0004\u0012\u00020\u00050\u001F8\u0006\u00A2\u0006\f\n\u0004\b%\u0010l\u001A\u0004\br\u0010AR\u001D\u0010&\u001A\b\u0012\u0004\u0012\u00020\u00050\u001F8\u0006\u00A2\u0006\f\n\u0004\b&\u0010l\u001A\u0004\bs\u0010AR\u0017\u0010t\u001A\u00020\u00128\u0006\u00A2\u0006\f\n\u0004\bt\u0010c\u001A\u0004\bu\u00108R\u0017\u0010w\u001A\u00020v8\u0006\u00A2\u0006\f\n\u0004\bw\u0010x\u001A\u0004\by\u0010zR\u0017\u0010{\u001A\u00020\r8\u0006\u00A2\u0006\f\n\u0004\b{\u0010^\u001A\u0004\b|\u00103R\u0019\u0010}\u001A\u0004\u0018\u00010\r8\u0006\u00A2\u0006\f\n\u0004\b}\u0010^\u001A\u0004\b~\u00103R\u0018\u0010\u007F\u001A\u00020\u00128\u0006\u00A2\u0006\r\n\u0004\b\u007F\u0010c\u001A\u0005\b\u0080\u0001\u00108\u00A8\u0006\u0081\u0001"}, d2 = {"Lcom/kakao/kandinsky/crop/contract/CropUiState;", "Lcom/kakao/kandinsky/preview/PreviewUiState;", "Lcom/kakao/kandinsky/crop/contract/CropViewType;", "viewType", "Lkotlin/Function1;", "Lkotlin/L;", "onChangeViewType", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "photo", "savedPhoto", "", "angle", "onRotate", "LO/l;", "contentBounds", "onChangedContentBounds", "cropRect", "rubberRect", "", "showCropBox", "showGuideLine", "Lcom/kakao/kandinsky/crop/contract/RotateType;", "onClickRotate", "Lcom/kakao/kandinsky/crop/contract/FlipType;", "onClickFlip", "onZoom", "LO/i;", "onMove", "Lkotlin/Function2;", "Lcom/kakao/kandinsky/crop/contract/TouchDragPoint;", "onDrag", "Lkotlin/Function0;", "onFinishInteraction", "Lcom/kakao/kandinsky/crop/contract/CropRatioType;", "cropRatioType", "onChangeCropRatioType", "manualScale", "onClickCancel", "onClickConfirm", "<init>", "(Lcom/kakao/kandinsky/crop/contract/CropViewType;LU7/l;Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;FLU7/l;LO/l;LU7/l;LO/l;LO/l;ZZLU7/l;LU7/l;LU7/l;LU7/l;LU7/p;LU7/a;Lcom/kakao/kandinsky/crop/contract/CropRatioType;LU7/l;FLU7/a;LU7/a;)V", "component1", "()Lcom/kakao/kandinsky/crop/contract/CropViewType;", "component2", "()LU7/l;", "component3", "()Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "component5", "()F", "component6", "component7", "()LO/l;", "component8", "component9", "component10", "component11", "()Z", "component12", "component13", "component14", "component15", "component16", "component17", "()LU7/p;", "component18", "()LU7/a;", "component19", "()Lcom/kakao/kandinsky/crop/contract/CropRatioType;", "component20", "component21", "component22", "component23", "copy", "(Lcom/kakao/kandinsky/crop/contract/CropViewType;LU7/l;Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;FLU7/l;LO/l;LU7/l;LO/l;LO/l;ZZLU7/l;LU7/l;LU7/l;LU7/l;LU7/p;LU7/a;Lcom/kakao/kandinsky/crop/contract/CropRatioType;LU7/l;FLU7/a;LU7/a;)Lcom/kakao/kandinsky/crop/contract/CropUiState;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "component4", "Lcom/kakao/kandinsky/crop/contract/CropViewType;", "getViewType", "LU7/l;", "getOnChangeViewType", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "getPhoto", "F", "getAngle", "getOnRotate", "LO/l;", "getContentBounds", "getOnChangedContentBounds", "getCropRect", "getRubberRect", "Z", "getShowCropBox", "getShowGuideLine", "getOnClickRotate", "getOnClickFlip", "getOnZoom", "getOnMove", "LU7/p;", "getOnDrag", "LU7/a;", "getOnFinishInteraction", "Lcom/kakao/kandinsky/crop/contract/CropRatioType;", "getCropRatioType", "getOnChangeCropRatioType", "getManualScale", "getOnClickCancel", "getOnClickConfirm", "changed", "getChanged", "Landroid/graphics/Matrix;", "displayInverseMatrix", "Landroid/graphics/Matrix;", "getDisplayInverseMatrix", "()Landroid/graphics/Matrix;", "draggingCropRect", "getDraggingCropRect", "draggingRubberRect", "getDraggingRubberRect", "enabledDrag", "getEnabledDrag", "crop_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class CropUiState extends PreviewUiState {
    public static final int $stable = 8;
    private final float angle;
    private final boolean changed;
    private final l contentBounds;
    private final CropRatioType cropRatioType;
    private final l cropRect;
    private final Matrix displayInverseMatrix;
    private final l draggingCropRect;
    private final l draggingRubberRect;
    private final boolean enabledDrag;
    private final float manualScale;
    private final U7.l onChangeCropRatioType;
    private final U7.l onChangeViewType;
    private final U7.l onChangedContentBounds;
    private final a onClickCancel;
    private final a onClickConfirm;
    private final U7.l onClickFlip;
    private final U7.l onClickRotate;
    private final p onDrag;
    private final a onFinishInteraction;
    private final U7.l onMove;
    private final U7.l onRotate;
    private final U7.l onZoom;
    private final KDPhoto photo;
    private final l rubberRect;
    private final KDPhoto savedPhoto;
    private final boolean showCropBox;
    private final boolean showGuideLine;
    private final CropViewType viewType;

    public CropUiState() {
        this(null, null, null, null, 0.0f, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, 0.0f, null, null, 0x7FFFFF, null);
    }

    public CropUiState(CropViewType cropViewType0, U7.l l0, KDPhoto kDPhoto0, KDPhoto kDPhoto1, float f, U7.l l1, l l2, U7.l l3, l l4, l l5, boolean z, boolean z1, U7.l l6, U7.l l7, U7.l l8, U7.l l9, p p0, a a0, CropRatioType cropRatioType0, U7.l l10, float f1, a a1, a a2) {
        A.checkNotNullParameter(cropViewType0, "viewType");
        A.checkNotNullParameter(l0, "onChangeViewType");
        A.checkNotNullParameter(kDPhoto0, "photo");
        A.checkNotNullParameter(kDPhoto1, "savedPhoto");
        A.checkNotNullParameter(l1, "onRotate");
        A.checkNotNullParameter(l2, "contentBounds");
        A.checkNotNullParameter(l3, "onChangedContentBounds");
        A.checkNotNullParameter(l4, "cropRect");
        A.checkNotNullParameter(l6, "onClickRotate");
        A.checkNotNullParameter(l7, "onClickFlip");
        A.checkNotNullParameter(l8, "onZoom");
        A.checkNotNullParameter(l9, "onMove");
        A.checkNotNullParameter(p0, "onDrag");
        A.checkNotNullParameter(a0, "onFinishInteraction");
        A.checkNotNullParameter(cropRatioType0, "cropRatioType");
        A.checkNotNullParameter(l10, "onChangeCropRatioType");
        A.checkNotNullParameter(a1, "onClickCancel");
        A.checkNotNullParameter(a2, "onClickConfirm");
        super();
        this.viewType = cropViewType0;
        this.onChangeViewType = l0;
        this.photo = kDPhoto0;
        this.savedPhoto = kDPhoto1;
        this.angle = f;
        this.onRotate = l1;
        this.contentBounds = l2;
        this.onChangedContentBounds = l3;
        this.cropRect = l4;
        this.rubberRect = l5;
        this.showCropBox = z;
        this.showGuideLine = z1;
        this.onClickRotate = l6;
        this.onClickFlip = l7;
        this.onZoom = l8;
        this.onMove = l9;
        this.onDrag = p0;
        this.onFinishInteraction = a0;
        this.cropRatioType = cropRatioType0;
        this.onChangeCropRatioType = l10;
        this.manualScale = f1;
        this.onClickCancel = a1;
        this.onClickConfirm = a2;
        boolean z2 = true;
        this.changed = !A.areEqual(this.getPhoto(), kDPhoto1);
        Matrix matrix0 = new Matrix();
        this.getDisplayMatrix().invert(matrix0);
        this.displayInverseMatrix = matrix0;
        this.draggingCropRect = RectExtensionKt.mapRect(this.getDisplayMatrix(), l4);
        this.draggingRubberRect = l5 == null ? null : RectExtensionKt.mapRect(this.getDisplayMatrix(), l5);
        if(cropViewType0 != CropViewType.Crop) {
            z2 = false;
        }
        this.enabledDrag = z2;
    }

    public CropUiState(CropViewType cropViewType0, U7.l l0, KDPhoto kDPhoto0, KDPhoto kDPhoto1, float f, U7.l l1, l l2, U7.l l3, l l4, l l5, boolean z, boolean z1, U7.l l6, U7.l l7, U7.l l8, U7.l l9, p p0, a a0, CropRatioType cropRatioType0, U7.l l10, float f1, a a1, a a2, int v, s s0) {
        CropViewType cropViewType1 = (v & 1) == 0 ? cropViewType0 : CropViewType.Crop;
        U7.l l11 = (v & 2) == 0 ? l0 : com.kakao.kandinsky.crop.contract.CropUiState.1.INSTANCE;
        KDPhoto kDPhoto2 = (v & 4) == 0 ? kDPhoto0 : KDPhoto.Companion.getEmpty();
        KDPhoto kDPhoto3 = (v & 8) == 0 ? kDPhoto1 : KDPhoto.Companion.getEmpty();
        U7.l l12 = (v & 0x20) == 0 ? l1 : com.kakao.kandinsky.crop.contract.CropUiState.2.INSTANCE;
        l l13 = (v & 0x40) == 0 ? l2 : l.Companion.getZero();
        U7.l l14 = (v & 0x80) == 0 ? l3 : com.kakao.kandinsky.crop.contract.CropUiState.3.INSTANCE;
        l l15 = (v & 0x100) == 0 ? l4 : l.Companion.getZero();
        U7.l l16 = (v & 0x1000) == 0 ? l6 : com.kakao.kandinsky.crop.contract.CropUiState.4.INSTANCE;
        U7.l l17 = (v & 0x2000) == 0 ? l7 : com.kakao.kandinsky.crop.contract.CropUiState.5.INSTANCE;
        U7.l l18 = (v & 0x4000) == 0 ? l8 : com.kakao.kandinsky.crop.contract.CropUiState.6.INSTANCE;
        U7.l l19 = (v & 0x8000) == 0 ? l9 : com.kakao.kandinsky.crop.contract.CropUiState.7.INSTANCE;
        p p1 = (v & 0x10000) == 0 ? p0 : com.kakao.kandinsky.crop.contract.CropUiState.8.INSTANCE;
        a a3 = (v & 0x20000) == 0 ? a0 : com.kakao.kandinsky.crop.contract.CropUiState.9.INSTANCE;
        CropRatioType cropRatioType1 = (v & 0x40000) == 0 ? cropRatioType0 : CropRatioType.Original;
        U7.l l20 = (v & 0x80000) == 0 ? l10 : com.kakao.kandinsky.crop.contract.CropUiState.10.INSTANCE;
        a a4 = (v & 0x200000) == 0 ? a1 : com.kakao.kandinsky.crop.contract.CropUiState.11.INSTANCE;
        a a5 = (v & 0x400000) == 0 ? a2 : com.kakao.kandinsky.crop.contract.CropUiState.12.INSTANCE;
        this(cropViewType1, l11, kDPhoto2, kDPhoto3, ((v & 16) == 0 ? f : 0.0f), l12, l13, l14, l15, ((v & 0x200) == 0 ? l5 : null), ((v & 0x400) == 0 ? z : false), ((v & 0x800) == 0 ? z1 : false), l16, l17, l18, l19, p1, a3, cropRatioType1, l20, ((v & 0x100000) == 0 ? f1 : 1.0f), a4, a5);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/kakao/kandinsky/crop/contract/CropRatioType;", "it", "Lkotlin/L;", "invoke", "(Lcom/kakao/kandinsky/crop/contract/CropRatioType;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.crop.contract.CropUiState.10 extends Lambda implements U7.l {
            public static final com.kakao.kandinsky.crop.contract.CropUiState.10 INSTANCE;

            static {
                com.kakao.kandinsky.crop.contract.CropUiState.10.INSTANCE = new com.kakao.kandinsky.crop.contract.CropUiState.10();
            }

            public com.kakao.kandinsky.crop.contract.CropUiState.10() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((CropRatioType)object0));
                return L.INSTANCE;
            }

            public final void invoke(CropRatioType cropRatioType0) {
                A.checkNotNullParameter(cropRatioType0, "it");
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.crop.contract.CropUiState.11 extends Lambda implements a {
            public static final com.kakao.kandinsky.crop.contract.CropUiState.11 INSTANCE;

            static {
                com.kakao.kandinsky.crop.contract.CropUiState.11.INSTANCE = new com.kakao.kandinsky.crop.contract.CropUiState.11();
            }

            public com.kakao.kandinsky.crop.contract.CropUiState.11() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.crop.contract.CropUiState.12 extends Lambda implements a {
            public static final com.kakao.kandinsky.crop.contract.CropUiState.12 INSTANCE;

            static {
                com.kakao.kandinsky.crop.contract.CropUiState.12.INSTANCE = new com.kakao.kandinsky.crop.contract.CropUiState.12();
            }

            public com.kakao.kandinsky.crop.contract.CropUiState.12() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/kakao/kandinsky/crop/contract/CropViewType;", "it", "Lkotlin/L;", "invoke", "(Lcom/kakao/kandinsky/crop/contract/CropViewType;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.crop.contract.CropUiState.1 extends Lambda implements U7.l {
            public static final com.kakao.kandinsky.crop.contract.CropUiState.1 INSTANCE;

            static {
                com.kakao.kandinsky.crop.contract.CropUiState.1.INSTANCE = new com.kakao.kandinsky.crop.contract.CropUiState.1();
            }

            public com.kakao.kandinsky.crop.contract.CropUiState.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((CropViewType)object0));
                return L.INSTANCE;
            }

            public final void invoke(CropViewType cropViewType0) {
                A.checkNotNullParameter(cropViewType0, "it");
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/L;", "invoke", "(F)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.crop.contract.CropUiState.2 extends Lambda implements U7.l {
            public static final com.kakao.kandinsky.crop.contract.CropUiState.2 INSTANCE;

            static {
                com.kakao.kandinsky.crop.contract.CropUiState.2.INSTANCE = new com.kakao.kandinsky.crop.contract.CropUiState.2();
            }

            public com.kakao.kandinsky.crop.contract.CropUiState.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Number)object0).floatValue());
                return L.INSTANCE;
            }

            public final void invoke(float f) {
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LO/l;", "it", "Lkotlin/L;", "invoke", "(LO/l;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.crop.contract.CropUiState.3 extends Lambda implements U7.l {
            public static final com.kakao.kandinsky.crop.contract.CropUiState.3 INSTANCE;

            static {
                com.kakao.kandinsky.crop.contract.CropUiState.3.INSTANCE = new com.kakao.kandinsky.crop.contract.CropUiState.3();
            }

            public com.kakao.kandinsky.crop.contract.CropUiState.3() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((l)object0));
                return L.INSTANCE;
            }

            public final void invoke(l l0) {
                A.checkNotNullParameter(l0, "it");
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/kakao/kandinsky/crop/contract/RotateType;", "it", "Lkotlin/L;", "invoke", "(Lcom/kakao/kandinsky/crop/contract/RotateType;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.crop.contract.CropUiState.4 extends Lambda implements U7.l {
            public static final com.kakao.kandinsky.crop.contract.CropUiState.4 INSTANCE;

            static {
                com.kakao.kandinsky.crop.contract.CropUiState.4.INSTANCE = new com.kakao.kandinsky.crop.contract.CropUiState.4();
            }

            public com.kakao.kandinsky.crop.contract.CropUiState.4() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((RotateType)object0));
                return L.INSTANCE;
            }

            public final void invoke(RotateType rotateType0) {
                A.checkNotNullParameter(rotateType0, "it");
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/kakao/kandinsky/crop/contract/FlipType;", "it", "Lkotlin/L;", "invoke", "(Lcom/kakao/kandinsky/crop/contract/FlipType;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.crop.contract.CropUiState.5 extends Lambda implements U7.l {
            public static final com.kakao.kandinsky.crop.contract.CropUiState.5 INSTANCE;

            static {
                com.kakao.kandinsky.crop.contract.CropUiState.5.INSTANCE = new com.kakao.kandinsky.crop.contract.CropUiState.5();
            }

            public com.kakao.kandinsky.crop.contract.CropUiState.5() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((FlipType)object0));
                return L.INSTANCE;
            }

            public final void invoke(FlipType flipType0) {
                A.checkNotNullParameter(flipType0, "it");
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/L;", "invoke", "(F)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.crop.contract.CropUiState.6 extends Lambda implements U7.l {
            public static final com.kakao.kandinsky.crop.contract.CropUiState.6 INSTANCE;

            static {
                com.kakao.kandinsky.crop.contract.CropUiState.6.INSTANCE = new com.kakao.kandinsky.crop.contract.CropUiState.6();
            }

            public com.kakao.kandinsky.crop.contract.CropUiState.6() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Number)object0).floatValue());
                return L.INSTANCE;
            }

            public final void invoke(float f) {
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LO/i;", "it", "Lkotlin/L;", "invoke-k-4lQ0M", "(J)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.crop.contract.CropUiState.7 extends Lambda implements U7.l {
            public static final com.kakao.kandinsky.crop.contract.CropUiState.7 INSTANCE;

            static {
                com.kakao.kandinsky.crop.contract.CropUiState.7.INSTANCE = new com.kakao.kandinsky.crop.contract.CropUiState.7();
            }

            public com.kakao.kandinsky.crop.contract.CropUiState.7() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke-k-4lQ0M(((i)object0).unbox-impl());
                return L.INSTANCE;
            }

            public final void invoke-k-4lQ0M(long v) {
            }
        }


        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u00042\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"LO/i;", "<anonymous parameter 0>", "Lcom/kakao/kandinsky/crop/contract/TouchDragPoint;", "<anonymous parameter 1>", "Lkotlin/L;", "invoke-3MmeM6k", "(JLcom/kakao/kandinsky/crop/contract/TouchDragPoint;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.crop.contract.CropUiState.8 extends Lambda implements p {
            public static final com.kakao.kandinsky.crop.contract.CropUiState.8 INSTANCE;

            static {
                com.kakao.kandinsky.crop.contract.CropUiState.8.INSTANCE = new com.kakao.kandinsky.crop.contract.CropUiState.8();
            }

            public com.kakao.kandinsky.crop.contract.CropUiState.8() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke-3MmeM6k(((i)object0).unbox-impl(), ((TouchDragPoint)object1));
                return L.INSTANCE;
            }

            public final void invoke-3MmeM6k(long v, TouchDragPoint touchDragPoint0) {
                A.checkNotNullParameter(touchDragPoint0, "<anonymous parameter 1>");
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.crop.contract.CropUiState.9 extends Lambda implements a {
            public static final com.kakao.kandinsky.crop.contract.CropUiState.9 INSTANCE;

            static {
                com.kakao.kandinsky.crop.contract.CropUiState.9.INSTANCE = new com.kakao.kandinsky.crop.contract.CropUiState.9();
            }

            public com.kakao.kandinsky.crop.contract.CropUiState.9() {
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

    public final CropViewType component1() {
        return this.viewType;
    }

    public final l component10() {
        return this.rubberRect;
    }

    public final boolean component11() {
        return this.showCropBox;
    }

    public final boolean component12() {
        return this.showGuideLine;
    }

    public final U7.l component13() {
        return this.onClickRotate;
    }

    public final U7.l component14() {
        return this.onClickFlip;
    }

    public final U7.l component15() {
        return this.onZoom;
    }

    public final U7.l component16() {
        return this.onMove;
    }

    public final p component17() {
        return this.onDrag;
    }

    public final a component18() {
        return this.onFinishInteraction;
    }

    public final CropRatioType component19() {
        return this.cropRatioType;
    }

    public final U7.l component2() {
        return this.onChangeViewType;
    }

    public final U7.l component20() {
        return this.onChangeCropRatioType;
    }

    public final float component21() {
        return this.manualScale;
    }

    public final a component22() {
        return this.onClickCancel;
    }

    public final a component23() {
        return this.onClickConfirm;
    }

    public final KDPhoto component3() {
        return this.photo;
    }

    private final KDPhoto component4() {
        return this.savedPhoto;
    }

    public final float component5() {
        return this.angle;
    }

    public final U7.l component6() {
        return this.onRotate;
    }

    public final l component7() {
        return this.contentBounds;
    }

    public final U7.l component8() {
        return this.onChangedContentBounds;
    }

    public final l component9() {
        return this.cropRect;
    }

    public final CropUiState copy(CropViewType cropViewType0, U7.l l0, KDPhoto kDPhoto0, KDPhoto kDPhoto1, float f, U7.l l1, l l2, U7.l l3, l l4, l l5, boolean z, boolean z1, U7.l l6, U7.l l7, U7.l l8, U7.l l9, p p0, a a0, CropRatioType cropRatioType0, U7.l l10, float f1, a a1, a a2) {
        A.checkNotNullParameter(cropViewType0, "viewType");
        A.checkNotNullParameter(l0, "onChangeViewType");
        A.checkNotNullParameter(kDPhoto0, "photo");
        A.checkNotNullParameter(kDPhoto1, "savedPhoto");
        A.checkNotNullParameter(l1, "onRotate");
        A.checkNotNullParameter(l2, "contentBounds");
        A.checkNotNullParameter(l3, "onChangedContentBounds");
        A.checkNotNullParameter(l4, "cropRect");
        A.checkNotNullParameter(l6, "onClickRotate");
        A.checkNotNullParameter(l7, "onClickFlip");
        A.checkNotNullParameter(l8, "onZoom");
        A.checkNotNullParameter(l9, "onMove");
        A.checkNotNullParameter(p0, "onDrag");
        A.checkNotNullParameter(a0, "onFinishInteraction");
        A.checkNotNullParameter(cropRatioType0, "cropRatioType");
        A.checkNotNullParameter(l10, "onChangeCropRatioType");
        A.checkNotNullParameter(a1, "onClickCancel");
        A.checkNotNullParameter(a2, "onClickConfirm");
        return new CropUiState(cropViewType0, l0, kDPhoto0, kDPhoto1, f, l1, l2, l3, l4, l5, z, z1, l6, l7, l8, l9, p0, a0, cropRatioType0, l10, f1, a1, a2);
    }

    public static CropUiState copy$default(CropUiState cropUiState0, CropViewType cropViewType0, U7.l l0, KDPhoto kDPhoto0, KDPhoto kDPhoto1, float f, U7.l l1, l l2, U7.l l3, l l4, l l5, boolean z, boolean z1, U7.l l6, U7.l l7, U7.l l8, U7.l l9, p p0, a a0, CropRatioType cropRatioType0, U7.l l10, float f1, a a1, a a2, int v, Object object0) {
        CropViewType cropViewType1 = (v & 1) == 0 ? cropViewType0 : cropUiState0.viewType;
        U7.l l11 = (v & 2) == 0 ? l0 : cropUiState0.onChangeViewType;
        KDPhoto kDPhoto2 = (v & 4) == 0 ? kDPhoto0 : cropUiState0.photo;
        KDPhoto kDPhoto3 = (v & 8) == 0 ? kDPhoto1 : cropUiState0.savedPhoto;
        float f2 = (v & 16) == 0 ? f : cropUiState0.angle;
        U7.l l12 = (v & 0x20) == 0 ? l1 : cropUiState0.onRotate;
        l l13 = (v & 0x40) == 0 ? l2 : cropUiState0.contentBounds;
        U7.l l14 = (v & 0x80) == 0 ? l3 : cropUiState0.onChangedContentBounds;
        l l15 = (v & 0x100) == 0 ? l4 : cropUiState0.cropRect;
        l l16 = (v & 0x200) == 0 ? l5 : cropUiState0.rubberRect;
        boolean z2 = (v & 0x400) == 0 ? z : cropUiState0.showCropBox;
        boolean z3 = (v & 0x800) == 0 ? z1 : cropUiState0.showGuideLine;
        U7.l l17 = (v & 0x1000) == 0 ? l6 : cropUiState0.onClickRotate;
        U7.l l18 = (v & 0x2000) == 0 ? l7 : cropUiState0.onClickFlip;
        U7.l l19 = (v & 0x4000) == 0 ? l8 : cropUiState0.onZoom;
        U7.l l20 = (v & 0x8000) == 0 ? l9 : cropUiState0.onMove;
        p p1 = (v & 0x10000) == 0 ? p0 : cropUiState0.onDrag;
        a a3 = (v & 0x20000) == 0 ? a0 : cropUiState0.onFinishInteraction;
        CropRatioType cropRatioType1 = (v & 0x40000) == 0 ? cropRatioType0 : cropUiState0.cropRatioType;
        U7.l l21 = (v & 0x80000) == 0 ? l10 : cropUiState0.onChangeCropRatioType;
        float f3 = (v & 0x100000) == 0 ? f1 : cropUiState0.manualScale;
        a a4 = (v & 0x200000) == 0 ? a1 : cropUiState0.onClickCancel;
        return (v & 0x400000) == 0 ? cropUiState0.copy(cropViewType1, l11, kDPhoto2, kDPhoto3, f2, l12, l13, l14, l15, l16, z2, z3, l17, l18, l19, l20, p1, a3, cropRatioType1, l21, f3, a4, a2) : cropUiState0.copy(cropViewType1, l11, kDPhoto2, kDPhoto3, f2, l12, l13, l14, l15, l16, z2, z3, l17, l18, l19, l20, p1, a3, cropRatioType1, l21, f3, a4, cropUiState0.onClickConfirm);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof CropUiState)) {
            return false;
        }
        CropUiState cropUiState0 = (CropUiState)object0;
        if(this.viewType != cropUiState0.viewType) {
            return false;
        }
        if(!A.areEqual(this.onChangeViewType, cropUiState0.onChangeViewType)) {
            return false;
        }
        if(!A.areEqual(this.photo, cropUiState0.photo)) {
            return false;
        }
        if(!A.areEqual(this.savedPhoto, cropUiState0.savedPhoto)) {
            return false;
        }
        if(Float.compare(this.angle, cropUiState0.angle) != 0) {
            return false;
        }
        if(!A.areEqual(this.onRotate, cropUiState0.onRotate)) {
            return false;
        }
        if(!A.areEqual(this.contentBounds, cropUiState0.contentBounds)) {
            return false;
        }
        if(!A.areEqual(this.onChangedContentBounds, cropUiState0.onChangedContentBounds)) {
            return false;
        }
        if(!A.areEqual(this.cropRect, cropUiState0.cropRect)) {
            return false;
        }
        if(!A.areEqual(this.rubberRect, cropUiState0.rubberRect)) {
            return false;
        }
        if(this.showCropBox != cropUiState0.showCropBox) {
            return false;
        }
        if(this.showGuideLine != cropUiState0.showGuideLine) {
            return false;
        }
        if(!A.areEqual(this.onClickRotate, cropUiState0.onClickRotate)) {
            return false;
        }
        if(!A.areEqual(this.onClickFlip, cropUiState0.onClickFlip)) {
            return false;
        }
        if(!A.areEqual(this.onZoom, cropUiState0.onZoom)) {
            return false;
        }
        if(!A.areEqual(this.onMove, cropUiState0.onMove)) {
            return false;
        }
        if(!A.areEqual(this.onDrag, cropUiState0.onDrag)) {
            return false;
        }
        if(!A.areEqual(this.onFinishInteraction, cropUiState0.onFinishInteraction)) {
            return false;
        }
        if(this.cropRatioType != cropUiState0.cropRatioType) {
            return false;
        }
        if(!A.areEqual(this.onChangeCropRatioType, cropUiState0.onChangeCropRatioType)) {
            return false;
        }
        if(Float.compare(this.manualScale, cropUiState0.manualScale) != 0) {
            return false;
        }
        return A.areEqual(this.onClickCancel, cropUiState0.onClickCancel) ? A.areEqual(this.onClickConfirm, cropUiState0.onClickConfirm) : false;
    }

    public final float getAngle() {
        return this.angle;
    }

    public final boolean getChanged() {
        return this.changed;
    }

    @Override  // com.kakao.kandinsky.preview.PreviewUiState
    public l getContentBounds() {
        return this.contentBounds;
    }

    public final CropRatioType getCropRatioType() {
        return this.cropRatioType;
    }

    public final l getCropRect() {
        return this.cropRect;
    }

    public final Matrix getDisplayInverseMatrix() {
        return this.displayInverseMatrix;
    }

    public final l getDraggingCropRect() {
        return this.draggingCropRect;
    }

    public final l getDraggingRubberRect() {
        return this.draggingRubberRect;
    }

    public final boolean getEnabledDrag() {
        return this.enabledDrag;
    }

    public final float getManualScale() {
        return this.manualScale;
    }

    public final U7.l getOnChangeCropRatioType() {
        return this.onChangeCropRatioType;
    }

    public final U7.l getOnChangeViewType() {
        return this.onChangeViewType;
    }

    public final U7.l getOnChangedContentBounds() {
        return this.onChangedContentBounds;
    }

    public final a getOnClickCancel() {
        return this.onClickCancel;
    }

    public final a getOnClickConfirm() {
        return this.onClickConfirm;
    }

    public final U7.l getOnClickFlip() {
        return this.onClickFlip;
    }

    public final U7.l getOnClickRotate() {
        return this.onClickRotate;
    }

    public final p getOnDrag() {
        return this.onDrag;
    }

    public final a getOnFinishInteraction() {
        return this.onFinishInteraction;
    }

    public final U7.l getOnMove() {
        return this.onMove;
    }

    public final U7.l getOnRotate() {
        return this.onRotate;
    }

    public final U7.l getOnZoom() {
        return this.onZoom;
    }

    @Override  // com.kakao.kandinsky.preview.PreviewUiState
    public KDPhoto getPhoto() {
        return this.photo;
    }

    public final l getRubberRect() {
        return this.rubberRect;
    }

    public final boolean getShowCropBox() {
        return this.showCropBox;
    }

    public final boolean getShowGuideLine() {
        return this.showGuideLine;
    }

    public final CropViewType getViewType() {
        return this.viewType;
    }

    @Override
    public int hashCode() {
        int v = e.b((this.contentBounds.hashCode() + e.b(e.a(this.angle, (this.savedPhoto.hashCode() + (this.photo.hashCode() + e.b(this.viewType.hashCode() * 0x1F, 0x1F, this.onChangeViewType)) * 0x1F) * 0x1F, 0x1F), 0x1F, this.onRotate)) * 0x1F, 0x1F, this.onChangedContentBounds);
        int v1 = this.cropRect.hashCode();
        return this.rubberRect == null ? this.onClickConfirm.hashCode() + e.c(this.onClickCancel, e.a(this.manualScale, e.b((this.cropRatioType.hashCode() + e.c(this.onFinishInteraction, (this.onDrag.hashCode() + e.b(e.b(e.b(e.b(j0.f(j0.f((v1 + v) * 961, 0x1F, this.showCropBox), 0x1F, this.showGuideLine), 0x1F, this.onClickRotate), 0x1F, this.onClickFlip), 0x1F, this.onZoom), 0x1F, this.onMove)) * 0x1F, 0x1F)) * 0x1F, 0x1F, this.onChangeCropRatioType), 0x1F), 0x1F) : this.onClickConfirm.hashCode() + e.c(this.onClickCancel, e.a(this.manualScale, e.b((this.cropRatioType.hashCode() + e.c(this.onFinishInteraction, (this.onDrag.hashCode() + e.b(e.b(e.b(e.b(j0.f(j0.f(((v1 + v) * 0x1F + this.rubberRect.hashCode()) * 0x1F, 0x1F, this.showCropBox), 0x1F, this.showGuideLine), 0x1F, this.onClickRotate), 0x1F, this.onClickFlip), 0x1F, this.onZoom), 0x1F, this.onMove)) * 0x1F, 0x1F)) * 0x1F, 0x1F, this.onChangeCropRatioType), 0x1F), 0x1F);
    }

    @Override
    public String toString() {
        return "CropUiState(viewType=" + this.viewType + ", onChangeViewType=" + this.onChangeViewType + ", photo=" + this.photo + ", savedPhoto=" + this.savedPhoto + ", angle=" + this.angle + ", onRotate=" + this.onRotate + ", contentBounds=" + this.contentBounds + ", onChangedContentBounds=" + this.onChangedContentBounds + ", cropRect=" + this.cropRect + ", rubberRect=" + this.rubberRect + ", showCropBox=" + this.showCropBox + ", showGuideLine=" + this.showGuideLine + ", onClickRotate=" + this.onClickRotate + ", onClickFlip=" + this.onClickFlip + ", onZoom=" + this.onZoom + ", onMove=" + this.onMove + ", onDrag=" + this.onDrag + ", onFinishInteraction=" + this.onFinishInteraction + ", cropRatioType=" + this.cropRatioType + ", onChangeCropRatioType=" + this.onChangeCropRatioType + ", manualScale=" + this.manualScale + ", onClickCancel=" + this.onClickCancel + ", onClickConfirm=" + this.onClickConfirm + ")";
    }
}

