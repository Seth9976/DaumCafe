package com.kakao.kandinsky.text.contract;

import O.i;
import O.l;
import O.r;
import android.graphics.Matrix;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.core.kdphoto.Text;
import com.kakao.kandinsky.core.kdphoto.TextData;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\r\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000B\f\r\u000E\u0082\u0001\r\u000F\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001A\u001B¨\u0006\u001C"}, d2 = {"Lcom/kakao/kandinsky/text/contract/TextIntent;", "", "Cancel", "ChangeModeToControl", "ChangeModeToInput", "Confirm", "Init", "MoveSelectDeco", "RemoveAllDeco", "RemoveSelectDeco", "ScaleNRotateSelectDeco", "SelectDecoText", "UpdateContentBounds", "UpdatePhoto", "UpdateTextData", "Lcom/kakao/kandinsky/text/contract/TextIntent$Cancel;", "Lcom/kakao/kandinsky/text/contract/TextIntent$ChangeModeToControl;", "Lcom/kakao/kandinsky/text/contract/TextIntent$ChangeModeToInput;", "Lcom/kakao/kandinsky/text/contract/TextIntent$Confirm;", "Lcom/kakao/kandinsky/text/contract/TextIntent$Init;", "Lcom/kakao/kandinsky/text/contract/TextIntent$MoveSelectDeco;", "Lcom/kakao/kandinsky/text/contract/TextIntent$RemoveAllDeco;", "Lcom/kakao/kandinsky/text/contract/TextIntent$RemoveSelectDeco;", "Lcom/kakao/kandinsky/text/contract/TextIntent$ScaleNRotateSelectDeco;", "Lcom/kakao/kandinsky/text/contract/TextIntent$SelectDecoText;", "Lcom/kakao/kandinsky/text/contract/TextIntent$UpdateContentBounds;", "Lcom/kakao/kandinsky/text/contract/TextIntent$UpdatePhoto;", "Lcom/kakao/kandinsky/text/contract/TextIntent$UpdateTextData;", "text_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface TextIntent {
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001A\u00020\bHÖ\u0001J\t\u0010\t\u001A\u00020\nHÖ\u0001¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/text/contract/TextIntent$Cancel;", "Lcom/kakao/kandinsky/text/contract/TextIntent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "text_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Cancel implements TextIntent {
        public static final int $stable;
        public static final Cancel INSTANCE;

        static {
            Cancel.INSTANCE = new Cancel();
        }

        private Cancel() {
            super();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof Cancel;
        }

        @Override
        public int hashCode() {
            return 0xA4E2D16E;
        }

        @Override
        public String toString() {
            return "Cancel";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001A\u00020\bHÖ\u0001J\t\u0010\t\u001A\u00020\nHÖ\u0001¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/text/contract/TextIntent$ChangeModeToControl;", "Lcom/kakao/kandinsky/text/contract/TextIntent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "text_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ChangeModeToControl implements TextIntent {
        public static final int $stable;
        public static final ChangeModeToControl INSTANCE;

        static {
            ChangeModeToControl.INSTANCE = new ChangeModeToControl();
        }

        private ChangeModeToControl() {
            super();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof ChangeModeToControl;
        }

        @Override
        public int hashCode() {
            return 0x63532FBB;
        }

        @Override
        public String toString() {
            return "ChangeModeToControl";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\u00032\b\u0010\n\u001A\u0004\u0018\u00010\u000BHÖ\u0003J\t\u0010\f\u001A\u00020\rHÖ\u0001J\t\u0010\u000E\u001A\u00020\u000FHÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/kakao/kandinsky/text/contract/TextIntent$ChangeModeToInput;", "Lcom/kakao/kandinsky/text/contract/TextIntent;", "new", "", "(Z)V", "getNew", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "text_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ChangeModeToInput implements TextIntent {
        public static final int $stable;
        private final boolean new;

        public ChangeModeToInput(boolean z) {
            super();
            this.new = z;
        }

        public final boolean component1() {
            return this.new;
        }

        public final ChangeModeToInput copy(boolean z) {
            return new ChangeModeToInput(z);
        }

        public static ChangeModeToInput copy$default(ChangeModeToInput textIntent$ChangeModeToInput0, boolean z, int v, Object object0) {
            if((v & 1) != 0) {
                z = textIntent$ChangeModeToInput0.new;
            }
            return textIntent$ChangeModeToInput0.copy(z);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof ChangeModeToInput ? this.new == ((ChangeModeToInput)object0).new : false;
        }

        public final boolean getNew() {
            return this.new;
        }

        @Override
        public int hashCode() {
            return Boolean.hashCode(this.new);
        }

        @Override
        public String toString() {
            return "ChangeModeToInput(new=" + this.new + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001A\u00020\bHÖ\u0001J\t\u0010\t\u001A\u00020\nHÖ\u0001¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/text/contract/TextIntent$Confirm;", "Lcom/kakao/kandinsky/text/contract/TextIntent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "text_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Confirm implements TextIntent {
        public static final int $stable;
        public static final Confirm INSTANCE;

        static {
            Confirm.INSTANCE = new Confirm();
        }

        private Confirm() {
            super();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof Confirm;
        }

        @Override
        public int hashCode() {
            return 257729100;
        }

        @Override
        public String toString() {
            return "Confirm";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0012\u0010\u0004\u001A\u000E\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\u0010\bJ\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\u0015\u0010\u000E\u001A\u000E\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J)\u0010\u000F\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\u0014\b\u0002\u0010\u0004\u001A\u000E\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0013\u0010\u0010\u001A\u00020\u00032\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0007HÖ\u0001J\t\u0010\u0014\u001A\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u001D\u0010\u0004\u001A\u000E\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/kakao/kandinsky/text/contract/TextIntent$Init;", "Lcom/kakao/kandinsky/text/contract/TextIntent;", "allowSystemFont", "", "fontResources", "", "", "", "(ZLjava/util/Map;)V", "getAllowSystemFont", "()Z", "getFontResources", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "toString", "text_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Init implements TextIntent {
        public static final int $stable = 8;
        private final boolean allowSystemFont;
        private final Map fontResources;

        public Init(boolean z, Map map0) {
            A.checkNotNullParameter(map0, "fontResources");
            super();
            this.allowSystemFont = z;
            this.fontResources = map0;
        }

        public final boolean component1() {
            return this.allowSystemFont;
        }

        public final Map component2() {
            return this.fontResources;
        }

        public final Init copy(boolean z, Map map0) {
            A.checkNotNullParameter(map0, "fontResources");
            return new Init(z, map0);
        }

        public static Init copy$default(Init textIntent$Init0, boolean z, Map map0, int v, Object object0) {
            if((v & 1) != 0) {
                z = textIntent$Init0.allowSystemFont;
            }
            if((v & 2) != 0) {
                map0 = textIntent$Init0.fontResources;
            }
            return textIntent$Init0.copy(z, map0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Init)) {
                return false;
            }
            return this.allowSystemFont == ((Init)object0).allowSystemFont ? A.areEqual(this.fontResources, ((Init)object0).fontResources) : false;
        }

        public final boolean getAllowSystemFont() {
            return this.allowSystemFont;
        }

        public final Map getFontResources() {
            return this.fontResources;
        }

        @Override
        public int hashCode() {
            return this.fontResources.hashCode() + Boolean.hashCode(this.allowSystemFont) * 0x1F;
        }

        @Override
        public String toString() {
            return "Init(allowSystemFont=" + this.allowSystemFont + ", fontResources=" + this.fontResources + ")";
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001A\u00020\u0004HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\n\u0010\u000BJ\'\u0010\u000F\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u0004HÆ\u0001ø\u0001\u0001¢\u0006\u0004\b\r\u0010\u000EJ\u0010\u0010\u0011\u001A\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001A\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001A\u0010\u0019\u001A\u00020\u00182\b\u0010\u0017\u001A\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001AR\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001B\u001A\u0004\b\u001C\u0010\tR\u001D\u0010\u0005\u001A\u00020\u00048\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u001D\u001A\u0004\b\u001E\u0010\u000B\u0082\u0002\u000B\n\u0002\b!\n\u0005\b¡\u001E0\u0001¨\u0006\u001F"}, d2 = {"Lcom/kakao/kandinsky/text/contract/TextIntent$MoveSelectDeco;", "Lcom/kakao/kandinsky/text/contract/TextIntent;", "Lcom/kakao/kandinsky/core/kdphoto/Text;", "text", "LO/i;", "offset", "<init>", "(Lcom/kakao/kandinsky/core/kdphoto/Text;JLkotlin/jvm/internal/s;)V", "component1", "()Lcom/kakao/kandinsky/core/kdphoto/Text;", "component2-F1C5BW0", "()J", "component2", "copy-Uv8p0NA", "(Lcom/kakao/kandinsky/core/kdphoto/Text;J)Lcom/kakao/kandinsky/text/contract/TextIntent$MoveSelectDeco;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/kakao/kandinsky/core/kdphoto/Text;", "getText", "J", "getOffset-F1C5BW0", "text_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class MoveSelectDeco implements TextIntent {
        public static final int $stable;
        private final long offset;
        private final Text text;

        private MoveSelectDeco(Text text0, long v) {
            A.checkNotNullParameter(text0, "text");
            super();
            this.text = text0;
            this.offset = v;
        }

        public MoveSelectDeco(Text text0, long v, s s0) {
            this(text0, v);
        }

        public final Text component1() {
            return this.text;
        }

        public final long component2-F1C5BW0() {
            return this.offset;
        }

        public final MoveSelectDeco copy-Uv8p0NA(Text text0, long v) {
            A.checkNotNullParameter(text0, "text");
            return new MoveSelectDeco(text0, v, null);
        }

        public static MoveSelectDeco copy-Uv8p0NA$default(MoveSelectDeco textIntent$MoveSelectDeco0, Text text0, long v, int v1, Object object0) {
            if((v1 & 1) != 0) {
                text0 = textIntent$MoveSelectDeco0.text;
            }
            if((v1 & 2) != 0) {
                v = textIntent$MoveSelectDeco0.offset;
            }
            return textIntent$MoveSelectDeco0.copy-Uv8p0NA(text0, v);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof MoveSelectDeco)) {
                return false;
            }
            return A.areEqual(this.text, ((MoveSelectDeco)object0).text) ? i.equals-impl0(this.offset, ((MoveSelectDeco)object0).offset) : false;
        }

        public final long getOffset-F1C5BW0() {
            return this.offset;
        }

        public final Text getText() {
            return this.text;
        }

        @Override
        public int hashCode() {
            return i.hashCode-impl(this.offset) + this.text.hashCode() * 0x1F;
        }

        @Override
        public String toString() {
            String s = i.toString-impl(this.offset);
            return "MoveSelectDeco(text=" + this.text + ", offset=" + s + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001A\u00020\bHÖ\u0001J\t\u0010\t\u001A\u00020\nHÖ\u0001¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/text/contract/TextIntent$RemoveAllDeco;", "Lcom/kakao/kandinsky/text/contract/TextIntent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "text_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class RemoveAllDeco implements TextIntent {
        public static final int $stable;
        public static final RemoveAllDeco INSTANCE;

        static {
            RemoveAllDeco.INSTANCE = new RemoveAllDeco();
        }

        private RemoveAllDeco() {
            super();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof RemoveAllDeco;
        }

        @Override
        public int hashCode() {
            return 0x1677D756;
        }

        @Override
        public String toString() {
            return "RemoveAllDeco";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/text/contract/TextIntent$RemoveSelectDeco;", "Lcom/kakao/kandinsky/text/contract/TextIntent;", "text", "Lcom/kakao/kandinsky/core/kdphoto/Text;", "(Lcom/kakao/kandinsky/core/kdphoto/Text;)V", "getText", "()Lcom/kakao/kandinsky/core/kdphoto/Text;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "text_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class RemoveSelectDeco implements TextIntent {
        public static final int $stable;
        private final Text text;

        public RemoveSelectDeco(Text text0) {
            A.checkNotNullParameter(text0, "text");
            super();
            this.text = text0;
        }

        public final Text component1() {
            return this.text;
        }

        public final RemoveSelectDeco copy(Text text0) {
            A.checkNotNullParameter(text0, "text");
            return new RemoveSelectDeco(text0);
        }

        public static RemoveSelectDeco copy$default(RemoveSelectDeco textIntent$RemoveSelectDeco0, Text text0, int v, Object object0) {
            if((v & 1) != 0) {
                text0 = textIntent$RemoveSelectDeco0.text;
            }
            return textIntent$RemoveSelectDeco0.copy(text0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof RemoveSelectDeco ? A.areEqual(this.text, ((RemoveSelectDeco)object0).text) : false;
        }

        public final Text getText() {
            return this.text;
        }

        @Override
        public int hashCode() {
            return this.text.hashCode();
        }

        @Override
        public String toString() {
            return "RemoveSelectDeco(text=" + this.text + ")";
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000BJ\u0016\u0010\u000E\u001A\u00020\u0004HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000F\u001A\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000F\u0010\u0010J1\u0010\u0013\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u0006HÆ\u0001ø\u0001\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0015\u001A\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001A\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001A\u0010\u001D\u001A\u00020\u001C2\b\u0010\u001B\u001A\u0004\u0018\u00010\u001AHÖ\u0003¢\u0006\u0004\b\u001D\u0010\u001ER\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001F\u001A\u0004\b \u0010\u000BR\u001D\u0010\u0005\u001A\u00020\u00048\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010!\u001A\u0004\b\"\u0010\rR\u0017\u0010\u0007\u001A\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010#\u001A\u0004\b$\u0010\u0010\u0082\u0002\u000B\n\u0002\b!\n\u0005\b¡\u001E0\u0001¨\u0006%"}, d2 = {"Lcom/kakao/kandinsky/text/contract/TextIntent$ScaleNRotateSelectDeco;", "Lcom/kakao/kandinsky/text/contract/TextIntent;", "Lcom/kakao/kandinsky/core/kdphoto/Text;", "text", "LO/r;", "size", "Landroid/graphics/Matrix;", "matrix", "<init>", "(Lcom/kakao/kandinsky/core/kdphoto/Text;JLandroid/graphics/Matrix;Lkotlin/jvm/internal/s;)V", "component1", "()Lcom/kakao/kandinsky/core/kdphoto/Text;", "component2-NH-jbRc", "()J", "component2", "component3", "()Landroid/graphics/Matrix;", "copy-12SF9DM", "(Lcom/kakao/kandinsky/core/kdphoto/Text;JLandroid/graphics/Matrix;)Lcom/kakao/kandinsky/text/contract/TextIntent$ScaleNRotateSelectDeco;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/kakao/kandinsky/core/kdphoto/Text;", "getText", "J", "getSize-NH-jbRc", "Landroid/graphics/Matrix;", "getMatrix", "text_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ScaleNRotateSelectDeco implements TextIntent {
        public static final int $stable = 8;
        private final Matrix matrix;
        private final long size;
        private final Text text;

        private ScaleNRotateSelectDeco(Text text0, long v, Matrix matrix0) {
            A.checkNotNullParameter(text0, "text");
            A.checkNotNullParameter(matrix0, "matrix");
            super();
            this.text = text0;
            this.size = v;
            this.matrix = matrix0;
        }

        public ScaleNRotateSelectDeco(Text text0, long v, Matrix matrix0, s s0) {
            this(text0, v, matrix0);
        }

        public final Text component1() {
            return this.text;
        }

        public final long component2-NH-jbRc() {
            return this.size;
        }

        public final Matrix component3() {
            return this.matrix;
        }

        public final ScaleNRotateSelectDeco copy-12SF9DM(Text text0, long v, Matrix matrix0) {
            A.checkNotNullParameter(text0, "text");
            A.checkNotNullParameter(matrix0, "matrix");
            return new ScaleNRotateSelectDeco(text0, v, matrix0, null);
        }

        public static ScaleNRotateSelectDeco copy-12SF9DM$default(ScaleNRotateSelectDeco textIntent$ScaleNRotateSelectDeco0, Text text0, long v, Matrix matrix0, int v1, Object object0) {
            if((v1 & 1) != 0) {
                text0 = textIntent$ScaleNRotateSelectDeco0.text;
            }
            if((v1 & 2) != 0) {
                v = textIntent$ScaleNRotateSelectDeco0.size;
            }
            if((v1 & 4) != 0) {
                matrix0 = textIntent$ScaleNRotateSelectDeco0.matrix;
            }
            return textIntent$ScaleNRotateSelectDeco0.copy-12SF9DM(text0, v, matrix0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof ScaleNRotateSelectDeco)) {
                return false;
            }
            if(!A.areEqual(this.text, ((ScaleNRotateSelectDeco)object0).text)) {
                return false;
            }
            return r.equals-impl0(this.size, ((ScaleNRotateSelectDeco)object0).size) ? A.areEqual(this.matrix, ((ScaleNRotateSelectDeco)object0).matrix) : false;
        }

        public final Matrix getMatrix() {
            return this.matrix;
        }

        public final long getSize-NH-jbRc() {
            return this.size;
        }

        public final Text getText() {
            return this.text;
        }

        @Override
        public int hashCode() {
            return this.matrix.hashCode() + (r.hashCode-impl(this.size) + this.text.hashCode() * 0x1F) * 0x1F;
        }

        @Override
        public String toString() {
            String s = r.toString-impl(this.size);
            return "ScaleNRotateSelectDeco(text=" + this.text + ", size=" + s + ", matrix=" + this.matrix + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000B\u0010\u0007\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/text/contract/TextIntent$SelectDecoText;", "Lcom/kakao/kandinsky/text/contract/TextIntent;", "text", "Lcom/kakao/kandinsky/core/kdphoto/Text;", "(Lcom/kakao/kandinsky/core/kdphoto/Text;)V", "getText", "()Lcom/kakao/kandinsky/core/kdphoto/Text;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "text_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class SelectDecoText implements TextIntent {
        public static final int $stable;
        private final Text text;

        public SelectDecoText(Text text0) {
            super();
            this.text = text0;
        }

        public final Text component1() {
            return this.text;
        }

        public final SelectDecoText copy(Text text0) {
            return new SelectDecoText(text0);
        }

        public static SelectDecoText copy$default(SelectDecoText textIntent$SelectDecoText0, Text text0, int v, Object object0) {
            if((v & 1) != 0) {
                text0 = textIntent$SelectDecoText0.text;
            }
            return textIntent$SelectDecoText0.copy(text0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof SelectDecoText ? A.areEqual(this.text, ((SelectDecoText)object0).text) : false;
        }

        public final Text getText() {
            return this.text;
        }

        @Override
        public int hashCode() {
            return this.text == null ? 0 : this.text.hashCode();
        }

        @Override
        public String toString() {
            return "SelectDecoText(text=" + this.text + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001A\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000B\u001A\u00020\nHÖ\u0001¢\u0006\u0004\b\u000B\u0010\fJ\u0010\u0010\u000E\u001A\u00020\rHÖ\u0001¢\u0006\u0004\b\u000E\u0010\u000FJ\u001A\u0010\u0013\u001A\u00020\u00122\b\u0010\u0011\u001A\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001A\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/kakao/kandinsky/text/contract/TextIntent$UpdateContentBounds;", "Lcom/kakao/kandinsky/text/contract/TextIntent;", "LO/l;", "bounds", "<init>", "(LO/l;)V", "component1", "()LO/l;", "copy", "(LO/l;)Lcom/kakao/kandinsky/text/contract/TextIntent$UpdateContentBounds;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "LO/l;", "getBounds", "text_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class UpdateContentBounds implements TextIntent {
        public static final int $stable;
        private final l bounds;

        public UpdateContentBounds(l l0) {
            A.checkNotNullParameter(l0, "bounds");
            super();
            this.bounds = l0;
        }

        public final l component1() {
            return this.bounds;
        }

        public final UpdateContentBounds copy(l l0) {
            A.checkNotNullParameter(l0, "bounds");
            return new UpdateContentBounds(l0);
        }

        public static UpdateContentBounds copy$default(UpdateContentBounds textIntent$UpdateContentBounds0, l l0, int v, Object object0) {
            if((v & 1) != 0) {
                l0 = textIntent$UpdateContentBounds0.bounds;
            }
            return textIntent$UpdateContentBounds0.copy(l0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof UpdateContentBounds ? A.areEqual(this.bounds, ((UpdateContentBounds)object0).bounds) : false;
        }

        public final l getBounds() {
            return this.bounds;
        }

        @Override
        public int hashCode() {
            return this.bounds.hashCode();
        }

        @Override
        public String toString() {
            return "UpdateContentBounds(bounds=" + this.bounds + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/text/contract/TextIntent$UpdatePhoto;", "Lcom/kakao/kandinsky/text/contract/TextIntent;", "photo", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "(Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;)V", "getPhoto", "()Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "text_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class UpdatePhoto implements TextIntent {
        public static final int $stable;
        private final KDPhoto photo;

        public UpdatePhoto(KDPhoto kDPhoto0) {
            A.checkNotNullParameter(kDPhoto0, "photo");
            super();
            this.photo = kDPhoto0;
        }

        public final KDPhoto component1() {
            return this.photo;
        }

        public final UpdatePhoto copy(KDPhoto kDPhoto0) {
            A.checkNotNullParameter(kDPhoto0, "photo");
            return new UpdatePhoto(kDPhoto0);
        }

        public static UpdatePhoto copy$default(UpdatePhoto textIntent$UpdatePhoto0, KDPhoto kDPhoto0, int v, Object object0) {
            if((v & 1) != 0) {
                kDPhoto0 = textIntent$UpdatePhoto0.photo;
            }
            return textIntent$UpdatePhoto0.copy(kDPhoto0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof UpdatePhoto ? A.areEqual(this.photo, ((UpdatePhoto)object0).photo) : false;
        }

        public final KDPhoto getPhoto() {
            return this.photo;
        }

        @Override
        public int hashCode() {
            return this.photo.hashCode();
        }

        @Override
        public String toString() {
            return "UpdatePhoto(photo=" + this.photo + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000B\u0010\u0007\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/text/contract/TextIntent$UpdateTextData;", "Lcom/kakao/kandinsky/text/contract/TextIntent;", "data", "Lcom/kakao/kandinsky/core/kdphoto/TextData;", "(Lcom/kakao/kandinsky/core/kdphoto/TextData;)V", "getData", "()Lcom/kakao/kandinsky/core/kdphoto/TextData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "text_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class UpdateTextData implements TextIntent {
        public static final int $stable;
        private final TextData data;

        public UpdateTextData(TextData textData0) {
            super();
            this.data = textData0;
        }

        public final TextData component1() {
            return this.data;
        }

        public final UpdateTextData copy(TextData textData0) {
            return new UpdateTextData(textData0);
        }

        public static UpdateTextData copy$default(UpdateTextData textIntent$UpdateTextData0, TextData textData0, int v, Object object0) {
            if((v & 1) != 0) {
                textData0 = textIntent$UpdateTextData0.data;
            }
            return textIntent$UpdateTextData0.copy(textData0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof UpdateTextData ? A.areEqual(this.data, ((UpdateTextData)object0).data) : false;
        }

        public final TextData getData() {
            return this.data;
        }

        @Override
        public int hashCode() {
            return this.data == null ? 0 : this.data.hashCode();
        }

        @Override
        public String toString() {
            return "UpdateTextData(data=" + this.data + ")";
        }
    }

}

