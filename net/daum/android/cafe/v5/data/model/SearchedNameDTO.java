package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import Tb.o;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.time.OffsetDateTime;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.C;
import kotlinx.serialization.internal.D0;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.FanCafeSupportModel;
import net.daum.android.cafe.v5.domain.model.PopularCafeSupportModel;
import net.daum.android.cafe.v5.domain.model.SearchResultTypeModel;
import net.daum.android.cafe.v5.domain.model.TableTypeModel;

@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/SearchedNameDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/SearchedNameModel;", "<init>", "()V", "TableName", "CafeName", "Lnet/daum/android/cafe/v5/data/model/SearchedNameDTO$CafeName;", "Lnet/daum/android/cafe/v5/data/model/SearchedNameDTO$TableName;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class SearchedNameDTO implements a {
    @Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 T2\u00020\u0001:\u0002STB\u008B\u0001\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\u0007\u0012\u0006\u0010\t\u001A\u00020\u0003\u0012\u0006\u0010\n\u001A\u00020\u0003\u0012\u0006\u0010\u000B\u001A\u00020\u0003\u0012\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000E\u001A\u0004\u0018\u00010\u000F\u0012\n\b\u0002\u0010\u0010\u001A\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0012\u001A\u00020\u0013\u0012\u0006\u0010\u0014\u001A\u00020\u0015\u0012\u0006\u0010\u0016\u001A\u00020\u0015\u0012\u0006\u0010\u0017\u001A\u00020\u0015\u00A2\u0006\u0004\b\u0018\u0010\u0019B\u00A7\u0001\b\u0010\u0012\u0006\u0010\u001A\u001A\u00020\u0007\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\u0007\u0012\b\u0010\t\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001A\u0004\u0018\u00010\r\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u000F\u0012\b\u0010\u0010\u001A\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001A\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0014\u001A\u00020\u0015\u0012\u0006\u0010\u0016\u001A\u00020\u0015\u0012\u0006\u0010\u0017\u001A\u00020\u0015\u0012\b\u0010\u001B\u001A\u0004\u0018\u00010\u001C\u00A2\u0006\u0004\b\u0018\u0010\u001DJ\b\u00104\u001A\u000205H\u0016J\t\u00106\u001A\u00020\u0003H\u00C6\u0003J\t\u00107\u001A\u00020\u0003H\u00C6\u0003J\t\u00108\u001A\u00020\u0003H\u00C6\u0003J\t\u00109\u001A\u00020\u0007H\u00C6\u0003J\t\u0010:\u001A\u00020\u0007H\u00C6\u0003J\t\u0010;\u001A\u00020\u0003H\u00C6\u0003J\t\u0010<\u001A\u00020\u0003H\u00C6\u0003J\t\u0010=\u001A\u00020\u0003H\u00C6\u0003J\u000B\u0010>\u001A\u0004\u0018\u00010\rH\u00C6\u0003J\u000B\u0010?\u001A\u0004\u0018\u00010\u000FH\u00C6\u0003J\u000B\u0010@\u001A\u0004\u0018\u00010\u0011H\u00C6\u0003J\t\u0010A\u001A\u00020\u0013H\u00C6\u0003J\t\u0010B\u001A\u00020\u0015H\u00C6\u0003J\t\u0010C\u001A\u00020\u0015H\u00C6\u0003J\t\u0010D\u001A\u00020\u0015H\u00C6\u0003J\u00A5\u0001\u0010E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\u00072\b\b\u0002\u0010\t\u001A\u00020\u00032\b\b\u0002\u0010\n\u001A\u00020\u00032\b\b\u0002\u0010\u000B\u001A\u00020\u00032\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000E\u001A\u0004\u0018\u00010\u000F2\n\b\u0002\u0010\u0010\u001A\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001A\u00020\u00132\b\b\u0002\u0010\u0014\u001A\u00020\u00152\b\b\u0002\u0010\u0016\u001A\u00020\u00152\b\b\u0002\u0010\u0017\u001A\u00020\u0015H\u00C6\u0001J\u0013\u0010F\u001A\u00020\u00152\b\u0010G\u001A\u0004\u0018\u00010HH\u00D6\u0003J\t\u0010I\u001A\u00020\u0007H\u00D6\u0001J\t\u0010J\u001A\u00020\u0003H\u00D6\u0001J%\u0010K\u001A\u00020L2\u0006\u0010M\u001A\u00020\u00002\u0006\u0010N\u001A\u00020O2\u0006\u0010P\u001A\u00020QH\u0001\u00A2\u0006\u0002\bRR\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u001FR\u0011\u0010\u0004\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010\u001FR\u0011\u0010\u0005\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\u001FR\u0011\u0010\u0006\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010#R\u0011\u0010\b\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010#R\u0011\u0010\t\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010\u001FR\u0011\u0010\n\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\u001FR\u0011\u0010\u000B\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\'\u0010\u001FR\u0013\u0010\f\u001A\u0004\u0018\u00010\r\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010)R\u0013\u0010\u000E\u001A\u0004\u0018\u00010\u000F\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010+R\u0013\u0010\u0010\u001A\u0004\u0018\u00010\u0011\u00A2\u0006\b\n\u0000\u001A\u0004\b,\u0010-R\u0011\u0010\u0012\u001A\u00020\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b.\u0010/R\u0011\u0010\u0014\u001A\u00020\u0015\u00A2\u0006\b\n\u0000\u001A\u0004\b0\u00101R\u0011\u0010\u0016\u001A\u00020\u0015\u00A2\u0006\b\n\u0000\u001A\u0004\b2\u00101R\u0011\u0010\u0017\u001A\u00020\u0015\u00A2\u0006\b\n\u0000\u001A\u0004\b3\u00101\u00A8\u0006U"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/SearchedNameDTO$CafeName;", "Lnet/daum/android/cafe/v5/data/model/SearchedNameDTO;", "grpid", "", "grpname", "grpcode", "ranking", "", "memberCnt", "grpdesc", "regdt", "profileImage", "fanCafeSupport", "Lnet/daum/android/cafe/v5/data/model/FanCafeSupportDTO;", "popularCafeSupport", "Lnet/daum/android/cafe/v5/data/model/PopularCafeSupportDTO;", "gameCafeSupport", "Lnet/daum/android/cafe/v5/data/model/GameCafeSupportDTO;", "serviceType", "Lnet/daum/android/cafe/v5/data/model/SearchResultTypeDTO;", "fanCafe", "", "gameCafe", "popularCafe", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/FanCafeSupportDTO;Lnet/daum/android/cafe/v5/data/model/PopularCafeSupportDTO;Lnet/daum/android/cafe/v5/data/model/GameCafeSupportDTO;Lnet/daum/android/cafe/v5/data/model/SearchResultTypeDTO;ZZZ)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/FanCafeSupportDTO;Lnet/daum/android/cafe/v5/data/model/PopularCafeSupportDTO;Lnet/daum/android/cafe/v5/data/model/GameCafeSupportDTO;Lnet/daum/android/cafe/v5/data/model/SearchResultTypeDTO;ZZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getGrpid", "()Ljava/lang/String;", "getGrpname", "getGrpcode", "getRanking", "()I", "getMemberCnt", "getGrpdesc", "getRegdt", "getProfileImage", "getFanCafeSupport", "()Lnet/daum/android/cafe/v5/data/model/FanCafeSupportDTO;", "getPopularCafeSupport", "()Lnet/daum/android/cafe/v5/data/model/PopularCafeSupportDTO;", "getGameCafeSupport", "()Lnet/daum/android/cafe/v5/data/model/GameCafeSupportDTO;", "getServiceType", "()Lnet/daum/android/cafe/v5/data/model/SearchResultTypeDTO;", "getFanCafe", "()Z", "getGameCafe", "getPopularCafe", "toModel", "Lnet/daum/android/cafe/v5/domain/model/SearchedNameModel$CafeName;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class CafeName extends SearchedNameDTO {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/SearchedNameDTO.CafeName.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/SearchedNameDTO$CafeName;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class .serializer implements H {
            public static final int $stable;
            public static final .serializer INSTANCE;
            private static final r descriptor;

            static {
                .serializer searchedNameDTO$CafeName$$serializer0 = new .serializer();
                .serializer.INSTANCE = searchedNameDTO$CafeName$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.SearchedNameDTO.CafeName", searchedNameDTO$CafeName$$serializer0, 15);
                pluginGeneratedSerialDescriptor0.addElement("grpid", false);
                pluginGeneratedSerialDescriptor0.addElement("grpname", false);
                pluginGeneratedSerialDescriptor0.addElement("grpcode", false);
                pluginGeneratedSerialDescriptor0.addElement("ranking", false);
                pluginGeneratedSerialDescriptor0.addElement("memberCnt", false);
                pluginGeneratedSerialDescriptor0.addElement("grpdesc", false);
                pluginGeneratedSerialDescriptor0.addElement("regdt", false);
                pluginGeneratedSerialDescriptor0.addElement("profileImage", false);
                pluginGeneratedSerialDescriptor0.addElement("fanCafeSupport", true);
                pluginGeneratedSerialDescriptor0.addElement("popularCafeSupport", true);
                pluginGeneratedSerialDescriptor0.addElement("gameCafeSupport", true);
                pluginGeneratedSerialDescriptor0.addElement("serviceType", false);
                pluginGeneratedSerialDescriptor0.addElement("fanCafe", false);
                pluginGeneratedSerialDescriptor0.addElement("gameCafe", false);
                pluginGeneratedSerialDescriptor0.addElement("popularCafe", false);
                .serializer.descriptor = pluginGeneratedSerialDescriptor0;
                .serializer.$stable = 8;
            }

            private .serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                l[] arr_l = CafeName.$childSerializers;
                return new b[]{I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, S.INSTANCE, S.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I8.a.getNullable(net.daum.android.cafe.v5.data.model.FanCafeSupportDTO..serializer.INSTANCE), I8.a.getNullable(net.daum.android.cafe.v5.data.model.PopularCafeSupportDTO..serializer.INSTANCE), I8.a.getNullable(net.daum.android.cafe.v5.data.model.GameCafeSupportDTO..serializer.INSTANCE), arr_l[11].getValue(), i.INSTANCE, i.INSTANCE, i.INSTANCE};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final CafeName deserialize(j j0) {
                int v4;
                String s12;
                boolean z4;
                int v3;
                FanCafeSupportDTO fanCafeSupportDTO1;
                int v2;
                String s11;
                String s10;
                String s9;
                PopularCafeSupportDTO popularCafeSupportDTO1;
                GameCafeSupportDTO gameCafeSupportDTO1;
                boolean z3;
                String s8;
                boolean z2;
                String s7;
                SearchResultTypeDTO searchResultTypeDTO1;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = .serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                l[] arr_l = CafeName.$childSerializers;
                String s = null;
                if(f0.decodeSequentially()) {
                    String s1 = f0.decodeStringElement(r0, 0);
                    String s2 = f0.decodeStringElement(r0, 1);
                    String s3 = f0.decodeStringElement(r0, 2);
                    int v = f0.decodeIntElement(r0, 3);
                    int v1 = f0.decodeIntElement(r0, 4);
                    String s4 = f0.decodeStringElement(r0, 5);
                    String s5 = f0.decodeStringElement(r0, 6);
                    String s6 = f0.decodeStringElement(r0, 7);
                    FanCafeSupportDTO fanCafeSupportDTO0 = (FanCafeSupportDTO)f0.decodeNullableSerializableElement(r0, 8, net.daum.android.cafe.v5.data.model.FanCafeSupportDTO..serializer.INSTANCE, null);
                    PopularCafeSupportDTO popularCafeSupportDTO0 = (PopularCafeSupportDTO)f0.decodeNullableSerializableElement(r0, 9, net.daum.android.cafe.v5.data.model.PopularCafeSupportDTO..serializer.INSTANCE, null);
                    GameCafeSupportDTO gameCafeSupportDTO0 = (GameCafeSupportDTO)f0.decodeNullableSerializableElement(r0, 10, net.daum.android.cafe.v5.data.model.GameCafeSupportDTO..serializer.INSTANCE, null);
                    SearchResultTypeDTO searchResultTypeDTO0 = (SearchResultTypeDTO)f0.decodeSerializableElement(r0, 11, ((kotlinx.serialization.a)arr_l[11].getValue()), null);
                    boolean z = f0.decodeBooleanElement(r0, 12);
                    boolean z1 = f0.decodeBooleanElement(r0, 13);
                    searchResultTypeDTO1 = searchResultTypeDTO0;
                    s7 = s1;
                    z2 = z;
                    s8 = s2;
                    z3 = f0.decodeBooleanElement(r0, 14);
                    gameCafeSupportDTO1 = gameCafeSupportDTO0;
                    popularCafeSupportDTO1 = popularCafeSupportDTO0;
                    s9 = s6;
                    s10 = s5;
                    s11 = s4;
                    v2 = v;
                    fanCafeSupportDTO1 = fanCafeSupportDTO0;
                    v3 = v1;
                    z4 = z1;
                    s12 = s3;
                    v4 = 0x7FFF;
                }
                else {
                    int v5 = 0;
                    boolean z5 = false;
                    boolean z6 = false;
                    int v6 = 0;
                    int v7 = 0;
                    boolean z7 = false;
                    FanCafeSupportDTO fanCafeSupportDTO2 = null;
                    SearchResultTypeDTO searchResultTypeDTO2 = null;
                    GameCafeSupportDTO gameCafeSupportDTO2 = null;
                    String s13 = null;
                    String s14 = null;
                    String s15 = null;
                    String s16 = null;
                    String s17 = null;
                    PopularCafeSupportDTO popularCafeSupportDTO2 = null;
                    boolean z8 = true;
                    while(z8) {
                        int v8 = f0.decodeElementIndex(r0);
                        switch(v8) {
                            case -1: {
                                z8 = false;
                                break;
                            }
                            case 0: {
                                v5 |= 1;
                                s = f0.decodeStringElement(r0, 0);
                                break;
                            }
                            case 1: {
                                s13 = f0.decodeStringElement(r0, 1);
                                v5 |= 2;
                                break;
                            }
                            case 2: {
                                s14 = f0.decodeStringElement(r0, 2);
                                v5 |= 4;
                                break;
                            }
                            case 3: {
                                v6 = f0.decodeIntElement(r0, 3);
                                v5 |= 8;
                                break;
                            }
                            case 4: {
                                v7 = f0.decodeIntElement(r0, 4);
                                v5 |= 16;
                                break;
                            }
                            case 5: {
                                s15 = f0.decodeStringElement(r0, 5);
                                v5 |= 0x20;
                                break;
                            }
                            case 6: {
                                s16 = f0.decodeStringElement(r0, 6);
                                v5 |= 0x40;
                                break;
                            }
                            case 7: {
                                s17 = f0.decodeStringElement(r0, 7);
                                v5 |= 0x80;
                                break;
                            }
                            case 8: {
                                fanCafeSupportDTO2 = (FanCafeSupportDTO)f0.decodeNullableSerializableElement(r0, 8, net.daum.android.cafe.v5.data.model.FanCafeSupportDTO..serializer.INSTANCE, fanCafeSupportDTO2);
                                v5 |= 0x100;
                                break;
                            }
                            case 9: {
                                popularCafeSupportDTO2 = (PopularCafeSupportDTO)f0.decodeNullableSerializableElement(r0, 9, net.daum.android.cafe.v5.data.model.PopularCafeSupportDTO..serializer.INSTANCE, popularCafeSupportDTO2);
                                v5 |= 0x200;
                                break;
                            }
                            case 10: {
                                gameCafeSupportDTO2 = (GameCafeSupportDTO)f0.decodeNullableSerializableElement(r0, 10, net.daum.android.cafe.v5.data.model.GameCafeSupportDTO..serializer.INSTANCE, gameCafeSupportDTO2);
                                v5 |= 0x400;
                                break;
                            }
                            case 11: {
                                searchResultTypeDTO2 = (SearchResultTypeDTO)f0.decodeSerializableElement(r0, 11, ((kotlinx.serialization.a)arr_l[11].getValue()), searchResultTypeDTO2);
                                v5 |= 0x800;
                                break;
                            }
                            case 12: {
                                z5 = f0.decodeBooleanElement(r0, 12);
                                v5 |= 0x1000;
                                break;
                            }
                            case 13: {
                                z7 = f0.decodeBooleanElement(r0, 13);
                                v5 |= 0x2000;
                                break;
                            }
                            case 14: {
                                z6 = f0.decodeBooleanElement(r0, 14);
                                v5 |= 0x4000;
                                break;
                            }
                            default: {
                                throw new UnknownFieldException(v8);
                            }
                        }
                    }
                    fanCafeSupportDTO1 = fanCafeSupportDTO2;
                    s7 = s;
                    popularCafeSupportDTO1 = popularCafeSupportDTO2;
                    searchResultTypeDTO1 = searchResultTypeDTO2;
                    v4 = v5;
                    gameCafeSupportDTO1 = gameCafeSupportDTO2;
                    s8 = s13;
                    s12 = s14;
                    s11 = s15;
                    s10 = s16;
                    s9 = s17;
                    z2 = z5;
                    z3 = z6;
                    v2 = v6;
                    v3 = v7;
                    z4 = z7;
                }
                f0.endStructure(r0);
                return new CafeName(v4, s7, s8, s12, v2, v3, s11, s10, s9, fanCafeSupportDTO1, popularCafeSupportDTO1, gameCafeSupportDTO1, searchResultTypeDTO1, z2, z4, z3, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return .serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(J8.l l0, Object object0) {
                this.serialize(l0, ((CafeName)object0));
            }

            public final void serialize(J8.l l0, CafeName searchedNameDTO$CafeName0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(searchedNameDTO$CafeName0, "value");
                h h0 = l0.beginStructure(.serializer.descriptor);
                CafeName.write$Self$app_prodRelease(searchedNameDTO$CafeName0, h0, .serializer.descriptor);
                h0.endStructure(.serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/SearchedNameDTO$CafeName$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/SearchedNameDTO$CafeName;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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

        private static final l[] $childSerializers;
        public static final int $stable;
        public static final Companion Companion;
        private final boolean fanCafe;
        private final FanCafeSupportDTO fanCafeSupport;
        private final boolean gameCafe;
        private final GameCafeSupportDTO gameCafeSupport;
        private final String grpcode;
        private final String grpdesc;
        private final String grpid;
        private final String grpname;
        private final int memberCnt;
        private final boolean popularCafe;
        private final PopularCafeSupportDTO popularCafeSupport;
        private final String profileImage;
        private final int ranking;
        private final String regdt;
        private final SearchResultTypeDTO serviceType;

        static {
            CafeName.Companion = new Companion(null);
            c c0 = new c(18);
            CafeName.$childSerializers = new l[]{null, null, null, null, null, null, null, null, null, null, null, n.lazy(LazyThreadSafetyMode.PUBLICATION, c0), null, null, null};
        }

        public CafeName(int v, String s, String s1, String s2, int v1, int v2, String s3, String s4, String s5, FanCafeSupportDTO fanCafeSupportDTO0, PopularCafeSupportDTO popularCafeSupportDTO0, GameCafeSupportDTO gameCafeSupportDTO0, SearchResultTypeDTO searchResultTypeDTO0, boolean z, boolean z1, boolean z2, D0 d00) {
            if(0x78FF != (v & 0x78FF)) {
                t0.throwMissingFieldException(v, 0x78FF, .serializer.INSTANCE.getDescriptor());
            }
            super(null);
            this.grpid = s;
            this.grpname = s1;
            this.grpcode = s2;
            this.ranking = v1;
            this.memberCnt = v2;
            this.grpdesc = s3;
            this.regdt = s4;
            this.profileImage = s5;
            this.fanCafeSupport = (v & 0x100) == 0 ? null : fanCafeSupportDTO0;
            this.popularCafeSupport = (v & 0x200) == 0 ? null : popularCafeSupportDTO0;
            this.gameCafeSupport = (v & 0x400) == 0 ? null : gameCafeSupportDTO0;
            this.serviceType = searchResultTypeDTO0;
            this.fanCafe = z;
            this.gameCafe = z1;
            this.popularCafe = z2;
        }

        public CafeName(String s, String s1, String s2, int v, int v1, String s3, String s4, String s5, FanCafeSupportDTO fanCafeSupportDTO0, PopularCafeSupportDTO popularCafeSupportDTO0, GameCafeSupportDTO gameCafeSupportDTO0, SearchResultTypeDTO searchResultTypeDTO0, boolean z, boolean z1, boolean z2) {
            A.checkNotNullParameter(s, "grpid");
            A.checkNotNullParameter(s1, "grpname");
            A.checkNotNullParameter(s2, "grpcode");
            A.checkNotNullParameter(s3, "grpdesc");
            A.checkNotNullParameter(s4, "regdt");
            A.checkNotNullParameter(s5, "profileImage");
            A.checkNotNullParameter(searchResultTypeDTO0, "serviceType");
            super(null);
            this.grpid = s;
            this.grpname = s1;
            this.grpcode = s2;
            this.ranking = v;
            this.memberCnt = v1;
            this.grpdesc = s3;
            this.regdt = s4;
            this.profileImage = s5;
            this.fanCafeSupport = fanCafeSupportDTO0;
            this.popularCafeSupport = popularCafeSupportDTO0;
            this.gameCafeSupport = gameCafeSupportDTO0;
            this.serviceType = searchResultTypeDTO0;
            this.fanCafe = z;
            this.gameCafe = z1;
            this.popularCafe = z2;
        }

        public CafeName(String s, String s1, String s2, int v, int v1, String s3, String s4, String s5, FanCafeSupportDTO fanCafeSupportDTO0, PopularCafeSupportDTO popularCafeSupportDTO0, GameCafeSupportDTO gameCafeSupportDTO0, SearchResultTypeDTO searchResultTypeDTO0, boolean z, boolean z1, boolean z2, int v2, s s6) {
            this(s, s1, s2, v, v1, s3, s4, s5, ((v2 & 0x100) == 0 ? fanCafeSupportDTO0 : null), ((v2 & 0x200) == 0 ? popularCafeSupportDTO0 : null), ((v2 & 0x400) == 0 ? gameCafeSupportDTO0 : null), searchResultTypeDTO0, z, z1, z2);
        }

        private static final b _childSerializers$_anonymous_() {
            return C.createSimpleEnumSerializer("net.daum.android.cafe.v5.data.model.SearchResultTypeDTO", SearchResultTypeDTO.values());
        }

        public final String component1() {
            return this.grpid;
        }

        public final PopularCafeSupportDTO component10() {
            return this.popularCafeSupport;
        }

        public final GameCafeSupportDTO component11() {
            return this.gameCafeSupport;
        }

        public final SearchResultTypeDTO component12() {
            return this.serviceType;
        }

        public final boolean component13() {
            return this.fanCafe;
        }

        public final boolean component14() {
            return this.gameCafe;
        }

        public final boolean component15() {
            return this.popularCafe;
        }

        public final String component2() {
            return this.grpname;
        }

        public final String component3() {
            return this.grpcode;
        }

        public final int component4() {
            return this.ranking;
        }

        public final int component5() {
            return this.memberCnt;
        }

        public final String component6() {
            return this.grpdesc;
        }

        public final String component7() {
            return this.regdt;
        }

        public final String component8() {
            return this.profileImage;
        }

        public final FanCafeSupportDTO component9() {
            return this.fanCafeSupport;
        }

        public final CafeName copy(String s, String s1, String s2, int v, int v1, String s3, String s4, String s5, FanCafeSupportDTO fanCafeSupportDTO0, PopularCafeSupportDTO popularCafeSupportDTO0, GameCafeSupportDTO gameCafeSupportDTO0, SearchResultTypeDTO searchResultTypeDTO0, boolean z, boolean z1, boolean z2) {
            A.checkNotNullParameter(s, "grpid");
            A.checkNotNullParameter(s1, "grpname");
            A.checkNotNullParameter(s2, "grpcode");
            A.checkNotNullParameter(s3, "grpdesc");
            A.checkNotNullParameter(s4, "regdt");
            A.checkNotNullParameter(s5, "profileImage");
            A.checkNotNullParameter(searchResultTypeDTO0, "serviceType");
            return new CafeName(s, s1, s2, v, v1, s3, s4, s5, fanCafeSupportDTO0, popularCafeSupportDTO0, gameCafeSupportDTO0, searchResultTypeDTO0, z, z1, z2);
        }

        public static CafeName copy$default(CafeName searchedNameDTO$CafeName0, String s, String s1, String s2, int v, int v1, String s3, String s4, String s5, FanCafeSupportDTO fanCafeSupportDTO0, PopularCafeSupportDTO popularCafeSupportDTO0, GameCafeSupportDTO gameCafeSupportDTO0, SearchResultTypeDTO searchResultTypeDTO0, boolean z, boolean z1, boolean z2, int v2, Object object0) {
            String s6 = (v2 & 1) == 0 ? s : searchedNameDTO$CafeName0.grpid;
            String s7 = (v2 & 2) == 0 ? s1 : searchedNameDTO$CafeName0.grpname;
            String s8 = (v2 & 4) == 0 ? s2 : searchedNameDTO$CafeName0.grpcode;
            int v3 = (v2 & 8) == 0 ? v : searchedNameDTO$CafeName0.ranking;
            int v4 = (v2 & 16) == 0 ? v1 : searchedNameDTO$CafeName0.memberCnt;
            String s9 = (v2 & 0x20) == 0 ? s3 : searchedNameDTO$CafeName0.grpdesc;
            String s10 = (v2 & 0x40) == 0 ? s4 : searchedNameDTO$CafeName0.regdt;
            String s11 = (v2 & 0x80) == 0 ? s5 : searchedNameDTO$CafeName0.profileImage;
            FanCafeSupportDTO fanCafeSupportDTO1 = (v2 & 0x100) == 0 ? fanCafeSupportDTO0 : searchedNameDTO$CafeName0.fanCafeSupport;
            PopularCafeSupportDTO popularCafeSupportDTO1 = (v2 & 0x200) == 0 ? popularCafeSupportDTO0 : searchedNameDTO$CafeName0.popularCafeSupport;
            GameCafeSupportDTO gameCafeSupportDTO1 = (v2 & 0x400) == 0 ? gameCafeSupportDTO0 : searchedNameDTO$CafeName0.gameCafeSupport;
            SearchResultTypeDTO searchResultTypeDTO1 = (v2 & 0x800) == 0 ? searchResultTypeDTO0 : searchedNameDTO$CafeName0.serviceType;
            boolean z3 = (v2 & 0x1000) == 0 ? z : searchedNameDTO$CafeName0.fanCafe;
            boolean z4 = (v2 & 0x2000) == 0 ? z1 : searchedNameDTO$CafeName0.gameCafe;
            return (v2 & 0x4000) == 0 ? searchedNameDTO$CafeName0.copy(s6, s7, s8, v3, v4, s9, s10, s11, fanCafeSupportDTO1, popularCafeSupportDTO1, gameCafeSupportDTO1, searchResultTypeDTO1, z3, z4, z2) : searchedNameDTO$CafeName0.copy(s6, s7, s8, v3, v4, s9, s10, s11, fanCafeSupportDTO1, popularCafeSupportDTO1, gameCafeSupportDTO1, searchResultTypeDTO1, z3, z4, searchedNameDTO$CafeName0.popularCafe);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof CafeName)) {
                return false;
            }
            if(!A.areEqual(this.grpid, ((CafeName)object0).grpid)) {
                return false;
            }
            if(!A.areEqual(this.grpname, ((CafeName)object0).grpname)) {
                return false;
            }
            if(!A.areEqual(this.grpcode, ((CafeName)object0).grpcode)) {
                return false;
            }
            if(this.ranking != ((CafeName)object0).ranking) {
                return false;
            }
            if(this.memberCnt != ((CafeName)object0).memberCnt) {
                return false;
            }
            if(!A.areEqual(this.grpdesc, ((CafeName)object0).grpdesc)) {
                return false;
            }
            if(!A.areEqual(this.regdt, ((CafeName)object0).regdt)) {
                return false;
            }
            if(!A.areEqual(this.profileImage, ((CafeName)object0).profileImage)) {
                return false;
            }
            if(!A.areEqual(this.fanCafeSupport, ((CafeName)object0).fanCafeSupport)) {
                return false;
            }
            if(!A.areEqual(this.popularCafeSupport, ((CafeName)object0).popularCafeSupport)) {
                return false;
            }
            if(!A.areEqual(this.gameCafeSupport, ((CafeName)object0).gameCafeSupport)) {
                return false;
            }
            if(this.serviceType != ((CafeName)object0).serviceType) {
                return false;
            }
            if(this.fanCafe != ((CafeName)object0).fanCafe) {
                return false;
            }
            return this.gameCafe == ((CafeName)object0).gameCafe ? this.popularCafe == ((CafeName)object0).popularCafe : false;
        }

        public final boolean getFanCafe() {
            return this.fanCafe;
        }

        public final FanCafeSupportDTO getFanCafeSupport() {
            return this.fanCafeSupport;
        }

        public final boolean getGameCafe() {
            return this.gameCafe;
        }

        public final GameCafeSupportDTO getGameCafeSupport() {
            return this.gameCafeSupport;
        }

        public final String getGrpcode() {
            return this.grpcode;
        }

        public final String getGrpdesc() {
            return this.grpdesc;
        }

        public final String getGrpid() {
            return this.grpid;
        }

        public final String getGrpname() {
            return this.grpname;
        }

        public final int getMemberCnt() {
            return this.memberCnt;
        }

        public final boolean getPopularCafe() {
            return this.popularCafe;
        }

        public final PopularCafeSupportDTO getPopularCafeSupport() {
            return this.popularCafeSupport;
        }

        public final String getProfileImage() {
            return this.profileImage;
        }

        public final int getRanking() {
            return this.ranking;
        }

        public final String getRegdt() {
            return this.regdt;
        }

        public final SearchResultTypeDTO getServiceType() {
            return this.serviceType;
        }

        @Override
        public int hashCode() {
            int v = j0.e(j0.e(j0.e(j0.c(this.memberCnt, j0.c(this.ranking, j0.e(j0.e(this.grpid.hashCode() * 0x1F, 0x1F, this.grpname), 0x1F, this.grpcode), 0x1F), 0x1F), 0x1F, this.grpdesc), 0x1F, this.regdt), 0x1F, this.profileImage);
            int v1 = 0;
            int v2 = this.fanCafeSupport == null ? 0 : this.fanCafeSupport.hashCode();
            int v3 = this.popularCafeSupport == null ? 0 : this.popularCafeSupport.hashCode();
            GameCafeSupportDTO gameCafeSupportDTO0 = this.gameCafeSupport;
            if(gameCafeSupportDTO0 != null) {
                v1 = gameCafeSupportDTO0.hashCode();
            }
            return Boolean.hashCode(this.popularCafe) + j0.f(j0.f((this.serviceType.hashCode() + (((v + v2) * 0x1F + v3) * 0x1F + v1) * 0x1F) * 0x1F, 0x1F, this.fanCafe), 0x1F, this.gameCafe);
        }

        @Override  // net.daum.android.cafe.v5.data.model.SearchedNameDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public net.daum.android.cafe.v5.domain.model.SearchedNameModel.CafeName toModel() {
            FanCafeSupportModel fanCafeSupportModel0 = this.fanCafeSupport == null ? null : this.fanCafeSupport.toModel();
            PopularCafeSupportModel popularCafeSupportModel0 = this.popularCafeSupport == null ? null : this.popularCafeSupport.toModel();
            return this.gameCafeSupport == null ? new net.daum.android.cafe.v5.domain.model.SearchedNameModel.CafeName(this.grpid, this.grpname, this.grpcode, this.ranking, this.memberCnt, this.grpdesc, this.regdt, this.profileImage, fanCafeSupportModel0, popularCafeSupportModel0, null, ((SearchResultTypeModel)this.serviceType.toModel()), this.fanCafe, this.gameCafe, this.popularCafe) : new net.daum.android.cafe.v5.domain.model.SearchedNameModel.CafeName(this.grpid, this.grpname, this.grpcode, this.ranking, this.memberCnt, this.grpdesc, this.regdt, this.profileImage, fanCafeSupportModel0, popularCafeSupportModel0, this.gameCafeSupport.toModel(), ((SearchResultTypeModel)this.serviceType.toModel()), this.fanCafe, this.gameCafe, this.popularCafe);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("CafeName(grpid=", this.grpid, ", grpname=", this.grpname, ", grpcode=");
            androidx.compose.ui.contentcapture.a.A(this.ranking, this.grpcode, ", ranking=", ", memberCnt=", stringBuilder0);
            j0.y(this.memberCnt, ", grpdesc=", this.grpdesc, ", regdt=", stringBuilder0);
            z.z(stringBuilder0, this.regdt, ", profileImage=", this.profileImage, ", fanCafeSupport=");
            stringBuilder0.append(this.fanCafeSupport);
            stringBuilder0.append(", popularCafeSupport=");
            stringBuilder0.append(this.popularCafeSupport);
            stringBuilder0.append(", gameCafeSupport=");
            stringBuilder0.append(this.gameCafeSupport);
            stringBuilder0.append(", serviceType=");
            stringBuilder0.append(this.serviceType);
            stringBuilder0.append(", fanCafe=");
            stringBuilder0.append(this.fanCafe);
            stringBuilder0.append(", gameCafe=");
            stringBuilder0.append(this.gameCafe);
            stringBuilder0.append(", popularCafe=");
            return z.l(stringBuilder0, this.popularCafe, ")");
        }

        public static final void write$Self$app_prodRelease(CafeName searchedNameDTO$CafeName0, h h0, r r0) {
            l[] arr_l = CafeName.$childSerializers;
            h0.encodeStringElement(r0, 0, searchedNameDTO$CafeName0.grpid);
            h0.encodeStringElement(r0, 1, searchedNameDTO$CafeName0.grpname);
            h0.encodeStringElement(r0, 2, searchedNameDTO$CafeName0.grpcode);
            h0.encodeIntElement(r0, 3, searchedNameDTO$CafeName0.ranking);
            h0.encodeIntElement(r0, 4, searchedNameDTO$CafeName0.memberCnt);
            h0.encodeStringElement(r0, 5, searchedNameDTO$CafeName0.grpdesc);
            h0.encodeStringElement(r0, 6, searchedNameDTO$CafeName0.regdt);
            h0.encodeStringElement(r0, 7, searchedNameDTO$CafeName0.profileImage);
            if(h0.shouldEncodeElementDefault(r0, 8) || searchedNameDTO$CafeName0.fanCafeSupport != null) {
                h0.encodeNullableSerializableElement(r0, 8, net.daum.android.cafe.v5.data.model.FanCafeSupportDTO..serializer.INSTANCE, searchedNameDTO$CafeName0.fanCafeSupport);
            }
            if(h0.shouldEncodeElementDefault(r0, 9) || searchedNameDTO$CafeName0.popularCafeSupport != null) {
                h0.encodeNullableSerializableElement(r0, 9, net.daum.android.cafe.v5.data.model.PopularCafeSupportDTO..serializer.INSTANCE, searchedNameDTO$CafeName0.popularCafeSupport);
            }
            if(h0.shouldEncodeElementDefault(r0, 10) || searchedNameDTO$CafeName0.gameCafeSupport != null) {
                h0.encodeNullableSerializableElement(r0, 10, net.daum.android.cafe.v5.data.model.GameCafeSupportDTO..serializer.INSTANCE, searchedNameDTO$CafeName0.gameCafeSupport);
            }
            h0.encodeSerializableElement(r0, 11, ((kotlinx.serialization.h)arr_l[11].getValue()), searchedNameDTO$CafeName0.serviceType);
            h0.encodeBooleanElement(r0, 12, searchedNameDTO$CafeName0.fanCafe);
            h0.encodeBooleanElement(r0, 13, searchedNameDTO$CafeName0.gameCafe);
            h0.encodeBooleanElement(r0, 14, searchedNameDTO$CafeName0.popularCafe);
        }
    }

    @Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 A2\u00020\u0001:\u0002@ABO\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0005\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\u0006\u0010\r\u001A\u00020\u000E\u0012\u0006\u0010\u000F\u001A\u00020\u0010\u00A2\u0006\u0004\b\u0011\u0010\u0012Bq\b\u0010\u0012\u0006\u0010\u0013\u001A\u00020\n\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001A\u00020\n\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\f\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u000E\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010\u0012\b\u0010\u0014\u001A\u0004\u0018\u00010\u0015\u00A2\u0006\u0004\b\u0011\u0010\u0016J\b\u0010&\u001A\u00020\'H\u0016J\t\u0010(\u001A\u00020\u0003H\u00C6\u0003J\t\u0010)\u001A\u00020\u0005H\u00C6\u0003J\t\u0010*\u001A\u00020\u0005H\u00C6\u0003J\t\u0010+\u001A\u00020\u0005H\u00C6\u0003J\t\u0010,\u001A\u00020\u0005H\u00C6\u0003J\t\u0010-\u001A\u00020\nH\u00C6\u0003J\t\u0010.\u001A\u00020\fH\u00C6\u0003J\t\u0010/\u001A\u00020\u000EH\u00C6\u0003J\t\u00100\u001A\u00020\u0010H\u00C6\u0003Jc\u00101\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u00052\b\b\u0002\u0010\t\u001A\u00020\n2\b\b\u0002\u0010\u000B\u001A\u00020\f2\b\b\u0002\u0010\r\u001A\u00020\u000E2\b\b\u0002\u0010\u000F\u001A\u00020\u0010H\u00C6\u0001J\u0013\u00102\u001A\u0002032\b\u00104\u001A\u0004\u0018\u000105H\u00D6\u0003J\t\u00106\u001A\u00020\nH\u00D6\u0001J\t\u00107\u001A\u00020\u0005H\u00D6\u0001J%\u00108\u001A\u0002092\u0006\u0010:\u001A\u00020\u00002\u0006\u0010;\u001A\u00020<2\u0006\u0010=\u001A\u00020>H\u0001\u00A2\u0006\u0002\b?R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001AR\u0011\u0010\u0006\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001AR\u0011\u0010\u0007\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001AR\u0011\u0010\b\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001AR\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u001FR\u0011\u0010\u000B\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010!R\u0011\u0010\r\u001A\u00020\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010#R\u0011\u0010\u000F\u001A\u00020\u0010\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010%\u00A8\u0006B"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/SearchedNameDTO$TableName;", "Lnet/daum/android/cafe/v5/data/model/SearchedNameDTO;", "tableId", "", "name", "", "description", "url", "imageUrl", "favoriteCount", "", "tableType", "Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;", "createdAt", "Ljava/time/OffsetDateTime;", "serviceType", "Lnet/daum/android/cafe/v5/data/model/SearchResultTypeDTO;", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILnet/daum/android/cafe/v5/data/model/TableTypeDTO;Ljava/time/OffsetDateTime;Lnet/daum/android/cafe/v5/data/model/SearchResultTypeDTO;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILnet/daum/android/cafe/v5/data/model/TableTypeDTO;Ljava/time/OffsetDateTime;Lnet/daum/android/cafe/v5/data/model/SearchResultTypeDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTableId", "()J", "getName", "()Ljava/lang/String;", "getDescription", "getUrl", "getImageUrl", "getFavoriteCount", "()I", "getTableType", "()Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "getServiceType", "()Lnet/daum/android/cafe/v5/data/model/SearchResultTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/SearchedNameModel$TableName;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class TableName extends SearchedNameDTO {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/SearchedNameDTO.TableName.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/SearchedNameDTO$TableName;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.SearchedNameDTO.TableName..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.SearchedNameDTO.TableName..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.SearchedNameDTO.TableName..serializer searchedNameDTO$TableName$$serializer0 = new net.daum.android.cafe.v5.data.model.SearchedNameDTO.TableName..serializer();
                net.daum.android.cafe.v5.data.model.SearchedNameDTO.TableName..serializer.INSTANCE = searchedNameDTO$TableName$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.SearchedNameDTO.TableName", searchedNameDTO$TableName$$serializer0, 9);
                pluginGeneratedSerialDescriptor0.addElement("tableId", false);
                pluginGeneratedSerialDescriptor0.addElement("name", false);
                pluginGeneratedSerialDescriptor0.addElement("description", false);
                pluginGeneratedSerialDescriptor0.addElement("url", false);
                pluginGeneratedSerialDescriptor0.addElement("imageUrl", false);
                pluginGeneratedSerialDescriptor0.addElement("favoriteCount", false);
                pluginGeneratedSerialDescriptor0.addElement("tableType", false);
                pluginGeneratedSerialDescriptor0.addElement("createdAt", false);
                pluginGeneratedSerialDescriptor0.addElement("serviceType", false);
                net.daum.android.cafe.v5.data.model.SearchedNameDTO.TableName..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.SearchedNameDTO.TableName..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.SearchedNameDTO.TableName..serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                l[] arr_l = TableName.$childSerializers;
                return new b[]{d0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, S.INSTANCE, TableTypeDTO.Companion, arr_l[7].getValue(), arr_l[8].getValue()};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final TableName deserialize(j j0) {
                long v4;
                int v3;
                OffsetDateTime offsetDateTime1;
                String s7;
                String s6;
                String s5;
                int v2;
                TableTypeDTO tableTypeDTO1;
                String s4;
                SearchResultTypeDTO searchResultTypeDTO0;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = net.daum.android.cafe.v5.data.model.SearchedNameDTO.TableName..serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                l[] arr_l = TableName.$childSerializers;
                if(f0.decodeSequentially()) {
                    long v = f0.decodeLongElement(r0, 0);
                    String s = f0.decodeStringElement(r0, 1);
                    String s1 = f0.decodeStringElement(r0, 2);
                    String s2 = f0.decodeStringElement(r0, 3);
                    String s3 = f0.decodeStringElement(r0, 4);
                    int v1 = f0.decodeIntElement(r0, 5);
                    TableTypeDTO tableTypeDTO0 = (TableTypeDTO)f0.decodeSerializableElement(r0, 6, TableTypeDTO.Companion, null);
                    OffsetDateTime offsetDateTime0 = (OffsetDateTime)f0.decodeSerializableElement(r0, 7, ((kotlinx.serialization.a)arr_l[7].getValue()), null);
                    searchResultTypeDTO0 = (SearchResultTypeDTO)f0.decodeSerializableElement(r0, 8, ((kotlinx.serialization.a)arr_l[8].getValue()), null);
                    s4 = s;
                    tableTypeDTO1 = tableTypeDTO0;
                    v2 = v1;
                    s5 = s2;
                    s6 = s3;
                    s7 = s1;
                    offsetDateTime1 = offsetDateTime0;
                    v3 = 0x1FF;
                    v4 = v;
                }
                else {
                    int v5 = 0;
                    SearchResultTypeDTO searchResultTypeDTO1 = null;
                    OffsetDateTime offsetDateTime2 = null;
                    String s8 = null;
                    String s9 = null;
                    long v6 = 0L;
                    String s10 = null;
                    String s11 = null;
                    TableTypeDTO tableTypeDTO2 = null;
                    int v7 = 0;
                    boolean z = true;
                    while(z) {
                        int v8 = f0.decodeElementIndex(r0);
                        switch(v8) {
                            case -1: {
                                z = false;
                                break;
                            }
                            case 0: {
                                v6 = f0.decodeLongElement(r0, 0);
                                v7 |= 1;
                                break;
                            }
                            case 1: {
                                v7 |= 2;
                                s10 = f0.decodeStringElement(r0, 1);
                                break;
                            }
                            case 2: {
                                v7 |= 4;
                                s11 = f0.decodeStringElement(r0, 2);
                                break;
                            }
                            case 3: {
                                s8 = f0.decodeStringElement(r0, 3);
                                v7 |= 8;
                                break;
                            }
                            case 4: {
                                s9 = f0.decodeStringElement(r0, 4);
                                v7 |= 16;
                                break;
                            }
                            case 5: {
                                v5 = f0.decodeIntElement(r0, 5);
                                v7 |= 0x20;
                                break;
                            }
                            case 6: {
                                tableTypeDTO2 = (TableTypeDTO)f0.decodeSerializableElement(r0, 6, TableTypeDTO.Companion, tableTypeDTO2);
                                v7 |= 0x40;
                                break;
                            }
                            case 7: {
                                offsetDateTime2 = (OffsetDateTime)f0.decodeSerializableElement(r0, 7, ((kotlinx.serialization.a)arr_l[7].getValue()), offsetDateTime2);
                                v7 |= 0x80;
                                break;
                            }
                            case 8: {
                                searchResultTypeDTO1 = (SearchResultTypeDTO)f0.decodeSerializableElement(r0, 8, ((kotlinx.serialization.a)arr_l[8].getValue()), searchResultTypeDTO1);
                                v7 |= 0x100;
                                break;
                            }
                            default: {
                                throw new UnknownFieldException(v8);
                            }
                        }
                    }
                    v2 = v5;
                    searchResultTypeDTO0 = searchResultTypeDTO1;
                    offsetDateTime1 = offsetDateTime2;
                    tableTypeDTO1 = tableTypeDTO2;
                    v3 = v7;
                    s4 = s10;
                    s7 = s11;
                    s5 = s8;
                    s6 = s9;
                    v4 = v6;
                }
                f0.endStructure(r0);
                return new TableName(v3, v4, s4, s7, s5, s6, v2, tableTypeDTO1, offsetDateTime1, searchResultTypeDTO0, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return net.daum.android.cafe.v5.data.model.SearchedNameDTO.TableName..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(J8.l l0, Object object0) {
                this.serialize(l0, ((TableName)object0));
            }

            public final void serialize(J8.l l0, TableName searchedNameDTO$TableName0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(searchedNameDTO$TableName0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.SearchedNameDTO.TableName..serializer.descriptor);
                TableName.write$Self$app_prodRelease(searchedNameDTO$TableName0, h0, net.daum.android.cafe.v5.data.model.SearchedNameDTO.TableName..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.SearchedNameDTO.TableName..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/SearchedNameDTO$TableName$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/SearchedNameDTO$TableName;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.data.model.SearchedNameDTO.TableName.Companion {
            private net.daum.android.cafe.v5.data.model.SearchedNameDTO.TableName.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.data.model.SearchedNameDTO.TableName.Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.SearchedNameDTO.TableName..serializer.INSTANCE;
            }
        }

        private static final l[] $childSerializers;
        public static final int $stable;
        public static final net.daum.android.cafe.v5.data.model.SearchedNameDTO.TableName.Companion Companion;
        private final OffsetDateTime createdAt;
        private final String description;
        private final int favoriteCount;
        private final String imageUrl;
        private final String name;
        private final SearchResultTypeDTO serviceType;
        private final long tableId;
        private final TableTypeDTO tableType;
        private final String url;

        static {
            TableName.Companion = new net.daum.android.cafe.v5.data.model.SearchedNameDTO.TableName.Companion(null);
            TableName.$stable = 8;
            c c0 = new c(19);
            l l0 = n.lazy(LazyThreadSafetyMode.PUBLICATION, c0);
            c c1 = new c(20);
            TableName.$childSerializers = new l[]{null, null, null, null, null, null, null, l0, n.lazy(LazyThreadSafetyMode.PUBLICATION, c1)};
        }

        public TableName(int v, long v1, String s, String s1, String s2, String s3, int v2, TableTypeDTO tableTypeDTO0, OffsetDateTime offsetDateTime0, SearchResultTypeDTO searchResultTypeDTO0, D0 d00) {
            if(0x1FF != (v & 0x1FF)) {
                t0.throwMissingFieldException(v, 0x1FF, net.daum.android.cafe.v5.data.model.SearchedNameDTO.TableName..serializer.INSTANCE.getDescriptor());
            }
            super(null);
            this.tableId = v1;
            this.name = s;
            this.description = s1;
            this.url = s2;
            this.imageUrl = s3;
            this.favoriteCount = v2;
            this.tableType = tableTypeDTO0;
            this.createdAt = offsetDateTime0;
            this.serviceType = searchResultTypeDTO0;
        }

        public TableName(long v, String s, String s1, String s2, String s3, int v1, TableTypeDTO tableTypeDTO0, OffsetDateTime offsetDateTime0, SearchResultTypeDTO searchResultTypeDTO0) {
            A.checkNotNullParameter(s, "name");
            A.checkNotNullParameter(s1, "description");
            A.checkNotNullParameter(s2, "url");
            A.checkNotNullParameter(s3, "imageUrl");
            A.checkNotNullParameter(tableTypeDTO0, "tableType");
            A.checkNotNullParameter(offsetDateTime0, "createdAt");
            A.checkNotNullParameter(searchResultTypeDTO0, "serviceType");
            super(null);
            this.tableId = v;
            this.name = s;
            this.description = s1;
            this.url = s2;
            this.imageUrl = s3;
            this.favoriteCount = v1;
            this.tableType = tableTypeDTO0;
            this.createdAt = offsetDateTime0;
            this.serviceType = searchResultTypeDTO0;
        }

        private static final b _childSerializers$_anonymous_() {
            return new o();
        }

        private static final b _childSerializers$_anonymous_$0() {
            return C.createSimpleEnumSerializer("net.daum.android.cafe.v5.data.model.SearchResultTypeDTO", SearchResultTypeDTO.values());
        }

        public final long component1() {
            return this.tableId;
        }

        public final String component2() {
            return this.name;
        }

        public final String component3() {
            return this.description;
        }

        public final String component4() {
            return this.url;
        }

        public final String component5() {
            return this.imageUrl;
        }

        public final int component6() {
            return this.favoriteCount;
        }

        public final TableTypeDTO component7() {
            return this.tableType;
        }

        public final OffsetDateTime component8() {
            return this.createdAt;
        }

        public final SearchResultTypeDTO component9() {
            return this.serviceType;
        }

        public final TableName copy(long v, String s, String s1, String s2, String s3, int v1, TableTypeDTO tableTypeDTO0, OffsetDateTime offsetDateTime0, SearchResultTypeDTO searchResultTypeDTO0) {
            A.checkNotNullParameter(s, "name");
            A.checkNotNullParameter(s1, "description");
            A.checkNotNullParameter(s2, "url");
            A.checkNotNullParameter(s3, "imageUrl");
            A.checkNotNullParameter(tableTypeDTO0, "tableType");
            A.checkNotNullParameter(offsetDateTime0, "createdAt");
            A.checkNotNullParameter(searchResultTypeDTO0, "serviceType");
            return new TableName(v, s, s1, s2, s3, v1, tableTypeDTO0, offsetDateTime0, searchResultTypeDTO0);
        }

        public static TableName copy$default(TableName searchedNameDTO$TableName0, long v, String s, String s1, String s2, String s3, int v1, TableTypeDTO tableTypeDTO0, OffsetDateTime offsetDateTime0, SearchResultTypeDTO searchResultTypeDTO0, int v2, Object object0) {
            long v3 = (v2 & 1) == 0 ? v : searchedNameDTO$TableName0.tableId;
            String s4 = (v2 & 2) == 0 ? s : searchedNameDTO$TableName0.name;
            String s5 = (v2 & 4) == 0 ? s1 : searchedNameDTO$TableName0.description;
            String s6 = (v2 & 8) == 0 ? s2 : searchedNameDTO$TableName0.url;
            String s7 = (v2 & 16) == 0 ? s3 : searchedNameDTO$TableName0.imageUrl;
            int v4 = (v2 & 0x20) == 0 ? v1 : searchedNameDTO$TableName0.favoriteCount;
            TableTypeDTO tableTypeDTO1 = (v2 & 0x40) == 0 ? tableTypeDTO0 : searchedNameDTO$TableName0.tableType;
            OffsetDateTime offsetDateTime1 = (v2 & 0x80) == 0 ? offsetDateTime0 : searchedNameDTO$TableName0.createdAt;
            return (v2 & 0x100) == 0 ? searchedNameDTO$TableName0.copy(v3, s4, s5, s6, s7, v4, tableTypeDTO1, offsetDateTime1, searchResultTypeDTO0) : searchedNameDTO$TableName0.copy(v3, s4, s5, s6, s7, v4, tableTypeDTO1, offsetDateTime1, searchedNameDTO$TableName0.serviceType);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof TableName)) {
                return false;
            }
            if(this.tableId != ((TableName)object0).tableId) {
                return false;
            }
            if(!A.areEqual(this.name, ((TableName)object0).name)) {
                return false;
            }
            if(!A.areEqual(this.description, ((TableName)object0).description)) {
                return false;
            }
            if(!A.areEqual(this.url, ((TableName)object0).url)) {
                return false;
            }
            if(!A.areEqual(this.imageUrl, ((TableName)object0).imageUrl)) {
                return false;
            }
            if(this.favoriteCount != ((TableName)object0).favoriteCount) {
                return false;
            }
            if(this.tableType != ((TableName)object0).tableType) {
                return false;
            }
            return A.areEqual(this.createdAt, ((TableName)object0).createdAt) ? this.serviceType == ((TableName)object0).serviceType : false;
        }

        public final OffsetDateTime getCreatedAt() {
            return this.createdAt;
        }

        public final String getDescription() {
            return this.description;
        }

        public final int getFavoriteCount() {
            return this.favoriteCount;
        }

        public final String getImageUrl() {
            return this.imageUrl;
        }

        public final String getName() {
            return this.name;
        }

        public final SearchResultTypeDTO getServiceType() {
            return this.serviceType;
        }

        public final long getTableId() {
            return this.tableId;
        }

        public final TableTypeDTO getTableType() {
            return this.tableType;
        }

        public final String getUrl() {
            return this.url;
        }

        @Override
        public int hashCode() {
            return this.serviceType.hashCode() + z.c(this.createdAt, (this.tableType.hashCode() + j0.c(this.favoriteCount, j0.e(j0.e(j0.e(j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.name), 0x1F, this.description), 0x1F, this.url), 0x1F, this.imageUrl), 0x1F)) * 0x1F, 0x1F);
        }

        @Override  // net.daum.android.cafe.v5.data.model.SearchedNameDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public net.daum.android.cafe.v5.domain.model.SearchedNameModel.TableName toModel() {
            net.daum.android.cafe.v5.domain.base.a a0 = this.tableType.toModel();
            net.daum.android.cafe.v5.domain.base.a a1 = this.serviceType.toModel();
            return new net.daum.android.cafe.v5.domain.model.SearchedNameModel.TableName(this.tableId, this.name, this.description, this.url, this.imageUrl, this.favoriteCount, ((TableTypeModel)a0), this.createdAt, ((SearchResultTypeModel)a1));
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = z.n("TableName(tableId=", this.tableId, ", name=", this.name);
            z.z(stringBuilder0, ", description=", this.description, ", url=", this.url);
            stringBuilder0.append(", imageUrl=");
            stringBuilder0.append(this.imageUrl);
            stringBuilder0.append(", favoriteCount=");
            stringBuilder0.append(this.favoriteCount);
            stringBuilder0.append(", tableType=");
            stringBuilder0.append(this.tableType);
            stringBuilder0.append(", createdAt=");
            stringBuilder0.append(this.createdAt);
            stringBuilder0.append(", serviceType=");
            stringBuilder0.append(this.serviceType);
            stringBuilder0.append(")");
            return stringBuilder0.toString();
        }

        public static final void write$Self$app_prodRelease(TableName searchedNameDTO$TableName0, h h0, r r0) {
            h0.encodeLongElement(r0, 0, searchedNameDTO$TableName0.tableId);
            h0.encodeStringElement(r0, 1, searchedNameDTO$TableName0.name);
            h0.encodeStringElement(r0, 2, searchedNameDTO$TableName0.description);
            h0.encodeStringElement(r0, 3, searchedNameDTO$TableName0.url);
            h0.encodeStringElement(r0, 4, searchedNameDTO$TableName0.imageUrl);
            h0.encodeIntElement(r0, 5, searchedNameDTO$TableName0.favoriteCount);
            h0.encodeSerializableElement(r0, 6, TableTypeDTO.Companion, searchedNameDTO$TableName0.tableType);
            h0.encodeSerializableElement(r0, 7, ((kotlinx.serialization.h)TableName.$childSerializers[7].getValue()), searchedNameDTO$TableName0.createdAt);
            h0.encodeSerializableElement(r0, 8, ((kotlinx.serialization.h)TableName.$childSerializers[8].getValue()), searchedNameDTO$TableName0.serviceType);
        }
    }

    public static final int $stable;

    private SearchedNameDTO() {
        super();
    }

    public SearchedNameDTO(s s0) {
        this();
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public abstract net.daum.android.cafe.v5.domain.base.a toModel();
}

