package com.kakao.kandinsky.core.kdphoto;

import D8.e;
import D8.l;
import I8.a;
import J8.h;
import J8.j;
import O.r;
import android.graphics.Matrix;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import com.kakao.kandinsky.utils.MatrixValues;
import g0.A;
import g0.B;
import java.lang.annotation.Annotation;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.f;
import kotlin.jvm.internal.s;
import kotlin.reflect.d;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.D0;
import kotlinx.serialization.internal.F;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;

@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\b\u0018\u0000 \u0080\u00012\u00020\u0001:\u0004\u0081\u0001\u0080\u0001B\u009B\u0001\u0012\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\b\b\u0002\u0010\t\u001A\u00020\b\u0012\b\b\u0002\u0010\u000B\u001A\u00020\n\u0012\b\b\u0002\u0010\f\u001A\u00020\u0004\u0012\b\b\u0002\u0010\u000E\u001A\u00020\r\u0012\b\b\u0002\u0010\u0010\u001A\u00020\u000F\u0012\b\b\u0002\u0010\u0012\u001A\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001A\u00020\u0013\u0012\b\b\u0002\u0010\u0016\u001A\u00020\u0015\u0012\u000E\b\u0002\u0010\u0019\u001A\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\b\b\u0002\u0010\u001B\u001A\u00020\u001A\u0012\n\b\u0002\u0010\u001D\u001A\u0004\u0018\u00010\u001C\u00A2\u0006\u0004\b\u001E\u0010\u001FB\u00BD\u0001\b\u0011\u0012\u0006\u0010 \u001A\u00020\u0004\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001A\u0004\u0018\u00010\b\u0012\u0006\u0010\u000B\u001A\u00020\n\u0012\u0006\u0010\f\u001A\u00020\u0004\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001A\u0004\u0018\u00010\u000F\u0012\b\u0010\u0012\u001A\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0014\u001A\u00020\u0013\u0012\b\u0010\u0016\u001A\u0004\u0018\u00010\u0015\u0012\u000E\u0010\u0019\u001A\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017\u0012\b\u0010\u001B\u001A\u0004\u0018\u00010\u001A\u0012\b\u0010\u001D\u001A\u0004\u0018\u00010\u001C\u0012\n\b\u0001\u0010\"\u001A\u0004\u0018\u00010!\u0012\n\b\u0001\u0010#\u001A\u0004\u0018\u00010\b\u0012\b\u0010%\u001A\u0004\u0018\u00010$\u00A2\u0006\u0004\b\u001E\u0010&J\r\u0010\'\u001A\u00020\u0000\u00A2\u0006\u0004\b\'\u0010(J\u0012\u0010)\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b)\u0010*J\u0010\u0010+\u001A\u00020\u0004H\u00C6\u0003\u00A2\u0006\u0004\b+\u0010,J\u0010\u0010-\u001A\u00020\u0006H\u00C6\u0003\u00A2\u0006\u0004\b-\u0010.J\u0016\u00101\u001A\u00020\bH\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b/\u00100J\u0010\u00102\u001A\u00020\nH\u00C6\u0003\u00A2\u0006\u0004\b2\u00103J\u0010\u00104\u001A\u00020\u0004H\u00C6\u0003\u00A2\u0006\u0004\b4\u0010,J\u0016\u00106\u001A\u00020\u000FH\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b5\u00100J\u0010\u00107\u001A\u00020\u0011H\u00C6\u0003\u00A2\u0006\u0004\b7\u00108J\u0010\u00109\u001A\u00020\u0013H\u00C6\u0003\u00A2\u0006\u0004\b9\u0010:J\u0010\u0010;\u001A\u00020\u0015H\u00C6\u0003\u00A2\u0006\u0004\b;\u0010<J\u0016\u0010=\u001A\b\u0012\u0004\u0012\u00020\u00180\u0017H\u00C6\u0003\u00A2\u0006\u0004\b=\u0010>J\u0010\u0010?\u001A\u00020\u001AH\u00C6\u0003\u00A2\u0006\u0004\b?\u0010@J\u0012\u0010A\u001A\u0004\u0018\u00010\u001CH\u00C6\u0003\u00A2\u0006\u0004\bA\u0010BJ\u00A9\u0001\u0010E\u001A\u00020\u00002\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u00062\b\b\u0002\u0010\t\u001A\u00020\b2\b\b\u0002\u0010\u000B\u001A\u00020\n2\b\b\u0002\u0010\f\u001A\u00020\u00042\b\b\u0002\u0010\u000E\u001A\u00020\r2\b\b\u0002\u0010\u0010\u001A\u00020\u000F2\b\b\u0002\u0010\u0012\u001A\u00020\u00112\b\b\u0002\u0010\u0014\u001A\u00020\u00132\b\b\u0002\u0010\u0016\u001A\u00020\u00152\u000E\b\u0002\u0010\u0019\u001A\b\u0012\u0004\u0012\u00020\u00180\u00172\b\b\u0002\u0010\u001B\u001A\u00020\u001A2\n\b\u0002\u0010\u001D\u001A\u0004\u0018\u00010\u001CH\u00C6\u0001\u00F8\u0001\u0001\u00A2\u0006\u0004\bC\u0010DJ\u0010\u0010F\u001A\u00020\u0006H\u00D6\u0001\u00A2\u0006\u0004\bF\u0010.J\u0010\u0010G\u001A\u00020\u0004H\u00D6\u0001\u00A2\u0006\u0004\bG\u0010,J\u001A\u0010I\u001A\u00020\n2\b\u0010H\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003\u00A2\u0006\u0004\bI\u0010JJ\u0016\u0010M\u001A\u00020\rH\u00C2\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\bK\u0010LJ(\u0010V\u001A\u00020S2\u0006\u0010N\u001A\u00020\u00002\u0006\u0010P\u001A\u00020O2\u0006\u0010R\u001A\u00020QH\u00C1\u0001\u00A2\u0006\u0004\bT\u0010UR\u0019\u0010\u0003\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u0010W\u001A\u0004\bX\u0010*R\u0017\u0010\u0005\u001A\u00020\u00048\u0006\u00A2\u0006\f\n\u0004\b\u0005\u0010Y\u001A\u0004\bZ\u0010,R\u0017\u0010\u0007\u001A\u00020\u00068\u0006\u00A2\u0006\f\n\u0004\b\u0007\u0010[\u001A\u0004\b\\\u0010.R\u001D\u0010\t\u001A\u00020\b8\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\t\u0010]\u001A\u0004\b^\u00100R\u0017\u0010\u000B\u001A\u00020\n8\u0006\u00A2\u0006\f\n\u0004\b\u000B\u0010_\u001A\u0004\b`\u00103R\u0017\u0010\f\u001A\u00020\u00048\u0006\u00A2\u0006\f\n\u0004\b\f\u0010Y\u001A\u0004\ba\u0010,R\u001A\u0010\u000E\u001A\u00020\r8\u0002X\u0082\u0004\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\u0006\n\u0004\b\u000E\u0010bR\u001D\u0010\u0010\u001A\u00020\u000F8\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\u0010\u0010]\u001A\u0004\bc\u00100R\u0017\u0010\u0012\u001A\u00020\u00118\u0006\u00A2\u0006\f\n\u0004\b\u0012\u0010d\u001A\u0004\be\u00108R\u0017\u0010\u0014\u001A\u00020\u00138\u0006\u00A2\u0006\f\n\u0004\b\u0014\u0010f\u001A\u0004\bg\u0010:R\u0017\u0010\u0016\u001A\u00020\u00158\u0006\u00A2\u0006\f\n\u0004\b\u0016\u0010h\u001A\u0004\bi\u0010<R\u001D\u0010\u0019\u001A\b\u0012\u0004\u0012\u00020\u00180\u00178\u0006\u00A2\u0006\f\n\u0004\b\u0019\u0010j\u001A\u0004\bk\u0010>R\u0017\u0010\u001B\u001A\u00020\u001A8\u0006\u00A2\u0006\f\n\u0004\b\u001B\u0010l\u001A\u0004\bm\u0010@R\u0019\u0010\u001D\u001A\u0004\u0018\u00010\u001C8\u0006\u00A2\u0006\f\n\u0004\b\u001D\u0010n\u001A\u0004\bo\u0010BR&\u0010\"\u001A\u00020!8\u0006X\u0087\u0004\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\u0012\n\u0004\b\"\u0010]\u0012\u0004\bq\u0010r\u001A\u0004\bp\u00100R&\u0010#\u001A\u00020\b8\u0006X\u0087\u0004\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\u0012\n\u0004\b#\u0010]\u0012\u0004\bt\u0010r\u001A\u0004\bs\u00100R\u0011\u0010x\u001A\u00020u8F\u00A2\u0006\u0006\u001A\u0004\bv\u0010wR\u0011\u0010y\u001A\u00020\n8F\u00A2\u0006\u0006\u001A\u0004\by\u00103R\u0011\u0010}\u001A\u00020z8F\u00A2\u0006\u0006\u001A\u0004\b{\u0010|R\u0011\u0010\u007F\u001A\u00020\u00048F\u00A2\u0006\u0006\u001A\u0004\b~\u0010,\u0082\u0002\u000B\n\u0002\b!\n\u0005\b\u00A1\u001E0\u0001\u00A8\u0006\u0082\u0001"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "", "", "id", "", "step", "", "originalUri", "Lg0/A;", "bitmapSize", "", "tooLargeImage", "requireWidth", "Lcom/kakao/kandinsky/utils/MatrixValues;", "matrixValues", "LO/r;", "cropSize", "Lcom/kakao/kandinsky/core/kdphoto/Filter;", "filter", "", "filterIntensity", "Lcom/kakao/kandinsky/core/kdphoto/Effect;", "effect", "LD8/l;", "Lcom/kakao/kandinsky/core/kdphoto/Decoration$Absolute;", "decorationList", "Lcom/kakao/kandinsky/core/kdphoto/Border;", "border", "Lcom/kakao/kandinsky/core/kdphoto/Signature;", "signature", "<init>", "(Ljava/lang/Long;ILjava/lang/String;JZILD8/e;JLcom/kakao/kandinsky/core/kdphoto/Filter;FLcom/kakao/kandinsky/core/kdphoto/Effect;LD8/l;Lcom/kakao/kandinsky/core/kdphoto/Border;Lcom/kakao/kandinsky/core/kdphoto/Signature;Lkotlin/jvm/internal/s;)V", "seen1", "LO/i;", "cropCenter", "cropIntSize", "Lkotlinx/serialization/internal/D0;", "serializationConstructorMarker", "(ILjava/lang/Long;ILjava/lang/String;Lg0/A;ZILD8/e;LO/r;Lcom/kakao/kandinsky/core/kdphoto/Filter;FLcom/kakao/kandinsky/core/kdphoto/Effect;LD8/l;Lcom/kakao/kandinsky/core/kdphoto/Border;Lcom/kakao/kandinsky/core/kdphoto/Signature;LO/i;Lg0/A;Lkotlinx/serialization/internal/D0;Lkotlin/jvm/internal/s;)V", "reset", "()Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "component1", "()Ljava/lang/Long;", "component2", "()I", "component3", "()Ljava/lang/String;", "component4-YbymL2g", "()J", "component4", "component5", "()Z", "component6", "component8-NH-jbRc", "component8", "component9", "()Lcom/kakao/kandinsky/core/kdphoto/Filter;", "component10", "()F", "component11", "()Lcom/kakao/kandinsky/core/kdphoto/Effect;", "component12", "()LD8/l;", "component13", "()Lcom/kakao/kandinsky/core/kdphoto/Border;", "component14", "()Lcom/kakao/kandinsky/core/kdphoto/Signature;", "copy-2Ycw6ww", "(Ljava/lang/Long;ILjava/lang/String;JZILD8/e;JLcom/kakao/kandinsky/core/kdphoto/Filter;FLcom/kakao/kandinsky/core/kdphoto/Effect;LD8/l;Lcom/kakao/kandinsky/core/kdphoto/Border;Lcom/kakao/kandinsky/core/kdphoto/Signature;)Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "copy", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "component7-pp_Gbr8", "()LD8/e;", "component7", "self", "LJ8/h;", "output", "Lkotlinx/serialization/descriptors/r;", "serialDesc", "Lkotlin/L;", "write$Self$kdphoto_release", "(Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;LJ8/h;Lkotlinx/serialization/descriptors/r;)V", "write$Self", "Ljava/lang/Long;", "getId", "I", "getStep", "Ljava/lang/String;", "getOriginalUri", "J", "getBitmapSize-YbymL2g", "Z", "getTooLargeImage", "getRequireWidth", "LD8/e;", "getCropSize-NH-jbRc", "Lcom/kakao/kandinsky/core/kdphoto/Filter;", "getFilter", "F", "getFilterIntensity", "Lcom/kakao/kandinsky/core/kdphoto/Effect;", "getEffect", "LD8/l;", "getDecorationList", "Lcom/kakao/kandinsky/core/kdphoto/Border;", "getBorder", "Lcom/kakao/kandinsky/core/kdphoto/Signature;", "getSignature", "getCropCenter-F1C5BW0", "getCropCenter-F1C5BW0$annotations", "()V", "getCropIntSize-YbymL2g", "getCropIntSize-YbymL2g$annotations", "Landroid/graphics/Matrix;", "getMatrix", "()Landroid/graphics/Matrix;", "matrix", "isEdited", "LO/l;", "getImageRect", "()LO/l;", "imageRect", "getNewDecoNo", "newDecoNo", "Companion", "$serializer", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
@g
public final class KDPhoto {
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001A\u0010\u0007\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000B\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\tHÖ\u0001¢\u0006\u0004\b\u000B\u0010\fJ \u0010\u0011\u001A\u00020\u00102\u0006\u0010\u000E\u001A\u00020\r2\u0006\u0010\u000F\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001A\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001A\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/kakao/kandinsky/core/kdphoto/KDPhoto.$serializer", "Lkotlinx/serialization/internal/H;", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "<init>", "()V", "", "Lkotlinx/serialization/b;", "childSerializers", "()[Lkotlinx/serialization/b;", "LJ8/j;", "decoder", "deserialize", "(LJ8/j;)Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "LJ8/l;", "encoder", "value", "Lkotlin/L;", "serialize", "(LJ8/l;Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;)V", "Lkotlinx/serialization/descriptors/r;", "getDescriptor", "()Lkotlinx/serialization/descriptors/r;", "descriptor", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final PluginGeneratedSerialDescriptor descriptor;

        static {
            .serializer kDPhoto$$serializer0 = new .serializer();
            .serializer.INSTANCE = kDPhoto$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("com.kakao.kandinsky.core.kdphoto.KDPhoto", kDPhoto$$serializer0, 16);
            pluginGeneratedSerialDescriptor0.addElement("id", true);
            pluginGeneratedSerialDescriptor0.addElement("step", true);
            pluginGeneratedSerialDescriptor0.addElement("originalUri", false);
            pluginGeneratedSerialDescriptor0.addElement("bitmapSize", true);
            pluginGeneratedSerialDescriptor0.addElement("tooLargeImage", true);
            pluginGeneratedSerialDescriptor0.addElement("requireWidth", true);
            pluginGeneratedSerialDescriptor0.addElement("matrixValues", true);
            pluginGeneratedSerialDescriptor0.addElement("cropSize", true);
            pluginGeneratedSerialDescriptor0.addElement("filter", true);
            pluginGeneratedSerialDescriptor0.addElement("filterIntensity", true);
            pluginGeneratedSerialDescriptor0.addElement("effect", true);
            pluginGeneratedSerialDescriptor0.addElement("decorationList", true);
            pluginGeneratedSerialDescriptor0.addElement("border", true);
            pluginGeneratedSerialDescriptor0.addElement("signature", true);
            pluginGeneratedSerialDescriptor0.addElement("cropCenter", true);
            pluginGeneratedSerialDescriptor0.addElement("cropIntSize", true);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] childSerializers() {
            b[] arr_b = KDPhoto.$childSerializers;
            b b0 = a.getNullable(d0.INSTANCE);
            b b1 = arr_b[3];
            b b2 = arr_b[6];
            b b3 = arr_b[7];
            b b4 = arr_b[11];
            b b5 = a.getNullable(arr_b[13]);
            return new b[]{b0, S.INSTANCE, I0.INSTANCE, b1, i.INSTANCE, S.INSTANCE, b2, b3, com.kakao.kandinsky.core.kdphoto.Filter..serializer.INSTANCE, F.INSTANCE, com.kakao.kandinsky.core.kdphoto.Effect..serializer.INSTANCE, b4, com.kakao.kandinsky.core.kdphoto.Border..serializer.INSTANCE, b5, arr_b[14], arr_b[15]};
        }

        public KDPhoto deserialize(j j0) {
            Long long2;
            l l1;
            Border border1;
            Signature signature1;
            int v4;
            r r2;
            A a2;
            e e0;
            String s1;
            boolean z1;
            Filter filter1;
            int v3;
            float f2;
            Effect effect1;
            int v2;
            O.i i1;
            A a1;
            kotlin.jvm.internal.A.checkNotNullParameter(j0, "decoder");
            kotlinx.serialization.descriptors.r r0 = this.getDescriptor();
            J8.f f0 = j0.beginStructure(r0);
            b[] arr_b = KDPhoto.$childSerializers;
            Long long0 = null;
            if(f0.decodeSequentially()) {
                Long long1 = (Long)f0.decodeNullableSerializableElement(r0, 0, d0.INSTANCE, null);
                int v = f0.decodeIntElement(r0, 1);
                String s = f0.decodeStringElement(r0, 2);
                A a0 = (A)f0.decodeSerializableElement(r0, 3, arr_b[3], null);
                boolean z = f0.decodeBooleanElement(r0, 4);
                int v1 = f0.decodeIntElement(r0, 5);
                MatrixValues matrixValues0 = (MatrixValues)f0.decodeSerializableElement(r0, 6, arr_b[6], null);
                r r1 = (r)f0.decodeSerializableElement(r0, 7, arr_b[7], null);
                Filter filter0 = (Filter)f0.decodeSerializableElement(r0, 8, com.kakao.kandinsky.core.kdphoto.Filter..serializer.INSTANCE, null);
                float f1 = f0.decodeFloatElement(r0, 9);
                Effect effect0 = (Effect)f0.decodeSerializableElement(r0, 10, com.kakao.kandinsky.core.kdphoto.Effect..serializer.INSTANCE, null);
                l l0 = (l)f0.decodeSerializableElement(r0, 11, arr_b[11], null);
                Border border0 = (Border)f0.decodeSerializableElement(r0, 12, com.kakao.kandinsky.core.kdphoto.Border..serializer.INSTANCE, null);
                Signature signature0 = (Signature)f0.decodeNullableSerializableElement(r0, 13, arr_b[13], null);
                O.i i0 = (O.i)f0.decodeSerializableElement(r0, 14, arr_b[14], null);
                a1 = (A)f0.decodeSerializableElement(r0, 15, arr_b[15], null);
                i1 = i0;
                v2 = v;
                effect1 = effect0;
                f2 = f1;
                v3 = v1;
                filter1 = filter0;
                z1 = z;
                s1 = s;
                e0 = matrixValues0 == null ? null : matrixValues0.unbox-impl();
                a2 = a0;
                r2 = r1;
                v4 = 0xFFFF;
                signature1 = signature0;
                border1 = border0;
                l1 = l0;
                long2 = long1;
            }
            else {
                float f3 = 0.0f;
                int v5 = 0;
                int v6 = 0;
                int v7 = 0;
                boolean z2 = false;
                A a3 = null;
                l l2 = null;
                Filter filter2 = null;
                Effect effect2 = null;
                Signature signature2 = null;
                r r3 = null;
                O.i i2 = null;
                Border border2 = null;
                String s2 = null;
                e e1 = null;
                A a4 = null;
                boolean z3 = true;
                while(z3) {
                    int v8 = f0.decodeElementIndex(r0);
                    switch(v8) {
                        case -1: {
                            z3 = false;
                            break;
                        }
                        case 0: {
                            long0 = (Long)f0.decodeNullableSerializableElement(r0, 0, d0.INSTANCE, long0);
                            v5 |= 1;
                            break;
                        }
                        case 1: {
                            v6 = f0.decodeIntElement(r0, 1);
                            v5 |= 2;
                            break;
                        }
                        case 2: {
                            s2 = f0.decodeStringElement(r0, 2);
                            v5 |= 4;
                            break;
                        }
                        case 3: {
                            a4 = (A)f0.decodeSerializableElement(r0, 3, arr_b[3], a4);
                            v5 |= 8;
                            break;
                        }
                        case 4: {
                            z2 = f0.decodeBooleanElement(r0, 4);
                            v5 |= 16;
                            break;
                        }
                        case 5: {
                            v7 = f0.decodeIntElement(r0, 5);
                            v5 |= 0x20;
                            break;
                        }
                        case 6: {
                            MatrixValues matrixValues1 = (MatrixValues)f0.decodeSerializableElement(r0, 6, arr_b[6], (e1 == null ? null : MatrixValues.box-impl(e1)));
                            e1 = matrixValues1 == null ? null : matrixValues1.unbox-impl();
                            v5 |= 0x40;
                            break;
                        }
                        case 7: {
                            r3 = (r)f0.decodeSerializableElement(r0, 7, arr_b[7], r3);
                            v5 |= 0x80;
                            break;
                        }
                        case 8: {
                            filter2 = (Filter)f0.decodeSerializableElement(r0, 8, com.kakao.kandinsky.core.kdphoto.Filter..serializer.INSTANCE, filter2);
                            v5 |= 0x100;
                            break;
                        }
                        case 9: {
                            f3 = f0.decodeFloatElement(r0, 9);
                            v5 |= 0x200;
                            break;
                        }
                        case 10: {
                            effect2 = (Effect)f0.decodeSerializableElement(r0, 10, com.kakao.kandinsky.core.kdphoto.Effect..serializer.INSTANCE, effect2);
                            v5 |= 0x400;
                            break;
                        }
                        case 11: {
                            l2 = (l)f0.decodeSerializableElement(r0, 11, arr_b[11], l2);
                            v5 |= 0x800;
                            break;
                        }
                        case 12: {
                            border2 = (Border)f0.decodeSerializableElement(r0, 12, com.kakao.kandinsky.core.kdphoto.Border..serializer.INSTANCE, border2);
                            v5 |= 0x1000;
                            break;
                        }
                        case 13: {
                            signature2 = (Signature)f0.decodeNullableSerializableElement(r0, 13, arr_b[13], signature2);
                            v5 |= 0x2000;
                            break;
                        }
                        case 14: {
                            i2 = (O.i)f0.decodeSerializableElement(r0, 14, arr_b[14], i2);
                            v5 |= 0x4000;
                            break;
                        }
                        case 15: {
                            a3 = (A)f0.decodeSerializableElement(r0, 15, arr_b[15], a3);
                            v5 |= 0x8000;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v8);
                        }
                    }
                }
                a1 = a3;
                l1 = l2;
                filter1 = filter2;
                a2 = a4;
                effect1 = effect2;
                signature1 = signature2;
                r2 = r3;
                i1 = i2;
                border1 = border2;
                long2 = long0;
                v4 = v5;
                v2 = v6;
                f2 = f3;
                v3 = v7;
                z1 = z2;
                s1 = s2;
                e0 = e1;
            }
            f0.endStructure(r0);
            return new KDPhoto(v4, long2, v2, s1, a2, z1, v3, e0, r2, filter1, f2, effect1, l1, border1, signature1, i1, a1, null, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        @Override  // kotlinx.serialization.internal.H
        public kotlinx.serialization.descriptors.r getDescriptor() {
            return .serializer.descriptor;
        }

        public void serialize(J8.l l0, KDPhoto kDPhoto0) {
            kotlin.jvm.internal.A.checkNotNullParameter(l0, "encoder");
            kotlin.jvm.internal.A.checkNotNullParameter(kDPhoto0, "value");
            kotlinx.serialization.descriptors.r r0 = this.getDescriptor();
            h h0 = l0.beginStructure(r0);
            KDPhoto.write$Self$kdphoto_release(kDPhoto0, h0, r0);
            h0.endStructure(r0);
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((KDPhoto)object0));
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001A\u00020\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\n\u0010\u000BR\u0014\u0010\r\u001A\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000E¨\u0006\u000F"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/KDPhoto$Companion;", "", "<init>", "()V", "Lkotlinx/serialization/b;", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "serializer", "()Lkotlinx/serialization/b;", "Empty", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "getEmpty", "()Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "", "BITMAP_MAX_SIZE", "I", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final KDPhoto getEmpty() {
            return KDPhoto.Empty;
        }

        public final b serializer() {
            return .serializer.INSTANCE;
        }
    }

    private static final b[] $childSerializers = null;
    public static final int $stable = 0;
    public static final int BITMAP_MAX_SIZE = 3000;
    public static final Companion Companion;
    private static final KDPhoto Empty;
    private final long bitmapSize;
    private final Border border;
    private final long cropCenter;
    private final long cropIntSize;
    private final long cropSize;
    private final l decorationList;
    private final Effect effect;
    private final Filter filter;
    private final float filterIntensity;
    private final Long id;
    private final e matrixValues;
    private final String originalUri;
    private final int requireWidth;
    private final Signature signature;
    private final int step;
    private final boolean tooLargeImage;

    static {
        KDPhoto.Companion = new Companion(null);
        KDPhoto.$childSerializers = new b[]{null, null, null, new ContextualSerializer(kotlin.jvm.internal.G.getOrCreateKotlinClass(A.class), null, new b[0]), null, null, new ContextualSerializer(kotlin.jvm.internal.G.getOrCreateKotlinClass(MatrixValues.class), null, new b[0]), new ContextualSerializer(kotlin.jvm.internal.G.getOrCreateKotlinClass(r.class), null, new b[0]), null, null, null, new ContextualSerializer(kotlin.jvm.internal.G.getOrCreateKotlinClass(l.class), new PolymorphicSerializer(kotlin.jvm.internal.G.getOrCreateKotlinClass(l.class), new Annotation[0]), new b[]{new SealedClassSerializer("com.kakao.kandinsky.core.kdphoto.Decoration.Absolute", kotlin.jvm.internal.G.getOrCreateKotlinClass(Absolute.class), new d[]{kotlin.jvm.internal.G.getOrCreateKotlinClass(Blur.class), kotlin.jvm.internal.G.getOrCreateKotlinClass(Mosaic.class), kotlin.jvm.internal.G.getOrCreateKotlinClass(Sticker.class), kotlin.jvm.internal.G.getOrCreateKotlinClass(Text.class)}, new b[]{com.kakao.kandinsky.core.kdphoto.Blur..serializer.INSTANCE, com.kakao.kandinsky.core.kdphoto.Mosaic..serializer.INSTANCE, com.kakao.kandinsky.core.kdphoto.Sticker..serializer.INSTANCE, com.kakao.kandinsky.core.kdphoto.Text..serializer.INSTANCE}, new Annotation[0])}), null, Signature.Companion.serializer(), new ContextualSerializer(kotlin.jvm.internal.G.getOrCreateKotlinClass(O.i.class), null, new b[0]), new ContextualSerializer(kotlin.jvm.internal.G.getOrCreateKotlinClass(A.class), null, new b[0])};
        KDPhoto.Empty = new KDPhoto(null, 0, "", 0L, false, 0, null, 0L, null, 0.0f, null, null, null, null, 0x3FFB, null);
    }

    private KDPhoto(int v, Long long0, int v1, String s, A a0, boolean z, int v2, e e0, r r0, Filter filter0, float f, Effect effect0, l l0, Border border0, Signature signature0, O.i i0, A a1, D0 d00) {
        if(4 != (v & 4)) {
            t0.throwMissingFieldException(v, 4, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.id = (v & 1) == 0 ? null : long0;
        this.step = (v & 2) == 0 ? 0 : v1;
        this.originalUri = s;
        this.bitmapSize = (v & 8) == 0 ? A.Companion.getZero-YbymL2g() : a0.unbox-impl();
        this.tooLargeImage = (v & 16) == 0 ? false : z;
        this.requireWidth = (v & 0x20) == 0 ? 0 : v2;
        this.matrixValues = (v & 0x40) == 0 ? MatrixValues.constructor-impl$default(null, 1, null) : e0;
        this.cropSize = (v & 0x80) == 0 ? r.Companion.getZero-NH-jbRc() : r0.unbox-impl();
        this.filter = (v & 0x100) == 0 ? Filter.Companion.getDefault() : filter0;
        this.filterIntensity = (v & 0x200) == 0 ? 1.0f : f;
        this.effect = (v & 0x400) == 0 ? Effect.Companion.getDefault() : effect0;
        this.decorationList = (v & 0x800) == 0 ? D8.a.persistentListOf() : l0;
        this.border = (v & 0x1000) == 0 ? Border.Companion.getORIGIN() : border0;
        this.signature = (v & 0x2000) == 0 ? null : signature0;
        this.cropCenter = (v & 0x4000) == 0 ? O.s.getCenter-uvyYCjk(this.cropSize) : i0.unbox-impl();
        this.cropIntSize = (v & 0x8000) == 0 ? B.IntSize(W7.d.roundToInt(r.getWidth-impl(this.cropSize)), W7.d.roundToInt(r.getHeight-impl(this.cropSize))) : a1.unbox-impl();
    }

    @f
    public KDPhoto(int v, Long long0, int v1, String s, A a0, boolean z, int v2, e e0, r r0, Filter filter0, float f, Effect effect0, l l0, Border border0, Signature signature0, O.i i0, A a1, D0 d00, s s1) {
        this(v, long0, v1, s, a0, z, v2, e0, r0, filter0, f, effect0, l0, border0, signature0, i0, a1, d00);
    }

    private KDPhoto(Long long0, int v, String s, long v1, boolean z, int v2, e e0, long v3, Filter filter0, float f, Effect effect0, l l0, Border border0, Signature signature0) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "originalUri");
        kotlin.jvm.internal.A.checkNotNullParameter(e0, "matrixValues");
        kotlin.jvm.internal.A.checkNotNullParameter(filter0, "filter");
        kotlin.jvm.internal.A.checkNotNullParameter(effect0, "effect");
        kotlin.jvm.internal.A.checkNotNullParameter(l0, "decorationList");
        kotlin.jvm.internal.A.checkNotNullParameter(border0, "border");
        super();
        this.id = long0;
        this.step = v;
        this.originalUri = s;
        this.bitmapSize = v1;
        this.tooLargeImage = z;
        this.requireWidth = v2;
        this.matrixValues = e0;
        this.cropSize = v3;
        this.filter = filter0;
        this.filterIntensity = f;
        this.effect = effect0;
        this.decorationList = l0;
        this.border = border0;
        this.signature = signature0;
        this.cropCenter = O.s.getCenter-uvyYCjk(v3);
        this.cropIntSize = B.IntSize(W7.d.roundToInt(r.getWidth-impl(v3)), W7.d.roundToInt(r.getHeight-impl(v3)));
    }

    public KDPhoto(Long long0, int v, String s, long v1, boolean z, int v2, e e0, long v3, Filter filter0, float f, Effect effect0, l l0, Border border0, Signature signature0, int v4, s s1) {
        long v5 = (v4 & 8) == 0 ? v1 : A.Companion.getZero-YbymL2g();
        e e1 = (v4 & 0x40) == 0 ? e0 : MatrixValues.constructor-impl$default(null, 1, null);
        Filter filter1 = (v4 & 0x100) == 0 ? filter0 : Filter.Companion.getDefault();
        Effect effect1 = (v4 & 0x400) == 0 ? effect0 : Effect.Companion.getDefault();
        l l1 = (v4 & 0x800) == 0 ? l0 : D8.a.persistentListOf();
        Border border1 = (v4 & 0x1000) == 0 ? border0 : Border.Companion.getORIGIN();
        this(((v4 & 1) == 0 ? long0 : null), ((v4 & 2) == 0 ? v : 0), s, v5, ((v4 & 16) == 0 ? z : false), ((v4 & 0x20) == 0 ? v2 : 0), e1, ((v4 & 0x80) == 0 ? v3 : r.Companion.getZero-NH-jbRc()), filter1, ((v4 & 0x200) == 0 ? f : 1.0f), effect1, l1, border1, ((v4 & 0x2000) == 0 ? signature0 : null), null);
    }

    public KDPhoto(Long long0, int v, String s, long v1, boolean z, int v2, e e0, long v3, Filter filter0, float f, Effect effect0, l l0, Border border0, Signature signature0, s s1) {
        this(long0, v, s, v1, z, v2, e0, v3, filter0, f, effect0, l0, border0, signature0);
    }

    public final Long component1() {
        return this.id;
    }

    public final float component10() {
        return this.filterIntensity;
    }

    public final Effect component11() {
        return this.effect;
    }

    public final l component12() {
        return this.decorationList;
    }

    public final Border component13() {
        return this.border;
    }

    public final Signature component14() {
        return this.signature;
    }

    public final int component2() {
        return this.step;
    }

    public final String component3() {
        return this.originalUri;
    }

    public final long component4-YbymL2g() {
        return this.bitmapSize;
    }

    public final boolean component5() {
        return this.tooLargeImage;
    }

    public final int component6() {
        return this.requireWidth;
    }

    private final e component7-pp_Gbr8() {
        return this.matrixValues;
    }

    public final long component8-NH-jbRc() {
        return this.cropSize;
    }

    public final Filter component9() {
        return this.filter;
    }

    public final KDPhoto copy-2Ycw6ww(Long long0, int v, String s, long v1, boolean z, int v2, e e0, long v3, Filter filter0, float f, Effect effect0, l l0, Border border0, Signature signature0) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "originalUri");
        kotlin.jvm.internal.A.checkNotNullParameter(e0, "matrixValues");
        kotlin.jvm.internal.A.checkNotNullParameter(filter0, "filter");
        kotlin.jvm.internal.A.checkNotNullParameter(effect0, "effect");
        kotlin.jvm.internal.A.checkNotNullParameter(l0, "decorationList");
        kotlin.jvm.internal.A.checkNotNullParameter(border0, "border");
        return new KDPhoto(long0, v, s, v1, z, v2, e0, v3, filter0, f, effect0, l0, border0, signature0, null);
    }

    public static KDPhoto copy-2Ycw6ww$default(KDPhoto kDPhoto0, Long long0, int v, String s, long v1, boolean z, int v2, e e0, long v3, Filter filter0, float f, Effect effect0, l l0, Border border0, Signature signature0, int v4, Object object0) {
        Long long1 = (v4 & 1) == 0 ? long0 : kDPhoto0.id;
        int v5 = (v4 & 2) == 0 ? v : kDPhoto0.step;
        String s1 = (v4 & 4) == 0 ? s : kDPhoto0.originalUri;
        long v6 = (v4 & 8) == 0 ? v1 : kDPhoto0.bitmapSize;
        boolean z1 = (v4 & 16) == 0 ? z : kDPhoto0.tooLargeImage;
        int v7 = (v4 & 0x20) == 0 ? v2 : kDPhoto0.requireWidth;
        e e1 = (v4 & 0x40) == 0 ? e0 : kDPhoto0.matrixValues;
        long v8 = (v4 & 0x80) == 0 ? v3 : kDPhoto0.cropSize;
        Filter filter1 = (v4 & 0x100) == 0 ? filter0 : kDPhoto0.filter;
        float f1 = (v4 & 0x200) == 0 ? f : kDPhoto0.filterIntensity;
        Effect effect1 = (v4 & 0x400) == 0 ? effect0 : kDPhoto0.effect;
        l l1 = (v4 & 0x800) == 0 ? l0 : kDPhoto0.decorationList;
        Border border1 = (v4 & 0x1000) == 0 ? border0 : kDPhoto0.border;
        return (v4 & 0x2000) == 0 ? kDPhoto0.copy-2Ycw6ww(long1, v5, s1, v6, z1, v7, e1, v8, filter1, f1, effect1, l1, border1, signature0) : kDPhoto0.copy-2Ycw6ww(long1, v5, s1, v6, z1, v7, e1, v8, filter1, f1, effect1, l1, border1, kDPhoto0.signature);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof KDPhoto)) {
            return false;
        }
        if(!kotlin.jvm.internal.A.areEqual(this.id, ((KDPhoto)object0).id)) {
            return false;
        }
        if(this.step != ((KDPhoto)object0).step) {
            return false;
        }
        if(!kotlin.jvm.internal.A.areEqual(this.originalUri, ((KDPhoto)object0).originalUri)) {
            return false;
        }
        if(!A.equals-impl0(this.bitmapSize, ((KDPhoto)object0).bitmapSize)) {
            return false;
        }
        if(this.tooLargeImage != ((KDPhoto)object0).tooLargeImage) {
            return false;
        }
        if(this.requireWidth != ((KDPhoto)object0).requireWidth) {
            return false;
        }
        if(!MatrixValues.equals-impl0(this.matrixValues, ((KDPhoto)object0).matrixValues)) {
            return false;
        }
        if(!r.equals-impl0(this.cropSize, ((KDPhoto)object0).cropSize)) {
            return false;
        }
        if(!kotlin.jvm.internal.A.areEqual(this.filter, ((KDPhoto)object0).filter)) {
            return false;
        }
        if(Float.compare(this.filterIntensity, ((KDPhoto)object0).filterIntensity) != 0) {
            return false;
        }
        if(!kotlin.jvm.internal.A.areEqual(this.effect, ((KDPhoto)object0).effect)) {
            return false;
        }
        if(!kotlin.jvm.internal.A.areEqual(this.decorationList, ((KDPhoto)object0).decorationList)) {
            return false;
        }
        return kotlin.jvm.internal.A.areEqual(this.border, ((KDPhoto)object0).border) ? kotlin.jvm.internal.A.areEqual(this.signature, ((KDPhoto)object0).signature) : false;
    }

    public final long getBitmapSize-YbymL2g() {
        return this.bitmapSize;
    }

    public final Border getBorder() {
        return this.border;
    }

    public final long getCropCenter-F1C5BW0() {
        return this.cropCenter;
    }

    public static void getCropCenter-F1C5BW0$annotations() {
    }

    public final long getCropIntSize-YbymL2g() {
        return this.cropIntSize;
    }

    public static void getCropIntSize-YbymL2g$annotations() {
    }

    public final long getCropSize-NH-jbRc() {
        return this.cropSize;
    }

    public final l getDecorationList() {
        return this.decorationList;
    }

    public final Effect getEffect() {
        return this.effect;
    }

    public final Filter getFilter() {
        return this.filter;
    }

    public final float getFilterIntensity() {
        return this.filterIntensity;
    }

    public final Long getId() {
        return this.id;
    }

    public final O.l getImageRect() {
        return O.s.toRect-uvyYCjk(B.toSize-ozmzZPI(this.bitmapSize));
    }

    public final Matrix getMatrix() {
        return MatrixValues.toMatrix-impl(this.matrixValues);
    }

    public final int getNewDecoNo() {
        Iterator iterator0 = this.decorationList.iterator();
        if(!iterator0.hasNext()) {
            throw new NullPointerException();
        }
        Object object0 = iterator0.next();
        Integer integer0 = ((Absolute)object0).getNo();
        while(iterator0.hasNext()) {
            Object object1 = iterator0.next();
            Integer integer1 = ((Absolute)object1).getNo();
            if(integer0.compareTo(integer1) < 0) {
                integer0 = integer1;
            }
        }
        return integer0 == null ? 0 : ((int)integer0) + 1;
    }

    public final String getOriginalUri() {
        return this.originalUri;
    }

    public final int getRequireWidth() {
        return this.requireWidth;
    }

    public final Signature getSignature() {
        return this.signature;
    }

    public final int getStep() {
        return this.step;
    }

    public final boolean getTooLargeImage() {
        return this.tooLargeImage;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = B.e.a(this.filterIntensity, (this.filter.hashCode() + (r.hashCode-impl(this.cropSize) + (MatrixValues.hashCode-impl(this.matrixValues) + j0.c(this.requireWidth, j0.f((A.hashCode-impl(this.bitmapSize) + j0.e(j0.c(this.step, (this.id == null ? 0 : this.id.hashCode()) * 0x1F, 0x1F), 0x1F, this.originalUri)) * 0x1F, 0x1F, this.tooLargeImage), 0x1F)) * 0x1F) * 0x1F) * 0x1F, 0x1F);
        int v2 = this.effect.hashCode();
        int v3 = this.decorationList.hashCode();
        int v4 = this.border.hashCode();
        Signature signature0 = this.signature;
        if(signature0 != null) {
            v = signature0.hashCode();
        }
        return (v4 + (v3 + (v2 + v1) * 0x1F) * 0x1F) * 0x1F + v;
    }

    public final boolean isEdited() {
        return !kotlin.jvm.internal.A.areEqual(KDPhoto.copy-2Ycw6ww$default(this, null, 0, null, 0L, false, 0, null, 0L, null, 0.0f, null, null, null, null, 0x3FFC, null), this.reset());
    }

    public final KDPhoto reset() {
        return KDPhoto.copy-2Ycw6ww$default(KDPhoto.Empty, null, 0, this.originalUri, this.bitmapSize, this.tooLargeImage, 0, null, B.toSize-ozmzZPI(this.bitmapSize), null, 0.0f, null, null, null, null, 0x3F63, null);
    }

    @Override
    public String toString() {
        String s = r.toString-impl(this.cropSize);
        StringBuilder stringBuilder0 = new StringBuilder("KDPhoto(id=");
        stringBuilder0.append(this.id);
        stringBuilder0.append(", step=");
        stringBuilder0.append(this.step);
        stringBuilder0.append(", originalUri=");
        z.z(stringBuilder0, this.originalUri, ", bitmapSize=", A.toString-impl(this.bitmapSize), ", tooLargeImage=");
        stringBuilder0.append(this.tooLargeImage);
        stringBuilder0.append(", requireWidth=");
        stringBuilder0.append(this.requireWidth);
        stringBuilder0.append(", matrixValues=");
        z.z(stringBuilder0, "MatrixValues(values=" + this.matrixValues + ")", ", cropSize=", s, ", filter=");
        stringBuilder0.append(this.filter);
        stringBuilder0.append(", filterIntensity=");
        stringBuilder0.append(this.filterIntensity);
        stringBuilder0.append(", effect=");
        stringBuilder0.append(this.effect);
        stringBuilder0.append(", decorationList=");
        stringBuilder0.append(this.decorationList);
        stringBuilder0.append(", border=");
        stringBuilder0.append(this.border);
        stringBuilder0.append(", signature=");
        stringBuilder0.append(this.signature);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public static final void write$Self$kdphoto_release(KDPhoto kDPhoto0, h h0, kotlinx.serialization.descriptors.r r0) {
        b[] arr_b = KDPhoto.$childSerializers;
        if(h0.shouldEncodeElementDefault(r0, 0) || kDPhoto0.id != null) {
            h0.encodeNullableSerializableElement(r0, 0, d0.INSTANCE, kDPhoto0.id);
        }
        if(h0.shouldEncodeElementDefault(r0, 1) || kDPhoto0.step != 0) {
            h0.encodeIntElement(r0, 1, kDPhoto0.step);
        }
        h0.encodeStringElement(r0, 2, kDPhoto0.originalUri);
        if(h0.shouldEncodeElementDefault(r0, 3)) {
            h0.encodeSerializableElement(r0, 3, arr_b[3], A.box-impl(kDPhoto0.bitmapSize));
        }
        else {
            long v = A.Companion.getZero-YbymL2g();
            if(!A.equals-impl0(kDPhoto0.bitmapSize, v)) {
                h0.encodeSerializableElement(r0, 3, arr_b[3], A.box-impl(kDPhoto0.bitmapSize));
            }
        }
        if(h0.shouldEncodeElementDefault(r0, 4) || kDPhoto0.tooLargeImage) {
            h0.encodeBooleanElement(r0, 4, kDPhoto0.tooLargeImage);
        }
        if(h0.shouldEncodeElementDefault(r0, 5) || kDPhoto0.requireWidth != 0) {
            h0.encodeIntElement(r0, 5, kDPhoto0.requireWidth);
        }
        if(h0.shouldEncodeElementDefault(r0, 6)) {
            h0.encodeSerializableElement(r0, 6, arr_b[6], MatrixValues.box-impl(kDPhoto0.matrixValues));
        }
        else {
            e e0 = MatrixValues.constructor-impl$default(null, 1, null);
            if(!MatrixValues.equals-impl0(kDPhoto0.matrixValues, e0)) {
                h0.encodeSerializableElement(r0, 6, arr_b[6], MatrixValues.box-impl(kDPhoto0.matrixValues));
            }
        }
        if(h0.shouldEncodeElementDefault(r0, 7) || !r.equals-impl0(kDPhoto0.cropSize, r.Companion.getZero-NH-jbRc())) {
            h0.encodeSerializableElement(r0, 7, arr_b[7], r.box-impl(kDPhoto0.cropSize));
        }
        if(h0.shouldEncodeElementDefault(r0, 8)) {
            h0.encodeSerializableElement(r0, 8, com.kakao.kandinsky.core.kdphoto.Filter..serializer.INSTANCE, kDPhoto0.filter);
        }
        else {
            Filter filter0 = Filter.Companion.getDefault();
            if(!kotlin.jvm.internal.A.areEqual(kDPhoto0.filter, filter0)) {
                h0.encodeSerializableElement(r0, 8, com.kakao.kandinsky.core.kdphoto.Filter..serializer.INSTANCE, kDPhoto0.filter);
            }
        }
        if(h0.shouldEncodeElementDefault(r0, 9) || Float.compare(kDPhoto0.filterIntensity, 1.0f) != 0) {
            h0.encodeFloatElement(r0, 9, kDPhoto0.filterIntensity);
        }
        if(h0.shouldEncodeElementDefault(r0, 10)) {
            h0.encodeSerializableElement(r0, 10, com.kakao.kandinsky.core.kdphoto.Effect..serializer.INSTANCE, kDPhoto0.effect);
        }
        else {
            Effect effect0 = Effect.Companion.getDefault();
            if(!kotlin.jvm.internal.A.areEqual(kDPhoto0.effect, effect0)) {
                h0.encodeSerializableElement(r0, 10, com.kakao.kandinsky.core.kdphoto.Effect..serializer.INSTANCE, kDPhoto0.effect);
            }
        }
        if(h0.shouldEncodeElementDefault(r0, 11)) {
            h0.encodeSerializableElement(r0, 11, arr_b[11], kDPhoto0.decorationList);
        }
        else {
            l l0 = D8.a.persistentListOf();
            if(!kotlin.jvm.internal.A.areEqual(kDPhoto0.decorationList, l0)) {
                h0.encodeSerializableElement(r0, 11, arr_b[11], kDPhoto0.decorationList);
            }
        }
        if(h0.shouldEncodeElementDefault(r0, 12)) {
            h0.encodeSerializableElement(r0, 12, com.kakao.kandinsky.core.kdphoto.Border..serializer.INSTANCE, kDPhoto0.border);
        }
        else {
            Border border0 = Border.Companion.getORIGIN();
            if(!kotlin.jvm.internal.A.areEqual(kDPhoto0.border, border0)) {
                h0.encodeSerializableElement(r0, 12, com.kakao.kandinsky.core.kdphoto.Border..serializer.INSTANCE, kDPhoto0.border);
            }
        }
        if(h0.shouldEncodeElementDefault(r0, 13) || kDPhoto0.signature != null) {
            h0.encodeNullableSerializableElement(r0, 13, arr_b[13], kDPhoto0.signature);
        }
        if(h0.shouldEncodeElementDefault(r0, 14)) {
            h0.encodeSerializableElement(r0, 14, arr_b[14], O.i.box-impl(kDPhoto0.cropCenter));
        }
        else {
            long v1 = O.s.getCenter-uvyYCjk(kDPhoto0.cropSize);
            if(!O.i.equals-impl0(kDPhoto0.cropCenter, v1)) {
                h0.encodeSerializableElement(r0, 14, arr_b[14], O.i.box-impl(kDPhoto0.cropCenter));
            }
        }
        if(h0.shouldEncodeElementDefault(r0, 15)) {
            h0.encodeSerializableElement(r0, 15, arr_b[15], A.box-impl(kDPhoto0.cropIntSize));
        }
        else {
            long v2 = B.IntSize(W7.d.roundToInt(r.getWidth-impl(kDPhoto0.cropSize)), W7.d.roundToInt(r.getHeight-impl(kDPhoto0.cropSize)));
            if(!A.equals-impl0(kDPhoto0.cropIntSize, v2)) {
                h0.encodeSerializableElement(r0, 15, arr_b[15], A.box-impl(kDPhoto0.cropIntSize));
            }
        }
    }
}

