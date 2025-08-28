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
import net.daum.android.cafe.v5.domain.model.SearchResultTypeModel;

@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/SearchedPostDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/SearchedPostModel;", "<init>", "()V", "TablePost", "CafeArticle", "Lnet/daum/android/cafe/v5/data/model/SearchedPostDTO$CafeArticle;", "Lnet/daum/android/cafe/v5/data/model/SearchedPostDTO$TablePost;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class SearchedPostDTO implements a {
    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001B\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 Y2\u00020\u0001:\u0002XYB\u0099\u0001\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\u0003\u0012\u0006\u0010\t\u001A\u00020\u0003\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u000B\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u0006\u0010\u000E\u001A\u00020\u0003\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0011\u001A\u00020\r\u0012\u0006\u0010\u0012\u001A\u00020\u0013\u0012\u0006\u0010\u0014\u001A\u00020\u0003\u0012\u0006\u0010\u0015\u001A\u00020\u0016\u0012\b\b\u0002\u0010\u0017\u001A\u00020\u0016\u00A2\u0006\u0004\b\u0018\u0010\u0019B\u00BD\u0001\b\u0010\u0012\u0006\u0010\u001A\u001A\u00020\r\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u000B\u0012\u0006\u0010\f\u001A\u00020\r\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0011\u001A\u00020\r\u0012\b\u0010\u0012\u001A\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0015\u001A\u00020\u0016\u0012\u0006\u0010\u0017\u001A\u00020\u0016\u0012\b\u0010\u001B\u001A\u0004\u0018\u00010\u001C\u00A2\u0006\u0004\b\u0018\u0010\u001DJ\b\u00107\u001A\u000208H\u0016J\u000B\u00109\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\t\u0010:\u001A\u00020\u0003H\u00C6\u0003J\t\u0010;\u001A\u00020\u0003H\u00C6\u0003J\t\u0010<\u001A\u00020\u0003H\u00C6\u0003J\t\u0010=\u001A\u00020\u0003H\u00C6\u0003J\t\u0010>\u001A\u00020\u0003H\u00C6\u0003J\t\u0010?\u001A\u00020\u0003H\u00C6\u0003J\u000B\u0010@\u001A\u0004\u0018\u00010\u000BH\u00C6\u0003J\t\u0010A\u001A\u00020\rH\u00C6\u0003J\t\u0010B\u001A\u00020\u0003H\u00C6\u0003J\u000B\u0010C\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\u000B\u0010D\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\t\u0010E\u001A\u00020\rH\u00C6\u0003J\t\u0010F\u001A\u00020\u0013H\u00C6\u0003J\t\u0010G\u001A\u00020\u0003H\u00C6\u0003J\t\u0010H\u001A\u00020\u0016H\u00C6\u0003J\t\u0010I\u001A\u00020\u0016H\u00C6\u0003J\u00BB\u0001\u0010J\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\u00032\b\b\u0002\u0010\t\u001A\u00020\u00032\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\u000B2\b\b\u0002\u0010\f\u001A\u00020\r2\b\b\u0002\u0010\u000E\u001A\u00020\u00032\n\b\u0002\u0010\u000F\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001A\u00020\r2\b\b\u0002\u0010\u0012\u001A\u00020\u00132\b\b\u0002\u0010\u0014\u001A\u00020\u00032\b\b\u0002\u0010\u0015\u001A\u00020\u00162\b\b\u0002\u0010\u0017\u001A\u00020\u0016H\u00C6\u0001J\u0013\u0010K\u001A\u00020\u00162\b\u0010L\u001A\u0004\u0018\u00010MH\u00D6\u0003J\t\u0010N\u001A\u00020\rH\u00D6\u0001J\t\u0010O\u001A\u00020\u0003H\u00D6\u0001J%\u0010P\u001A\u00020Q2\u0006\u0010R\u001A\u00020\u00002\u0006\u0010S\u001A\u00020T2\u0006\u0010U\u001A\u00020VH\u0001\u00A2\u0006\u0002\bWR\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u001FR\u0011\u0010\u0004\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010\u001FR\u0011\u0010\u0005\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\u001FR\u0011\u0010\u0006\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010\u001FR\u0011\u0010\u0007\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010\u001FR\u0011\u0010\b\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010\u001FR\u0011\u0010\t\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010\u001FR\u0013\u0010\n\u001A\u0004\u0018\u00010\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\'R\u0011\u0010\f\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010)R\u001C\u0010\u000E\u001A\u00020\u00038\u0006X\u0087\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\b*\u0010+\u001A\u0004\b,\u0010\u001FR\u001E\u0010\u000F\u001A\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\b-\u0010+\u001A\u0004\b.\u0010\u001FR\u001E\u0010\u0010\u001A\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\b/\u0010+\u001A\u0004\b0\u0010\u001FR\u001C\u0010\u0011\u001A\u00020\r8\u0006X\u0087\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\b1\u0010+\u001A\u0004\b2\u0010)R\u0011\u0010\u0012\u001A\u00020\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b3\u00104R\u0011\u0010\u0014\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b5\u0010\u001FR\u0011\u0010\u0015\u001A\u00020\u0016\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u00106R\u0011\u0010\u0017\u001A\u00020\u0016\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u00106\u00A8\u0006Z"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/SearchedPostDTO$CafeArticle;", "Lnet/daum/android/cafe/v5/data/model/SearchedPostDTO;", "id", "", "title", "description", "link", "cafeName", "cafeUrl", "thumbnailUrl", "pubDate", "Ljava/time/OffsetDateTime;", "commentCount", "", "grpId", "grpCode", "fldId", "dataId", "serviceType", "Lnet/daum/android/cafe/v5/data/model/SearchResultTypeDTO;", "nickname", "isNew", "", "isSearchOpen", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/OffsetDateTime;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILnet/daum/android/cafe/v5/data/model/SearchResultTypeDTO;Ljava/lang/String;ZZ)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/OffsetDateTime;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILnet/daum/android/cafe/v5/data/model/SearchResultTypeDTO;Ljava/lang/String;ZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getTitle", "getDescription", "getLink", "getCafeName", "getCafeUrl", "getThumbnailUrl", "getPubDate", "()Ljava/time/OffsetDateTime;", "getCommentCount", "()I", "getGrpId$annotations", "()V", "getGrpId", "getGrpCode$annotations", "getGrpCode", "getFldId$annotations", "getFldId", "getDataId$annotations", "getDataId", "getServiceType", "()Lnet/daum/android/cafe/v5/data/model/SearchResultTypeDTO;", "getNickname", "()Z", "toModel", "Lnet/daum/android/cafe/v5/domain/model/SearchedPostModel$CafeArticle;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class CafeArticle extends SearchedPostDTO {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/SearchedPostDTO.CafeArticle.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/SearchedPostDTO$CafeArticle;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class .serializer implements H {
            public static final int $stable;
            public static final .serializer INSTANCE;
            private static final r descriptor;

            static {
                .serializer searchedPostDTO$CafeArticle$$serializer0 = new .serializer();
                .serializer.INSTANCE = searchedPostDTO$CafeArticle$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.SearchedPostDTO.CafeArticle", searchedPostDTO$CafeArticle$$serializer0, 17);
                pluginGeneratedSerialDescriptor0.addElement("id", false);
                pluginGeneratedSerialDescriptor0.addElement("title", false);
                pluginGeneratedSerialDescriptor0.addElement("description", false);
                pluginGeneratedSerialDescriptor0.addElement("link", false);
                pluginGeneratedSerialDescriptor0.addElement("cafeName", false);
                pluginGeneratedSerialDescriptor0.addElement("cafeUrl", false);
                pluginGeneratedSerialDescriptor0.addElement("thumbnailUrl", false);
                pluginGeneratedSerialDescriptor0.addElement("pubDate", false);
                pluginGeneratedSerialDescriptor0.addElement("commentCount", false);
                pluginGeneratedSerialDescriptor0.addElement("grpid", false);
                pluginGeneratedSerialDescriptor0.addElement("grpcode", false);
                pluginGeneratedSerialDescriptor0.addElement("fldid", false);
                pluginGeneratedSerialDescriptor0.addElement("dataid", false);
                pluginGeneratedSerialDescriptor0.addElement("serviceType", false);
                pluginGeneratedSerialDescriptor0.addElement("nickname", false);
                pluginGeneratedSerialDescriptor0.addElement("isNew", false);
                pluginGeneratedSerialDescriptor0.addElement("isSearchOpen", true);
                .serializer.descriptor = pluginGeneratedSerialDescriptor0;
                .serializer.$stable = 8;
            }

            private .serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                l[] arr_l = CafeArticle.$childSerializers;
                return new b[]{I8.a.getNullable(I0.INSTANCE), I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I8.a.getNullable(((b)arr_l[7].getValue())), S.INSTANCE, I0.INSTANCE, I8.a.getNullable(I0.INSTANCE), I8.a.getNullable(I0.INSTANCE), S.INSTANCE, arr_l[13].getValue(), I0.INSTANCE, i.INSTANCE, i.INSTANCE};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final CafeArticle deserialize(j j0) {
                String s21;
                String s20;
                int v4;
                int v3;
                String s19;
                String s18;
                String s17;
                String s16;
                String s15;
                String s14;
                String s13;
                int v2;
                boolean z2;
                String s12;
                OffsetDateTime offsetDateTime1;
                boolean z1;
                String s11;
                SearchResultTypeDTO searchResultTypeDTO1;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = .serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                l[] arr_l = CafeArticle.$childSerializers;
                if(f0.decodeSequentially()) {
                    String s = (String)f0.decodeNullableSerializableElement(r0, 0, I0.INSTANCE, null);
                    String s1 = f0.decodeStringElement(r0, 1);
                    String s2 = f0.decodeStringElement(r0, 2);
                    String s3 = f0.decodeStringElement(r0, 3);
                    String s4 = f0.decodeStringElement(r0, 4);
                    String s5 = f0.decodeStringElement(r0, 5);
                    String s6 = f0.decodeStringElement(r0, 6);
                    OffsetDateTime offsetDateTime0 = (OffsetDateTime)f0.decodeNullableSerializableElement(r0, 7, ((kotlinx.serialization.a)arr_l[7].getValue()), null);
                    int v = f0.decodeIntElement(r0, 8);
                    String s7 = f0.decodeStringElement(r0, 9);
                    String s8 = (String)f0.decodeNullableSerializableElement(r0, 10, I0.INSTANCE, null);
                    String s9 = (String)f0.decodeNullableSerializableElement(r0, 11, I0.INSTANCE, null);
                    int v1 = f0.decodeIntElement(r0, 12);
                    SearchResultTypeDTO searchResultTypeDTO0 = (SearchResultTypeDTO)f0.decodeSerializableElement(r0, 13, ((kotlinx.serialization.a)arr_l[13].getValue()), null);
                    String s10 = f0.decodeStringElement(r0, 14);
                    boolean z = f0.decodeBooleanElement(r0, 15);
                    searchResultTypeDTO1 = searchResultTypeDTO0;
                    s11 = s9;
                    z1 = f0.decodeBooleanElement(r0, 16);
                    offsetDateTime1 = offsetDateTime0;
                    s12 = s10;
                    z2 = z;
                    v2 = v;
                    s13 = s7;
                    s14 = s6;
                    s15 = s5;
                    s16 = s3;
                    s17 = s2;
                    s18 = s8;
                    s19 = s4;
                    v3 = v1;
                    v4 = 0x1FFFF;
                    s20 = s;
                    s21 = s1;
                }
                else {
                    String s22 = null;
                    SearchResultTypeDTO searchResultTypeDTO2 = null;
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
                    boolean z3 = false;
                    int v5 = 0;
                    boolean z4 = false;
                    int v6 = 0;
                    int v7 = 0;
                    OffsetDateTime offsetDateTime2 = null;
                    boolean z5 = true;
                    while(z5) {
                        int v8 = f0.decodeElementIndex(r0);
                        switch(v8) {
                            case -1: {
                                z5 = false;
                                break;
                            }
                            case 0: {
                                s26 = (String)f0.decodeNullableSerializableElement(r0, 0, I0.INSTANCE, s26);
                                v5 |= 1;
                                break;
                            }
                            case 1: {
                                s24 = f0.decodeStringElement(r0, 1);
                                v5 |= 2;
                                break;
                            }
                            case 2: {
                                s25 = f0.decodeStringElement(r0, 2);
                                v5 |= 4;
                                break;
                            }
                            case 3: {
                                s27 = f0.decodeStringElement(r0, 3);
                                v5 |= 8;
                                break;
                            }
                            case 4: {
                                s28 = f0.decodeStringElement(r0, 4);
                                v5 |= 16;
                                break;
                            }
                            case 5: {
                                s29 = f0.decodeStringElement(r0, 5);
                                v5 |= 0x20;
                                break;
                            }
                            case 6: {
                                s30 = f0.decodeStringElement(r0, 6);
                                v5 |= 0x40;
                                break;
                            }
                            case 7: {
                                offsetDateTime2 = (OffsetDateTime)f0.decodeNullableSerializableElement(r0, 7, ((kotlinx.serialization.a)arr_l[7].getValue()), offsetDateTime2);
                                v5 |= 0x80;
                                break;
                            }
                            case 8: {
                                v6 = f0.decodeIntElement(r0, 8);
                                v5 |= 0x100;
                                break;
                            }
                            case 9: {
                                s31 = f0.decodeStringElement(r0, 9);
                                v5 |= 0x200;
                                break;
                            }
                            case 10: {
                                s22 = (String)f0.decodeNullableSerializableElement(r0, 10, I0.INSTANCE, s22);
                                v5 |= 0x400;
                                break;
                            }
                            case 11: {
                                s23 = (String)f0.decodeNullableSerializableElement(r0, 11, I0.INSTANCE, s23);
                                v5 |= 0x800;
                                break;
                            }
                            case 12: {
                                v7 = f0.decodeIntElement(r0, 12);
                                v5 |= 0x1000;
                                break;
                            }
                            case 13: {
                                searchResultTypeDTO2 = (SearchResultTypeDTO)f0.decodeSerializableElement(r0, 13, ((kotlinx.serialization.a)arr_l[13].getValue()), searchResultTypeDTO2);
                                v5 |= 0x2000;
                                break;
                            }
                            case 14: {
                                s32 = f0.decodeStringElement(r0, 14);
                                v5 |= 0x4000;
                                break;
                            }
                            case 15: {
                                z4 = f0.decodeBooleanElement(r0, 15);
                                v5 |= 0x8000;
                                break;
                            }
                            case 16: {
                                z3 = f0.decodeBooleanElement(r0, 16);
                                v5 |= 0x10000;
                                break;
                            }
                            default: {
                                throw new UnknownFieldException(v8);
                            }
                        }
                    }
                    s18 = s22;
                    s20 = s26;
                    v3 = v7;
                    offsetDateTime1 = offsetDateTime2;
                    z1 = z3;
                    searchResultTypeDTO1 = searchResultTypeDTO2;
                    s11 = s23;
                    v4 = v5;
                    s21 = s24;
                    s17 = s25;
                    s16 = s27;
                    s19 = s28;
                    s15 = s29;
                    s14 = s30;
                    s13 = s31;
                    s12 = s32;
                    z2 = z4;
                    v2 = v6;
                }
                f0.endStructure(r0);
                return new CafeArticle(v4, s20, s21, s17, s16, s19, s15, s14, offsetDateTime1, v2, s13, s18, s11, v3, searchResultTypeDTO1, s12, z2, z1, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return .serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(J8.l l0, Object object0) {
                this.serialize(l0, ((CafeArticle)object0));
            }

            public final void serialize(J8.l l0, CafeArticle searchedPostDTO$CafeArticle0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(searchedPostDTO$CafeArticle0, "value");
                h h0 = l0.beginStructure(.serializer.descriptor);
                CafeArticle.write$Self$app_prodRelease(searchedPostDTO$CafeArticle0, h0, .serializer.descriptor);
                h0.endStructure(.serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/SearchedPostDTO$CafeArticle$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/SearchedPostDTO$CafeArticle;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
        private final String cafeName;
        private final String cafeUrl;
        private final int commentCount;
        private final int dataId;
        private final String description;
        private final String fldId;
        private final String grpCode;
        private final String grpId;
        private final String id;
        private final boolean isNew;
        private final boolean isSearchOpen;
        private final String link;
        private final String nickname;
        private final OffsetDateTime pubDate;
        private final SearchResultTypeDTO serviceType;
        private final String thumbnailUrl;
        private final String title;

        static {
            CafeArticle.Companion = new Companion(null);
            CafeArticle.$stable = 8;
            c c0 = new c(21);
            l l0 = n.lazy(LazyThreadSafetyMode.PUBLICATION, c0);
            c c1 = new c(22);
            CafeArticle.$childSerializers = new l[]{null, null, null, null, null, null, null, l0, null, null, null, null, null, n.lazy(LazyThreadSafetyMode.PUBLICATION, c1), null, null, null};
        }

        public CafeArticle(int v, String s, String s1, String s2, String s3, String s4, String s5, String s6, OffsetDateTime offsetDateTime0, int v1, String s7, String s8, String s9, int v2, SearchResultTypeDTO searchResultTypeDTO0, String s10, boolean z, boolean z1, D0 d00) {
            if(0xFFFF != (v & 0xFFFF)) {
                t0.throwMissingFieldException(v, 0xFFFF, .serializer.INSTANCE.getDescriptor());
            }
            super(null);
            this.id = s;
            this.title = s1;
            this.description = s2;
            this.link = s3;
            this.cafeName = s4;
            this.cafeUrl = s5;
            this.thumbnailUrl = s6;
            this.pubDate = offsetDateTime0;
            this.commentCount = v1;
            this.grpId = s7;
            this.grpCode = s8;
            this.fldId = s9;
            this.dataId = v2;
            this.serviceType = searchResultTypeDTO0;
            this.nickname = s10;
            this.isNew = z;
            this.isSearchOpen = (v & 0x10000) == 0 ? true : z1;
        }

        public CafeArticle(String s, String s1, String s2, String s3, String s4, String s5, String s6, OffsetDateTime offsetDateTime0, int v, String s7, String s8, String s9, int v1, SearchResultTypeDTO searchResultTypeDTO0, String s10, boolean z, boolean z1) {
            A.checkNotNullParameter(s1, "title");
            A.checkNotNullParameter(s2, "description");
            A.checkNotNullParameter(s3, "link");
            A.checkNotNullParameter(s4, "cafeName");
            A.checkNotNullParameter(s5, "cafeUrl");
            A.checkNotNullParameter(s6, "thumbnailUrl");
            A.checkNotNullParameter(s7, "grpId");
            A.checkNotNullParameter(searchResultTypeDTO0, "serviceType");
            A.checkNotNullParameter(s10, "nickname");
            super(null);
            this.id = s;
            this.title = s1;
            this.description = s2;
            this.link = s3;
            this.cafeName = s4;
            this.cafeUrl = s5;
            this.thumbnailUrl = s6;
            this.pubDate = offsetDateTime0;
            this.commentCount = v;
            this.grpId = s7;
            this.grpCode = s8;
            this.fldId = s9;
            this.dataId = v1;
            this.serviceType = searchResultTypeDTO0;
            this.nickname = s10;
            this.isNew = z;
            this.isSearchOpen = z1;
        }

        public CafeArticle(String s, String s1, String s2, String s3, String s4, String s5, String s6, OffsetDateTime offsetDateTime0, int v, String s7, String s8, String s9, int v1, SearchResultTypeDTO searchResultTypeDTO0, String s10, boolean z, boolean z1, int v2, s s11) {
            this(s, s1, s2, s3, s4, s5, s6, offsetDateTime0, v, s7, s8, s9, v1, searchResultTypeDTO0, s10, z, ((v2 & 0x10000) == 0 ? z1 : true));
        }

        private static final b _childSerializers$_anonymous_() {
            return new o();
        }

        private static final b _childSerializers$_anonymous_$0() {
            return C.createSimpleEnumSerializer("net.daum.android.cafe.v5.data.model.SearchResultTypeDTO", SearchResultTypeDTO.values());
        }

        public final String component1() {
            return this.id;
        }

        public final String component10() {
            return this.grpId;
        }

        public final String component11() {
            return this.grpCode;
        }

        public final String component12() {
            return this.fldId;
        }

        public final int component13() {
            return this.dataId;
        }

        public final SearchResultTypeDTO component14() {
            return this.serviceType;
        }

        public final String component15() {
            return this.nickname;
        }

        public final boolean component16() {
            return this.isNew;
        }

        public final boolean component17() {
            return this.isSearchOpen;
        }

        public final String component2() {
            return this.title;
        }

        public final String component3() {
            return this.description;
        }

        public final String component4() {
            return this.link;
        }

        public final String component5() {
            return this.cafeName;
        }

        public final String component6() {
            return this.cafeUrl;
        }

        public final String component7() {
            return this.thumbnailUrl;
        }

        public final OffsetDateTime component8() {
            return this.pubDate;
        }

        public final int component9() {
            return this.commentCount;
        }

        public final CafeArticle copy(String s, String s1, String s2, String s3, String s4, String s5, String s6, OffsetDateTime offsetDateTime0, int v, String s7, String s8, String s9, int v1, SearchResultTypeDTO searchResultTypeDTO0, String s10, boolean z, boolean z1) {
            A.checkNotNullParameter(s1, "title");
            A.checkNotNullParameter(s2, "description");
            A.checkNotNullParameter(s3, "link");
            A.checkNotNullParameter(s4, "cafeName");
            A.checkNotNullParameter(s5, "cafeUrl");
            A.checkNotNullParameter(s6, "thumbnailUrl");
            A.checkNotNullParameter(s7, "grpId");
            A.checkNotNullParameter(searchResultTypeDTO0, "serviceType");
            A.checkNotNullParameter(s10, "nickname");
            return new CafeArticle(s, s1, s2, s3, s4, s5, s6, offsetDateTime0, v, s7, s8, s9, v1, searchResultTypeDTO0, s10, z, z1);
        }

        public static CafeArticle copy$default(CafeArticle searchedPostDTO$CafeArticle0, String s, String s1, String s2, String s3, String s4, String s5, String s6, OffsetDateTime offsetDateTime0, int v, String s7, String s8, String s9, int v1, SearchResultTypeDTO searchResultTypeDTO0, String s10, boolean z, boolean z1, int v2, Object object0) {
            String s11 = (v2 & 1) == 0 ? s : searchedPostDTO$CafeArticle0.id;
            String s12 = (v2 & 2) == 0 ? s1 : searchedPostDTO$CafeArticle0.title;
            String s13 = (v2 & 4) == 0 ? s2 : searchedPostDTO$CafeArticle0.description;
            String s14 = (v2 & 8) == 0 ? s3 : searchedPostDTO$CafeArticle0.link;
            String s15 = (v2 & 16) == 0 ? s4 : searchedPostDTO$CafeArticle0.cafeName;
            String s16 = (v2 & 0x20) == 0 ? s5 : searchedPostDTO$CafeArticle0.cafeUrl;
            String s17 = (v2 & 0x40) == 0 ? s6 : searchedPostDTO$CafeArticle0.thumbnailUrl;
            OffsetDateTime offsetDateTime1 = (v2 & 0x80) == 0 ? offsetDateTime0 : searchedPostDTO$CafeArticle0.pubDate;
            int v3 = (v2 & 0x100) == 0 ? v : searchedPostDTO$CafeArticle0.commentCount;
            String s18 = (v2 & 0x200) == 0 ? s7 : searchedPostDTO$CafeArticle0.grpId;
            String s19 = (v2 & 0x400) == 0 ? s8 : searchedPostDTO$CafeArticle0.grpCode;
            String s20 = (v2 & 0x800) == 0 ? s9 : searchedPostDTO$CafeArticle0.fldId;
            int v4 = (v2 & 0x1000) == 0 ? v1 : searchedPostDTO$CafeArticle0.dataId;
            SearchResultTypeDTO searchResultTypeDTO1 = (v2 & 0x2000) == 0 ? searchResultTypeDTO0 : searchedPostDTO$CafeArticle0.serviceType;
            String s21 = (v2 & 0x4000) == 0 ? s10 : searchedPostDTO$CafeArticle0.nickname;
            boolean z2 = (v2 & 0x8000) == 0 ? z : searchedPostDTO$CafeArticle0.isNew;
            return (v2 & 0x10000) == 0 ? searchedPostDTO$CafeArticle0.copy(s11, s12, s13, s14, s15, s16, s17, offsetDateTime1, v3, s18, s19, s20, v4, searchResultTypeDTO1, s21, z2, z1) : searchedPostDTO$CafeArticle0.copy(s11, s12, s13, s14, s15, s16, s17, offsetDateTime1, v3, s18, s19, s20, v4, searchResultTypeDTO1, s21, z2, searchedPostDTO$CafeArticle0.isSearchOpen);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof CafeArticle)) {
                return false;
            }
            if(!A.areEqual(this.id, ((CafeArticle)object0).id)) {
                return false;
            }
            if(!A.areEqual(this.title, ((CafeArticle)object0).title)) {
                return false;
            }
            if(!A.areEqual(this.description, ((CafeArticle)object0).description)) {
                return false;
            }
            if(!A.areEqual(this.link, ((CafeArticle)object0).link)) {
                return false;
            }
            if(!A.areEqual(this.cafeName, ((CafeArticle)object0).cafeName)) {
                return false;
            }
            if(!A.areEqual(this.cafeUrl, ((CafeArticle)object0).cafeUrl)) {
                return false;
            }
            if(!A.areEqual(this.thumbnailUrl, ((CafeArticle)object0).thumbnailUrl)) {
                return false;
            }
            if(!A.areEqual(this.pubDate, ((CafeArticle)object0).pubDate)) {
                return false;
            }
            if(this.commentCount != ((CafeArticle)object0).commentCount) {
                return false;
            }
            if(!A.areEqual(this.grpId, ((CafeArticle)object0).grpId)) {
                return false;
            }
            if(!A.areEqual(this.grpCode, ((CafeArticle)object0).grpCode)) {
                return false;
            }
            if(!A.areEqual(this.fldId, ((CafeArticle)object0).fldId)) {
                return false;
            }
            if(this.dataId != ((CafeArticle)object0).dataId) {
                return false;
            }
            if(this.serviceType != ((CafeArticle)object0).serviceType) {
                return false;
            }
            if(!A.areEqual(this.nickname, ((CafeArticle)object0).nickname)) {
                return false;
            }
            return this.isNew == ((CafeArticle)object0).isNew ? this.isSearchOpen == ((CafeArticle)object0).isSearchOpen : false;
        }

        public final String getCafeName() {
            return this.cafeName;
        }

        public final String getCafeUrl() {
            return this.cafeUrl;
        }

        public final int getCommentCount() {
            return this.commentCount;
        }

        public final int getDataId() {
            return this.dataId;
        }

        public static void getDataId$annotations() {
        }

        public final String getDescription() {
            return this.description;
        }

        public final String getFldId() {
            return this.fldId;
        }

        public static void getFldId$annotations() {
        }

        public final String getGrpCode() {
            return this.grpCode;
        }

        public static void getGrpCode$annotations() {
        }

        public final String getGrpId() {
            return this.grpId;
        }

        public static void getGrpId$annotations() {
        }

        public final String getId() {
            return this.id;
        }

        public final String getLink() {
            return this.link;
        }

        public final String getNickname() {
            return this.nickname;
        }

        public final OffsetDateTime getPubDate() {
            return this.pubDate;
        }

        public final SearchResultTypeDTO getServiceType() {
            return this.serviceType;
        }

        public final String getThumbnailUrl() {
            return this.thumbnailUrl;
        }

        public final String getTitle() {
            return this.title;
        }

        @Override
        public int hashCode() {
            int v = 0;
            int v1 = j0.e(j0.c(this.commentCount, (j0.e(j0.e(j0.e(j0.e(j0.e(j0.e((this.id == null ? 0 : this.id.hashCode()) * 0x1F, 0x1F, this.title), 0x1F, this.description), 0x1F, this.link), 0x1F, this.cafeName), 0x1F, this.cafeUrl), 0x1F, this.thumbnailUrl) + (this.pubDate == null ? 0 : this.pubDate.hashCode())) * 0x1F, 0x1F), 0x1F, this.grpId);
            int v2 = this.grpCode == null ? 0 : this.grpCode.hashCode();
            String s = this.fldId;
            if(s != null) {
                v = s.hashCode();
            }
            return Boolean.hashCode(this.isSearchOpen) + j0.f(j0.e((this.serviceType.hashCode() + j0.c(this.dataId, ((v1 + v2) * 0x1F + v) * 0x1F, 0x1F)) * 0x1F, 0x1F, this.nickname), 0x1F, this.isNew);
        }

        public final boolean isNew() {
            return this.isNew;
        }

        public final boolean isSearchOpen() {
            return this.isSearchOpen;
        }

        @Override  // net.daum.android.cafe.v5.data.model.SearchedPostDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public net.daum.android.cafe.v5.domain.model.SearchedPostModel.CafeArticle toModel() {
            net.daum.android.cafe.v5.domain.base.a a0 = this.serviceType.toModel();
            return new net.daum.android.cafe.v5.domain.model.SearchedPostModel.CafeArticle(this.id, this.title, this.description, this.link, this.cafeName, this.cafeUrl, this.thumbnailUrl, this.pubDate, this.commentCount, this.grpId, this.grpCode, this.fldId, this.dataId, this.nickname, ((SearchResultTypeModel)a0), this.isNew, this.isSearchOpen);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("CafeArticle(id=", this.id, ", title=", this.title, ", description=");
            z.z(stringBuilder0, this.description, ", link=", this.link, ", cafeName=");
            z.z(stringBuilder0, this.cafeName, ", cafeUrl=", this.cafeUrl, ", thumbnailUrl=");
            stringBuilder0.append(this.thumbnailUrl);
            stringBuilder0.append(", pubDate=");
            stringBuilder0.append(this.pubDate);
            stringBuilder0.append(", commentCount=");
            j0.y(this.commentCount, ", grpId=", this.grpId, ", grpCode=", stringBuilder0);
            z.z(stringBuilder0, this.grpCode, ", fldId=", this.fldId, ", dataId=");
            stringBuilder0.append(this.dataId);
            stringBuilder0.append(", serviceType=");
            stringBuilder0.append(this.serviceType);
            stringBuilder0.append(", nickname=");
            stringBuilder0.append(this.nickname);
            stringBuilder0.append(", isNew=");
            stringBuilder0.append(this.isNew);
            stringBuilder0.append(", isSearchOpen=");
            return z.l(stringBuilder0, this.isSearchOpen, ")");
        }

        public static final void write$Self$app_prodRelease(CafeArticle searchedPostDTO$CafeArticle0, h h0, r r0) {
            h0.encodeNullableSerializableElement(r0, 0, I0.INSTANCE, searchedPostDTO$CafeArticle0.id);
            h0.encodeStringElement(r0, 1, searchedPostDTO$CafeArticle0.title);
            h0.encodeStringElement(r0, 2, searchedPostDTO$CafeArticle0.description);
            h0.encodeStringElement(r0, 3, searchedPostDTO$CafeArticle0.link);
            h0.encodeStringElement(r0, 4, searchedPostDTO$CafeArticle0.cafeName);
            h0.encodeStringElement(r0, 5, searchedPostDTO$CafeArticle0.cafeUrl);
            h0.encodeStringElement(r0, 6, searchedPostDTO$CafeArticle0.thumbnailUrl);
            h0.encodeNullableSerializableElement(r0, 7, ((kotlinx.serialization.h)CafeArticle.$childSerializers[7].getValue()), searchedPostDTO$CafeArticle0.pubDate);
            h0.encodeIntElement(r0, 8, searchedPostDTO$CafeArticle0.commentCount);
            h0.encodeStringElement(r0, 9, searchedPostDTO$CafeArticle0.grpId);
            h0.encodeNullableSerializableElement(r0, 10, I0.INSTANCE, searchedPostDTO$CafeArticle0.grpCode);
            h0.encodeNullableSerializableElement(r0, 11, I0.INSTANCE, searchedPostDTO$CafeArticle0.fldId);
            h0.encodeIntElement(r0, 12, searchedPostDTO$CafeArticle0.dataId);
            h0.encodeSerializableElement(r0, 13, ((kotlinx.serialization.h)CafeArticle.$childSerializers[13].getValue()), searchedPostDTO$CafeArticle0.serviceType);
            h0.encodeStringElement(r0, 14, searchedPostDTO$CafeArticle0.nickname);
            h0.encodeBooleanElement(r0, 15, searchedPostDTO$CafeArticle0.isNew);
            if(h0.shouldEncodeElementDefault(r0, 16) || !searchedPostDTO$CafeArticle0.isSearchOpen) {
                h0.encodeBooleanElement(r0, 16, searchedPostDTO$CafeArticle0.isSearchOpen);
            }
        }
    }

    @Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 Q2\u00020\u0001:\u0002PQB\u007F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\u0003\u0012\u0006\u0010\t\u001A\u00020\u0003\u0012\u0006\u0010\n\u001A\u00020\u0003\u0012\u0006\u0010\u000B\u001A\u00020\u0003\u0012\u0006\u0010\f\u001A\u00020\u0003\u0012\u0006\u0010\r\u001A\u00020\u0003\u0012\u0006\u0010\u000E\u001A\u00020\u000F\u0012\u0006\u0010\u0010\u001A\u00020\u000F\u0012\u0006\u0010\u0011\u001A\u00020\u0012\u0012\u0006\u0010\u0013\u001A\u00020\u0014\u0012\u0006\u0010\u0015\u001A\u00020\u0016\u00A2\u0006\u0004\b\u0017\u0010\u0018B\u00A9\u0001\b\u0010\u0012\u0006\u0010\u0019\u001A\u00020\u000F\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000E\u001A\u00020\u000F\u0012\u0006\u0010\u0010\u001A\u00020\u000F\u0012\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001A\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0015\u001A\u00020\u0016\u0012\b\u0010\u001A\u001A\u0004\u0018\u00010\u001B\u00A2\u0006\u0004\b\u0017\u0010\u001CJ\b\u00101\u001A\u000202H\u0016J\t\u00103\u001A\u00020\u0003H\u00C6\u0003J\t\u00104\u001A\u00020\u0005H\u00C6\u0003J\t\u00105\u001A\u00020\u0003H\u00C6\u0003J\t\u00106\u001A\u00020\u0003H\u00C6\u0003J\t\u00107\u001A\u00020\u0003H\u00C6\u0003J\t\u00108\u001A\u00020\u0003H\u00C6\u0003J\t\u00109\u001A\u00020\u0003H\u00C6\u0003J\t\u0010:\u001A\u00020\u0003H\u00C6\u0003J\t\u0010;\u001A\u00020\u0003H\u00C6\u0003J\t\u0010<\u001A\u00020\u0003H\u00C6\u0003J\t\u0010=\u001A\u00020\u000FH\u00C6\u0003J\t\u0010>\u001A\u00020\u000FH\u00C6\u0003J\t\u0010?\u001A\u00020\u0012H\u00C6\u0003J\t\u0010@\u001A\u00020\u0014H\u00C6\u0003J\t\u0010A\u001A\u00020\u0016H\u00C6\u0003J\u009F\u0001\u0010B\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\u00032\b\b\u0002\u0010\t\u001A\u00020\u00032\b\b\u0002\u0010\n\u001A\u00020\u00032\b\b\u0002\u0010\u000B\u001A\u00020\u00032\b\b\u0002\u0010\f\u001A\u00020\u00032\b\b\u0002\u0010\r\u001A\u00020\u00032\b\b\u0002\u0010\u000E\u001A\u00020\u000F2\b\b\u0002\u0010\u0010\u001A\u00020\u000F2\b\b\u0002\u0010\u0011\u001A\u00020\u00122\b\b\u0002\u0010\u0013\u001A\u00020\u00142\b\b\u0002\u0010\u0015\u001A\u00020\u0016H\u00C6\u0001J\u0013\u0010C\u001A\u00020\u00162\b\u0010D\u001A\u0004\u0018\u00010EH\u00D6\u0003J\t\u0010F\u001A\u00020\u000FH\u00D6\u0001J\t\u0010G\u001A\u00020\u0003H\u00D6\u0001J%\u0010H\u001A\u00020I2\u0006\u0010J\u001A\u00020\u00002\u0006\u0010K\u001A\u00020L2\u0006\u0010M\u001A\u00020NH\u0001\u00A2\u0006\u0002\bOR\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001ER\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010 R\u0011\u0010\u0006\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\u001ER\u0011\u0010\u0007\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010\u001ER\u0011\u0010\b\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010\u001ER\u0011\u0010\t\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010\u001ER\u0011\u0010\n\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010\u001ER\u0011\u0010\u000B\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\u001ER\u0011\u0010\f\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\'\u0010\u001ER\u0011\u0010\r\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010\u001ER\u0011\u0010\u000E\u001A\u00020\u000F\u00A2\u0006\b\n\u0000\u001A\u0004\b)\u0010*R\u0011\u0010\u0010\u001A\u00020\u000F\u00A2\u0006\b\n\u0000\u001A\u0004\b+\u0010*R\u0011\u0010\u0011\u001A\u00020\u0012\u00A2\u0006\b\n\u0000\u001A\u0004\b,\u0010-R\u0011\u0010\u0013\u001A\u00020\u0014\u00A2\u0006\b\n\u0000\u001A\u0004\b.\u0010/R\u0011\u0010\u0015\u001A\u00020\u0016\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u00100\u00A8\u0006R"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/SearchedPostDTO$TablePost;", "Lnet/daum/android/cafe/v5/data/model/SearchedPostDTO;", "postId", "", "tableId", "", "tableName", "title", "content", "imageUrl", "url", "tableUrl", "profileId", "nickname", "recommendCount", "", "commentCount", "createdAt", "Ljava/time/OffsetDateTime;", "serviceType", "Lnet/daum/android/cafe/v5/data/model/SearchResultTypeDTO;", "isNew", "", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/time/OffsetDateTime;Lnet/daum/android/cafe/v5/data/model/SearchResultTypeDTO;Z)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/time/OffsetDateTime;Lnet/daum/android/cafe/v5/data/model/SearchResultTypeDTO;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPostId", "()Ljava/lang/String;", "getTableId", "()J", "getTableName", "getTitle", "getContent", "getImageUrl", "getUrl", "getTableUrl", "getProfileId", "getNickname", "getRecommendCount", "()I", "getCommentCount", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "getServiceType", "()Lnet/daum/android/cafe/v5/data/model/SearchResultTypeDTO;", "()Z", "toModel", "Lnet/daum/android/cafe/v5/domain/model/SearchedPostModel$TablePost;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class TablePost extends SearchedPostDTO {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/SearchedPostDTO.TablePost.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/SearchedPostDTO$TablePost;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.SearchedPostDTO.TablePost..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.SearchedPostDTO.TablePost..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.SearchedPostDTO.TablePost..serializer searchedPostDTO$TablePost$$serializer0 = new net.daum.android.cafe.v5.data.model.SearchedPostDTO.TablePost..serializer();
                net.daum.android.cafe.v5.data.model.SearchedPostDTO.TablePost..serializer.INSTANCE = searchedPostDTO$TablePost$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.SearchedPostDTO.TablePost", searchedPostDTO$TablePost$$serializer0, 15);
                pluginGeneratedSerialDescriptor0.addElement("postId", false);
                pluginGeneratedSerialDescriptor0.addElement("tableId", false);
                pluginGeneratedSerialDescriptor0.addElement("tableName", false);
                pluginGeneratedSerialDescriptor0.addElement("title", false);
                pluginGeneratedSerialDescriptor0.addElement("content", false);
                pluginGeneratedSerialDescriptor0.addElement("imageUrl", false);
                pluginGeneratedSerialDescriptor0.addElement("url", false);
                pluginGeneratedSerialDescriptor0.addElement("tableUrl", false);
                pluginGeneratedSerialDescriptor0.addElement("profileId", false);
                pluginGeneratedSerialDescriptor0.addElement("nickname", false);
                pluginGeneratedSerialDescriptor0.addElement("recommendCount", false);
                pluginGeneratedSerialDescriptor0.addElement("commentCount", false);
                pluginGeneratedSerialDescriptor0.addElement("createdAt", false);
                pluginGeneratedSerialDescriptor0.addElement("serviceType", false);
                pluginGeneratedSerialDescriptor0.addElement("isNew", false);
                net.daum.android.cafe.v5.data.model.SearchedPostDTO.TablePost..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.SearchedPostDTO.TablePost..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.SearchedPostDTO.TablePost..serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                l[] arr_l = TablePost.$childSerializers;
                return new b[]{I0.INSTANCE, d0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, S.INSTANCE, S.INSTANCE, arr_l[12].getValue(), arr_l[13].getValue(), i.INSTANCE};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final TablePost deserialize(j j0) {
                long v6;
                String s18;
                int v5;
                int v4;
                String s17;
                String s16;
                String s15;
                String s14;
                String s13;
                String s12;
                String s11;
                int v3;
                boolean z;
                String s10;
                OffsetDateTime offsetDateTime1;
                SearchResultTypeDTO searchResultTypeDTO0;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = net.daum.android.cafe.v5.data.model.SearchedPostDTO.TablePost..serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                l[] arr_l = TablePost.$childSerializers;
                String s = null;
                if(f0.decodeSequentially()) {
                    String s1 = f0.decodeStringElement(r0, 0);
                    long v = f0.decodeLongElement(r0, 1);
                    String s2 = f0.decodeStringElement(r0, 2);
                    String s3 = f0.decodeStringElement(r0, 3);
                    String s4 = f0.decodeStringElement(r0, 4);
                    String s5 = f0.decodeStringElement(r0, 5);
                    String s6 = f0.decodeStringElement(r0, 6);
                    String s7 = f0.decodeStringElement(r0, 7);
                    String s8 = f0.decodeStringElement(r0, 8);
                    String s9 = f0.decodeStringElement(r0, 9);
                    int v1 = f0.decodeIntElement(r0, 10);
                    int v2 = f0.decodeIntElement(r0, 11);
                    OffsetDateTime offsetDateTime0 = (OffsetDateTime)f0.decodeSerializableElement(r0, 12, ((kotlinx.serialization.a)arr_l[12].getValue()), null);
                    searchResultTypeDTO0 = (SearchResultTypeDTO)f0.decodeSerializableElement(r0, 13, ((kotlinx.serialization.a)arr_l[13].getValue()), null);
                    offsetDateTime1 = offsetDateTime0;
                    s10 = s2;
                    z = f0.decodeBooleanElement(r0, 14);
                    v3 = v1;
                    s11 = s9;
                    s12 = s7;
                    s13 = s6;
                    s14 = s5;
                    s15 = s3;
                    s16 = s8;
                    s17 = s4;
                    v4 = v2;
                    v5 = 0x7FFF;
                    s18 = s1;
                    v6 = v;
                }
                else {
                    int v7 = 0;
                    boolean z1 = false;
                    int v8 = 0;
                    int v9 = 0;
                    OffsetDateTime offsetDateTime2 = null;
                    String s19 = null;
                    String s20 = null;
                    String s21 = null;
                    String s22 = null;
                    String s23 = null;
                    String s24 = null;
                    long v10 = 0L;
                    SearchResultTypeDTO searchResultTypeDTO1 = null;
                    String s25 = null;
                    String s26 = null;
                    boolean z2 = true;
                    while(z2) {
                        int v11 = f0.decodeElementIndex(r0);
                        switch(v11) {
                            case -1: {
                                z2 = false;
                                break;
                            }
                            case 0: {
                                v7 |= 1;
                                s = f0.decodeStringElement(r0, 0);
                                break;
                            }
                            case 1: {
                                v10 = f0.decodeLongElement(r0, 1);
                                v7 |= 2;
                                break;
                            }
                            case 2: {
                                s25 = f0.decodeStringElement(r0, 2);
                                v7 |= 4;
                                break;
                            }
                            case 3: {
                                s26 = f0.decodeStringElement(r0, 3);
                                v7 |= 8;
                                break;
                            }
                            case 4: {
                                s19 = f0.decodeStringElement(r0, 4);
                                v7 |= 16;
                                break;
                            }
                            case 5: {
                                s20 = f0.decodeStringElement(r0, 5);
                                v7 |= 0x20;
                                break;
                            }
                            case 6: {
                                s21 = f0.decodeStringElement(r0, 6);
                                v7 |= 0x40;
                                break;
                            }
                            case 7: {
                                s22 = f0.decodeStringElement(r0, 7);
                                v7 |= 0x80;
                                break;
                            }
                            case 8: {
                                s23 = f0.decodeStringElement(r0, 8);
                                v7 |= 0x100;
                                break;
                            }
                            case 9: {
                                s24 = f0.decodeStringElement(r0, 9);
                                v7 |= 0x200;
                                break;
                            }
                            case 10: {
                                v8 = f0.decodeIntElement(r0, 10);
                                v7 |= 0x400;
                                break;
                            }
                            case 11: {
                                v9 = f0.decodeIntElement(r0, 11);
                                v7 |= 0x800;
                                break;
                            }
                            case 12: {
                                offsetDateTime2 = (OffsetDateTime)f0.decodeSerializableElement(r0, 12, ((kotlinx.serialization.a)arr_l[12].getValue()), offsetDateTime2);
                                v7 |= 0x1000;
                                break;
                            }
                            case 13: {
                                searchResultTypeDTO1 = (SearchResultTypeDTO)f0.decodeSerializableElement(r0, 13, ((kotlinx.serialization.a)arr_l[13].getValue()), searchResultTypeDTO1);
                                v7 |= 0x2000;
                                break;
                            }
                            case 14: {
                                z1 = f0.decodeBooleanElement(r0, 14);
                                v7 |= 0x4000;
                                break;
                            }
                            default: {
                                throw new UnknownFieldException(v11);
                            }
                        }
                    }
                    offsetDateTime1 = offsetDateTime2;
                    s18 = s;
                    v5 = v7;
                    searchResultTypeDTO0 = searchResultTypeDTO1;
                    s10 = s25;
                    s15 = s26;
                    s17 = s19;
                    s14 = s20;
                    s13 = s21;
                    s12 = s22;
                    s16 = s23;
                    s11 = s24;
                    z = z1;
                    v3 = v8;
                    v4 = v9;
                    v6 = v10;
                }
                f0.endStructure(r0);
                return new TablePost(v5, s18, v6, s10, s15, s17, s14, s13, s12, s16, s11, v3, v4, offsetDateTime1, searchResultTypeDTO0, z, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return net.daum.android.cafe.v5.data.model.SearchedPostDTO.TablePost..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(J8.l l0, Object object0) {
                this.serialize(l0, ((TablePost)object0));
            }

            public final void serialize(J8.l l0, TablePost searchedPostDTO$TablePost0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(searchedPostDTO$TablePost0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.SearchedPostDTO.TablePost..serializer.descriptor);
                TablePost.write$Self$app_prodRelease(searchedPostDTO$TablePost0, h0, net.daum.android.cafe.v5.data.model.SearchedPostDTO.TablePost..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.SearchedPostDTO.TablePost..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/SearchedPostDTO$TablePost$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/SearchedPostDTO$TablePost;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.data.model.SearchedPostDTO.TablePost.Companion {
            private net.daum.android.cafe.v5.data.model.SearchedPostDTO.TablePost.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.data.model.SearchedPostDTO.TablePost.Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.SearchedPostDTO.TablePost..serializer.INSTANCE;
            }
        }

        private static final l[] $childSerializers;
        public static final int $stable;
        public static final net.daum.android.cafe.v5.data.model.SearchedPostDTO.TablePost.Companion Companion;
        private final int commentCount;
        private final String content;
        private final OffsetDateTime createdAt;
        private final String imageUrl;
        private final boolean isNew;
        private final String nickname;
        private final String postId;
        private final String profileId;
        private final int recommendCount;
        private final SearchResultTypeDTO serviceType;
        private final long tableId;
        private final String tableName;
        private final String tableUrl;
        private final String title;
        private final String url;

        static {
            TablePost.Companion = new net.daum.android.cafe.v5.data.model.SearchedPostDTO.TablePost.Companion(null);
            TablePost.$stable = 8;
            c c0 = new c(23);
            l l0 = n.lazy(LazyThreadSafetyMode.PUBLICATION, c0);
            c c1 = new c(24);
            TablePost.$childSerializers = new l[]{null, null, null, null, null, null, null, null, null, null, null, null, l0, n.lazy(LazyThreadSafetyMode.PUBLICATION, c1), null};
        }

        public TablePost(int v, String s, long v1, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, int v2, int v3, OffsetDateTime offsetDateTime0, SearchResultTypeDTO searchResultTypeDTO0, boolean z, D0 d00) {
            if(0x7FFF != (v & 0x7FFF)) {
                t0.throwMissingFieldException(v, 0x7FFF, net.daum.android.cafe.v5.data.model.SearchedPostDTO.TablePost..serializer.INSTANCE.getDescriptor());
            }
            super(null);
            this.postId = s;
            this.tableId = v1;
            this.tableName = s1;
            this.title = s2;
            this.content = s3;
            this.imageUrl = s4;
            this.url = s5;
            this.tableUrl = s6;
            this.profileId = s7;
            this.nickname = s8;
            this.recommendCount = v2;
            this.commentCount = v3;
            this.createdAt = offsetDateTime0;
            this.serviceType = searchResultTypeDTO0;
            this.isNew = z;
        }

        public TablePost(String s, long v, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, int v1, int v2, OffsetDateTime offsetDateTime0, SearchResultTypeDTO searchResultTypeDTO0, boolean z) {
            A.checkNotNullParameter(s, "postId");
            A.checkNotNullParameter(s1, "tableName");
            A.checkNotNullParameter(s2, "title");
            A.checkNotNullParameter(s3, "content");
            A.checkNotNullParameter(s4, "imageUrl");
            A.checkNotNullParameter(s5, "url");
            A.checkNotNullParameter(s6, "tableUrl");
            A.checkNotNullParameter(s7, "profileId");
            A.checkNotNullParameter(s8, "nickname");
            A.checkNotNullParameter(offsetDateTime0, "createdAt");
            A.checkNotNullParameter(searchResultTypeDTO0, "serviceType");
            super(null);
            this.postId = s;
            this.tableId = v;
            this.tableName = s1;
            this.title = s2;
            this.content = s3;
            this.imageUrl = s4;
            this.url = s5;
            this.tableUrl = s6;
            this.profileId = s7;
            this.nickname = s8;
            this.recommendCount = v1;
            this.commentCount = v2;
            this.createdAt = offsetDateTime0;
            this.serviceType = searchResultTypeDTO0;
            this.isNew = z;
        }

        private static final b _childSerializers$_anonymous_() {
            return new o();
        }

        private static final b _childSerializers$_anonymous_$0() {
            return C.createSimpleEnumSerializer("net.daum.android.cafe.v5.data.model.SearchResultTypeDTO", SearchResultTypeDTO.values());
        }

        public final String component1() {
            return this.postId;
        }

        public final String component10() {
            return this.nickname;
        }

        public final int component11() {
            return this.recommendCount;
        }

        public final int component12() {
            return this.commentCount;
        }

        public final OffsetDateTime component13() {
            return this.createdAt;
        }

        public final SearchResultTypeDTO component14() {
            return this.serviceType;
        }

        public final boolean component15() {
            return this.isNew;
        }

        public final long component2() {
            return this.tableId;
        }

        public final String component3() {
            return this.tableName;
        }

        public final String component4() {
            return this.title;
        }

        public final String component5() {
            return this.content;
        }

        public final String component6() {
            return this.imageUrl;
        }

        public final String component7() {
            return this.url;
        }

        public final String component8() {
            return this.tableUrl;
        }

        public final String component9() {
            return this.profileId;
        }

        public final TablePost copy(String s, long v, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, int v1, int v2, OffsetDateTime offsetDateTime0, SearchResultTypeDTO searchResultTypeDTO0, boolean z) {
            A.checkNotNullParameter(s, "postId");
            A.checkNotNullParameter(s1, "tableName");
            A.checkNotNullParameter(s2, "title");
            A.checkNotNullParameter(s3, "content");
            A.checkNotNullParameter(s4, "imageUrl");
            A.checkNotNullParameter(s5, "url");
            A.checkNotNullParameter(s6, "tableUrl");
            A.checkNotNullParameter(s7, "profileId");
            A.checkNotNullParameter(s8, "nickname");
            A.checkNotNullParameter(offsetDateTime0, "createdAt");
            A.checkNotNullParameter(searchResultTypeDTO0, "serviceType");
            return new TablePost(s, v, s1, s2, s3, s4, s5, s6, s7, s8, v1, v2, offsetDateTime0, searchResultTypeDTO0, z);
        }

        public static TablePost copy$default(TablePost searchedPostDTO$TablePost0, String s, long v, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, int v1, int v2, OffsetDateTime offsetDateTime0, SearchResultTypeDTO searchResultTypeDTO0, boolean z, int v3, Object object0) {
            String s9 = (v3 & 1) == 0 ? s : searchedPostDTO$TablePost0.postId;
            long v4 = (v3 & 2) == 0 ? v : searchedPostDTO$TablePost0.tableId;
            String s10 = (v3 & 4) == 0 ? s1 : searchedPostDTO$TablePost0.tableName;
            String s11 = (v3 & 8) == 0 ? s2 : searchedPostDTO$TablePost0.title;
            String s12 = (v3 & 16) == 0 ? s3 : searchedPostDTO$TablePost0.content;
            String s13 = (v3 & 0x20) == 0 ? s4 : searchedPostDTO$TablePost0.imageUrl;
            String s14 = (v3 & 0x40) == 0 ? s5 : searchedPostDTO$TablePost0.url;
            String s15 = (v3 & 0x80) == 0 ? s6 : searchedPostDTO$TablePost0.tableUrl;
            String s16 = (v3 & 0x100) == 0 ? s7 : searchedPostDTO$TablePost0.profileId;
            String s17 = (v3 & 0x200) == 0 ? s8 : searchedPostDTO$TablePost0.nickname;
            int v5 = (v3 & 0x400) == 0 ? v1 : searchedPostDTO$TablePost0.recommendCount;
            int v6 = (v3 & 0x800) == 0 ? v2 : searchedPostDTO$TablePost0.commentCount;
            OffsetDateTime offsetDateTime1 = (v3 & 0x1000) == 0 ? offsetDateTime0 : searchedPostDTO$TablePost0.createdAt;
            SearchResultTypeDTO searchResultTypeDTO1 = (v3 & 0x2000) == 0 ? searchResultTypeDTO0 : searchedPostDTO$TablePost0.serviceType;
            return (v3 & 0x4000) == 0 ? searchedPostDTO$TablePost0.copy(s9, v4, s10, s11, s12, s13, s14, s15, s16, s17, v5, v6, offsetDateTime1, searchResultTypeDTO1, z) : searchedPostDTO$TablePost0.copy(s9, v4, s10, s11, s12, s13, s14, s15, s16, s17, v5, v6, offsetDateTime1, searchResultTypeDTO1, searchedPostDTO$TablePost0.isNew);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof TablePost)) {
                return false;
            }
            if(!A.areEqual(this.postId, ((TablePost)object0).postId)) {
                return false;
            }
            if(this.tableId != ((TablePost)object0).tableId) {
                return false;
            }
            if(!A.areEqual(this.tableName, ((TablePost)object0).tableName)) {
                return false;
            }
            if(!A.areEqual(this.title, ((TablePost)object0).title)) {
                return false;
            }
            if(!A.areEqual(this.content, ((TablePost)object0).content)) {
                return false;
            }
            if(!A.areEqual(this.imageUrl, ((TablePost)object0).imageUrl)) {
                return false;
            }
            if(!A.areEqual(this.url, ((TablePost)object0).url)) {
                return false;
            }
            if(!A.areEqual(this.tableUrl, ((TablePost)object0).tableUrl)) {
                return false;
            }
            if(!A.areEqual(this.profileId, ((TablePost)object0).profileId)) {
                return false;
            }
            if(!A.areEqual(this.nickname, ((TablePost)object0).nickname)) {
                return false;
            }
            if(this.recommendCount != ((TablePost)object0).recommendCount) {
                return false;
            }
            if(this.commentCount != ((TablePost)object0).commentCount) {
                return false;
            }
            if(!A.areEqual(this.createdAt, ((TablePost)object0).createdAt)) {
                return false;
            }
            return this.serviceType == ((TablePost)object0).serviceType ? this.isNew == ((TablePost)object0).isNew : false;
        }

        public final int getCommentCount() {
            return this.commentCount;
        }

        public final String getContent() {
            return this.content;
        }

        public final OffsetDateTime getCreatedAt() {
            return this.createdAt;
        }

        public final String getImageUrl() {
            return this.imageUrl;
        }

        public final String getNickname() {
            return this.nickname;
        }

        public final String getPostId() {
            return this.postId;
        }

        public final String getProfileId() {
            return this.profileId;
        }

        public final int getRecommendCount() {
            return this.recommendCount;
        }

        public final SearchResultTypeDTO getServiceType() {
            return this.serviceType;
        }

        public final long getTableId() {
            return this.tableId;
        }

        public final String getTableName() {
            return this.tableName;
        }

        public final String getTableUrl() {
            return this.tableUrl;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getUrl() {
            return this.url;
        }

        @Override
        public int hashCode() {
            return Boolean.hashCode(this.isNew) + (this.serviceType.hashCode() + z.c(this.createdAt, j0.c(this.commentCount, j0.c(this.recommendCount, j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(androidx.compose.ui.contentcapture.a.c(this.postId.hashCode() * 0x1F, 0x1F, this.tableId), 0x1F, this.tableName), 0x1F, this.title), 0x1F, this.content), 0x1F, this.imageUrl), 0x1F, this.url), 0x1F, this.tableUrl), 0x1F, this.profileId), 0x1F, this.nickname), 0x1F), 0x1F), 0x1F)) * 0x1F;
        }

        public final boolean isNew() {
            return this.isNew;
        }

        @Override  // net.daum.android.cafe.v5.data.model.SearchedPostDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public net.daum.android.cafe.v5.domain.model.SearchedPostModel.TablePost toModel() {
            return new net.daum.android.cafe.v5.domain.model.SearchedPostModel.TablePost(this.postId, this.tableId, this.tableName, this.title, this.content, this.imageUrl, this.url, this.tableUrl, this.profileId, this.nickname, this.recommendCount, this.commentCount, this.createdAt, this.isNew);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = new StringBuilder("TablePost(postId=");
            stringBuilder0.append(this.postId);
            stringBuilder0.append(", tableId=");
            stringBuilder0.append(this.tableId);
            z.z(stringBuilder0, ", tableName=", this.tableName, ", title=", this.title);
            z.z(stringBuilder0, ", content=", this.content, ", imageUrl=", this.imageUrl);
            z.z(stringBuilder0, ", url=", this.url, ", tableUrl=", this.tableUrl);
            z.z(stringBuilder0, ", profileId=", this.profileId, ", nickname=", this.nickname);
            stringBuilder0.append(", recommendCount=");
            stringBuilder0.append(this.recommendCount);
            stringBuilder0.append(", commentCount=");
            stringBuilder0.append(this.commentCount);
            stringBuilder0.append(", createdAt=");
            stringBuilder0.append(this.createdAt);
            stringBuilder0.append(", serviceType=");
            stringBuilder0.append(this.serviceType);
            stringBuilder0.append(", isNew=");
            stringBuilder0.append(this.isNew);
            stringBuilder0.append(")");
            return stringBuilder0.toString();
        }

        public static final void write$Self$app_prodRelease(TablePost searchedPostDTO$TablePost0, h h0, r r0) {
            h0.encodeStringElement(r0, 0, searchedPostDTO$TablePost0.postId);
            h0.encodeLongElement(r0, 1, searchedPostDTO$TablePost0.tableId);
            h0.encodeStringElement(r0, 2, searchedPostDTO$TablePost0.tableName);
            h0.encodeStringElement(r0, 3, searchedPostDTO$TablePost0.title);
            h0.encodeStringElement(r0, 4, searchedPostDTO$TablePost0.content);
            h0.encodeStringElement(r0, 5, searchedPostDTO$TablePost0.imageUrl);
            h0.encodeStringElement(r0, 6, searchedPostDTO$TablePost0.url);
            h0.encodeStringElement(r0, 7, searchedPostDTO$TablePost0.tableUrl);
            h0.encodeStringElement(r0, 8, searchedPostDTO$TablePost0.profileId);
            h0.encodeStringElement(r0, 9, searchedPostDTO$TablePost0.nickname);
            h0.encodeIntElement(r0, 10, searchedPostDTO$TablePost0.recommendCount);
            h0.encodeIntElement(r0, 11, searchedPostDTO$TablePost0.commentCount);
            h0.encodeSerializableElement(r0, 12, ((kotlinx.serialization.h)TablePost.$childSerializers[12].getValue()), searchedPostDTO$TablePost0.createdAt);
            h0.encodeSerializableElement(r0, 13, ((kotlinx.serialization.h)TablePost.$childSerializers[13].getValue()), searchedPostDTO$TablePost0.serviceType);
            h0.encodeBooleanElement(r0, 14, searchedPostDTO$TablePost0.isNew);
        }
    }

    public static final int $stable;

    private SearchedPostDTO() {
        super();
    }

    public SearchedPostDTO(s s0) {
        this();
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public abstract net.daum.android.cafe.v5.domain.base.a toModel();
}

