package net.daum.android.cafe.v5.data.model.home;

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
import net.daum.android.cafe.v5.domain.model.home.HomeAllCafePopularArticleModel;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 K2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002JKB\u007F\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\b\u001A\u00020\u0006\u0012\u0006\u0010\t\u001A\u00020\u0006\u0012\u0006\u0010\n\u001A\u00020\u0006\u0012\u0006\u0010\u000B\u001A\u00020\u0006\u0012\u0006\u0010\f\u001A\u00020\u0006\u0012\u0006\u0010\r\u001A\u00020\u0006\u0012\u0006\u0010\u000E\u001A\u00020\u0006\u0012\u0006\u0010\u000F\u001A\u00020\u0006\u0012\u0006\u0010\u0010\u001A\u00020\u0004\u0012\u0006\u0010\u0011\u001A\u00020\u0006\u0012\u0006\u0010\u0012\u001A\u00020\u0006\u0012\u0006\u0010\u0013\u001A\u00020\u0004\u00A2\u0006\u0004\b\u0014\u0010\u0015B\u00AB\u0001\b\u0010\u0012\u0006\u0010\u0016\u001A\u00020\u0004\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0010\u001A\u00020\u0004\u0012\b\u0010\u0011\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0012\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0013\u001A\u00020\u0004\u0012\b\u0010\u0017\u001A\u0004\u0018\u00010\u0018\u00A2\u0006\u0004\b\u0014\u0010\u0019J\b\u0010+\u001A\u00020\u0002H\u0016J\t\u0010,\u001A\u00020\u0004H\u00C6\u0003J\t\u0010-\u001A\u00020\u0006H\u00C6\u0003J\t\u0010.\u001A\u00020\u0006H\u00C6\u0003J\t\u0010/\u001A\u00020\u0006H\u00C6\u0003J\t\u00100\u001A\u00020\u0006H\u00C6\u0003J\t\u00101\u001A\u00020\u0006H\u00C6\u0003J\t\u00102\u001A\u00020\u0006H\u00C6\u0003J\t\u00103\u001A\u00020\u0006H\u00C6\u0003J\t\u00104\u001A\u00020\u0006H\u00C6\u0003J\t\u00105\u001A\u00020\u0006H\u00C6\u0003J\t\u00106\u001A\u00020\u0006H\u00C6\u0003J\t\u00107\u001A\u00020\u0004H\u00C6\u0003J\t\u00108\u001A\u00020\u0006H\u00C6\u0003J\t\u00109\u001A\u00020\u0006H\u00C6\u0003J\t\u0010:\u001A\u00020\u0004H\u00C6\u0003J\u009F\u0001\u0010;\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u00062\b\b\u0002\u0010\b\u001A\u00020\u00062\b\b\u0002\u0010\t\u001A\u00020\u00062\b\b\u0002\u0010\n\u001A\u00020\u00062\b\b\u0002\u0010\u000B\u001A\u00020\u00062\b\b\u0002\u0010\f\u001A\u00020\u00062\b\b\u0002\u0010\r\u001A\u00020\u00062\b\b\u0002\u0010\u000E\u001A\u00020\u00062\b\b\u0002\u0010\u000F\u001A\u00020\u00062\b\b\u0002\u0010\u0010\u001A\u00020\u00042\b\b\u0002\u0010\u0011\u001A\u00020\u00062\b\b\u0002\u0010\u0012\u001A\u00020\u00062\b\b\u0002\u0010\u0013\u001A\u00020\u0004H\u00C6\u0001J\u0013\u0010<\u001A\u00020=2\b\u0010>\u001A\u0004\u0018\u00010?H\u00D6\u0003J\t\u0010@\u001A\u00020\u0004H\u00D6\u0001J\t\u0010A\u001A\u00020\u0006H\u00D6\u0001J%\u0010B\u001A\u00020C2\u0006\u0010D\u001A\u00020\u00002\u0006\u0010E\u001A\u00020F2\u0006\u0010G\u001A\u00020HH\u0001\u00A2\u0006\u0002\bIR\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u001BR\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001DR\u0011\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u001DR\u0011\u0010\b\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010\u001DR\u0011\u0010\t\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010\u001DR\u0011\u0010\n\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\u001DR\u0011\u0010\u000B\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010\u001DR\u0011\u0010\f\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010\u001DR\u0011\u0010\r\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010\u001DR\u0011\u0010\u000E\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010\u001DR\u0011\u0010\u000F\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\u001DR\u0011\u0010\u0010\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\'\u0010\u001BR\u0011\u0010\u0011\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010\u001DR\u0011\u0010\u0012\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b)\u0010\u001DR\u0011\u0010\u0013\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010\u001B\u00A8\u0006L"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeAllCafePopularArticleDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeAllCafePopularArticleModel;", "cmtcnt", "", "content", "", "dataid", "fldid", "grpcode", "grpid", "grpname", "imgurl", "link", "nickname", "regdt", "rnum", "thumbyn", "title", "viewcnt", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCmtcnt", "()I", "getContent", "()Ljava/lang/String;", "getDataid", "getFldid", "getGrpcode", "getGrpid", "getGrpname", "getImgurl", "getLink", "getNickname", "getRegdt", "getRnum", "getThumbyn", "getTitle", "getViewcnt", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class HomeAllCafePopularArticleDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeAllCafePopularArticleDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeAllCafePopularArticleDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer homeAllCafePopularArticleDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = homeAllCafePopularArticleDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeAllCafePopularArticleDTO", homeAllCafePopularArticleDTO$$serializer0, 15);
            pluginGeneratedSerialDescriptor0.addElement("cmtcnt", false);
            pluginGeneratedSerialDescriptor0.addElement("content", false);
            pluginGeneratedSerialDescriptor0.addElement("dataid", false);
            pluginGeneratedSerialDescriptor0.addElement("fldid", false);
            pluginGeneratedSerialDescriptor0.addElement("grpcode", false);
            pluginGeneratedSerialDescriptor0.addElement("grpid", false);
            pluginGeneratedSerialDescriptor0.addElement("grpname", false);
            pluginGeneratedSerialDescriptor0.addElement("imgurl", false);
            pluginGeneratedSerialDescriptor0.addElement("link", false);
            pluginGeneratedSerialDescriptor0.addElement("nickname", false);
            pluginGeneratedSerialDescriptor0.addElement("regdt", false);
            pluginGeneratedSerialDescriptor0.addElement("rnum", false);
            pluginGeneratedSerialDescriptor0.addElement("thumbyn", false);
            pluginGeneratedSerialDescriptor0.addElement("title", false);
            pluginGeneratedSerialDescriptor0.addElement("viewcnt", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{S.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, S.INSTANCE, I0.INSTANCE, I0.INSTANCE, S.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final HomeAllCafePopularArticleDTO deserialize(j j0) {
            int v5;
            String s23;
            String s22;
            String s21;
            String s20;
            String s19;
            String s18;
            String s17;
            String s16;
            String s15;
            String s14;
            int v4;
            String s13;
            int v3;
            String s12;
            int v2;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            if(f0.decodeSequentially()) {
                int v = f0.decodeIntElement(r0, 0);
                String s = f0.decodeStringElement(r0, 1);
                String s1 = f0.decodeStringElement(r0, 2);
                String s2 = f0.decodeStringElement(r0, 3);
                String s3 = f0.decodeStringElement(r0, 4);
                String s4 = f0.decodeStringElement(r0, 5);
                String s5 = f0.decodeStringElement(r0, 6);
                String s6 = f0.decodeStringElement(r0, 7);
                String s7 = f0.decodeStringElement(r0, 8);
                String s8 = f0.decodeStringElement(r0, 9);
                String s9 = f0.decodeStringElement(r0, 10);
                int v1 = f0.decodeIntElement(r0, 11);
                String s10 = f0.decodeStringElement(r0, 12);
                String s11 = f0.decodeStringElement(r0, 13);
                v2 = v;
                s12 = s;
                v3 = f0.decodeIntElement(r0, 14);
                s13 = s10;
                v4 = v1;
                s14 = s9;
                s15 = s8;
                s16 = s6;
                s17 = s5;
                s18 = s4;
                s19 = s2;
                s20 = s7;
                s21 = s3;
                s22 = s11;
                s23 = s1;
                v5 = 0x7FFF;
            }
            else {
                int v6 = 0;
                int v7 = 0;
                int v8 = 0;
                String s24 = null;
                String s25 = null;
                String s26 = null;
                String s27 = null;
                String s28 = null;
                String s29 = null;
                String s30 = null;
                String s31 = null;
                String s32 = null;
                String s33 = null;
                String s34 = null;
                String s35 = null;
                int v9 = 0;
                boolean z = true;
                while(z) {
                    int v10 = f0.decodeElementIndex(r0);
                    switch(v10) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            v9 = f0.decodeIntElement(r0, 0);
                            v6 |= 1;
                            break;
                        }
                        case 1: {
                            s24 = f0.decodeStringElement(r0, 1);
                            v6 |= 2;
                            break;
                        }
                        case 2: {
                            s25 = f0.decodeStringElement(r0, 2);
                            v6 |= 4;
                            break;
                        }
                        case 3: {
                            s32 = f0.decodeStringElement(r0, 3);
                            v6 |= 8;
                            break;
                        }
                        case 4: {
                            s34 = f0.decodeStringElement(r0, 4);
                            v6 |= 16;
                            break;
                        }
                        case 5: {
                            s31 = f0.decodeStringElement(r0, 5);
                            v6 |= 0x20;
                            break;
                        }
                        case 6: {
                            s30 = f0.decodeStringElement(r0, 6);
                            v6 |= 0x40;
                            break;
                        }
                        case 7: {
                            s29 = f0.decodeStringElement(r0, 7);
                            v6 |= 0x80;
                            break;
                        }
                        case 8: {
                            s33 = f0.decodeStringElement(r0, 8);
                            v6 |= 0x100;
                            break;
                        }
                        case 9: {
                            s28 = f0.decodeStringElement(r0, 9);
                            v6 |= 0x200;
                            break;
                        }
                        case 10: {
                            s27 = f0.decodeStringElement(r0, 10);
                            v6 |= 0x400;
                            break;
                        }
                        case 11: {
                            v8 = f0.decodeIntElement(r0, 11);
                            v6 |= 0x800;
                            break;
                        }
                        case 12: {
                            s26 = f0.decodeStringElement(r0, 12);
                            v6 |= 0x1000;
                            break;
                        }
                        case 13: {
                            s35 = f0.decodeStringElement(r0, 13);
                            v6 |= 0x2000;
                            break;
                        }
                        case 14: {
                            v7 = f0.decodeIntElement(r0, 14);
                            v6 |= 0x4000;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v10);
                        }
                    }
                }
                v5 = v6;
                v2 = v9;
                s12 = s24;
                s23 = s25;
                v3 = v7;
                s13 = s26;
                v4 = v8;
                s14 = s27;
                s15 = s28;
                s16 = s29;
                s17 = s30;
                s18 = s31;
                s19 = s32;
                s20 = s33;
                s21 = s34;
                s22 = s35;
            }
            f0.endStructure(r0);
            return new HomeAllCafePopularArticleDTO(v5, v2, s12, s23, s19, s21, s18, s17, s16, s20, s15, s14, v4, s13, s22, v3, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((HomeAllCafePopularArticleDTO)object0));
        }

        public final void serialize(l l0, HomeAllCafePopularArticleDTO homeAllCafePopularArticleDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(homeAllCafePopularArticleDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            HomeAllCafePopularArticleDTO.write$Self$app_prodRelease(homeAllCafePopularArticleDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeAllCafePopularArticleDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeAllCafePopularArticleDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final int cmtcnt;
    private final String content;
    private final String dataid;
    private final String fldid;
    private final String grpcode;
    private final String grpid;
    private final String grpname;
    private final String imgurl;
    private final String link;
    private final String nickname;
    private final String regdt;
    private final int rnum;
    private final String thumbyn;
    private final String title;
    private final int viewcnt;

    static {
        HomeAllCafePopularArticleDTO.Companion = new Companion(null);
    }

    public HomeAllCafePopularArticleDTO(int v, int v1, String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, int v2, String s10, String s11, int v3, D0 d00) {
        if(0x7FFF != (v & 0x7FFF)) {
            t0.throwMissingFieldException(v, 0x7FFF, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.cmtcnt = v1;
        this.content = s;
        this.dataid = s1;
        this.fldid = s2;
        this.grpcode = s3;
        this.grpid = s4;
        this.grpname = s5;
        this.imgurl = s6;
        this.link = s7;
        this.nickname = s8;
        this.regdt = s9;
        this.rnum = v2;
        this.thumbyn = s10;
        this.title = s11;
        this.viewcnt = v3;
    }

    public HomeAllCafePopularArticleDTO(int v, String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, int v1, String s10, String s11, int v2) {
        A.checkNotNullParameter(s, "content");
        A.checkNotNullParameter(s1, "dataid");
        A.checkNotNullParameter(s2, "fldid");
        A.checkNotNullParameter(s3, "grpcode");
        A.checkNotNullParameter(s4, "grpid");
        A.checkNotNullParameter(s5, "grpname");
        A.checkNotNullParameter(s6, "imgurl");
        A.checkNotNullParameter(s7, "link");
        A.checkNotNullParameter(s8, "nickname");
        A.checkNotNullParameter(s9, "regdt");
        A.checkNotNullParameter(s10, "thumbyn");
        A.checkNotNullParameter(s11, "title");
        super();
        this.cmtcnt = v;
        this.content = s;
        this.dataid = s1;
        this.fldid = s2;
        this.grpcode = s3;
        this.grpid = s4;
        this.grpname = s5;
        this.imgurl = s6;
        this.link = s7;
        this.nickname = s8;
        this.regdt = s9;
        this.rnum = v1;
        this.thumbyn = s10;
        this.title = s11;
        this.viewcnt = v2;
    }

    public final int component1() {
        return this.cmtcnt;
    }

    public final String component10() {
        return this.nickname;
    }

    public final String component11() {
        return this.regdt;
    }

    public final int component12() {
        return this.rnum;
    }

    public final String component13() {
        return this.thumbyn;
    }

    public final String component14() {
        return this.title;
    }

    public final int component15() {
        return this.viewcnt;
    }

    public final String component2() {
        return this.content;
    }

    public final String component3() {
        return this.dataid;
    }

    public final String component4() {
        return this.fldid;
    }

    public final String component5() {
        return this.grpcode;
    }

    public final String component6() {
        return this.grpid;
    }

    public final String component7() {
        return this.grpname;
    }

    public final String component8() {
        return this.imgurl;
    }

    public final String component9() {
        return this.link;
    }

    public final HomeAllCafePopularArticleDTO copy(int v, String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, int v1, String s10, String s11, int v2) {
        A.checkNotNullParameter(s, "content");
        A.checkNotNullParameter(s1, "dataid");
        A.checkNotNullParameter(s2, "fldid");
        A.checkNotNullParameter(s3, "grpcode");
        A.checkNotNullParameter(s4, "grpid");
        A.checkNotNullParameter(s5, "grpname");
        A.checkNotNullParameter(s6, "imgurl");
        A.checkNotNullParameter(s7, "link");
        A.checkNotNullParameter(s8, "nickname");
        A.checkNotNullParameter(s9, "regdt");
        A.checkNotNullParameter(s10, "thumbyn");
        A.checkNotNullParameter(s11, "title");
        return new HomeAllCafePopularArticleDTO(v, s, s1, s2, s3, s4, s5, s6, s7, s8, s9, v1, s10, s11, v2);
    }

    public static HomeAllCafePopularArticleDTO copy$default(HomeAllCafePopularArticleDTO homeAllCafePopularArticleDTO0, int v, String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, int v1, String s10, String s11, int v2, int v3, Object object0) {
        int v4 = (v3 & 1) == 0 ? v : homeAllCafePopularArticleDTO0.cmtcnt;
        String s12 = (v3 & 2) == 0 ? s : homeAllCafePopularArticleDTO0.content;
        String s13 = (v3 & 4) == 0 ? s1 : homeAllCafePopularArticleDTO0.dataid;
        String s14 = (v3 & 8) == 0 ? s2 : homeAllCafePopularArticleDTO0.fldid;
        String s15 = (v3 & 16) == 0 ? s3 : homeAllCafePopularArticleDTO0.grpcode;
        String s16 = (v3 & 0x20) == 0 ? s4 : homeAllCafePopularArticleDTO0.grpid;
        String s17 = (v3 & 0x40) == 0 ? s5 : homeAllCafePopularArticleDTO0.grpname;
        String s18 = (v3 & 0x80) == 0 ? s6 : homeAllCafePopularArticleDTO0.imgurl;
        String s19 = (v3 & 0x100) == 0 ? s7 : homeAllCafePopularArticleDTO0.link;
        String s20 = (v3 & 0x200) == 0 ? s8 : homeAllCafePopularArticleDTO0.nickname;
        String s21 = (v3 & 0x400) == 0 ? s9 : homeAllCafePopularArticleDTO0.regdt;
        int v5 = (v3 & 0x800) == 0 ? v1 : homeAllCafePopularArticleDTO0.rnum;
        String s22 = (v3 & 0x1000) == 0 ? s10 : homeAllCafePopularArticleDTO0.thumbyn;
        String s23 = (v3 & 0x2000) == 0 ? s11 : homeAllCafePopularArticleDTO0.title;
        return (v3 & 0x4000) == 0 ? homeAllCafePopularArticleDTO0.copy(v4, s12, s13, s14, s15, s16, s17, s18, s19, s20, s21, v5, s22, s23, v2) : homeAllCafePopularArticleDTO0.copy(v4, s12, s13, s14, s15, s16, s17, s18, s19, s20, s21, v5, s22, s23, homeAllCafePopularArticleDTO0.viewcnt);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeAllCafePopularArticleDTO)) {
            return false;
        }
        if(this.cmtcnt != ((HomeAllCafePopularArticleDTO)object0).cmtcnt) {
            return false;
        }
        if(!A.areEqual(this.content, ((HomeAllCafePopularArticleDTO)object0).content)) {
            return false;
        }
        if(!A.areEqual(this.dataid, ((HomeAllCafePopularArticleDTO)object0).dataid)) {
            return false;
        }
        if(!A.areEqual(this.fldid, ((HomeAllCafePopularArticleDTO)object0).fldid)) {
            return false;
        }
        if(!A.areEqual(this.grpcode, ((HomeAllCafePopularArticleDTO)object0).grpcode)) {
            return false;
        }
        if(!A.areEqual(this.grpid, ((HomeAllCafePopularArticleDTO)object0).grpid)) {
            return false;
        }
        if(!A.areEqual(this.grpname, ((HomeAllCafePopularArticleDTO)object0).grpname)) {
            return false;
        }
        if(!A.areEqual(this.imgurl, ((HomeAllCafePopularArticleDTO)object0).imgurl)) {
            return false;
        }
        if(!A.areEqual(this.link, ((HomeAllCafePopularArticleDTO)object0).link)) {
            return false;
        }
        if(!A.areEqual(this.nickname, ((HomeAllCafePopularArticleDTO)object0).nickname)) {
            return false;
        }
        if(!A.areEqual(this.regdt, ((HomeAllCafePopularArticleDTO)object0).regdt)) {
            return false;
        }
        if(this.rnum != ((HomeAllCafePopularArticleDTO)object0).rnum) {
            return false;
        }
        if(!A.areEqual(this.thumbyn, ((HomeAllCafePopularArticleDTO)object0).thumbyn)) {
            return false;
        }
        return A.areEqual(this.title, ((HomeAllCafePopularArticleDTO)object0).title) ? this.viewcnt == ((HomeAllCafePopularArticleDTO)object0).viewcnt : false;
    }

    public final int getCmtcnt() {
        return this.cmtcnt;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getDataid() {
        return this.dataid;
    }

    public final String getFldid() {
        return this.fldid;
    }

    public final String getGrpcode() {
        return this.grpcode;
    }

    public final String getGrpid() {
        return this.grpid;
    }

    public final String getGrpname() {
        return this.grpname;
    }

    public final String getImgurl() {
        return this.imgurl;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getRegdt() {
        return this.regdt;
    }

    public final int getRnum() {
        return this.rnum;
    }

    public final String getThumbyn() {
        return this.thumbyn;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getViewcnt() {
        return this.viewcnt;
    }

    @Override
    public int hashCode() {
        return this.viewcnt + j0.e(j0.e(j0.c(this.rnum, j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(this.cmtcnt * 0x1F, 0x1F, this.content), 0x1F, this.dataid), 0x1F, this.fldid), 0x1F, this.grpcode), 0x1F, this.grpid), 0x1F, this.grpname), 0x1F, this.imgurl), 0x1F, this.link), 0x1F, this.nickname), 0x1F, this.regdt), 0x1F), 0x1F, this.thumbyn), 0x1F, this.title);
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public HomeAllCafePopularArticleModel toModel() {
        return new HomeAllCafePopularArticleModel(this.cmtcnt, this.content, this.dataid, this.fldid, this.grpcode, this.grpid, this.grpname, this.imgurl, this.link, this.nickname, this.regdt, this.rnum, this.thumbyn, this.title, this.viewcnt);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = e.w("HomeAllCafePopularArticleDTO(cmtcnt=", this.cmtcnt, ", content=", this.content, ", dataid=");
        z.z(stringBuilder0, this.dataid, ", fldid=", this.fldid, ", grpcode=");
        z.z(stringBuilder0, this.grpcode, ", grpid=", this.grpid, ", grpname=");
        z.z(stringBuilder0, this.grpname, ", imgurl=", this.imgurl, ", link=");
        z.z(stringBuilder0, this.link, ", nickname=", this.nickname, ", regdt=");
        androidx.compose.ui.contentcapture.a.A(this.rnum, this.regdt, ", rnum=", ", thumbyn=", stringBuilder0);
        z.z(stringBuilder0, this.thumbyn, ", title=", this.title, ", viewcnt=");
        return e.l(this.viewcnt, ")", stringBuilder0);
    }

    public static final void write$Self$app_prodRelease(HomeAllCafePopularArticleDTO homeAllCafePopularArticleDTO0, h h0, r r0) {
        h0.encodeIntElement(r0, 0, homeAllCafePopularArticleDTO0.cmtcnt);
        h0.encodeStringElement(r0, 1, homeAllCafePopularArticleDTO0.content);
        h0.encodeStringElement(r0, 2, homeAllCafePopularArticleDTO0.dataid);
        h0.encodeStringElement(r0, 3, homeAllCafePopularArticleDTO0.fldid);
        h0.encodeStringElement(r0, 4, homeAllCafePopularArticleDTO0.grpcode);
        h0.encodeStringElement(r0, 5, homeAllCafePopularArticleDTO0.grpid);
        h0.encodeStringElement(r0, 6, homeAllCafePopularArticleDTO0.grpname);
        h0.encodeStringElement(r0, 7, homeAllCafePopularArticleDTO0.imgurl);
        h0.encodeStringElement(r0, 8, homeAllCafePopularArticleDTO0.link);
        h0.encodeStringElement(r0, 9, homeAllCafePopularArticleDTO0.nickname);
        h0.encodeStringElement(r0, 10, homeAllCafePopularArticleDTO0.regdt);
        h0.encodeIntElement(r0, 11, homeAllCafePopularArticleDTO0.rnum);
        h0.encodeStringElement(r0, 12, homeAllCafePopularArticleDTO0.thumbyn);
        h0.encodeStringElement(r0, 13, homeAllCafePopularArticleDTO0.title);
        h0.encodeIntElement(r0, 14, homeAllCafePopularArticleDTO0.viewcnt);
    }
}

