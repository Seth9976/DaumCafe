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

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0001\u0006¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeSearchedPostDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/SearchedPostModel;", "<init>", "()V", "TablePost", "Lnet/daum/android/cafe/v5/data/model/OcafeSearchedPostDTO$TablePost;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class OcafeSearchedPostDTO implements a {
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 L2\u00020\u0001:\u0002KLBw\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\u0003\u0012\u0006\u0010\t\u001A\u00020\u0003\u0012\u0006\u0010\n\u001A\u00020\u0003\u0012\u0006\u0010\u000B\u001A\u00020\u0003\u0012\u0006\u0010\f\u001A\u00020\u0003\u0012\u0006\u0010\r\u001A\u00020\u0003\u0012\u0006\u0010\u000E\u001A\u00020\u000F\u0012\u0006\u0010\u0010\u001A\u00020\u000F\u0012\u0006\u0010\u0011\u001A\u00020\u0012\u0012\u0006\u0010\u0013\u001A\u00020\u0014\u00A2\u0006\u0004\b\u0015\u0010\u0016B\u009F\u0001\b\u0010\u0012\u0006\u0010\u0017\u001A\u00020\u000F\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000E\u001A\u00020\u000F\u0012\u0006\u0010\u0010\u001A\u00020\u000F\u0012\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0013\u001A\u00020\u0014\u0012\b\u0010\u0018\u001A\u0004\u0018\u00010\u0019\u00A2\u0006\u0004\b\u0015\u0010\u001AJ\b\u0010-\u001A\u00020.H\u0016J\t\u0010/\u001A\u00020\u0003H\u00C6\u0003J\t\u00100\u001A\u00020\u0005H\u00C6\u0003J\t\u00101\u001A\u00020\u0003H\u00C6\u0003J\t\u00102\u001A\u00020\u0003H\u00C6\u0003J\t\u00103\u001A\u00020\u0003H\u00C6\u0003J\t\u00104\u001A\u00020\u0003H\u00C6\u0003J\t\u00105\u001A\u00020\u0003H\u00C6\u0003J\t\u00106\u001A\u00020\u0003H\u00C6\u0003J\t\u00107\u001A\u00020\u0003H\u00C6\u0003J\t\u00108\u001A\u00020\u0003H\u00C6\u0003J\t\u00109\u001A\u00020\u000FH\u00C6\u0003J\t\u0010:\u001A\u00020\u000FH\u00C6\u0003J\t\u0010;\u001A\u00020\u0012H\u00C6\u0003J\t\u0010<\u001A\u00020\u0014H\u00C6\u0003J\u0095\u0001\u0010=\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\u00032\b\b\u0002\u0010\t\u001A\u00020\u00032\b\b\u0002\u0010\n\u001A\u00020\u00032\b\b\u0002\u0010\u000B\u001A\u00020\u00032\b\b\u0002\u0010\f\u001A\u00020\u00032\b\b\u0002\u0010\r\u001A\u00020\u00032\b\b\u0002\u0010\u000E\u001A\u00020\u000F2\b\b\u0002\u0010\u0010\u001A\u00020\u000F2\b\b\u0002\u0010\u0011\u001A\u00020\u00122\b\b\u0002\u0010\u0013\u001A\u00020\u0014H\u00C6\u0001J\u0013\u0010>\u001A\u00020\u00142\b\u0010?\u001A\u0004\u0018\u00010@H\u00D6\u0003J\t\u0010A\u001A\u00020\u000FH\u00D6\u0001J\t\u0010B\u001A\u00020\u0003H\u00D6\u0001J%\u0010C\u001A\u00020D2\u0006\u0010E\u001A\u00020\u00002\u0006\u0010F\u001A\u00020G2\u0006\u0010H\u001A\u00020IH\u0001\u00A2\u0006\u0002\bJR\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001CR\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001ER\u0011\u0010\u0006\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010\u001CR\u0011\u0010\u0007\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010\u001CR\u0011\u0010\b\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\u001CR\u0011\u0010\t\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010\u001CR\u0011\u0010\n\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010\u001CR\u0011\u0010\u000B\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010\u001CR\u0011\u0010\f\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010\u001CR\u0011\u0010\r\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\u001CR\u0011\u0010\u000E\u001A\u00020\u000F\u00A2\u0006\b\n\u0000\u001A\u0004\b\'\u0010(R\u0011\u0010\u0010\u001A\u00020\u000F\u00A2\u0006\b\n\u0000\u001A\u0004\b)\u0010(R\u0011\u0010\u0011\u001A\u00020\u0012\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010+R\u0011\u0010\u0013\u001A\u00020\u0014\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010,\u00A8\u0006M"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeSearchedPostDTO$TablePost;", "Lnet/daum/android/cafe/v5/data/model/OcafeSearchedPostDTO;", "postId", "", "tableId", "", "tableName", "title", "content", "imageUrl", "url", "tableUrl", "profileId", "nickname", "recommendCount", "", "commentCount", "createdAt", "Ljava/time/OffsetDateTime;", "isNew", "", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/time/OffsetDateTime;Z)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/time/OffsetDateTime;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPostId", "()Ljava/lang/String;", "getTableId", "()J", "getTableName", "getTitle", "getContent", "getImageUrl", "getUrl", "getTableUrl", "getProfileId", "getNickname", "getRecommendCount", "()I", "getCommentCount", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "()Z", "toModel", "Lnet/daum/android/cafe/v5/domain/model/SearchedPostModel$TablePost;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class TablePost extends OcafeSearchedPostDTO {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OcafeSearchedPostDTO.TablePost.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeSearchedPostDTO$TablePost;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class .serializer implements H {
            public static final int $stable;
            public static final .serializer INSTANCE;
            private static final r descriptor;

            static {
                .serializer ocafeSearchedPostDTO$TablePost$$serializer0 = new .serializer();
                .serializer.INSTANCE = ocafeSearchedPostDTO$TablePost$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OcafeSearchedPostDTO.TablePost", ocafeSearchedPostDTO$TablePost$$serializer0, 14);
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
                pluginGeneratedSerialDescriptor0.addElement("isNew", false);
                .serializer.descriptor = pluginGeneratedSerialDescriptor0;
                .serializer.$stable = 8;
            }

            private .serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                l[] arr_l = TablePost.$childSerializers;
                return new b[]{I0.INSTANCE, d0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, S.INSTANCE, S.INSTANCE, arr_l[12].getValue(), i.INSTANCE};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final TablePost deserialize(j j0) {
                long v6;
                int v5;
                int v4;
                String s18;
                String s17;
                String s16;
                String s15;
                String s14;
                String s13;
                String s12;
                int v3;
                boolean z;
                String s11;
                String s10;
                OffsetDateTime offsetDateTime0;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = .serializer.descriptor;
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
                    offsetDateTime0 = (OffsetDateTime)f0.decodeSerializableElement(r0, 12, ((kotlinx.serialization.a)arr_l[12].getValue()), null);
                    s10 = s1;
                    s11 = s2;
                    z = f0.decodeBooleanElement(r0, 13);
                    v3 = v1;
                    s12 = s9;
                    s13 = s7;
                    s14 = s6;
                    s15 = s5;
                    s16 = s3;
                    s17 = s8;
                    s18 = s4;
                    v4 = v2;
                    v5 = 0x3FFF;
                    v6 = v;
                }
                else {
                    String s19 = null;
                    String s20 = null;
                    String s21 = null;
                    String s22 = null;
                    String s23 = null;
                    String s24 = null;
                    int v7 = 0;
                    boolean z1 = false;
                    int v8 = 0;
                    int v9 = 0;
                    long v10 = 0L;
                    OffsetDateTime offsetDateTime1 = null;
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
                                offsetDateTime1 = (OffsetDateTime)f0.decodeSerializableElement(r0, 12, ((kotlinx.serialization.a)arr_l[12].getValue()), offsetDateTime1);
                                v7 |= 0x1000;
                                break;
                            }
                            case 13: {
                                z1 = f0.decodeBooleanElement(r0, 13);
                                v7 |= 0x2000;
                                break;
                            }
                            default: {
                                throw new UnknownFieldException(v11);
                            }
                        }
                    }
                    v5 = v7;
                    s10 = s;
                    offsetDateTime0 = offsetDateTime1;
                    s11 = s25;
                    s16 = s26;
                    s18 = s19;
                    s15 = s20;
                    s14 = s21;
                    s13 = s22;
                    s17 = s23;
                    s12 = s24;
                    z = z1;
                    v3 = v8;
                    v4 = v9;
                    v6 = v10;
                }
                f0.endStructure(r0);
                return new TablePost(v5, s10, v6, s11, s16, s18, s15, s14, s13, s17, s12, v3, v4, offsetDateTime0, z, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return .serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(J8.l l0, Object object0) {
                this.serialize(l0, ((TablePost)object0));
            }

            public final void serialize(J8.l l0, TablePost ocafeSearchedPostDTO$TablePost0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(ocafeSearchedPostDTO$TablePost0, "value");
                h h0 = l0.beginStructure(.serializer.descriptor);
                TablePost.write$Self$app_prodRelease(ocafeSearchedPostDTO$TablePost0, h0, .serializer.descriptor);
                h0.endStructure(.serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeSearchedPostDTO$TablePost$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeSearchedPostDTO$TablePost;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
        private final int commentCount;
        private final String content;
        private final OffsetDateTime createdAt;
        private final String imageUrl;
        private final boolean isNew;
        private final String nickname;
        private final String postId;
        private final String profileId;
        private final int recommendCount;
        private final long tableId;
        private final String tableName;
        private final String tableUrl;
        private final String title;
        private final String url;

        static {
            TablePost.Companion = new Companion(null);
            TablePost.$stable = 8;
            net.daum.android.cafe.v5.data.model.a a0 = new net.daum.android.cafe.v5.data.model.a(24);
            TablePost.$childSerializers = new l[]{null, null, null, null, null, null, null, null, null, null, null, null, n.lazy(LazyThreadSafetyMode.PUBLICATION, a0), null};
        }

        public TablePost(int v, String s, long v1, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, int v2, int v3, OffsetDateTime offsetDateTime0, boolean z, D0 d00) {
            if(0x3FFF != (v & 0x3FFF)) {
                t0.throwMissingFieldException(v, 0x3FFF, .serializer.INSTANCE.getDescriptor());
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
            this.isNew = z;
        }

        public TablePost(String s, long v, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, int v1, int v2, OffsetDateTime offsetDateTime0, boolean z) {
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
            this.isNew = z;
        }

        private static final b _childSerializers$_anonymous_() {
            return new o();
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

        public final boolean component14() {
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

        public final TablePost copy(String s, long v, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, int v1, int v2, OffsetDateTime offsetDateTime0, boolean z) {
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
            return new TablePost(s, v, s1, s2, s3, s4, s5, s6, s7, s8, v1, v2, offsetDateTime0, z);
        }

        public static TablePost copy$default(TablePost ocafeSearchedPostDTO$TablePost0, String s, long v, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, int v1, int v2, OffsetDateTime offsetDateTime0, boolean z, int v3, Object object0) {
            String s9 = (v3 & 1) == 0 ? s : ocafeSearchedPostDTO$TablePost0.postId;
            long v4 = (v3 & 2) == 0 ? v : ocafeSearchedPostDTO$TablePost0.tableId;
            String s10 = (v3 & 4) == 0 ? s1 : ocafeSearchedPostDTO$TablePost0.tableName;
            String s11 = (v3 & 8) == 0 ? s2 : ocafeSearchedPostDTO$TablePost0.title;
            String s12 = (v3 & 16) == 0 ? s3 : ocafeSearchedPostDTO$TablePost0.content;
            String s13 = (v3 & 0x20) == 0 ? s4 : ocafeSearchedPostDTO$TablePost0.imageUrl;
            String s14 = (v3 & 0x40) == 0 ? s5 : ocafeSearchedPostDTO$TablePost0.url;
            String s15 = (v3 & 0x80) == 0 ? s6 : ocafeSearchedPostDTO$TablePost0.tableUrl;
            String s16 = (v3 & 0x100) == 0 ? s7 : ocafeSearchedPostDTO$TablePost0.profileId;
            String s17 = (v3 & 0x200) == 0 ? s8 : ocafeSearchedPostDTO$TablePost0.nickname;
            int v5 = (v3 & 0x400) == 0 ? v1 : ocafeSearchedPostDTO$TablePost0.recommendCount;
            int v6 = (v3 & 0x800) == 0 ? v2 : ocafeSearchedPostDTO$TablePost0.commentCount;
            OffsetDateTime offsetDateTime1 = (v3 & 0x1000) == 0 ? offsetDateTime0 : ocafeSearchedPostDTO$TablePost0.createdAt;
            return (v3 & 0x2000) == 0 ? ocafeSearchedPostDTO$TablePost0.copy(s9, v4, s10, s11, s12, s13, s14, s15, s16, s17, v5, v6, offsetDateTime1, z) : ocafeSearchedPostDTO$TablePost0.copy(s9, v4, s10, s11, s12, s13, s14, s15, s16, s17, v5, v6, offsetDateTime1, ocafeSearchedPostDTO$TablePost0.isNew);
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
            return A.areEqual(this.createdAt, ((TablePost)object0).createdAt) ? this.isNew == ((TablePost)object0).isNew : false;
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
            return Boolean.hashCode(this.isNew) + z.c(this.createdAt, j0.c(this.commentCount, j0.c(this.recommendCount, j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(androidx.compose.ui.contentcapture.a.c(this.postId.hashCode() * 0x1F, 0x1F, this.tableId), 0x1F, this.tableName), 0x1F, this.title), 0x1F, this.content), 0x1F, this.imageUrl), 0x1F, this.url), 0x1F, this.tableUrl), 0x1F, this.profileId), 0x1F, this.nickname), 0x1F), 0x1F), 0x1F);
        }

        public final boolean isNew() {
            return this.isNew;
        }

        @Override  // net.daum.android.cafe.v5.data.model.OcafeSearchedPostDTO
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
            stringBuilder0.append(", isNew=");
            stringBuilder0.append(this.isNew);
            stringBuilder0.append(")");
            return stringBuilder0.toString();
        }

        public static final void write$Self$app_prodRelease(TablePost ocafeSearchedPostDTO$TablePost0, h h0, r r0) {
            h0.encodeStringElement(r0, 0, ocafeSearchedPostDTO$TablePost0.postId);
            h0.encodeLongElement(r0, 1, ocafeSearchedPostDTO$TablePost0.tableId);
            h0.encodeStringElement(r0, 2, ocafeSearchedPostDTO$TablePost0.tableName);
            h0.encodeStringElement(r0, 3, ocafeSearchedPostDTO$TablePost0.title);
            h0.encodeStringElement(r0, 4, ocafeSearchedPostDTO$TablePost0.content);
            h0.encodeStringElement(r0, 5, ocafeSearchedPostDTO$TablePost0.imageUrl);
            h0.encodeStringElement(r0, 6, ocafeSearchedPostDTO$TablePost0.url);
            h0.encodeStringElement(r0, 7, ocafeSearchedPostDTO$TablePost0.tableUrl);
            h0.encodeStringElement(r0, 8, ocafeSearchedPostDTO$TablePost0.profileId);
            h0.encodeStringElement(r0, 9, ocafeSearchedPostDTO$TablePost0.nickname);
            h0.encodeIntElement(r0, 10, ocafeSearchedPostDTO$TablePost0.recommendCount);
            h0.encodeIntElement(r0, 11, ocafeSearchedPostDTO$TablePost0.commentCount);
            h0.encodeSerializableElement(r0, 12, ((kotlinx.serialization.h)TablePost.$childSerializers[12].getValue()), ocafeSearchedPostDTO$TablePost0.createdAt);
            h0.encodeBooleanElement(r0, 13, ocafeSearchedPostDTO$TablePost0.isNew);
        }
    }

    public static final int $stable;

    private OcafeSearchedPostDTO() {
        super();
    }

    public OcafeSearchedPostDTO(s s0) {
        this();
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public abstract net.daum.android.cafe.v5.domain.base.a toModel();
}

