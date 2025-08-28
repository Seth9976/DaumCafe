package com.kakao.kandinsky.launcher;

import I8.a;
import J8.h;
import J8.j;
import J8.l;
import androidx.compose.animation.j0;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.G0;
import kotlin.collections.h0;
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
import kotlinx.serialization.internal.X;
import kotlinx.serialization.internal.i;
import t7.o;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\'\b\u0087\b\u0018\u0000 A2\u00020\u0001:\u0002BABw\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0004\u0012\u0016\b\u0002\u0010\t\u001A\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006\u0012\b\b\u0002\u0010\n\u001A\u00020\u0007\u0012\b\b\u0002\u0010\u000B\u001A\u00020\u0002\u0012\u0014\b\u0002\u0010\f\u001A\u000E\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u000E\b\u0002\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u000E0\r\u0012\b\b\u0002\u0010\u0010\u001A\u00020\u0007\u00A2\u0006\u0004\b\u0011\u0010\u0012B\u0085\u0001\b\u0011\u0012\u0006\u0010\u0013\u001A\u00020\u0004\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0016\u0010\t\u001A\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0006\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000B\u001A\u00020\u0002\u0012\u0014\u0010\f\u001A\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006\u0012\u000E\u0010\u000F\u001A\n\u0012\u0004\u0012\u00020\u000E\u0018\u00010\r\u0012\b\u0010\u0010\u001A\u0004\u0018\u00010\u0007\u0012\b\u0010\u0015\u001A\u0004\u0018\u00010\u0014\u00A2\u0006\u0004\b\u0011\u0010\u0016J(\u0010\u001F\u001A\u00020\u001C2\u0006\u0010\u0017\u001A\u00020\u00002\u0006\u0010\u0019\u001A\u00020\u00182\u0006\u0010\u001B\u001A\u00020\u001AH\u00C1\u0001\u00A2\u0006\u0004\b\u001D\u0010\u001EJ\u0010\u0010 \u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b \u0010!J\u0010\u0010\"\u001A\u00020\u0004H\u00C6\u0003\u00A2\u0006\u0004\b\"\u0010#J\u001E\u0010$\u001A\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H\u00C6\u0003\u00A2\u0006\u0004\b$\u0010%J\u0010\u0010&\u001A\u00020\u0007H\u00C6\u0003\u00A2\u0006\u0004\b&\u0010\'J\u0010\u0010(\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b(\u0010!J\u001C\u0010)\u001A\u000E\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006H\u00C6\u0003\u00A2\u0006\u0004\b)\u0010%J\u0016\u0010*\u001A\b\u0012\u0004\u0012\u00020\u000E0\rH\u00C6\u0003\u00A2\u0006\u0004\b*\u0010+J\u0010\u0010,\u001A\u00020\u0007H\u00C6\u0003\u00A2\u0006\u0004\b,\u0010\'J\u0080\u0001\u0010-\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u00042\u0016\b\u0002\u0010\t\u001A\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00062\b\b\u0002\u0010\n\u001A\u00020\u00072\b\b\u0002\u0010\u000B\u001A\u00020\u00022\u0014\b\u0002\u0010\f\u001A\u000E\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u00062\u000E\b\u0002\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u000E0\r2\b\b\u0002\u0010\u0010\u001A\u00020\u0007H\u00C6\u0001\u00A2\u0006\u0004\b-\u0010.J\u0010\u0010/\u001A\u00020\u0007H\u00D6\u0001\u00A2\u0006\u0004\b/\u0010\'J\u0010\u00100\u001A\u00020\u0004H\u00D6\u0001\u00A2\u0006\u0004\b0\u0010#J\u001A\u00102\u001A\u00020\u00022\b\u00101\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003\u00A2\u0006\u0004\b2\u00103R\u0017\u0010\u0003\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u00104\u001A\u0004\b5\u0010!R\u0017\u0010\u0005\u001A\u00020\u00048\u0006\u00A2\u0006\f\n\u0004\b\u0005\u00106\u001A\u0004\b7\u0010#R%\u0010\t\u001A\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00068\u0006\u00A2\u0006\f\n\u0004\b\t\u00108\u001A\u0004\b9\u0010%R\u0017\u0010\n\u001A\u00020\u00078\u0006\u00A2\u0006\f\n\u0004\b\n\u0010:\u001A\u0004\b;\u0010\'R\u0017\u0010\u000B\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u000B\u00104\u001A\u0004\b<\u0010!R#\u0010\f\u001A\u000E\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u00068\u0006\u00A2\u0006\f\n\u0004\b\f\u00108\u001A\u0004\b=\u0010%R\u001D\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u000E0\r8\u0006\u00A2\u0006\f\n\u0004\b\u000F\u0010>\u001A\u0004\b?\u0010+R\u0017\u0010\u0010\u001A\u00020\u00078\u0006\u00A2\u0006\f\n\u0004\b\u0010\u0010:\u001A\u0004\b@\u0010\'\u00A8\u0006C"}, d2 = {"Lcom/kakao/kandinsky/launcher/KandinskyInput;", "", "", "allowGenerateBitmap", "", "index", "", "", "Lcom/kakao/kandinsky/history/KPhotoKey;", "selectedItems", "defaultSignature", "allowSystemFont", "fontResources", "", "Lcom/kakao/kandinsky/launcher/KandinskyMenu;", "menu", "referrer", "<init>", "(ZILjava/util/Map;Ljava/lang/String;ZLjava/util/Map;Ljava/util/List;Ljava/lang/String;)V", "seen1", "Lkotlinx/serialization/internal/D0;", "serializationConstructorMarker", "(IZILjava/util/Map;Ljava/lang/String;ZLjava/util/Map;Ljava/util/List;Ljava/lang/String;Lkotlinx/serialization/internal/D0;)V", "self", "LJ8/h;", "output", "Lkotlinx/serialization/descriptors/r;", "serialDesc", "Lkotlin/L;", "write$Self$kandinsky_release", "(Lcom/kakao/kandinsky/launcher/KandinskyInput;LJ8/h;Lkotlinx/serialization/descriptors/r;)V", "write$Self", "component1", "()Z", "component2", "()I", "component3", "()Ljava/util/Map;", "component4", "()Ljava/lang/String;", "component5", "component6", "component7", "()Ljava/util/List;", "component8", "copy", "(ZILjava/util/Map;Ljava/lang/String;ZLjava/util/Map;Ljava/util/List;Ljava/lang/String;)Lcom/kakao/kandinsky/launcher/KandinskyInput;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getAllowGenerateBitmap", "I", "getIndex", "Ljava/util/Map;", "getSelectedItems", "Ljava/lang/String;", "getDefaultSignature", "getAllowSystemFont", "getFontResources", "Ljava/util/List;", "getMenu", "getReferrer", "Companion", "$serializer", "kandinsky_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
@g
public final class KandinskyInput {
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001A\u0010\u0007\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000B\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\tHÖ\u0001¢\u0006\u0004\b\u000B\u0010\fJ \u0010\u0011\u001A\u00020\u00102\u0006\u0010\u000E\u001A\u00020\r2\u0006\u0010\u000F\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001A\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001A\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/kakao/kandinsky/launcher/KandinskyInput.$serializer", "Lkotlinx/serialization/internal/H;", "Lcom/kakao/kandinsky/launcher/KandinskyInput;", "<init>", "()V", "", "Lkotlinx/serialization/b;", "childSerializers", "()[Lkotlinx/serialization/b;", "LJ8/j;", "decoder", "deserialize", "(LJ8/j;)Lcom/kakao/kandinsky/launcher/KandinskyInput;", "LJ8/l;", "encoder", "value", "Lkotlin/L;", "serialize", "(LJ8/l;Lcom/kakao/kandinsky/launcher/KandinskyInput;)V", "Lkotlinx/serialization/descriptors/r;", "getDescriptor", "()Lkotlinx/serialization/descriptors/r;", "descriptor", "kandinsky_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final PluginGeneratedSerialDescriptor descriptor;

        static {
            .serializer kandinskyInput$$serializer0 = new .serializer();
            .serializer.INSTANCE = kandinskyInput$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("com.kakao.kandinsky.launcher.KandinskyInput", kandinskyInput$$serializer0, 8);
            pluginGeneratedSerialDescriptor0.addElement("allowGenerateBitmap", true);
            pluginGeneratedSerialDescriptor0.addElement("index", true);
            pluginGeneratedSerialDescriptor0.addElement("selectedItems", true);
            pluginGeneratedSerialDescriptor0.addElement("defaultSignature", true);
            pluginGeneratedSerialDescriptor0.addElement("allowSystemFont", true);
            pluginGeneratedSerialDescriptor0.addElement("fontResources", true);
            pluginGeneratedSerialDescriptor0.addElement("menu", true);
            pluginGeneratedSerialDescriptor0.addElement("referrer", true);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] childSerializers() {
            b[] arr_b = KandinskyInput.$childSerializers;
            return new b[]{i.INSTANCE, S.INSTANCE, arr_b[2], I0.INSTANCE, i.INSTANCE, arr_b[5], arr_b[6], I0.INSTANCE};
        }

        public KandinskyInput deserialize(j j0) {
            int v2;
            Map map3;
            Map map2;
            int v1;
            boolean z3;
            String s2;
            String s1;
            boolean z2;
            List list0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = this.getDescriptor();
            J8.f f0 = j0.beginStructure(r0);
            b[] arr_b = KandinskyInput.$childSerializers;
            if(f0.decodeSequentially()) {
                boolean z = f0.decodeBooleanElement(r0, 0);
                int v = f0.decodeIntElement(r0, 1);
                Map map0 = (Map)f0.decodeSerializableElement(r0, 2, arr_b[2], null);
                String s = f0.decodeStringElement(r0, 3);
                boolean z1 = f0.decodeBooleanElement(r0, 4);
                Map map1 = (Map)f0.decodeSerializableElement(r0, 5, arr_b[5], null);
                list0 = (List)f0.decodeSerializableElement(r0, 6, arr_b[6], null);
                z2 = z;
                s1 = f0.decodeStringElement(r0, 7);
                s2 = s;
                z3 = z1;
                v1 = 0xFF;
                map2 = map1;
                map3 = map0;
                v2 = v;
            }
            else {
                boolean z4 = false;
                int v3 = 0;
                int v4 = 0;
                List list1 = null;
                Map map4 = null;
                String s3 = null;
                String s4 = null;
                Map map5 = null;
                boolean z5 = false;
                boolean z6 = true;
                while(z6) {
                    int v5 = f0.decodeElementIndex(r0);
                    switch(v5) {
                        case -1: {
                            z6 = false;
                            break;
                        }
                        case 0: {
                            v3 |= 1;
                            z4 = f0.decodeBooleanElement(r0, 0);
                            break;
                        }
                        case 1: {
                            v4 = f0.decodeIntElement(r0, 1);
                            v3 |= 2;
                            break;
                        }
                        case 2: {
                            map4 = (Map)f0.decodeSerializableElement(r0, 2, arr_b[2], map4);
                            v3 |= 4;
                            break;
                        }
                        case 3: {
                            s3 = f0.decodeStringElement(r0, 3);
                            v3 |= 8;
                            break;
                        }
                        case 4: {
                            z5 = f0.decodeBooleanElement(r0, 4);
                            v3 |= 16;
                            break;
                        }
                        case 5: {
                            map5 = (Map)f0.decodeSerializableElement(r0, 5, arr_b[5], map5);
                            v3 |= 0x20;
                            break;
                        }
                        case 6: {
                            list1 = (List)f0.decodeSerializableElement(r0, 6, arr_b[6], list1);
                            v3 |= 0x40;
                            break;
                        }
                        case 7: {
                            s4 = f0.decodeStringElement(r0, 7);
                            v3 |= 0x80;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v5);
                        }
                    }
                }
                z2 = z4;
                list0 = list1;
                map2 = map5;
                z3 = z5;
                v1 = v3;
                v2 = v4;
                map3 = map4;
                s2 = s3;
                s1 = s4;
            }
            f0.endStructure(r0);
            return new KandinskyInput(v1, z2, v2, map3, s2, z3, map2, list0, s1, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        @Override  // kotlinx.serialization.internal.H
        public r getDescriptor() {
            return .serializer.descriptor;
        }

        public void serialize(l l0, KandinskyInput kandinskyInput0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(kandinskyInput0, "value");
            r r0 = this.getDescriptor();
            h h0 = l0.beginStructure(r0);
            KandinskyInput.write$Self$kandinsky_release(kandinskyInput0, h0, r0);
            h0.endStructure(r0);
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((KandinskyInput)object0));
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/kandinsky/launcher/KandinskyInput$Companion;", "", "<init>", "()V", "Lkotlinx/serialization/b;", "Lcom/kakao/kandinsky/launcher/KandinskyInput;", "serializer", "()Lkotlinx/serialization/b;", "kandinsky_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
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

    private static final b[] $childSerializers;
    public static final int $stable;
    public static final Companion Companion;
    private final boolean allowGenerateBitmap;
    private final boolean allowSystemFont;
    private final String defaultSignature;
    private final Map fontResources;
    private final int index;
    private final List menu;
    private final String referrer;
    private final Map selectedItems;

    static {
        KandinskyInput.Companion = new Companion(null);
        KandinskyInput.$stable = 8;
        b b0 = a.getNullable(o.a);
        KandinskyInput.$childSerializers = new b[]{null, null, new X(I0.INSTANCE, b0), null, null, new X(I0.INSTANCE, S.INSTANCE), new kotlinx.serialization.internal.f(KandinskyMenu.Companion.serializer()), null};
    }

    public KandinskyInput() {
        this(false, 0, null, null, false, null, null, null, 0xFF, null);
    }

    @f
    public KandinskyInput(int v, boolean z, int v1, Map map0, String s, boolean z1, Map map1, List list0, String s1, D0 d00) {
        super();
        this.allowGenerateBitmap = (v & 1) == 0 ? false : z;
        this.index = (v & 2) == 0 ? 0 : v1;
        this.selectedItems = (v & 4) == 0 ? G0.emptyMap() : map0;
        this.defaultSignature = (v & 8) == 0 ? "" : s;
        this.allowSystemFont = (v & 16) == 0 ? true : z1;
        this.fontResources = (v & 0x20) == 0 ? G0.emptyMap() : map1;
        this.menu = (v & 0x40) == 0 ? h0.emptyList() : list0;
        if((v & 0x80) == 0) {
            this.referrer = "";
            return;
        }
        this.referrer = s1;
    }

    public KandinskyInput(boolean z, int v, Map map0, String s, boolean z1, Map map1, List list0, String s1) {
        A.checkNotNullParameter(map0, "selectedItems");
        A.checkNotNullParameter(s, "defaultSignature");
        A.checkNotNullParameter(map1, "fontResources");
        A.checkNotNullParameter(list0, "menu");
        A.checkNotNullParameter(s1, "referrer");
        super();
        this.allowGenerateBitmap = z;
        this.index = v;
        this.selectedItems = map0;
        this.defaultSignature = s;
        this.allowSystemFont = z1;
        this.fontResources = map1;
        this.menu = list0;
        this.referrer = s1;
    }

    public KandinskyInput(boolean z, int v, Map map0, String s, boolean z1, Map map1, List list0, String s1, int v1, s s2) {
        Map map2 = (v1 & 4) == 0 ? map0 : G0.emptyMap();
        String s3 = "";
        Map map3 = (v1 & 0x20) == 0 ? map1 : G0.emptyMap();
        List list1 = (v1 & 0x40) == 0 ? list0 : h0.emptyList();
        if((v1 & 0x80) == 0) {
            s3 = s1;
        }
        this(((v1 & 1) == 0 ? z : false), ((v1 & 2) == 0 ? v : 0), map2, ((v1 & 8) == 0 ? s : ""), ((v1 & 16) == 0 ? z1 : true), map3, list1, s3);
    }

    public final boolean component1() {
        return this.allowGenerateBitmap;
    }

    public final int component2() {
        return this.index;
    }

    public final Map component3() {
        return this.selectedItems;
    }

    public final String component4() {
        return this.defaultSignature;
    }

    public final boolean component5() {
        return this.allowSystemFont;
    }

    public final Map component6() {
        return this.fontResources;
    }

    public final List component7() {
        return this.menu;
    }

    public final String component8() {
        return this.referrer;
    }

    public final KandinskyInput copy(boolean z, int v, Map map0, String s, boolean z1, Map map1, List list0, String s1) {
        A.checkNotNullParameter(map0, "selectedItems");
        A.checkNotNullParameter(s, "defaultSignature");
        A.checkNotNullParameter(map1, "fontResources");
        A.checkNotNullParameter(list0, "menu");
        A.checkNotNullParameter(s1, "referrer");
        return new KandinskyInput(z, v, map0, s, z1, map1, list0, s1);
    }

    public static KandinskyInput copy$default(KandinskyInput kandinskyInput0, boolean z, int v, Map map0, String s, boolean z1, Map map1, List list0, String s1, int v1, Object object0) {
        boolean z2 = (v1 & 1) == 0 ? z : kandinskyInput0.allowGenerateBitmap;
        int v2 = (v1 & 2) == 0 ? v : kandinskyInput0.index;
        Map map2 = (v1 & 4) == 0 ? map0 : kandinskyInput0.selectedItems;
        String s2 = (v1 & 8) == 0 ? s : kandinskyInput0.defaultSignature;
        boolean z3 = (v1 & 16) == 0 ? z1 : kandinskyInput0.allowSystemFont;
        Map map3 = (v1 & 0x20) == 0 ? map1 : kandinskyInput0.fontResources;
        List list1 = (v1 & 0x40) == 0 ? list0 : kandinskyInput0.menu;
        return (v1 & 0x80) == 0 ? kandinskyInput0.copy(z2, v2, map2, s2, z3, map3, list1, s1) : kandinskyInput0.copy(z2, v2, map2, s2, z3, map3, list1, kandinskyInput0.referrer);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof KandinskyInput)) {
            return false;
        }
        if(this.allowGenerateBitmap != ((KandinskyInput)object0).allowGenerateBitmap) {
            return false;
        }
        if(this.index != ((KandinskyInput)object0).index) {
            return false;
        }
        if(!A.areEqual(this.selectedItems, ((KandinskyInput)object0).selectedItems)) {
            return false;
        }
        if(!A.areEqual(this.defaultSignature, ((KandinskyInput)object0).defaultSignature)) {
            return false;
        }
        if(this.allowSystemFont != ((KandinskyInput)object0).allowSystemFont) {
            return false;
        }
        if(!A.areEqual(this.fontResources, ((KandinskyInput)object0).fontResources)) {
            return false;
        }
        return A.areEqual(this.menu, ((KandinskyInput)object0).menu) ? A.areEqual(this.referrer, ((KandinskyInput)object0).referrer) : false;
    }

    public final boolean getAllowGenerateBitmap() {
        return this.allowGenerateBitmap;
    }

    public final boolean getAllowSystemFont() {
        return this.allowSystemFont;
    }

    public final String getDefaultSignature() {
        return this.defaultSignature;
    }

    public final Map getFontResources() {
        return this.fontResources;
    }

    public final int getIndex() {
        return this.index;
    }

    public final List getMenu() {
        return this.menu;
    }

    public final String getReferrer() {
        return this.referrer;
    }

    public final Map getSelectedItems() {
        return this.selectedItems;
    }

    @Override
    public int hashCode() {
        return this.referrer.hashCode() + j0.i(this.menu, (this.fontResources.hashCode() + j0.f(j0.e((this.selectedItems.hashCode() + j0.c(this.index, Boolean.hashCode(this.allowGenerateBitmap) * 0x1F, 0x1F)) * 0x1F, 0x1F, this.defaultSignature), 0x1F, this.allowSystemFont)) * 0x1F, 0x1F);
    }

    @Override
    public String toString() {
        return "KandinskyInput(allowGenerateBitmap=" + this.allowGenerateBitmap + ", index=" + this.index + ", selectedItems=" + this.selectedItems + ", defaultSignature=" + this.defaultSignature + ", allowSystemFont=" + this.allowSystemFont + ", fontResources=" + this.fontResources + ", menu=" + this.menu + ", referrer=" + this.referrer + ")";
    }

    public static final void write$Self$kandinsky_release(KandinskyInput kandinskyInput0, h h0, r r0) {
        b[] arr_b = KandinskyInput.$childSerializers;
        if(h0.shouldEncodeElementDefault(r0, 0) || kandinskyInput0.allowGenerateBitmap) {
            h0.encodeBooleanElement(r0, 0, kandinskyInput0.allowGenerateBitmap);
        }
        if(h0.shouldEncodeElementDefault(r0, 1) || kandinskyInput0.index != 0) {
            h0.encodeIntElement(r0, 1, kandinskyInput0.index);
        }
        if(h0.shouldEncodeElementDefault(r0, 2)) {
            h0.encodeSerializableElement(r0, 2, arr_b[2], kandinskyInput0.selectedItems);
        }
        else {
            Map map0 = G0.emptyMap();
            if(!A.areEqual(kandinskyInput0.selectedItems, map0)) {
                h0.encodeSerializableElement(r0, 2, arr_b[2], kandinskyInput0.selectedItems);
            }
        }
        if(h0.shouldEncodeElementDefault(r0, 3) || !A.areEqual(kandinskyInput0.defaultSignature, "")) {
            h0.encodeStringElement(r0, 3, kandinskyInput0.defaultSignature);
        }
        if(h0.shouldEncodeElementDefault(r0, 4) || !kandinskyInput0.allowSystemFont) {
            h0.encodeBooleanElement(r0, 4, kandinskyInput0.allowSystemFont);
        }
        if(h0.shouldEncodeElementDefault(r0, 5)) {
            h0.encodeSerializableElement(r0, 5, arr_b[5], kandinskyInput0.fontResources);
        }
        else {
            Map map1 = G0.emptyMap();
            if(!A.areEqual(kandinskyInput0.fontResources, map1)) {
                h0.encodeSerializableElement(r0, 5, arr_b[5], kandinskyInput0.fontResources);
            }
        }
        if(h0.shouldEncodeElementDefault(r0, 6) || !A.areEqual(kandinskyInput0.menu, h0.emptyList())) {
            h0.encodeSerializableElement(r0, 6, arr_b[6], kandinskyInput0.menu);
        }
        if(h0.shouldEncodeElementDefault(r0, 7) || !A.areEqual(kandinskyInput0.referrer, "")) {
            h0.encodeStringElement(r0, 7, kandinskyInput0.referrer);
        }
    }
}

