package com.kakao.kandinsky.core.kdphoto;

import B.e;
import I8.a;
import J8.h;
import J8.j;
import J8.l;
import O.r;
import W7.d;
import android.content.Context;
import android.graphics.Paint.Align;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.StaticLayout;
import android.text.TextPaint;
import androidx.compose.animation.j0;
import androidx.compose.runtime.o;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.e0;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.M;
import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.font.q;
import androidx.compose.ui.text.font.u;
import androidx.compose.ui.text.font.y;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.w;
import androidx.compose.ui.text.style.x;
import b0.z;
import com.kakao.kandinsky.utils.Logger;
import kotlin.Metadata;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlinx.serialization.ContextualSerializer;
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
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import w0.t;

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001F\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 r2\u00020\u0001:\u0002srB\u0093\u0001\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0006\u0012\b\b\u0002\u0010\b\u001A\u00020\u0004\u0012\b\b\u0002\u0010\t\u001A\u00020\u0006\u0012\b\b\u0002\u0010\u000B\u001A\u00020\n\u0012\b\b\u0002\u0010\f\u001A\u00020\n\u0012\b\b\u0002\u0010\u000E\u001A\u00020\r\u0012\b\b\u0002\u0010\u000F\u001A\u00020\r\u0012\b\b\u0002\u0010\u0010\u001A\u00020\r\u0012\b\b\u0002\u0010\u0012\u001A\u00020\u0011\u0012\n\b\u0003\u0010\u0014\u001A\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0015\u001A\u00020\u0006\u0012\b\b\u0002\u0010\u0016\u001A\u00020\u0006\u00A2\u0006\u0004\b\u0017\u0010\u0018B\u0099\u0001\b\u0011\u0012\u0006\u0010\u0019\u001A\u00020\u0013\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001A\u00020\u0006\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\n\u0012\b\u0010\f\u001A\u0004\u0018\u00010\n\u0012\u0006\u0010\u000E\u001A\u00020\r\u0012\u0006\u0010\u000F\u001A\u00020\r\u0012\u0006\u0010\u0010\u001A\u00020\r\u0012\b\u0010\u0012\u001A\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001A\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0015\u001A\u00020\u0006\u0012\u0006\u0010\u0016\u001A\u00020\u0006\u0012\b\u0010\u001B\u001A\u0004\u0018\u00010\u001A\u00A2\u0006\u0004\b\u0017\u0010\u001CJ\u000F\u0010\u001E\u001A\u00020\u001DH\u0007\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\u0015\u0010#\u001A\u00020\"2\u0006\u0010!\u001A\u00020 \u00A2\u0006\u0004\b#\u0010$J\r\u0010&\u001A\u00020%\u00A2\u0006\u0004\b&\u0010\'J\u0010\u0010(\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b(\u0010)J\u0016\u0010,\u001A\u00020\u0004H\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b*\u0010+J\u0010\u0010-\u001A\u00020\u0006H\u00C6\u0003\u00A2\u0006\u0004\b-\u0010.J\u0016\u00100\u001A\u00020\u0004H\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b/\u0010+J\u0010\u00101\u001A\u00020\u0006H\u00C6\u0003\u00A2\u0006\u0004\b1\u0010.J\u0016\u00103\u001A\u00020\nH\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b2\u0010+J\u0016\u00105\u001A\u00020\nH\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b4\u0010+J\u0010\u00106\u001A\u00020\rH\u00C6\u0003\u00A2\u0006\u0004\b6\u00107J\u0010\u00108\u001A\u00020\rH\u00C6\u0003\u00A2\u0006\u0004\b8\u00107J\u0010\u00109\u001A\u00020\rH\u00C6\u0003\u00A2\u0006\u0004\b9\u00107J\u0016\u0010<\u001A\u00020\u0011H\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b:\u0010;J\u0012\u0010=\u001A\u0004\u0018\u00010\u0013H\u00C6\u0003\u00A2\u0006\u0004\b=\u0010>J\u0010\u0010?\u001A\u00020\u0006H\u00C6\u0003\u00A2\u0006\u0004\b?\u0010.J\u0010\u0010@\u001A\u00020\u0006H\u00C6\u0003\u00A2\u0006\u0004\b@\u0010.J\u00A1\u0001\u0010C\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u00062\b\b\u0002\u0010\b\u001A\u00020\u00042\b\b\u0002\u0010\t\u001A\u00020\u00062\b\b\u0002\u0010\u000B\u001A\u00020\n2\b\b\u0002\u0010\f\u001A\u00020\n2\b\b\u0002\u0010\u000E\u001A\u00020\r2\b\b\u0002\u0010\u000F\u001A\u00020\r2\b\b\u0002\u0010\u0010\u001A\u00020\r2\b\b\u0002\u0010\u0012\u001A\u00020\u00112\n\b\u0003\u0010\u0014\u001A\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0015\u001A\u00020\u00062\b\b\u0002\u0010\u0016\u001A\u00020\u0006H\u00C6\u0001\u00F8\u0001\u0001\u00A2\u0006\u0004\bA\u0010BJ\u0010\u0010D\u001A\u00020\u0002H\u00D6\u0001\u00A2\u0006\u0004\bD\u0010)J\u0010\u0010E\u001A\u00020\u0013H\u00D6\u0001\u00A2\u0006\u0004\bE\u0010;J\u001A\u0010G\u001A\u00020\r2\b\u0010F\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003\u00A2\u0006\u0004\bG\u0010HJ(\u0010Q\u001A\u00020N2\u0006\u0010I\u001A\u00020\u00002\u0006\u0010K\u001A\u00020J2\u0006\u0010M\u001A\u00020LH\u00C1\u0001\u00A2\u0006\u0004\bO\u0010PR\u0017\u0010\u0003\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u0010R\u001A\u0004\bS\u0010)R\u001D\u0010\u0005\u001A\u00020\u00048\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\u0005\u0010T\u001A\u0004\bU\u0010+R\u0017\u0010\u0007\u001A\u00020\u00068\u0006\u00A2\u0006\f\n\u0004\b\u0007\u0010V\u001A\u0004\bW\u0010.R\u001D\u0010\b\u001A\u00020\u00048\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\b\u0010T\u001A\u0004\bX\u0010+R\u0017\u0010\t\u001A\u00020\u00068\u0006\u00A2\u0006\f\n\u0004\b\t\u0010V\u001A\u0004\bY\u0010.R\u001D\u0010\u000B\u001A\u00020\n8\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\u000B\u0010T\u001A\u0004\bZ\u0010+R\u001D\u0010\f\u001A\u00020\n8\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\f\u0010T\u001A\u0004\b[\u0010+R\u0017\u0010\u000E\u001A\u00020\r8\u0006\u00A2\u0006\f\n\u0004\b\u000E\u0010\\\u001A\u0004\b]\u00107R\u0017\u0010\u000F\u001A\u00020\r8\u0006\u00A2\u0006\f\n\u0004\b\u000F\u0010\\\u001A\u0004\b^\u00107R\u0017\u0010\u0010\u001A\u00020\r8\u0006\u00A2\u0006\f\n\u0004\b\u0010\u0010\\\u001A\u0004\b_\u00107R\u001D\u0010\u0012\u001A\u00020\u00118\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\u0012\u0010`\u001A\u0004\ba\u0010;R\u0019\u0010\u0014\u001A\u0004\u0018\u00010\u00138\u0006\u00A2\u0006\f\n\u0004\b\u0014\u0010b\u001A\u0004\bc\u0010>R\u0017\u0010\u0015\u001A\u00020\u00068\u0006\u00A2\u0006\f\n\u0004\b\u0015\u0010V\u001A\u0004\bd\u0010.R\u0017\u0010\u0016\u001A\u00020\u00068\u0006\u00A2\u0006\f\n\u0004\b\u0016\u0010V\u001A\u0004\be\u0010.R\u0017\u0010g\u001A\u00020\u00048F\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\u0006\u001A\u0004\bf\u0010+R\u0017\u0010i\u001A\u00020\n8F\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\u0006\u001A\u0004\bh\u0010+R\u001A\u0010k\u001A\u00020\u00048BX\u0082\u0004\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\u0006\u001A\u0004\bj\u0010+R\u0014\u0010m\u001A\u00020\u00138BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\bl\u0010;R\u0014\u0010q\u001A\u00020n8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\bo\u0010p\u0082\u0002\u000B\n\u0002\b!\n\u0005\b\u00A1\u001E0\u0001\u00A8\u0006t"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/TextData;", "", "", "text", "Landroidx/compose/ui/graphics/b0;", "color", "", "alpha", "background", "backgroundAlpha", "LO/r;", "contentSize", "padding", "", "bold", "italic", "underLine", "Landroidx/compose/ui/text/style/x;", "align", "", "font", "fontSize", "lineHeight", "<init>", "(Ljava/lang/String;JFJFJJZZZILjava/lang/Integer;FFLkotlin/jvm/internal/s;)V", "seen1", "Lkotlinx/serialization/internal/D0;", "serializationConstructorMarker", "(ILjava/lang/String;Landroidx/compose/ui/graphics/b0;FLandroidx/compose/ui/graphics/b0;FLO/r;LO/r;ZZZLandroidx/compose/ui/text/style/x;Ljava/lang/Integer;FFLkotlinx/serialization/internal/D0;Lkotlin/jvm/internal/s;)V", "Landroidx/compose/ui/text/k0;", "getTextStyle", "(Landroidx/compose/runtime/o;I)Landroidx/compose/ui/text/k0;", "Landroid/content/Context;", "context", "Landroid/text/StaticLayout;", "getStaticLayout", "(Landroid/content/Context;)Landroid/text/StaticLayout;", "Landroid/graphics/Paint;", "getBackgroundPaint", "()Landroid/graphics/Paint;", "component1", "()Ljava/lang/String;", "component2-0d7_KjU", "()J", "component2", "component3", "()F", "component4-0d7_KjU", "component4", "component5", "component6-NH-jbRc", "component6", "component7-NH-jbRc", "component7", "component8", "()Z", "component9", "component10", "component11-e0LSkKk", "()I", "component11", "component12", "()Ljava/lang/Integer;", "component13", "component14", "copy-A15cKkk", "(Ljava/lang/String;JFJFJJZZZILjava/lang/Integer;FF)Lcom/kakao/kandinsky/core/kdphoto/TextData;", "copy", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "self", "LJ8/h;", "output", "Lkotlinx/serialization/descriptors/r;", "serialDesc", "Lkotlin/L;", "write$Self$kdphoto_release", "(Lcom/kakao/kandinsky/core/kdphoto/TextData;LJ8/h;Lkotlinx/serialization/descriptors/r;)V", "write$Self", "Ljava/lang/String;", "getText", "J", "getColor-0d7_KjU", "F", "getAlpha", "getBackground-0d7_KjU", "getBackgroundAlpha", "getContentSize-NH-jbRc", "getPadding-NH-jbRc", "Z", "getBold", "getItalic", "getUnderLine", "I", "getAlign-e0LSkKk", "Ljava/lang/Integer;", "getFont", "getFontSize", "getLineHeight", "getBackgroundWithAlpha-0d7_KjU", "backgroundWithAlpha", "getBoundsSize-NH-jbRc", "boundsSize", "getTextWithAlpha-0d7_KjU", "textWithAlpha", "getTypefaceStyle", "typefaceStyle", "Landroid/graphics/Paint$Align;", "getTextPaintAlign", "()Landroid/graphics/Paint$Align;", "textPaintAlign", "Companion", "$serializer", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
@g
public final class TextData {
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001A\u0010\u0007\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000B\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\tHÖ\u0001¢\u0006\u0004\b\u000B\u0010\fJ \u0010\u0011\u001A\u00020\u00102\u0006\u0010\u000E\u001A\u00020\r2\u0006\u0010\u000F\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001A\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001A\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/kakao/kandinsky/core/kdphoto/TextData.$serializer", "Lkotlinx/serialization/internal/H;", "Lcom/kakao/kandinsky/core/kdphoto/TextData;", "<init>", "()V", "", "Lkotlinx/serialization/b;", "childSerializers", "()[Lkotlinx/serialization/b;", "LJ8/j;", "decoder", "deserialize", "(LJ8/j;)Lcom/kakao/kandinsky/core/kdphoto/TextData;", "LJ8/l;", "encoder", "value", "Lkotlin/L;", "serialize", "(LJ8/l;Lcom/kakao/kandinsky/core/kdphoto/TextData;)V", "Lkotlinx/serialization/descriptors/r;", "getDescriptor", "()Lkotlinx/serialization/descriptors/r;", "descriptor", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final PluginGeneratedSerialDescriptor descriptor;

        static {
            .serializer textData$$serializer0 = new .serializer();
            .serializer.INSTANCE = textData$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("com.kakao.kandinsky.core.kdphoto.TextData", textData$$serializer0, 14);
            pluginGeneratedSerialDescriptor0.addElement("text", false);
            pluginGeneratedSerialDescriptor0.addElement("color", true);
            pluginGeneratedSerialDescriptor0.addElement("alpha", true);
            pluginGeneratedSerialDescriptor0.addElement("background", true);
            pluginGeneratedSerialDescriptor0.addElement("backgroundAlpha", true);
            pluginGeneratedSerialDescriptor0.addElement("contentSize", true);
            pluginGeneratedSerialDescriptor0.addElement("padding", true);
            pluginGeneratedSerialDescriptor0.addElement("bold", true);
            pluginGeneratedSerialDescriptor0.addElement("italic", true);
            pluginGeneratedSerialDescriptor0.addElement("underLine", true);
            pluginGeneratedSerialDescriptor0.addElement("align", true);
            pluginGeneratedSerialDescriptor0.addElement("font", true);
            pluginGeneratedSerialDescriptor0.addElement("fontSize", true);
            pluginGeneratedSerialDescriptor0.addElement("lineHeight", true);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] childSerializers() {
            b[] arr_b = TextData.$childSerializers;
            b b0 = arr_b[1];
            b b1 = arr_b[3];
            b b2 = arr_b[5];
            b b3 = arr_b[6];
            b b4 = arr_b[10];
            b b5 = a.getNullable(S.INSTANCE);
            return new b[]{I0.INSTANCE, b0, F.INSTANCE, b1, F.INSTANCE, b2, b3, i.INSTANCE, i.INSTANCE, i.INSTANCE, b4, b5, F.INSTANCE, F.INSTANCE};
        }

        public TextData deserialize(j j0) {
            int v;
            float f6;
            r r4;
            r r3;
            float f5;
            b0 b03;
            float f4;
            boolean z5;
            boolean z4;
            boolean z3;
            Integer integer0;
            float f3;
            b0 b02;
            String s2;
            x x0;
            A.checkNotNullParameter(j0, "decoder");
            kotlinx.serialization.descriptors.r r0 = this.getDescriptor();
            J8.f f0 = j0.beginStructure(r0);
            b[] arr_b = TextData.$childSerializers;
            String s = null;
            if(f0.decodeSequentially()) {
                String s1 = f0.decodeStringElement(r0, 0);
                b0 b00 = (b0)f0.decodeSerializableElement(r0, 1, arr_b[1], null);
                float f1 = f0.decodeFloatElement(r0, 2);
                b0 b01 = (b0)f0.decodeSerializableElement(r0, 3, arr_b[3], null);
                float f2 = f0.decodeFloatElement(r0, 4);
                r r1 = (r)f0.decodeSerializableElement(r0, 5, arr_b[5], null);
                r r2 = (r)f0.decodeSerializableElement(r0, 6, arr_b[6], null);
                boolean z = f0.decodeBooleanElement(r0, 7);
                boolean z1 = f0.decodeBooleanElement(r0, 8);
                boolean z2 = f0.decodeBooleanElement(r0, 9);
                x0 = (x)f0.decodeSerializableElement(r0, 10, arr_b[10], null);
                s2 = s1;
                b02 = b00;
                f3 = f1;
                integer0 = (Integer)f0.decodeNullableSerializableElement(r0, 11, S.INSTANCE, null);
                z3 = z2;
                z4 = z;
                z5 = z1;
                f4 = f2;
                b03 = b01;
                f5 = f0.decodeFloatElement(r0, 12);
                r3 = r2;
                r4 = r1;
                f6 = f0.decodeFloatElement(r0, 13);
                v = 0x3FFF;
            }
            else {
                float f7 = 0.0f;
                int v1 = 0;
                boolean z6 = false;
                boolean z7 = false;
                boolean z8 = false;
                b0 b04 = null;
                b0 b05 = null;
                x x1 = null;
                r r5 = null;
                Integer integer1 = null;
                r r6 = null;
                float f8 = 0.0f;
                float f9 = 0.0f;
                float f10 = 0.0f;
                boolean z9 = true;
                while(z9) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z9 = false;
                            break;
                        }
                        case 0: {
                            s = f0.decodeStringElement(r0, 0);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            b05 = (b0)f0.decodeSerializableElement(r0, 1, arr_b[1], b05);
                            v1 |= 2;
                            break;
                        }
                        case 2: {
                            f7 = f0.decodeFloatElement(r0, 2);
                            v1 |= 4;
                            break;
                        }
                        case 3: {
                            b04 = (b0)f0.decodeSerializableElement(r0, 3, arr_b[3], b04);
                            v1 |= 8;
                            break;
                        }
                        case 4: {
                            f8 = f0.decodeFloatElement(r0, 4);
                            v1 |= 16;
                            break;
                        }
                        case 5: {
                            r5 = (r)f0.decodeSerializableElement(r0, 5, arr_b[5], r5);
                            v1 |= 0x20;
                            break;
                        }
                        case 6: {
                            r6 = (r)f0.decodeSerializableElement(r0, 6, arr_b[6], r6);
                            v1 |= 0x40;
                            break;
                        }
                        case 7: {
                            z7 = f0.decodeBooleanElement(r0, 7);
                            v1 |= 0x80;
                            break;
                        }
                        case 8: {
                            z8 = f0.decodeBooleanElement(r0, 8);
                            v1 |= 0x100;
                            break;
                        }
                        case 9: {
                            z6 = f0.decodeBooleanElement(r0, 9);
                            v1 |= 0x200;
                            break;
                        }
                        case 10: {
                            x1 = (x)f0.decodeSerializableElement(r0, 10, arr_b[10], x1);
                            v1 |= 0x400;
                            break;
                        }
                        case 11: {
                            integer1 = (Integer)f0.decodeNullableSerializableElement(r0, 11, S.INSTANCE, integer1);
                            v1 |= 0x800;
                            break;
                        }
                        case 12: {
                            f9 = f0.decodeFloatElement(r0, 12);
                            v1 |= 0x1000;
                            break;
                        }
                        case 13: {
                            f10 = f0.decodeFloatElement(r0, 13);
                            v1 |= 0x2000;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                b03 = b04;
                b02 = b05;
                s2 = s;
                x0 = x1;
                r4 = r5;
                v = v1;
                integer0 = integer1;
                r3 = r6;
                f3 = f7;
                z3 = z6;
                z4 = z7;
                z5 = z8;
                f4 = f8;
                f5 = f9;
                f6 = f10;
            }
            f0.endStructure(r0);
            return new TextData(v, s2, b02, f3, b03, f4, r4, r3, z4, z5, z3, x0, integer0, f5, f6, null, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        @Override  // kotlinx.serialization.internal.H
        public kotlinx.serialization.descriptors.r getDescriptor() {
            return .serializer.descriptor;
        }

        public void serialize(l l0, TextData textData0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(textData0, "value");
            kotlinx.serialization.descriptors.r r0 = this.getDescriptor();
            h h0 = l0.beginStructure(r0);
            TextData.write$Self$kdphoto_release(textData0, h0, r0);
            h0.endStructure(r0);
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((TextData)object0));
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007R\u001D\u0010\t\u001A\u00020\b8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\n\u001A\u0004\b\u000B\u0010\fR\u001D\u0010\r\u001A\u00020\b8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\r\u0010\n\u001A\u0004\b\u000E\u0010\f\u0082\u0002\u000B\n\u0005\b¡\u001E0\u0001\n\u0002\b!¨\u0006\u000F"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/TextData$Companion;", "", "<init>", "()V", "Lkotlinx/serialization/b;", "Lcom/kakao/kandinsky/core/kdphoto/TextData;", "serializer", "()Lkotlinx/serialization/b;", "Lg0/j;", "fontSizeDp", "F", "getFontSizeDp-D9Ej5fM", "()F", "lineHeightDp", "getLineHeightDp-D9Ej5fM", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final float getFontSizeDp-D9Ej5fM() {
            return TextData.fontSizeDp;
        }

        public final float getLineHeightDp-D9Ej5fM() {
            return TextData.lineHeightDp;
        }

        public final b serializer() {
            return .serializer.INSTANCE;
        }
    }

    private static final b[] $childSerializers;
    public static final int $stable;
    public static final Companion Companion;
    private final int align;
    private final float alpha;
    private final long background;
    private final float backgroundAlpha;
    private final boolean bold;
    private final long color;
    private final long contentSize;
    private final Integer font;
    private final float fontSize;
    private static final float fontSizeDp;
    private final boolean italic;
    private final float lineHeight;
    private static final float lineHeightDp;
    private final long padding;
    private final String text;
    private final boolean underLine;

    static {
        TextData.Companion = new Companion(null);
        TextData.$childSerializers = new b[]{null, new ContextualSerializer(kotlin.jvm.internal.G.getOrCreateKotlinClass(b0.class), null, new b[0]), null, new ContextualSerializer(kotlin.jvm.internal.G.getOrCreateKotlinClass(b0.class), null, new b[0]), null, new ContextualSerializer(kotlin.jvm.internal.G.getOrCreateKotlinClass(r.class), null, new b[0]), new ContextualSerializer(kotlin.jvm.internal.G.getOrCreateKotlinClass(r.class), null, new b[0]), null, null, null, new ContextualSerializer(kotlin.jvm.internal.G.getOrCreateKotlinClass(x.class), null, new b[0]), null, null, null};
        TextData.fontSizeDp = 30.0f;
        TextData.lineHeightDp = 39.0f;
    }

    private TextData(int v, String s, b0 b00, float f, b0 b01, float f1, r r0, r r1, boolean z, boolean z1, boolean z2, x x0, Integer integer0, float f2, float f3, D0 d00) {
        if(1 != (v & 1)) {
            t0.throwMissingFieldException(v, 1, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.text = s;
        this.color = (v & 2) == 0 ? b0.Companion.getWhite-0d7_KjU() : b00.unbox-impl();
        this.alpha = (v & 4) == 0 ? 100.0f : f;
        this.background = (v & 8) == 0 ? e0.Color(0xFF171717L) : b01.unbox-impl();
        this.backgroundAlpha = (v & 16) == 0 ? 0.0f : f1;
        this.contentSize = (v & 0x20) == 0 ? r.Companion.getZero-NH-jbRc() : r0.unbox-impl();
        this.padding = (v & 0x40) == 0 ? O.s.Size(10.0f, 10.0f) : r1.unbox-impl();
        this.bold = (v & 0x80) == 0 ? false : z;
        this.italic = (v & 0x100) == 0 ? false : z1;
        this.underLine = (v & 0x200) == 0 ? false : z2;
        this.align = (v & 0x400) == 0 ? x.Companion.getCenter-e0LSkKk() : x0.unbox-impl();
        this.font = (v & 0x800) == 0 ? null : integer0;
        this.fontSize = (v & 0x1000) == 0 ? 10.0f : f2;
        this.lineHeight = (v & 0x2000) == 0 ? 15.0f : f3;
    }

    @f
    public TextData(int v, String s, b0 b00, float f, b0 b01, float f1, r r0, r r1, boolean z, boolean z1, boolean z2, x x0, Integer integer0, float f2, float f3, D0 d00, s s1) {
        this(v, s, b00, f, b01, f1, r0, r1, z, z1, z2, x0, integer0, f2, f3, d00);
    }

    private TextData(String s, long v, float f, long v1, float f1, long v2, long v3, boolean z, boolean z1, boolean z2, int v4, Integer integer0, float f2, float f3) {
        A.checkNotNullParameter(s, "text");
        super();
        this.text = s;
        this.color = v;
        this.alpha = f;
        this.background = v1;
        this.backgroundAlpha = f1;
        this.contentSize = v2;
        this.padding = v3;
        this.bold = z;
        this.italic = z1;
        this.underLine = z2;
        this.align = v4;
        this.font = integer0;
        this.fontSize = f2;
        this.lineHeight = f3;
    }

    public TextData(String s, long v, float f, long v1, float f1, long v2, long v3, boolean z, boolean z1, boolean z2, int v4, Integer integer0, float f2, float f3, int v5, s s1) {
        long v6 = (v5 & 2) == 0 ? v : b0.Companion.getWhite-0d7_KjU();
        int v7 = (v5 & 0x400) == 0 ? v4 : x.Companion.getCenter-e0LSkKk();
        this(s, v6, ((v5 & 4) == 0 ? f : 100.0f), ((v5 & 8) == 0 ? v1 : e0.Color(0xFF171717L)), ((v5 & 16) == 0 ? f1 : 0.0f), ((v5 & 0x20) == 0 ? v2 : r.Companion.getZero-NH-jbRc()), ((v5 & 0x40) == 0 ? v3 : O.s.Size(10.0f, 10.0f)), ((v5 & 0x80) == 0 ? z : false), ((v5 & 0x100) == 0 ? z1 : false), ((v5 & 0x200) == 0 ? z2 : false), v7, ((v5 & 0x800) == 0 ? integer0 : null), ((v5 & 0x1000) == 0 ? f2 : 10.0f), ((v5 & 0x2000) == 0 ? f3 : 15.0f), null);
    }

    public TextData(String s, long v, float f, long v1, float f1, long v2, long v3, boolean z, boolean z1, boolean z2, int v4, Integer integer0, float f2, float f3, s s1) {
        this(s, v, f, v1, f1, v2, v3, z, z1, z2, v4, integer0, f2, f3);
    }

    public final String component1() {
        return this.text;
    }

    public final boolean component10() {
        return this.underLine;
    }

    public final int component11-e0LSkKk() {
        return this.align;
    }

    public final Integer component12() {
        return this.font;
    }

    public final float component13() {
        return this.fontSize;
    }

    public final float component14() {
        return this.lineHeight;
    }

    public final long component2-0d7_KjU() {
        return this.color;
    }

    public final float component3() {
        return this.alpha;
    }

    public final long component4-0d7_KjU() {
        return this.background;
    }

    public final float component5() {
        return this.backgroundAlpha;
    }

    public final long component6-NH-jbRc() {
        return this.contentSize;
    }

    public final long component7-NH-jbRc() {
        return this.padding;
    }

    public final boolean component8() {
        return this.bold;
    }

    public final boolean component9() {
        return this.italic;
    }

    public final TextData copy-A15cKkk(String s, long v, float f, long v1, float f1, long v2, long v3, boolean z, boolean z1, boolean z2, int v4, Integer integer0, float f2, float f3) {
        A.checkNotNullParameter(s, "text");
        return new TextData(s, v, f, v1, f1, v2, v3, z, z1, z2, v4, integer0, f2, f3, null);
    }

    public static TextData copy-A15cKkk$default(TextData textData0, String s, long v, float f, long v1, float f1, long v2, long v3, boolean z, boolean z1, boolean z2, int v4, Integer integer0, float f2, float f3, int v5, Object object0) {
        String s1 = (v5 & 1) == 0 ? s : textData0.text;
        long v6 = (v5 & 2) == 0 ? v : textData0.color;
        float f4 = (v5 & 4) == 0 ? f : textData0.alpha;
        long v7 = (v5 & 8) == 0 ? v1 : textData0.background;
        float f5 = (v5 & 16) == 0 ? f1 : textData0.backgroundAlpha;
        long v8 = (v5 & 0x20) == 0 ? v2 : textData0.contentSize;
        long v9 = (v5 & 0x40) == 0 ? v3 : textData0.padding;
        boolean z3 = (v5 & 0x80) == 0 ? z : textData0.bold;
        boolean z4 = (v5 & 0x100) == 0 ? z1 : textData0.italic;
        boolean z5 = (v5 & 0x200) == 0 ? z2 : textData0.underLine;
        int v10 = (v5 & 0x400) == 0 ? v4 : textData0.align;
        Integer integer1 = (v5 & 0x800) == 0 ? integer0 : textData0.font;
        float f6 = (v5 & 0x1000) == 0 ? f2 : textData0.fontSize;
        return (v5 & 0x2000) == 0 ? textData0.copy-A15cKkk(s1, v6, f4, v7, f5, v8, v9, z3, z4, z5, v10, integer1, f6, f3) : textData0.copy-A15cKkk(s1, v6, f4, v7, f5, v8, v9, z3, z4, z5, v10, integer1, f6, textData0.lineHeight);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof TextData)) {
            return false;
        }
        if(!A.areEqual(this.text, ((TextData)object0).text)) {
            return false;
        }
        if(!b0.equals-impl0(this.color, ((TextData)object0).color)) {
            return false;
        }
        if(Float.compare(this.alpha, ((TextData)object0).alpha) != 0) {
            return false;
        }
        if(!b0.equals-impl0(this.background, ((TextData)object0).background)) {
            return false;
        }
        if(Float.compare(this.backgroundAlpha, ((TextData)object0).backgroundAlpha) != 0) {
            return false;
        }
        if(!r.equals-impl0(this.contentSize, ((TextData)object0).contentSize)) {
            return false;
        }
        if(!r.equals-impl0(this.padding, ((TextData)object0).padding)) {
            return false;
        }
        if(this.bold != ((TextData)object0).bold) {
            return false;
        }
        if(this.italic != ((TextData)object0).italic) {
            return false;
        }
        if(this.underLine != ((TextData)object0).underLine) {
            return false;
        }
        if(!x.equals-impl0(this.align, ((TextData)object0).align)) {
            return false;
        }
        if(!A.areEqual(this.font, ((TextData)object0).font)) {
            return false;
        }
        return Float.compare(this.fontSize, ((TextData)object0).fontSize) == 0 ? Float.compare(this.lineHeight, ((TextData)object0).lineHeight) == 0 : false;
    }

    public final int getAlign-e0LSkKk() {
        return this.align;
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final long getBackground-0d7_KjU() {
        return this.background;
    }

    public final float getBackgroundAlpha() {
        return this.backgroundAlpha;
    }

    public final Paint getBackgroundPaint() {
        Paint paint0 = new Paint();
        paint0.setColor(e0.toArgb-8_81llA(this.getBackgroundWithAlpha-0d7_KjU()));
        return paint0;
    }

    public final long getBackgroundWithAlpha-0d7_KjU() {
        return b0.copy-wmQWz5c$default(this.background, this.backgroundAlpha / 100.0f, 0.0f, 0.0f, 0.0f, 14, null);
    }

    public final boolean getBold() {
        return this.bold;
    }

    public final long getBoundsSize-NH-jbRc() {
        float f = r.getWidth-impl(this.contentSize);
        float f1 = r.getWidth-impl(this.padding);
        float f2 = r.getHeight-impl(this.contentSize);
        return O.s.Size(f1 * 2.0f + f, r.getHeight-impl(this.padding) * 2.0f + f2);
    }

    public final long getColor-0d7_KjU() {
        return this.color;
    }

    public final long getContentSize-NH-jbRc() {
        return this.contentSize;
    }

    public final Integer getFont() {
        return this.font;
    }

    public final float getFontSize() {
        return this.fontSize;
    }

    public final boolean getItalic() {
        return this.italic;
    }

    public final float getLineHeight() {
        return this.lineHeight;
    }

    public final long getPadding-NH-jbRc() {
        return this.padding;
    }

    public final StaticLayout getStaticLayout(Context context0) {
        A.checkNotNullParameter(context0, "context");
        TextPaint textPaint0 = new TextPaint();
        Typeface typeface0 = this.font == null ? null : t.getFont(context0, this.font.intValue());
        textPaint0.setAntiAlias(true);
        textPaint0.setTextSize(this.fontSize);
        textPaint0.setColor(e0.toArgb-8_81llA(this.getTextWithAlpha-0d7_KjU()));
        textPaint0.setTypeface(Typeface.create(typeface0, this.getTypefaceStyle()));
        textPaint0.setUnderlineText(this.underLine);
        textPaint0.setTextAlign(this.getTextPaintAlign());
        StaticLayout staticLayout0 = z.create$default(z.INSTANCE, this.text, textPaint0, d.roundToInt(r.getWidth-impl(this.contentSize)), 0, 0, null, null, 0, null, 0, 0.0f, 0.0f, 0, false, false, 0, 0, 0, 0, null, null, 0x1FFFF8, null);
        StringBuilder stringBuilder0 = e.t(staticLayout0.getLineCount(), staticLayout0.getHeight(), "staticLayout ", " ", " ");
        stringBuilder0.append(staticLayout0);
        Logger.INSTANCE.log(stringBuilder0.toString());
        return staticLayout0;
    }

    public final String getText() {
        return this.text;
    }

    private final Paint.Align getTextPaintAlign() {
        int v = this.align;
        w w0 = x.Companion;
        boolean z = true;
        if((x.equals-impl0(v, w0.getStart-e0LSkKk()) ? true : x.equals-impl0(v, w0.getLeft-e0LSkKk()))) {
            return Paint.Align.LEFT;
        }
        if(!x.equals-impl0(v, w0.getEnd-e0LSkKk())) {
            z = x.equals-impl0(v, w0.getRight-e0LSkKk());
        }
        return z ? Paint.Align.RIGHT : Paint.Align.CENTER;
    }

    public final k0 getTextStyle(o o0, int v) {
        ((androidx.compose.runtime.s)o0).startReplaceableGroup(0x76468742);
        long v1 = this.getTextWithAlpha-0d7_KjU();
        long v2 = ((g0.e)((androidx.compose.runtime.s)o0).consume(CompositionLocalsKt.getLocalDensity())).toSp-kPz2Gy4(this.fontSize);
        T t0 = this.bold ? T.Companion.getBold() : T.Companion.getNormal();
        int v3 = this.italic ? androidx.compose.ui.text.font.H.Companion.getItalic-_-LCdwA() : androidx.compose.ui.text.font.H.Companion.getNormal-_-LCdwA();
        androidx.compose.ui.text.font.t t1 = this.font == null ? null : u.FontFamily(new q[]{y.Font-YpTlLL0$default(this.font.intValue(), null, 0, 0, 14, null)});
        androidx.compose.ui.text.style.z z0 = this.underLine ? androidx.compose.ui.text.style.z.Companion.getUnderline() : androidx.compose.ui.text.style.z.Companion.getNone();
        M m0 = new M(false);
        long v4 = ((g0.e)((androidx.compose.runtime.s)o0).consume(CompositionLocalsKt.getLocalDensity())).toSp-kPz2Gy4(this.lineHeight);
        k0 k00 = new k0(v1, v2, t0, androidx.compose.ui.text.font.H.box-impl(v3), null, t1, null, 0L, null, null, null, 0L, z0, null, null, this.align, 0, v4, null, m0, null, 0, 0, null, 0xF56FD0, null);
        ((androidx.compose.runtime.s)o0).endReplaceableGroup();
        return k00;
    }

    private final long getTextWithAlpha-0d7_KjU() {
        return b0.copy-wmQWz5c$default(this.color, this.alpha / 100.0f, 0.0f, 0.0f, 0.0f, 14, null);
    }

    private final int getTypefaceStyle() {
        boolean z = this.bold;
        if(z && this.italic) {
            return 3;
        }
        if(z) {
            return 1;
        }
        return this.italic ? 2 : 0;
    }

    public final boolean getUnderLine() {
        return this.underLine;
    }

    @Override
    public int hashCode() {
        int v = j0.f(j0.f(j0.f((r.hashCode-impl(this.padding) + (r.hashCode-impl(this.contentSize) + e.a(this.backgroundAlpha, j0.d(e.a(this.alpha, j0.d(this.text.hashCode() * 0x1F, 0x1F, this.color), 0x1F), 0x1F, this.background), 0x1F)) * 0x1F) * 0x1F, 0x1F, this.bold), 0x1F, this.italic), 0x1F, this.underLine);
        int v1 = x.hashCode-impl(this.align);
        return this.font == null ? Float.hashCode(this.lineHeight) + e.a(this.fontSize, (v1 + v) * 961, 0x1F) : Float.hashCode(this.lineHeight) + e.a(this.fontSize, ((v1 + v) * 0x1F + this.font.hashCode()) * 0x1F, 0x1F);
    }

    @Override
    public String toString() {
        String s = b0.toString-impl(this.color);
        String s1 = b0.toString-impl(this.background);
        String s2 = r.toString-impl(this.contentSize);
        String s3 = r.toString-impl(this.padding);
        String s4 = x.toString-impl(this.align);
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("TextData(text=", this.text, ", color=", s, ", alpha=");
        stringBuilder0.append(this.alpha);
        stringBuilder0.append(", background=");
        stringBuilder0.append(s1);
        stringBuilder0.append(", backgroundAlpha=");
        stringBuilder0.append(this.backgroundAlpha);
        stringBuilder0.append(", contentSize=");
        stringBuilder0.append(s2);
        stringBuilder0.append(", padding=");
        stringBuilder0.append(s3);
        stringBuilder0.append(", bold=");
        stringBuilder0.append(this.bold);
        stringBuilder0.append(", italic=");
        stringBuilder0.append(this.italic);
        stringBuilder0.append(", underLine=");
        stringBuilder0.append(this.underLine);
        stringBuilder0.append(", align=");
        stringBuilder0.append(s4);
        stringBuilder0.append(", font=");
        stringBuilder0.append(this.font);
        stringBuilder0.append(", fontSize=");
        stringBuilder0.append(this.fontSize);
        stringBuilder0.append(", lineHeight=");
        stringBuilder0.append(this.lineHeight);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public static final void write$Self$kdphoto_release(TextData textData0, h h0, kotlinx.serialization.descriptors.r r0) {
        b[] arr_b = TextData.$childSerializers;
        h0.encodeStringElement(r0, 0, textData0.text);
        if(h0.shouldEncodeElementDefault(r0, 1)) {
            h0.encodeSerializableElement(r0, 1, arr_b[1], b0.box-impl(textData0.color));
        }
        else {
            long v = b0.Companion.getWhite-0d7_KjU();
            if(!b0.equals-impl0(textData0.color, v)) {
                h0.encodeSerializableElement(r0, 1, arr_b[1], b0.box-impl(textData0.color));
            }
        }
        if(h0.shouldEncodeElementDefault(r0, 2) || Float.compare(textData0.alpha, 100.0f) != 0) {
            h0.encodeFloatElement(r0, 2, textData0.alpha);
        }
        if(h0.shouldEncodeElementDefault(r0, 3) || !b0.equals-impl0(textData0.background, e0.Color(0xFF171717L))) {
            h0.encodeSerializableElement(r0, 3, arr_b[3], b0.box-impl(textData0.background));
        }
        if(h0.shouldEncodeElementDefault(r0, 4) || Float.compare(textData0.backgroundAlpha, 0.0f) != 0) {
            h0.encodeFloatElement(r0, 4, textData0.backgroundAlpha);
        }
        if(h0.shouldEncodeElementDefault(r0, 5) || !r.equals-impl0(textData0.contentSize, r.Companion.getZero-NH-jbRc())) {
            h0.encodeSerializableElement(r0, 5, arr_b[5], r.box-impl(textData0.contentSize));
        }
        if(h0.shouldEncodeElementDefault(r0, 6) || !r.equals-impl0(textData0.padding, O.s.Size(10.0f, 10.0f))) {
            h0.encodeSerializableElement(r0, 6, arr_b[6], r.box-impl(textData0.padding));
        }
        if(h0.shouldEncodeElementDefault(r0, 7) || textData0.bold) {
            h0.encodeBooleanElement(r0, 7, textData0.bold);
        }
        if(h0.shouldEncodeElementDefault(r0, 8) || textData0.italic) {
            h0.encodeBooleanElement(r0, 8, textData0.italic);
        }
        if(h0.shouldEncodeElementDefault(r0, 9) || textData0.underLine) {
            h0.encodeBooleanElement(r0, 9, textData0.underLine);
        }
        if(h0.shouldEncodeElementDefault(r0, 10)) {
            h0.encodeSerializableElement(r0, 10, arr_b[10], x.box-impl(textData0.align));
        }
        else {
            int v1 = x.Companion.getCenter-e0LSkKk();
            if(!x.equals-impl0(textData0.align, v1)) {
                h0.encodeSerializableElement(r0, 10, arr_b[10], x.box-impl(textData0.align));
            }
        }
        if(h0.shouldEncodeElementDefault(r0, 11) || textData0.font != null) {
            h0.encodeNullableSerializableElement(r0, 11, S.INSTANCE, textData0.font);
        }
        if(h0.shouldEncodeElementDefault(r0, 12) || Float.compare(textData0.fontSize, 10.0f) != 0) {
            h0.encodeFloatElement(r0, 12, textData0.fontSize);
        }
        if(h0.shouldEncodeElementDefault(r0, 13) || Float.compare(textData0.lineHeight, 15.0f) != 0) {
            h0.encodeFloatElement(r0, 13, textData0.lineHeight);
        }
    }
}

