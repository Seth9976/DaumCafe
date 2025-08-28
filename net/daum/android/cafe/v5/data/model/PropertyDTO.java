package net.daum.android.cafe.v5.data.model;

import B.e;
import J8.h;
import J8.j;
import J8.l;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.D0;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.PropertyModel;
import r6.c;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\bL\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 {2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002z{B\u00BF\u0001\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\b\u001A\u00020\u0006\u0012\u0006\u0010\t\u001A\u00020\u0006\u0012\u0006\u0010\n\u001A\u00020\u0004\u0012\u0006\u0010\u000B\u001A\u00020\u0004\u0012\u0006\u0010\f\u001A\u00020\u0006\u0012\u0006\u0010\r\u001A\u00020\u0004\u0012\u0006\u0010\u000E\u001A\u00020\u0006\u0012\u0006\u0010\u000F\u001A\u00020\u0006\u0012\u0006\u0010\u0010\u001A\u00020\u0004\u0012\u0006\u0010\u0011\u001A\u00020\u0006\u0012\u0006\u0010\u0012\u001A\u00020\u0004\u0012\u0006\u0010\u0013\u001A\u00020\u0006\u0012\u0006\u0010\u0014\u001A\u00020\u0006\u0012\u0006\u0010\u0015\u001A\u00020\u0004\u0012\u0006\u0010\u0016\u001A\u00020\u0004\u0012\u0006\u0010\u0017\u001A\u00020\u0004\u0012\u0006\u0010\u0018\u001A\u00020\u0006\u0012\u0006\u0010\u0019\u001A\u00020\u0004\u0012\u0006\u0010\u001A\u001A\u00020\u0004\u0012\u0006\u0010\u001B\u001A\u00020\u0004\u00A2\u0006\u0004\b\u001C\u0010\u001DB\u00E9\u0001\b\u0010\u0012\u0006\u0010\u001E\u001A\u00020\u0004\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001A\u00020\u0004\u0012\u0006\u0010\u000B\u001A\u00020\u0004\u0012\b\u0010\f\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\r\u001A\u00020\u0004\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0010\u001A\u00020\u0004\u0012\b\u0010\u0011\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0012\u001A\u00020\u0004\u0012\b\u0010\u0013\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0014\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0015\u001A\u00020\u0004\u0012\u0006\u0010\u0016\u001A\u00020\u0004\u0012\u0006\u0010\u0017\u001A\u00020\u0004\u0012\b\u0010\u0018\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0019\u001A\u00020\u0004\u0012\u0006\u0010\u001A\u001A\u00020\u0004\u0012\u0006\u0010\u001B\u001A\u00020\u0004\u0012\b\u0010\u001F\u001A\u0004\u0018\u00010 \u00A2\u0006\u0004\b\u001C\u0010!J\b\u0010S\u001A\u00020\u0002H\u0016J\t\u0010T\u001A\u00020\u0004H\u00C6\u0003J\t\u0010U\u001A\u00020\u0006H\u00C6\u0003J\t\u0010V\u001A\u00020\u0006H\u00C6\u0003J\t\u0010W\u001A\u00020\u0006H\u00C6\u0003J\t\u0010X\u001A\u00020\u0006H\u00C6\u0003J\t\u0010Y\u001A\u00020\u0004H\u00C6\u0003J\t\u0010Z\u001A\u00020\u0004H\u00C6\u0003J\t\u0010[\u001A\u00020\u0006H\u00C6\u0003J\t\u0010\\\u001A\u00020\u0004H\u00C6\u0003J\t\u0010]\u001A\u00020\u0006H\u00C6\u0003J\t\u0010^\u001A\u00020\u0006H\u00C6\u0003J\t\u0010_\u001A\u00020\u0004H\u00C6\u0003J\t\u0010`\u001A\u00020\u0006H\u00C6\u0003J\t\u0010a\u001A\u00020\u0004H\u00C6\u0003J\t\u0010b\u001A\u00020\u0006H\u00C6\u0003J\t\u0010c\u001A\u00020\u0006H\u00C6\u0003J\t\u0010d\u001A\u00020\u0004H\u00C6\u0003J\t\u0010e\u001A\u00020\u0004H\u00C6\u0003J\t\u0010f\u001A\u00020\u0004H\u00C6\u0003J\t\u0010g\u001A\u00020\u0006H\u00C6\u0003J\t\u0010h\u001A\u00020\u0004H\u00C6\u0003J\t\u0010i\u001A\u00020\u0004H\u00C6\u0003J\t\u0010j\u001A\u00020\u0004H\u00C6\u0003J\u00EF\u0001\u0010k\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u00062\b\b\u0002\u0010\b\u001A\u00020\u00062\b\b\u0002\u0010\t\u001A\u00020\u00062\b\b\u0002\u0010\n\u001A\u00020\u00042\b\b\u0002\u0010\u000B\u001A\u00020\u00042\b\b\u0002\u0010\f\u001A\u00020\u00062\b\b\u0002\u0010\r\u001A\u00020\u00042\b\b\u0002\u0010\u000E\u001A\u00020\u00062\b\b\u0002\u0010\u000F\u001A\u00020\u00062\b\b\u0002\u0010\u0010\u001A\u00020\u00042\b\b\u0002\u0010\u0011\u001A\u00020\u00062\b\b\u0002\u0010\u0012\u001A\u00020\u00042\b\b\u0002\u0010\u0013\u001A\u00020\u00062\b\b\u0002\u0010\u0014\u001A\u00020\u00062\b\b\u0002\u0010\u0015\u001A\u00020\u00042\b\b\u0002\u0010\u0016\u001A\u00020\u00042\b\b\u0002\u0010\u0017\u001A\u00020\u00042\b\b\u0002\u0010\u0018\u001A\u00020\u00062\b\b\u0002\u0010\u0019\u001A\u00020\u00042\b\b\u0002\u0010\u001A\u001A\u00020\u00042\b\b\u0002\u0010\u001B\u001A\u00020\u0004H\u00C6\u0001J\u0013\u0010l\u001A\u00020m2\b\u0010n\u001A\u0004\u0018\u00010oH\u00D6\u0003J\t\u0010p\u001A\u00020\u0004H\u00D6\u0001J\t\u0010q\u001A\u00020\u0006H\u00D6\u0001J%\u0010r\u001A\u00020s2\u0006\u0010t\u001A\u00020\u00002\u0006\u0010u\u001A\u00020v2\u0006\u0010w\u001A\u00020xH\u0001\u00A2\u0006\u0002\byR\u001C\u0010\u0003\u001A\u00020\u00048\u0006X\u0087\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\b\"\u0010#\u001A\u0004\b$\u0010%R\u001C\u0010\u0005\u001A\u00020\u00068\u0006X\u0087\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\b&\u0010#\u001A\u0004\b\'\u0010(R\u001C\u0010\u0007\u001A\u00020\u00068\u0006X\u0087\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\b)\u0010#\u001A\u0004\b*\u0010(R\u001C\u0010\b\u001A\u00020\u00068\u0006X\u0087\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\b+\u0010#\u001A\u0004\b,\u0010(R\u001C\u0010\t\u001A\u00020\u00068\u0006X\u0087\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\b-\u0010#\u001A\u0004\b.\u0010(R\u001C\u0010\n\u001A\u00020\u00048\u0006X\u0087\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\b/\u0010#\u001A\u0004\b0\u0010%R\u001C\u0010\u000B\u001A\u00020\u00048\u0006X\u0087\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\b1\u0010#\u001A\u0004\b2\u0010%R\u001C\u0010\f\u001A\u00020\u00068\u0006X\u0087\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\b3\u0010#\u001A\u0004\b4\u0010(R\u001C\u0010\r\u001A\u00020\u00048\u0006X\u0087\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\b5\u0010#\u001A\u0004\b6\u0010%R\u001C\u0010\u000E\u001A\u00020\u00068\u0006X\u0087\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\b7\u0010#\u001A\u0004\b8\u0010(R\u001C\u0010\u000F\u001A\u00020\u00068\u0006X\u0087\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\b9\u0010#\u001A\u0004\b:\u0010(R\u001C\u0010\u0010\u001A\u00020\u00048\u0006X\u0087\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\b;\u0010#\u001A\u0004\b<\u0010%R\u001C\u0010\u0011\u001A\u00020\u00068\u0006X\u0087\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\b=\u0010#\u001A\u0004\b>\u0010(R\u001C\u0010\u0012\u001A\u00020\u00048\u0006X\u0087\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\b?\u0010#\u001A\u0004\b@\u0010%R\u001C\u0010\u0013\u001A\u00020\u00068\u0006X\u0087\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\bA\u0010#\u001A\u0004\bB\u0010(R\u001C\u0010\u0014\u001A\u00020\u00068\u0006X\u0087\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\bC\u0010#\u001A\u0004\bD\u0010(R\u001C\u0010\u0015\u001A\u00020\u00048\u0006X\u0087\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\bE\u0010#\u001A\u0004\bF\u0010%R\u001C\u0010\u0016\u001A\u00020\u00048\u0006X\u0087\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\bG\u0010#\u001A\u0004\bH\u0010%R\u001C\u0010\u0017\u001A\u00020\u00048\u0006X\u0087\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\bI\u0010#\u001A\u0004\bJ\u0010%R\u001C\u0010\u0018\u001A\u00020\u00068\u0006X\u0087\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\bK\u0010#\u001A\u0004\bL\u0010(R\u001C\u0010\u0019\u001A\u00020\u00048\u0006X\u0087\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\bM\u0010#\u001A\u0004\bN\u0010%R\u001C\u0010\u001A\u001A\u00020\u00048\u0006X\u0087\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\bO\u0010#\u001A\u0004\bP\u0010%R\u001C\u0010\u001B\u001A\u00020\u00048\u0006X\u0087\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\bQ\u0010#\u001A\u0004\bR\u0010%\u00A8\u0006|"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/PropertyDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/PropertyModel;", "version", "", "filename", "", "contentType", "origin", "stateReason", "checkTs", "cDate", "cVersion", "cResult", "cTrackid", "cDesc", "mDate", "mVersion", "mResult", "mName", "mDesc", "iResult", "mmResult", "filesize", "md5", "cdate", "mdate", "edate", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;IIILjava/lang/String;III)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;IIILjava/lang/String;IIILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getVersion$annotations", "()V", "getVersion", "()I", "getFilename$annotations", "getFilename", "()Ljava/lang/String;", "getContentType$annotations", "getContentType", "getOrigin$annotations", "getOrigin", "getStateReason$annotations", "getStateReason", "getCheckTs$annotations", "getCheckTs", "getCDate$annotations", "getCDate", "getCVersion$annotations", "getCVersion", "getCResult$annotations", "getCResult", "getCTrackid$annotations", "getCTrackid", "getCDesc$annotations", "getCDesc", "getMDate$annotations", "getMDate", "getMVersion$annotations", "getMVersion", "getMResult$annotations", "getMResult", "getMName$annotations", "getMName", "getMDesc$annotations", "getMDesc", "getIResult$annotations", "getIResult", "getMmResult$annotations", "getMmResult", "getFilesize$annotations", "getFilesize", "getMd5$annotations", "getMd5", "getCdate$annotations", "getCdate", "getMdate$annotations", "getMdate", "getEdate$annotations", "getEdate", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class PropertyDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/PropertyDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/PropertyDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer propertyDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = propertyDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.PropertyDTO", propertyDTO$$serializer0, 23);
            pluginGeneratedSerialDescriptor0.addElement("version", false);
            pluginGeneratedSerialDescriptor0.addElement("filename", false);
            pluginGeneratedSerialDescriptor0.addElement("content-type", false);
            pluginGeneratedSerialDescriptor0.addElement("origin", false);
            pluginGeneratedSerialDescriptor0.addElement("state_reason", false);
            pluginGeneratedSerialDescriptor0.addElement("check_ts", false);
            pluginGeneratedSerialDescriptor0.addElement("c_date", false);
            pluginGeneratedSerialDescriptor0.addElement("c_version", false);
            pluginGeneratedSerialDescriptor0.addElement("c_result", false);
            pluginGeneratedSerialDescriptor0.addElement("c_trackid", false);
            pluginGeneratedSerialDescriptor0.addElement("c_desc", false);
            pluginGeneratedSerialDescriptor0.addElement("m_date", false);
            pluginGeneratedSerialDescriptor0.addElement("m_version", false);
            pluginGeneratedSerialDescriptor0.addElement("m_result", false);
            pluginGeneratedSerialDescriptor0.addElement("m_name", false);
            pluginGeneratedSerialDescriptor0.addElement("m_desc", false);
            pluginGeneratedSerialDescriptor0.addElement("i_result", false);
            pluginGeneratedSerialDescriptor0.addElement("mm_result", false);
            pluginGeneratedSerialDescriptor0.addElement("filesize", false);
            pluginGeneratedSerialDescriptor0.addElement("md5", false);
            pluginGeneratedSerialDescriptor0.addElement("cdate", false);
            pluginGeneratedSerialDescriptor0.addElement("mdate", false);
            pluginGeneratedSerialDescriptor0.addElement("edate", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{S.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, S.INSTANCE, S.INSTANCE, I0.INSTANCE, S.INSTANCE, I0.INSTANCE, I0.INSTANCE, S.INSTANCE, I0.INSTANCE, S.INSTANCE, I0.INSTANCE, I0.INSTANCE, S.INSTANCE, S.INSTANCE, S.INSTANCE, I0.INSTANCE, S.INSTANCE, S.INSTANCE, S.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final PropertyDTO deserialize(j j0) {
            int v38;
            int v24;
            int v23;
            int v22;
            String s21;
            String s20;
            int v21;
            int v20;
            int v19;
            String s19;
            int v18;
            String s18;
            String s17;
            String s16;
            int v17;
            String s15;
            int v16;
            String s14;
            String s13;
            int v15;
            String s12;
            String s11;
            int v14;
            int v13;
            int v12;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            int v = 0;
            if(f0.decodeSequentially()) {
                int v1 = f0.decodeIntElement(r0, 0);
                String s = f0.decodeStringElement(r0, 1);
                String s1 = f0.decodeStringElement(r0, 2);
                String s2 = f0.decodeStringElement(r0, 3);
                String s3 = f0.decodeStringElement(r0, 4);
                int v2 = f0.decodeIntElement(r0, 5);
                int v3 = f0.decodeIntElement(r0, 6);
                String s4 = f0.decodeStringElement(r0, 7);
                int v4 = f0.decodeIntElement(r0, 8);
                String s5 = f0.decodeStringElement(r0, 9);
                String s6 = f0.decodeStringElement(r0, 10);
                int v5 = f0.decodeIntElement(r0, 11);
                String s7 = f0.decodeStringElement(r0, 12);
                int v6 = f0.decodeIntElement(r0, 13);
                String s8 = f0.decodeStringElement(r0, 14);
                String s9 = f0.decodeStringElement(r0, 15);
                int v7 = f0.decodeIntElement(r0, 16);
                int v8 = f0.decodeIntElement(r0, 17);
                int v9 = f0.decodeIntElement(r0, 18);
                String s10 = f0.decodeStringElement(r0, 19);
                int v10 = f0.decodeIntElement(r0, 20);
                int v11 = f0.decodeIntElement(r0, 21);
                v12 = v10;
                v13 = f0.decodeIntElement(r0, 22);
                v14 = v2;
                s11 = s2;
                s12 = s3;
                v15 = v4;
                s13 = s1;
                s14 = s;
                v16 = v3;
                s15 = s7;
                v17 = v5;
                s16 = s6;
                s17 = s5;
                s18 = s4;
                v18 = v6;
                s19 = s10;
                v19 = v9;
                v20 = v8;
                v21 = v7;
                s20 = s9;
                s21 = s8;
                v22 = v1;
                v23 = v11;
                v24 = 0x7FFFFF;
            }
            else {
                String s22 = null;
                String s23 = null;
                String s24 = null;
                String s25 = null;
                String s26 = null;
                String s27 = null;
                String s28 = null;
                String s29 = null;
                String s30 = null;
                String s31 = null;
                String s32 = null;
                int v25 = 0;
                int v26 = 0;
                int v27 = 0;
                int v28 = 0;
                int v29 = 0;
                int v30 = 0;
                int v31 = 0;
                int v32 = 0;
                int v33 = 0;
                int v34 = 0;
                int v35 = 0;
                int v36 = 0;
                boolean z = true;
                while(z) {
                    int v37 = f0.decodeElementIndex(r0);
                    switch(v37) {
                        case -1: {
                            z = false;
                            continue;
                        }
                        case 0: {
                            v |= 1;
                            v25 = f0.decodeIntElement(r0, 0);
                            continue;
                        }
                        case 1: {
                            s28 = f0.decodeStringElement(r0, 1);
                            v |= 2;
                            continue;
                        }
                        case 2: {
                            s27 = f0.decodeStringElement(r0, 2);
                            v |= 4;
                            continue;
                        }
                        case 3: {
                            s25 = f0.decodeStringElement(r0, 3);
                            v |= 8;
                            continue;
                        }
                        case 4: {
                            s26 = f0.decodeStringElement(r0, 4);
                            v |= 16;
                            continue;
                        }
                        case 5: {
                            v32 = f0.decodeIntElement(r0, 5);
                            v |= 0x20;
                            continue;
                        }
                        case 6: {
                            v34 = f0.decodeIntElement(r0, 6);
                            v |= 0x40;
                            continue;
                        }
                        case 7: {
                            s32 = f0.decodeStringElement(r0, 7);
                            v |= 0x80;
                            continue;
                        }
                        case 8: {
                            v33 = f0.decodeIntElement(r0, 8);
                            v |= 0x100;
                            continue;
                        }
                        case 9: {
                            s31 = f0.decodeStringElement(r0, 9);
                            v |= 0x200;
                            continue;
                        }
                        case 10: {
                            s30 = f0.decodeStringElement(r0, 10);
                            v |= 0x400;
                            continue;
                        }
                        case 11: {
                            v35 = f0.decodeIntElement(r0, 11);
                            v |= 0x800;
                            continue;
                        }
                        case 12: {
                            s29 = f0.decodeStringElement(r0, 12);
                            v |= 0x1000;
                            continue;
                        }
                        case 13: {
                            v36 = f0.decodeIntElement(r0, 13);
                            v |= 0x2000;
                            continue;
                        }
                        case 14: {
                            s22 = f0.decodeStringElement(r0, 14);
                            v |= 0x4000;
                            continue;
                        }
                        case 15: {
                            s23 = f0.decodeStringElement(r0, 15);
                            v |= 0x8000;
                            continue;
                        }
                        case 16: {
                            v26 = f0.decodeIntElement(r0, 16);
                            v |= 0x10000;
                            continue;
                        }
                        case 17: {
                            v27 = f0.decodeIntElement(r0, 17);
                            v |= 0x20000;
                            continue;
                        }
                        case 18: {
                            v28 = f0.decodeIntElement(r0, 18);
                            v |= 0x40000;
                            continue;
                        }
                        case 19: {
                            s24 = f0.decodeStringElement(r0, 19);
                            v |= 0x80000;
                            continue;
                        }
                        case 20: {
                            v29 = f0.decodeIntElement(r0, 20);
                            v |= 0x100000;
                            continue;
                        }
                        case 21: {
                            v30 = f0.decodeIntElement(r0, 21);
                            v38 = 0x200000;
                            break;
                        }
                        case 22: {
                            v31 = f0.decodeIntElement(r0, 22);
                            v38 = 0x400000;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v37);
                        }
                    }
                    v |= v38;
                }
                v22 = v25;
                v24 = v;
                s21 = s22;
                s20 = s23;
                v21 = v26;
                v20 = v27;
                v19 = v28;
                s19 = s24;
                v12 = v29;
                v23 = v30;
                v13 = v31;
                v14 = v32;
                s11 = s25;
                s12 = s26;
                v15 = v33;
                s13 = s27;
                s14 = s28;
                v16 = v34;
                s15 = s29;
                v17 = v35;
                s16 = s30;
                s17 = s31;
                s18 = s32;
                v18 = v36;
            }
            f0.endStructure(r0);
            return new PropertyDTO(v24, v22, s14, s13, s11, s12, v14, v16, s18, v15, s17, s16, v17, s15, v18, s21, s20, v21, v20, v19, s19, v12, v23, v13, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((PropertyDTO)object0));
        }

        public final void serialize(l l0, PropertyDTO propertyDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(propertyDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            PropertyDTO.write$Self$app_prodRelease(propertyDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/PropertyDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/PropertyDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final b serializer() {
            return .serializer.INSTANCE;
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    @c("c_date")
    private final int cDate;
    @c("c_desc")
    private final String cDesc;
    @c("c_result")
    private final int cResult;
    @c("c_trackid")
    private final String cTrackid;
    @c("c_version")
    private final String cVersion;
    private final int cdate;
    @c("check_ts-type")
    private final int checkTs;
    @c("content-type")
    private final String contentType;
    private final int edate;
    private final String filename;
    private final int filesize;
    @c("i_result")
    private final int iResult;
    @c("m_date")
    private final int mDate;
    @c("m_desc")
    private final String mDesc;
    @c("m_name")
    private final String mName;
    @c("m_result")
    private final int mResult;
    @c("m_version")
    private final String mVersion;
    private final String md5;
    private final int mdate;
    @c("mm_result")
    private final int mmResult;
    private final String origin;
    @c("state_reason-type")
    private final String stateReason;
    private final int version;

    static {
        PropertyDTO.Companion = new Companion(null);
    }

    public PropertyDTO(int v, int v1, String s, String s1, String s2, String s3, int v2, int v3, String s4, int v4, String s5, String s6, int v5, String s7, int v6, String s8, String s9, int v7, int v8, int v9, String s10, int v10, int v11, int v12, D0 d00) {
        if(0x7FFFFF != (v & 0x7FFFFF)) {
            t0.throwMissingFieldException(v, 0x7FFFFF, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.version = v1;
        this.filename = s;
        this.contentType = s1;
        this.origin = s2;
        this.stateReason = s3;
        this.checkTs = v2;
        this.cDate = v3;
        this.cVersion = s4;
        this.cResult = v4;
        this.cTrackid = s5;
        this.cDesc = s6;
        this.mDate = v5;
        this.mVersion = s7;
        this.mResult = v6;
        this.mName = s8;
        this.mDesc = s9;
        this.iResult = v7;
        this.mmResult = v8;
        this.filesize = v9;
        this.md5 = s10;
        this.cdate = v10;
        this.mdate = v11;
        this.edate = v12;
    }

    public PropertyDTO(int v, String s, String s1, String s2, String s3, int v1, int v2, String s4, int v3, String s5, String s6, int v4, String s7, int v5, String s8, String s9, int v6, int v7, int v8, String s10, int v9, int v10, int v11) {
        A.checkNotNullParameter(s, "filename");
        A.checkNotNullParameter(s1, "contentType");
        A.checkNotNullParameter(s2, "origin");
        A.checkNotNullParameter(s3, "stateReason");
        A.checkNotNullParameter(s4, "cVersion");
        A.checkNotNullParameter(s5, "cTrackid");
        A.checkNotNullParameter(s6, "cDesc");
        A.checkNotNullParameter(s7, "mVersion");
        A.checkNotNullParameter(s8, "mName");
        A.checkNotNullParameter(s9, "mDesc");
        A.checkNotNullParameter(s10, "md5");
        super();
        this.version = v;
        this.filename = s;
        this.contentType = s1;
        this.origin = s2;
        this.stateReason = s3;
        this.checkTs = v1;
        this.cDate = v2;
        this.cVersion = s4;
        this.cResult = v3;
        this.cTrackid = s5;
        this.cDesc = s6;
        this.mDate = v4;
        this.mVersion = s7;
        this.mResult = v5;
        this.mName = s8;
        this.mDesc = s9;
        this.iResult = v6;
        this.mmResult = v7;
        this.filesize = v8;
        this.md5 = s10;
        this.cdate = v9;
        this.mdate = v10;
        this.edate = v11;
    }

    public final int component1() {
        return this.version;
    }

    public final String component10() {
        return this.cTrackid;
    }

    public final String component11() {
        return this.cDesc;
    }

    public final int component12() {
        return this.mDate;
    }

    public final String component13() {
        return this.mVersion;
    }

    public final int component14() {
        return this.mResult;
    }

    public final String component15() {
        return this.mName;
    }

    public final String component16() {
        return this.mDesc;
    }

    public final int component17() {
        return this.iResult;
    }

    public final int component18() {
        return this.mmResult;
    }

    public final int component19() {
        return this.filesize;
    }

    public final String component2() {
        return this.filename;
    }

    public final String component20() {
        return this.md5;
    }

    public final int component21() {
        return this.cdate;
    }

    public final int component22() {
        return this.mdate;
    }

    public final int component23() {
        return this.edate;
    }

    public final String component3() {
        return this.contentType;
    }

    public final String component4() {
        return this.origin;
    }

    public final String component5() {
        return this.stateReason;
    }

    public final int component6() {
        return this.checkTs;
    }

    public final int component7() {
        return this.cDate;
    }

    public final String component8() {
        return this.cVersion;
    }

    public final int component9() {
        return this.cResult;
    }

    public final PropertyDTO copy(int v, String s, String s1, String s2, String s3, int v1, int v2, String s4, int v3, String s5, String s6, int v4, String s7, int v5, String s8, String s9, int v6, int v7, int v8, String s10, int v9, int v10, int v11) {
        A.checkNotNullParameter(s, "filename");
        A.checkNotNullParameter(s1, "contentType");
        A.checkNotNullParameter(s2, "origin");
        A.checkNotNullParameter(s3, "stateReason");
        A.checkNotNullParameter(s4, "cVersion");
        A.checkNotNullParameter(s5, "cTrackid");
        A.checkNotNullParameter(s6, "cDesc");
        A.checkNotNullParameter(s7, "mVersion");
        A.checkNotNullParameter(s8, "mName");
        A.checkNotNullParameter(s9, "mDesc");
        A.checkNotNullParameter(s10, "md5");
        return new PropertyDTO(v, s, s1, s2, s3, v1, v2, s4, v3, s5, s6, v4, s7, v5, s8, s9, v6, v7, v8, s10, v9, v10, v11);
    }

    public static PropertyDTO copy$default(PropertyDTO propertyDTO0, int v, String s, String s1, String s2, String s3, int v1, int v2, String s4, int v3, String s5, String s6, int v4, String s7, int v5, String s8, String s9, int v6, int v7, int v8, String s10, int v9, int v10, int v11, int v12, Object object0) {
        int v13 = (v12 & 1) == 0 ? v : propertyDTO0.version;
        String s11 = (v12 & 2) == 0 ? s : propertyDTO0.filename;
        String s12 = (v12 & 4) == 0 ? s1 : propertyDTO0.contentType;
        String s13 = (v12 & 8) == 0 ? s2 : propertyDTO0.origin;
        String s14 = (v12 & 16) == 0 ? s3 : propertyDTO0.stateReason;
        int v14 = (v12 & 0x20) == 0 ? v1 : propertyDTO0.checkTs;
        int v15 = (v12 & 0x40) == 0 ? v2 : propertyDTO0.cDate;
        String s15 = (v12 & 0x80) == 0 ? s4 : propertyDTO0.cVersion;
        int v16 = (v12 & 0x100) == 0 ? v3 : propertyDTO0.cResult;
        String s16 = (v12 & 0x200) == 0 ? s5 : propertyDTO0.cTrackid;
        String s17 = (v12 & 0x400) == 0 ? s6 : propertyDTO0.cDesc;
        int v17 = (v12 & 0x800) == 0 ? v4 : propertyDTO0.mDate;
        String s18 = (v12 & 0x1000) == 0 ? s7 : propertyDTO0.mVersion;
        int v18 = (v12 & 0x2000) == 0 ? v5 : propertyDTO0.mResult;
        String s19 = (v12 & 0x4000) == 0 ? s8 : propertyDTO0.mName;
        String s20 = (v12 & 0x8000) == 0 ? s9 : propertyDTO0.mDesc;
        int v19 = (v12 & 0x10000) == 0 ? v6 : propertyDTO0.iResult;
        int v20 = (v12 & 0x20000) == 0 ? v7 : propertyDTO0.mmResult;
        int v21 = (v12 & 0x40000) == 0 ? v8 : propertyDTO0.filesize;
        String s21 = (v12 & 0x80000) == 0 ? s10 : propertyDTO0.md5;
        int v22 = (v12 & 0x100000) == 0 ? v9 : propertyDTO0.cdate;
        int v23 = (v12 & 0x200000) == 0 ? v10 : propertyDTO0.mdate;
        return (v12 & 0x400000) == 0 ? propertyDTO0.copy(v13, s11, s12, s13, s14, v14, v15, s15, v16, s16, s17, v17, s18, v18, s19, s20, v19, v20, v21, s21, v22, v23, v11) : propertyDTO0.copy(v13, s11, s12, s13, s14, v14, v15, s15, v16, s16, s17, v17, s18, v18, s19, s20, v19, v20, v21, s21, v22, v23, propertyDTO0.edate);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof PropertyDTO)) {
            return false;
        }
        PropertyDTO propertyDTO0 = (PropertyDTO)object0;
        if(this.version != propertyDTO0.version) {
            return false;
        }
        if(!A.areEqual(this.filename, propertyDTO0.filename)) {
            return false;
        }
        if(!A.areEqual(this.contentType, propertyDTO0.contentType)) {
            return false;
        }
        if(!A.areEqual(this.origin, propertyDTO0.origin)) {
            return false;
        }
        if(!A.areEqual(this.stateReason, propertyDTO0.stateReason)) {
            return false;
        }
        if(this.checkTs != propertyDTO0.checkTs) {
            return false;
        }
        if(this.cDate != propertyDTO0.cDate) {
            return false;
        }
        if(!A.areEqual(this.cVersion, propertyDTO0.cVersion)) {
            return false;
        }
        if(this.cResult != propertyDTO0.cResult) {
            return false;
        }
        if(!A.areEqual(this.cTrackid, propertyDTO0.cTrackid)) {
            return false;
        }
        if(!A.areEqual(this.cDesc, propertyDTO0.cDesc)) {
            return false;
        }
        if(this.mDate != propertyDTO0.mDate) {
            return false;
        }
        if(!A.areEqual(this.mVersion, propertyDTO0.mVersion)) {
            return false;
        }
        if(this.mResult != propertyDTO0.mResult) {
            return false;
        }
        if(!A.areEqual(this.mName, propertyDTO0.mName)) {
            return false;
        }
        if(!A.areEqual(this.mDesc, propertyDTO0.mDesc)) {
            return false;
        }
        if(this.iResult != propertyDTO0.iResult) {
            return false;
        }
        if(this.mmResult != propertyDTO0.mmResult) {
            return false;
        }
        if(this.filesize != propertyDTO0.filesize) {
            return false;
        }
        if(!A.areEqual(this.md5, propertyDTO0.md5)) {
            return false;
        }
        if(this.cdate != propertyDTO0.cdate) {
            return false;
        }
        return this.mdate == propertyDTO0.mdate ? this.edate == propertyDTO0.edate : false;
    }

    public final int getCDate() {
        return this.cDate;
    }

    public static void getCDate$annotations() {
    }

    public final String getCDesc() {
        return this.cDesc;
    }

    public static void getCDesc$annotations() {
    }

    public final int getCResult() {
        return this.cResult;
    }

    public static void getCResult$annotations() {
    }

    public final String getCTrackid() {
        return this.cTrackid;
    }

    public static void getCTrackid$annotations() {
    }

    public final String getCVersion() {
        return this.cVersion;
    }

    public static void getCVersion$annotations() {
    }

    public final int getCdate() {
        return this.cdate;
    }

    public static void getCdate$annotations() {
    }

    public final int getCheckTs() {
        return this.checkTs;
    }

    public static void getCheckTs$annotations() {
    }

    public final String getContentType() {
        return this.contentType;
    }

    public static void getContentType$annotations() {
    }

    public final int getEdate() {
        return this.edate;
    }

    public static void getEdate$annotations() {
    }

    public final String getFilename() {
        return this.filename;
    }

    public static void getFilename$annotations() {
    }

    public final int getFilesize() {
        return this.filesize;
    }

    public static void getFilesize$annotations() {
    }

    public final int getIResult() {
        return this.iResult;
    }

    public static void getIResult$annotations() {
    }

    public final int getMDate() {
        return this.mDate;
    }

    public static void getMDate$annotations() {
    }

    public final String getMDesc() {
        return this.mDesc;
    }

    public static void getMDesc$annotations() {
    }

    public final String getMName() {
        return this.mName;
    }

    public static void getMName$annotations() {
    }

    public final int getMResult() {
        return this.mResult;
    }

    public static void getMResult$annotations() {
    }

    public final String getMVersion() {
        return this.mVersion;
    }

    public static void getMVersion$annotations() {
    }

    public final String getMd5() {
        return this.md5;
    }

    public static void getMd5$annotations() {
    }

    public final int getMdate() {
        return this.mdate;
    }

    public static void getMdate$annotations() {
    }

    public final int getMmResult() {
        return this.mmResult;
    }

    public static void getMmResult$annotations() {
    }

    public final String getOrigin() {
        return this.origin;
    }

    public static void getOrigin$annotations() {
    }

    public final String getStateReason() {
        return this.stateReason;
    }

    public static void getStateReason$annotations() {
    }

    public final int getVersion() {
        return this.version;
    }

    public static void getVersion$annotations() {
    }

    @Override
    public int hashCode() {
        return this.edate + j0.c(this.mdate, j0.c(this.cdate, j0.e(j0.c(this.filesize, j0.c(this.mmResult, j0.c(this.iResult, j0.e(j0.e(j0.c(this.mResult, j0.e(j0.c(this.mDate, j0.e(j0.e(j0.c(this.cResult, j0.e(j0.c(this.cDate, j0.c(this.checkTs, j0.e(j0.e(j0.e(j0.e(this.version * 0x1F, 0x1F, this.filename), 0x1F, this.contentType), 0x1F, this.origin), 0x1F, this.stateReason), 0x1F), 0x1F), 0x1F, this.cVersion), 0x1F), 0x1F, this.cTrackid), 0x1F, this.cDesc), 0x1F), 0x1F, this.mVersion), 0x1F), 0x1F, this.mName), 0x1F, this.mDesc), 0x1F), 0x1F), 0x1F), 0x1F, this.md5), 0x1F), 0x1F);
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public PropertyModel toModel() {
        return new PropertyModel(this.version, this.filename, this.contentType, this.origin, this.cResult, this.filesize, this.edate);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = e.w("PropertyDTO(version=", this.version, ", filename=", this.filename, ", contentType=");
        z.z(stringBuilder0, this.contentType, ", origin=", this.origin, ", stateReason=");
        androidx.compose.ui.contentcapture.a.A(this.checkTs, this.stateReason, ", checkTs=", ", cDate=", stringBuilder0);
        j0.y(this.cDate, ", cVersion=", this.cVersion, ", cResult=", stringBuilder0);
        j0.y(this.cResult, ", cTrackid=", this.cTrackid, ", cDesc=", stringBuilder0);
        androidx.compose.ui.contentcapture.a.A(this.mDate, this.cDesc, ", mDate=", ", mVersion=", stringBuilder0);
        androidx.compose.ui.contentcapture.a.A(this.mResult, this.mVersion, ", mResult=", ", mName=", stringBuilder0);
        z.z(stringBuilder0, this.mName, ", mDesc=", this.mDesc, ", iResult=");
        e.D(stringBuilder0, this.iResult, ", mmResult=", this.mmResult, ", filesize=");
        j0.y(this.filesize, ", md5=", this.md5, ", cdate=", stringBuilder0);
        e.D(stringBuilder0, this.cdate, ", mdate=", this.mdate, ", edate=");
        return e.l(this.edate, ")", stringBuilder0);
    }

    public static final void write$Self$app_prodRelease(PropertyDTO propertyDTO0, h h0, r r0) {
        h0.encodeIntElement(r0, 0, propertyDTO0.version);
        h0.encodeStringElement(r0, 1, propertyDTO0.filename);
        h0.encodeStringElement(r0, 2, propertyDTO0.contentType);
        h0.encodeStringElement(r0, 3, propertyDTO0.origin);
        h0.encodeStringElement(r0, 4, propertyDTO0.stateReason);
        h0.encodeIntElement(r0, 5, propertyDTO0.checkTs);
        h0.encodeIntElement(r0, 6, propertyDTO0.cDate);
        h0.encodeStringElement(r0, 7, propertyDTO0.cVersion);
        h0.encodeIntElement(r0, 8, propertyDTO0.cResult);
        h0.encodeStringElement(r0, 9, propertyDTO0.cTrackid);
        h0.encodeStringElement(r0, 10, propertyDTO0.cDesc);
        h0.encodeIntElement(r0, 11, propertyDTO0.mDate);
        h0.encodeStringElement(r0, 12, propertyDTO0.mVersion);
        h0.encodeIntElement(r0, 13, propertyDTO0.mResult);
        h0.encodeStringElement(r0, 14, propertyDTO0.mName);
        h0.encodeStringElement(r0, 15, propertyDTO0.mDesc);
        h0.encodeIntElement(r0, 16, propertyDTO0.iResult);
        h0.encodeIntElement(r0, 17, propertyDTO0.mmResult);
        h0.encodeIntElement(r0, 18, propertyDTO0.filesize);
        h0.encodeStringElement(r0, 19, propertyDTO0.md5);
        h0.encodeIntElement(r0, 20, propertyDTO0.cdate);
        h0.encodeIntElement(r0, 21, propertyDTO0.mdate);
        h0.encodeIntElement(r0, 22, propertyDTO0.edate);
    }
}

