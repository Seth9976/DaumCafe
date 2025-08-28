package com.kakao.kandinsky.signature.contract;

import B.e;
import O.i;
import O.l;
import O.r;
import android.graphics.Matrix;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.core.kdphoto.Signature;
import com.kakao.kandinsky.core.kdphoto.TextData;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0012\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000B\f\r\u000E\u000F\u0010\u0011\u0012\u0013\u0082\u0001\u0012\u0014\u0015\u0016\u0017\u0018\u0019\u001A\u001B\u001C\u001D\u001E\u001F !\"#$%¨\u0006&"}, d2 = {"Lcom/kakao/kandinsky/signature/contract/SignatureIntent;", "", "Cancel", "ChangeSignature", "DeleteHistory", "EditSignature", "Init", "MoveSignature", "OnChangeImageSignatureAlpha", "OnClickConfirm", "OnClickMenuImage", "OnClickMenuText", "OnClickMultipleConfirm", "OnTextEditorClose", "RemoveSignature", "ScaleNRotateSelectSignature", "UpdateContentBounds", "UpdateImageSignature", "UpdatePhoto", "UpdateTextSignature", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent$Cancel;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent$ChangeSignature;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent$DeleteHistory;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent$EditSignature;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent$Init;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent$MoveSignature;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent$OnChangeImageSignatureAlpha;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent$OnClickConfirm;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent$OnClickMenuImage;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent$OnClickMenuText;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent$OnClickMultipleConfirm;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent$OnTextEditorClose;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent$RemoveSignature;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent$ScaleNRotateSelectSignature;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent$UpdateContentBounds;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent$UpdateImageSignature;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent$UpdatePhoto;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent$UpdateTextSignature;", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface SignatureIntent {
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001A\u00020\bHÖ\u0001J\t\u0010\t\u001A\u00020\nHÖ\u0001¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/signature/contract/SignatureIntent$Cancel;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Cancel implements SignatureIntent {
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
            return 1400871716;
        }

        @Override
        public String toString() {
            return "Cancel";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/signature/contract/SignatureIntent$ChangeSignature;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent;", "signature", "Lcom/kakao/kandinsky/core/kdphoto/Signature;", "(Lcom/kakao/kandinsky/core/kdphoto/Signature;)V", "getSignature", "()Lcom/kakao/kandinsky/core/kdphoto/Signature;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ChangeSignature implements SignatureIntent {
        public static final int $stable;
        private final Signature signature;

        public ChangeSignature(Signature signature0) {
            A.checkNotNullParameter(signature0, "signature");
            super();
            this.signature = signature0;
        }

        public final Signature component1() {
            return this.signature;
        }

        public final ChangeSignature copy(Signature signature0) {
            A.checkNotNullParameter(signature0, "signature");
            return new ChangeSignature(signature0);
        }

        public static ChangeSignature copy$default(ChangeSignature signatureIntent$ChangeSignature0, Signature signature0, int v, Object object0) {
            if((v & 1) != 0) {
                signature0 = signatureIntent$ChangeSignature0.signature;
            }
            return signatureIntent$ChangeSignature0.copy(signature0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof ChangeSignature ? A.areEqual(this.signature, ((ChangeSignature)object0).signature) : false;
        }

        public final Signature getSignature() {
            return this.signature;
        }

        @Override
        public int hashCode() {
            return this.signature.hashCode();
        }

        @Override
        public String toString() {
            return "ChangeSignature(signature=" + this.signature + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u0003HÖ\u0001J\t\u0010\u000E\u001A\u00020\u000FHÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/kakao/kandinsky/signature/contract/SignatureIntent$DeleteHistory;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent;", "id", "", "(I)V", "getId", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class DeleteHistory implements SignatureIntent {
        public static final int $stable;
        private final int id;

        public DeleteHistory(int v) {
            super();
            this.id = v;
        }

        public final int component1() {
            return this.id;
        }

        public final DeleteHistory copy(int v) {
            return new DeleteHistory(v);
        }

        public static DeleteHistory copy$default(DeleteHistory signatureIntent$DeleteHistory0, int v, int v1, Object object0) {
            if((v1 & 1) != 0) {
                v = signatureIntent$DeleteHistory0.id;
            }
            return signatureIntent$DeleteHistory0.copy(v);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof DeleteHistory ? this.id == ((DeleteHistory)object0).id : false;
        }

        public final int getId() {
            return this.id;
        }

        @Override
        public int hashCode() {
            return this.id;
        }

        @Override
        public String toString() {
            return "DeleteHistory(id=" + this.id + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/signature/contract/SignatureIntent$EditSignature;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent;", "signature", "Lcom/kakao/kandinsky/core/kdphoto/Signature;", "(Lcom/kakao/kandinsky/core/kdphoto/Signature;)V", "getSignature", "()Lcom/kakao/kandinsky/core/kdphoto/Signature;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class EditSignature implements SignatureIntent {
        public static final int $stable;
        private final Signature signature;

        public EditSignature(Signature signature0) {
            A.checkNotNullParameter(signature0, "signature");
            super();
            this.signature = signature0;
        }

        public final Signature component1() {
            return this.signature;
        }

        public final EditSignature copy(Signature signature0) {
            A.checkNotNullParameter(signature0, "signature");
            return new EditSignature(signature0);
        }

        public static EditSignature copy$default(EditSignature signatureIntent$EditSignature0, Signature signature0, int v, Object object0) {
            if((v & 1) != 0) {
                signature0 = signatureIntent$EditSignature0.signature;
            }
            return signatureIntent$EditSignature0.copy(signature0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof EditSignature ? A.areEqual(this.signature, ((EditSignature)object0).signature) : false;
        }

        public final Signature getSignature() {
            return this.signature;
        }

        @Override
        public int hashCode() {
            return this.signature.hashCode();
        }

        @Override
        public String toString() {
            return "EditSignature(signature=" + this.signature + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u000E\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0012\u0010\u0007\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\u0010\nJ\t\u0010\u0011\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001A\u00020\u0003HÆ\u0003J\u0015\u0010\u0014\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J=\u0010\u0015\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00032\u0014\b\u0002\u0010\u0007\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0016\u001A\u00020\u00032\b\u0010\u0017\u001A\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001A\u00020\tHÖ\u0001J\t\u0010\u001A\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0006\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u001D\u0010\u0007\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0002\u0010\f¨\u0006\u001B"}, d2 = {"Lcom/kakao/kandinsky/signature/contract/SignatureIntent$Init;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent;", "isSingleImage", "", "defaultSignature", "", "allowSystemFont", "fontResources", "", "", "(ZLjava/lang/String;ZLjava/util/Map;)V", "getAllowSystemFont", "()Z", "getDefaultSignature", "()Ljava/lang/String;", "getFontResources", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "toString", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Init implements SignatureIntent {
        public static final int $stable = 8;
        private final boolean allowSystemFont;
        private final String defaultSignature;
        private final Map fontResources;
        private final boolean isSingleImage;

        public Init(boolean z, String s, boolean z1, Map map0) {
            A.checkNotNullParameter(s, "defaultSignature");
            A.checkNotNullParameter(map0, "fontResources");
            super();
            this.isSingleImage = z;
            this.defaultSignature = s;
            this.allowSystemFont = z1;
            this.fontResources = map0;
        }

        public final boolean component1() {
            return this.isSingleImage;
        }

        public final String component2() {
            return this.defaultSignature;
        }

        public final boolean component3() {
            return this.allowSystemFont;
        }

        public final Map component4() {
            return this.fontResources;
        }

        public final Init copy(boolean z, String s, boolean z1, Map map0) {
            A.checkNotNullParameter(s, "defaultSignature");
            A.checkNotNullParameter(map0, "fontResources");
            return new Init(z, s, z1, map0);
        }

        public static Init copy$default(Init signatureIntent$Init0, boolean z, String s, boolean z1, Map map0, int v, Object object0) {
            if((v & 1) != 0) {
                z = signatureIntent$Init0.isSingleImage;
            }
            if((v & 2) != 0) {
                s = signatureIntent$Init0.defaultSignature;
            }
            if((v & 4) != 0) {
                z1 = signatureIntent$Init0.allowSystemFont;
            }
            if((v & 8) != 0) {
                map0 = signatureIntent$Init0.fontResources;
            }
            return signatureIntent$Init0.copy(z, s, z1, map0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Init)) {
                return false;
            }
            if(this.isSingleImage != ((Init)object0).isSingleImage) {
                return false;
            }
            if(!A.areEqual(this.defaultSignature, ((Init)object0).defaultSignature)) {
                return false;
            }
            return this.allowSystemFont == ((Init)object0).allowSystemFont ? A.areEqual(this.fontResources, ((Init)object0).fontResources) : false;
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

        @Override
        public int hashCode() {
            return this.fontResources.hashCode() + j0.f(j0.e(Boolean.hashCode(this.isSingleImage) * 0x1F, 0x1F, this.defaultSignature), 0x1F, this.allowSystemFont);
        }

        public final boolean isSingleImage() {
            return this.isSingleImage;
        }

        @Override
        public String toString() {
            return "Init(isSingleImage=" + this.isSingleImage + ", defaultSignature=" + this.defaultSignature + ", allowSystemFont=" + this.allowSystemFont + ", fontResources=" + this.fontResources + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001A\u00020\u0002HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001D\u0010\u000B\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u0002HÆ\u0001ø\u0001\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001A\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000EJ\u0010\u0010\u0010\u001A\u00020\u000FHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001A\u0010\u0015\u001A\u00020\u00142\b\u0010\u0013\u001A\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001D\u0010\u0003\u001A\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001A\u0004\b\u0018\u0010\u0007\u0082\u0002\u000B\n\u0002\b!\n\u0005\b¡\u001E0\u0001¨\u0006\u0019"}, d2 = {"Lcom/kakao/kandinsky/signature/contract/SignatureIntent$MoveSignature;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent;", "LO/i;", "offset", "<init>", "(JLkotlin/jvm/internal/s;)V", "component1-F1C5BW0", "()J", "component1", "copy-k-4lQ0M", "(J)Lcom/kakao/kandinsky/signature/contract/SignatureIntent$MoveSignature;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getOffset-F1C5BW0", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class MoveSignature implements SignatureIntent {
        public static final int $stable;
        private final long offset;

        private MoveSignature(long v) {
            super();
            this.offset = v;
        }

        public MoveSignature(long v, s s0) {
            this(v);
        }

        public final long component1-F1C5BW0() {
            return this.offset;
        }

        public final MoveSignature copy-k-4lQ0M(long v) {
            return new MoveSignature(v, null);
        }

        public static MoveSignature copy-k-4lQ0M$default(MoveSignature signatureIntent$MoveSignature0, long v, int v1, Object object0) {
            if((v1 & 1) != 0) {
                v = signatureIntent$MoveSignature0.offset;
            }
            return signatureIntent$MoveSignature0.copy-k-4lQ0M(v);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof MoveSignature ? i.equals-impl0(this.offset, ((MoveSignature)object0).offset) : false;
        }

        public final long getOffset-F1C5BW0() {
            return this.offset;
        }

        @Override
        public int hashCode() {
            return i.hashCode-impl(this.offset);
        }

        @Override
        public String toString() {
            return e.o("MoveSignature(offset=", i.toString-impl(this.offset), ")");
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/signature/contract/SignatureIntent$OnChangeImageSignatureAlpha;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent;", "alpha", "", "(F)V", "getAlpha", "()F", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class OnChangeImageSignatureAlpha implements SignatureIntent {
        public static final int $stable;
        private final float alpha;

        public OnChangeImageSignatureAlpha(float f) {
            super();
            this.alpha = f;
        }

        public final float component1() {
            return this.alpha;
        }

        public final OnChangeImageSignatureAlpha copy(float f) {
            return new OnChangeImageSignatureAlpha(f);
        }

        public static OnChangeImageSignatureAlpha copy$default(OnChangeImageSignatureAlpha signatureIntent$OnChangeImageSignatureAlpha0, float f, int v, Object object0) {
            if((v & 1) != 0) {
                f = signatureIntent$OnChangeImageSignatureAlpha0.alpha;
            }
            return signatureIntent$OnChangeImageSignatureAlpha0.copy(f);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof OnChangeImageSignatureAlpha ? Float.compare(this.alpha, ((OnChangeImageSignatureAlpha)object0).alpha) == 0 : false;
        }

        public final float getAlpha() {
            return this.alpha;
        }

        @Override
        public int hashCode() {
            return Float.hashCode(this.alpha);
        }

        @Override
        public String toString() {
            return "OnChangeImageSignatureAlpha(alpha=" + this.alpha + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001A\u00020\bHÖ\u0001J\t\u0010\t\u001A\u00020\nHÖ\u0001¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/signature/contract/SignatureIntent$OnClickConfirm;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class OnClickConfirm implements SignatureIntent {
        public static final int $stable;
        public static final OnClickConfirm INSTANCE;

        static {
            OnClickConfirm.INSTANCE = new OnClickConfirm();
        }

        private OnClickConfirm() {
            super();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof OnClickConfirm;
        }

        @Override
        public int hashCode() {
            return 0xF3599E41;
        }

        @Override
        public String toString() {
            return "OnClickConfirm";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001A\u00020\bHÖ\u0001J\t\u0010\t\u001A\u00020\nHÖ\u0001¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/signature/contract/SignatureIntent$OnClickMenuImage;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class OnClickMenuImage implements SignatureIntent {
        public static final int $stable;
        public static final OnClickMenuImage INSTANCE;

        static {
            OnClickMenuImage.INSTANCE = new OnClickMenuImage();
        }

        private OnClickMenuImage() {
            super();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof OnClickMenuImage;
        }

        @Override
        public int hashCode() {
            return 0x571F027D;
        }

        @Override
        public String toString() {
            return "OnClickMenuImage";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001A\u00020\bHÖ\u0001J\t\u0010\t\u001A\u00020\nHÖ\u0001¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/signature/contract/SignatureIntent$OnClickMenuText;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class OnClickMenuText implements SignatureIntent {
        public static final int $stable;
        public static final OnClickMenuText INSTANCE;

        static {
            OnClickMenuText.INSTANCE = new OnClickMenuText();
        }

        private OnClickMenuText() {
            super();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof OnClickMenuText;
        }

        @Override
        public int hashCode() {
            return 0x76713FCB;
        }

        @Override
        public String toString() {
            return "OnClickMenuText";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001A\u00020\bHÖ\u0001J\t\u0010\t\u001A\u00020\nHÖ\u0001¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/signature/contract/SignatureIntent$OnClickMultipleConfirm;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class OnClickMultipleConfirm implements SignatureIntent {
        public static final int $stable;
        public static final OnClickMultipleConfirm INSTANCE;

        static {
            OnClickMultipleConfirm.INSTANCE = new OnClickMultipleConfirm();
        }

        private OnClickMultipleConfirm() {
            super();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof OnClickMultipleConfirm;
        }

        @Override
        public int hashCode() {
            return -476410607;
        }

        @Override
        public String toString() {
            return "OnClickMultipleConfirm";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/signature/contract/SignatureIntent$OnTextEditorClose;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent;", "state", "Lcom/kakao/kandinsky/signature/contract/SignatureState;", "(Lcom/kakao/kandinsky/signature/contract/SignatureState;)V", "getState", "()Lcom/kakao/kandinsky/signature/contract/SignatureState;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class OnTextEditorClose implements SignatureIntent {
        public static final int $stable = 8;
        private final SignatureState state;

        public OnTextEditorClose(SignatureState signatureState0) {
            A.checkNotNullParameter(signatureState0, "state");
            super();
            this.state = signatureState0;
        }

        public final SignatureState component1() {
            return this.state;
        }

        public final OnTextEditorClose copy(SignatureState signatureState0) {
            A.checkNotNullParameter(signatureState0, "state");
            return new OnTextEditorClose(signatureState0);
        }

        public static OnTextEditorClose copy$default(OnTextEditorClose signatureIntent$OnTextEditorClose0, SignatureState signatureState0, int v, Object object0) {
            if((v & 1) != 0) {
                signatureState0 = signatureIntent$OnTextEditorClose0.state;
            }
            return signatureIntent$OnTextEditorClose0.copy(signatureState0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof OnTextEditorClose ? A.areEqual(this.state, ((OnTextEditorClose)object0).state) : false;
        }

        public final SignatureState getState() {
            return this.state;
        }

        @Override
        public int hashCode() {
            return this.state.hashCode();
        }

        @Override
        public String toString() {
            return "OnTextEditorClose(state=" + this.state + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001A\u00020\bHÖ\u0001J\t\u0010\t\u001A\u00020\nHÖ\u0001¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/signature/contract/SignatureIntent$RemoveSignature;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class RemoveSignature implements SignatureIntent {
        public static final int $stable;
        public static final RemoveSignature INSTANCE;

        static {
            RemoveSignature.INSTANCE = new RemoveSignature();
        }

        private RemoveSignature() {
            super();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof RemoveSignature;
        }

        @Override
        public int hashCode() {
            return 0x22F3472A;
        }

        @Override
        public String toString() {
            return "RemoveSignature";
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\n\u001A\u00020\u0002HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000B\u001A\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000B\u0010\fJ\'\u0010\u000F\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u0004HÆ\u0001ø\u0001\u0001¢\u0006\u0004\b\r\u0010\u000EJ\u0010\u0010\u0011\u001A\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001A\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001A\u0010\u0019\u001A\u00020\u00182\b\u0010\u0017\u001A\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001AR\u001D\u0010\u0003\u001A\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0003\u0010\u001B\u001A\u0004\b\u001C\u0010\tR\u0017\u0010\u0005\u001A\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001D\u001A\u0004\b\u001E\u0010\f\u0082\u0002\u000B\n\u0002\b!\n\u0005\b¡\u001E0\u0001¨\u0006\u001F"}, d2 = {"Lcom/kakao/kandinsky/signature/contract/SignatureIntent$ScaleNRotateSelectSignature;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent;", "LO/r;", "size", "Landroid/graphics/Matrix;", "matrix", "<init>", "(JLandroid/graphics/Matrix;Lkotlin/jvm/internal/s;)V", "component1-NH-jbRc", "()J", "component1", "component2", "()Landroid/graphics/Matrix;", "copy-TmRCtEA", "(JLandroid/graphics/Matrix;)Lcom/kakao/kandinsky/signature/contract/SignatureIntent$ScaleNRotateSelectSignature;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getSize-NH-jbRc", "Landroid/graphics/Matrix;", "getMatrix", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ScaleNRotateSelectSignature implements SignatureIntent {
        public static final int $stable = 8;
        private final Matrix matrix;
        private final long size;

        private ScaleNRotateSelectSignature(long v, Matrix matrix0) {
            A.checkNotNullParameter(matrix0, "matrix");
            super();
            this.size = v;
            this.matrix = matrix0;
        }

        public ScaleNRotateSelectSignature(long v, Matrix matrix0, s s0) {
            this(v, matrix0);
        }

        public final long component1-NH-jbRc() {
            return this.size;
        }

        public final Matrix component2() {
            return this.matrix;
        }

        public final ScaleNRotateSelectSignature copy-TmRCtEA(long v, Matrix matrix0) {
            A.checkNotNullParameter(matrix0, "matrix");
            return new ScaleNRotateSelectSignature(v, matrix0, null);
        }

        public static ScaleNRotateSelectSignature copy-TmRCtEA$default(ScaleNRotateSelectSignature signatureIntent$ScaleNRotateSelectSignature0, long v, Matrix matrix0, int v1, Object object0) {
            if((v1 & 1) != 0) {
                v = signatureIntent$ScaleNRotateSelectSignature0.size;
            }
            if((v1 & 2) != 0) {
                matrix0 = signatureIntent$ScaleNRotateSelectSignature0.matrix;
            }
            return signatureIntent$ScaleNRotateSelectSignature0.copy-TmRCtEA(v, matrix0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof ScaleNRotateSelectSignature)) {
                return false;
            }
            return r.equals-impl0(this.size, ((ScaleNRotateSelectSignature)object0).size) ? A.areEqual(this.matrix, ((ScaleNRotateSelectSignature)object0).matrix) : false;
        }

        public final Matrix getMatrix() {
            return this.matrix;
        }

        public final long getSize-NH-jbRc() {
            return this.size;
        }

        @Override
        public int hashCode() {
            return this.matrix.hashCode() + r.hashCode-impl(this.size) * 0x1F;
        }

        @Override
        public String toString() {
            return "ScaleNRotateSelectSignature(size=" + r.toString-impl(this.size) + ", matrix=" + this.matrix + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001A\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000B\u001A\u00020\nHÖ\u0001¢\u0006\u0004\b\u000B\u0010\fJ\u0010\u0010\u000E\u001A\u00020\rHÖ\u0001¢\u0006\u0004\b\u000E\u0010\u000FJ\u001A\u0010\u0013\u001A\u00020\u00122\b\u0010\u0011\u001A\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001A\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/kakao/kandinsky/signature/contract/SignatureIntent$UpdateContentBounds;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent;", "LO/l;", "bounds", "<init>", "(LO/l;)V", "component1", "()LO/l;", "copy", "(LO/l;)Lcom/kakao/kandinsky/signature/contract/SignatureIntent$UpdateContentBounds;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "LO/l;", "getBounds", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class UpdateContentBounds implements SignatureIntent {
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

        public static UpdateContentBounds copy$default(UpdateContentBounds signatureIntent$UpdateContentBounds0, l l0, int v, Object object0) {
            if((v & 1) != 0) {
                l0 = signatureIntent$UpdateContentBounds0.bounds;
            }
            return signatureIntent$UpdateContentBounds0.copy(l0);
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

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/kakao/kandinsky/signature/contract/SignatureIntent$UpdateImageSignature;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent;", "uri", "", "(Ljava/lang/String;)V", "getUri", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class UpdateImageSignature implements SignatureIntent {
        public static final int $stable;
        private final String uri;

        public UpdateImageSignature(String s) {
            A.checkNotNullParameter(s, "uri");
            super();
            this.uri = s;
        }

        public final String component1() {
            return this.uri;
        }

        public final UpdateImageSignature copy(String s) {
            A.checkNotNullParameter(s, "uri");
            return new UpdateImageSignature(s);
        }

        public static UpdateImageSignature copy$default(UpdateImageSignature signatureIntent$UpdateImageSignature0, String s, int v, Object object0) {
            if((v & 1) != 0) {
                s = signatureIntent$UpdateImageSignature0.uri;
            }
            return signatureIntent$UpdateImageSignature0.copy(s);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof UpdateImageSignature ? A.areEqual(this.uri, ((UpdateImageSignature)object0).uri) : false;
        }

        public final String getUri() {
            return this.uri;
        }

        @Override
        public int hashCode() {
            return this.uri.hashCode();
        }

        @Override
        public String toString() {
            return "UpdateImageSignature(uri=" + this.uri + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/signature/contract/SignatureIntent$UpdatePhoto;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent;", "photo", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "(Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;)V", "getPhoto", "()Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class UpdatePhoto implements SignatureIntent {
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

        public static UpdatePhoto copy$default(UpdatePhoto signatureIntent$UpdatePhoto0, KDPhoto kDPhoto0, int v, Object object0) {
            if((v & 1) != 0) {
                kDPhoto0 = signatureIntent$UpdatePhoto0.photo;
            }
            return signatureIntent$UpdatePhoto0.copy(kDPhoto0);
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

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001D\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000E\u001A\u00020\u0005HÆ\u0003J\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\'\u0010\u0010\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001A\u00020\u00032\b\u0010\u0012\u001A\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001A\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0006\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/kakao/kandinsky/signature/contract/SignatureIntent$UpdateTextSignature;", "Lcom/kakao/kandinsky/signature/contract/SignatureIntent;", "new", "", "textData", "Lcom/kakao/kandinsky/core/kdphoto/TextData;", "watermark", "(ZLcom/kakao/kandinsky/core/kdphoto/TextData;Z)V", "getNew", "()Z", "getTextData", "()Lcom/kakao/kandinsky/core/kdphoto/TextData;", "getWatermark", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class UpdateTextSignature implements SignatureIntent {
        public static final int $stable;
        private final boolean new;
        private final TextData textData;
        private final boolean watermark;

        public UpdateTextSignature(boolean z, TextData textData0, boolean z1) {
            A.checkNotNullParameter(textData0, "textData");
            super();
            this.new = z;
            this.textData = textData0;
            this.watermark = z1;
        }

        public final boolean component1() {
            return this.new;
        }

        public final TextData component2() {
            return this.textData;
        }

        public final boolean component3() {
            return this.watermark;
        }

        public final UpdateTextSignature copy(boolean z, TextData textData0, boolean z1) {
            A.checkNotNullParameter(textData0, "textData");
            return new UpdateTextSignature(z, textData0, z1);
        }

        public static UpdateTextSignature copy$default(UpdateTextSignature signatureIntent$UpdateTextSignature0, boolean z, TextData textData0, boolean z1, int v, Object object0) {
            if((v & 1) != 0) {
                z = signatureIntent$UpdateTextSignature0.new;
            }
            if((v & 2) != 0) {
                textData0 = signatureIntent$UpdateTextSignature0.textData;
            }
            if((v & 4) != 0) {
                z1 = signatureIntent$UpdateTextSignature0.watermark;
            }
            return signatureIntent$UpdateTextSignature0.copy(z, textData0, z1);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof UpdateTextSignature)) {
                return false;
            }
            if(this.new != ((UpdateTextSignature)object0).new) {
                return false;
            }
            return A.areEqual(this.textData, ((UpdateTextSignature)object0).textData) ? this.watermark == ((UpdateTextSignature)object0).watermark : false;
        }

        public final boolean getNew() {
            return this.new;
        }

        public final TextData getTextData() {
            return this.textData;
        }

        public final boolean getWatermark() {
            return this.watermark;
        }

        @Override
        public int hashCode() {
            return Boolean.hashCode(this.watermark) + (this.textData.hashCode() + Boolean.hashCode(this.new) * 0x1F) * 0x1F;
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = new StringBuilder("UpdateTextSignature(new=");
            stringBuilder0.append(this.new);
            stringBuilder0.append(", textData=");
            stringBuilder0.append(this.textData);
            stringBuilder0.append(", watermark=");
            return z.l(stringBuilder0, this.watermark, ")");
        }
    }

}

