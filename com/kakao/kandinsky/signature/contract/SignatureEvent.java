package com.kakao.kandinsky.signature.contract;

import com.kakao.kandinsky.base.contract.Destination;
import com.kakao.kandinsky.base.contract.DialogUiState;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.flow.h;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0003\u0004\u0005\u0006\u0007\bB\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0006\t\n\u000B\f\r\u000E¨\u0006\u000F"}, d2 = {"Lcom/kakao/kandinsky/signature/contract/SignatureEvent;", "", "()V", "Go", "ShowDialog", "ShowHistory", "ShowImageSelector", "UpdateConfirm", "UpdateMultipleConfirm", "Lcom/kakao/kandinsky/signature/contract/SignatureEvent$Go;", "Lcom/kakao/kandinsky/signature/contract/SignatureEvent$ShowDialog;", "Lcom/kakao/kandinsky/signature/contract/SignatureEvent$ShowHistory;", "Lcom/kakao/kandinsky/signature/contract/SignatureEvent$ShowImageSelector;", "Lcom/kakao/kandinsky/signature/contract/SignatureEvent$UpdateConfirm;", "Lcom/kakao/kandinsky/signature/contract/SignatureEvent$UpdateMultipleConfirm;", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public abstract class SignatureEvent {
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/signature/contract/SignatureEvent$Go;", "Lcom/kakao/kandinsky/signature/contract/SignatureEvent;", "destination", "Lcom/kakao/kandinsky/base/contract/Destination;", "(Lcom/kakao/kandinsky/base/contract/Destination;)V", "getDestination", "()Lcom/kakao/kandinsky/base/contract/Destination;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Go extends SignatureEvent {
        public static final int $stable;
        private final Destination destination;

        public Go(Destination destination0) {
            A.checkNotNullParameter(destination0, "destination");
            super(null);
            this.destination = destination0;
        }

        public final Destination component1() {
            return this.destination;
        }

        public final Go copy(Destination destination0) {
            A.checkNotNullParameter(destination0, "destination");
            return new Go(destination0);
        }

        public static Go copy$default(Go signatureEvent$Go0, Destination destination0, int v, Object object0) {
            if((v & 1) != 0) {
                destination0 = signatureEvent$Go0.destination;
            }
            return signatureEvent$Go0.copy(destination0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof Go ? this.destination == ((Go)object0).destination : false;
        }

        public final Destination getDestination() {
            return this.destination;
        }

        @Override
        public int hashCode() {
            return this.destination.hashCode();
        }

        @Override
        public String toString() {
            return "Go(destination=" + this.destination + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/signature/contract/SignatureEvent$ShowDialog;", "Lcom/kakao/kandinsky/signature/contract/SignatureEvent;", "dialog", "Lcom/kakao/kandinsky/base/contract/DialogUiState;", "(Lcom/kakao/kandinsky/base/contract/DialogUiState;)V", "getDialog", "()Lcom/kakao/kandinsky/base/contract/DialogUiState;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ShowDialog extends SignatureEvent {
        public static final int $stable;
        private final DialogUiState dialog;

        static {
            ShowDialog.$stable = DialogUiState.$stable;
        }

        public ShowDialog(DialogUiState dialogUiState0) {
            A.checkNotNullParameter(dialogUiState0, "dialog");
            super(null);
            this.dialog = dialogUiState0;
        }

        public final DialogUiState component1() {
            return this.dialog;
        }

        public final ShowDialog copy(DialogUiState dialogUiState0) {
            A.checkNotNullParameter(dialogUiState0, "dialog");
            return new ShowDialog(dialogUiState0);
        }

        public static ShowDialog copy$default(ShowDialog signatureEvent$ShowDialog0, DialogUiState dialogUiState0, int v, Object object0) {
            if((v & 1) != 0) {
                dialogUiState0 = signatureEvent$ShowDialog0.dialog;
            }
            return signatureEvent$ShowDialog0.copy(dialogUiState0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof ShowDialog ? A.areEqual(this.dialog, ((ShowDialog)object0).dialog) : false;
        }

        public final DialogUiState getDialog() {
            return this.dialog;
        }

        @Override
        public int hashCode() {
            return this.dialog.hashCode();
        }

        @Override
        public String toString() {
            return "ShowDialog(dialog=" + this.dialog + ")";
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u001B\u0012\u0012\u0010\u0005\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001C\u0010\b\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ&\u0010\n\u001A\u00020\u00002\u0014\b\u0002\u0010\u0005\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000BJ\u0010\u0010\r\u001A\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000EJ\u0010\u0010\u0010\u001A\u00020\u000FHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001A\u0010\u0015\u001A\u00020\u00142\b\u0010\u0013\u001A\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R#\u0010\u0005\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001A\u0004\b\u0018\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/kakao/kandinsky/signature/contract/SignatureEvent$ShowHistory;", "Lcom/kakao/kandinsky/signature/contract/SignatureEvent;", "Lkotlinx/coroutines/flow/h;", "", "Lcom/kakao/kandinsky/core/kdphoto/Signature;", "histories", "<init>", "(Lkotlinx/coroutines/flow/h;)V", "component1", "()Lkotlinx/coroutines/flow/h;", "copy", "(Lkotlinx/coroutines/flow/h;)Lcom/kakao/kandinsky/signature/contract/SignatureEvent$ShowHistory;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlinx/coroutines/flow/h;", "getHistories", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ShowHistory extends SignatureEvent {
        public static final int $stable = 8;
        private final h histories;

        public ShowHistory(h h0) {
            A.checkNotNullParameter(h0, "histories");
            super(null);
            this.histories = h0;
        }

        public final h component1() {
            return this.histories;
        }

        public final ShowHistory copy(h h0) {
            A.checkNotNullParameter(h0, "histories");
            return new ShowHistory(h0);
        }

        public static ShowHistory copy$default(ShowHistory signatureEvent$ShowHistory0, h h0, int v, Object object0) {
            if((v & 1) != 0) {
                h0 = signatureEvent$ShowHistory0.histories;
            }
            return signatureEvent$ShowHistory0.copy(h0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof ShowHistory ? A.areEqual(this.histories, ((ShowHistory)object0).histories) : false;
        }

        public final h getHistories() {
            return this.histories;
        }

        @Override
        public int hashCode() {
            return this.histories.hashCode();
        }

        @Override
        public String toString() {
            return "ShowHistory(histories=" + this.histories + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001A\u00020\bHÖ\u0001J\t\u0010\t\u001A\u00020\nHÖ\u0001¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/signature/contract/SignatureEvent$ShowImageSelector;", "Lcom/kakao/kandinsky/signature/contract/SignatureEvent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ShowImageSelector extends SignatureEvent {
        public static final int $stable;
        public static final ShowImageSelector INSTANCE;

        static {
            ShowImageSelector.INSTANCE = new ShowImageSelector();
        }

        private ShowImageSelector() {
            super(null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof ShowImageSelector;
        }

        @Override
        public int hashCode() {
            return 0xFDA492E1;
        }

        @Override
        public String toString() {
            return "ShowImageSelector";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/signature/contract/SignatureEvent$UpdateConfirm;", "Lcom/kakao/kandinsky/signature/contract/SignatureEvent;", "photo", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "(Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;)V", "getPhoto", "()Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class UpdateConfirm extends SignatureEvent {
        public static final int $stable;
        private final KDPhoto photo;

        public UpdateConfirm(KDPhoto kDPhoto0) {
            A.checkNotNullParameter(kDPhoto0, "photo");
            super(null);
            this.photo = kDPhoto0;
        }

        public final KDPhoto component1() {
            return this.photo;
        }

        public final UpdateConfirm copy(KDPhoto kDPhoto0) {
            A.checkNotNullParameter(kDPhoto0, "photo");
            return new UpdateConfirm(kDPhoto0);
        }

        public static UpdateConfirm copy$default(UpdateConfirm signatureEvent$UpdateConfirm0, KDPhoto kDPhoto0, int v, Object object0) {
            if((v & 1) != 0) {
                kDPhoto0 = signatureEvent$UpdateConfirm0.photo;
            }
            return signatureEvent$UpdateConfirm0.copy(kDPhoto0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof UpdateConfirm ? A.areEqual(this.photo, ((UpdateConfirm)object0).photo) : false;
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
            return "UpdateConfirm(photo=" + this.photo + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/signature/contract/SignatureEvent$UpdateMultipleConfirm;", "Lcom/kakao/kandinsky/signature/contract/SignatureEvent;", "photo", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "(Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;)V", "getPhoto", "()Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class UpdateMultipleConfirm extends SignatureEvent {
        public static final int $stable;
        private final KDPhoto photo;

        public UpdateMultipleConfirm(KDPhoto kDPhoto0) {
            A.checkNotNullParameter(kDPhoto0, "photo");
            super(null);
            this.photo = kDPhoto0;
        }

        public final KDPhoto component1() {
            return this.photo;
        }

        public final UpdateMultipleConfirm copy(KDPhoto kDPhoto0) {
            A.checkNotNullParameter(kDPhoto0, "photo");
            return new UpdateMultipleConfirm(kDPhoto0);
        }

        public static UpdateMultipleConfirm copy$default(UpdateMultipleConfirm signatureEvent$UpdateMultipleConfirm0, KDPhoto kDPhoto0, int v, Object object0) {
            if((v & 1) != 0) {
                kDPhoto0 = signatureEvent$UpdateMultipleConfirm0.photo;
            }
            return signatureEvent$UpdateMultipleConfirm0.copy(kDPhoto0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof UpdateMultipleConfirm ? A.areEqual(this.photo, ((UpdateMultipleConfirm)object0).photo) : false;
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
            return "UpdateMultipleConfirm(photo=" + this.photo + ")";
        }
    }

    public static final int $stable;

    private SignatureEvent() {
        super();
    }

    public SignatureEvent(s s0) {
        this();
    }
}

