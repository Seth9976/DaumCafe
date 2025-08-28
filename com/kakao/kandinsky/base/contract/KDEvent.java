package com.kakao.kandinsky.base.contract;

import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/kakao/kandinsky/base/contract/KDEvent;", "", "()V", "Go", "ShowDialog", "UpdateConfirm", "Lcom/kakao/kandinsky/base/contract/KDEvent$Go;", "Lcom/kakao/kandinsky/base/contract/KDEvent$ShowDialog;", "Lcom/kakao/kandinsky/base/contract/KDEvent$UpdateConfirm;", "base_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public abstract class KDEvent {
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/base/contract/KDEvent$Go;", "Lcom/kakao/kandinsky/base/contract/KDEvent;", "destination", "Lcom/kakao/kandinsky/base/contract/Destination;", "(Lcom/kakao/kandinsky/base/contract/Destination;)V", "getDestination", "()Lcom/kakao/kandinsky/base/contract/Destination;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "base_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Go extends KDEvent {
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

        public static Go copy$default(Go kDEvent$Go0, Destination destination0, int v, Object object0) {
            if((v & 1) != 0) {
                destination0 = kDEvent$Go0.destination;
            }
            return kDEvent$Go0.copy(destination0);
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

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/base/contract/KDEvent$ShowDialog;", "Lcom/kakao/kandinsky/base/contract/KDEvent;", "dialog", "Lcom/kakao/kandinsky/base/contract/DialogUiState;", "(Lcom/kakao/kandinsky/base/contract/DialogUiState;)V", "getDialog", "()Lcom/kakao/kandinsky/base/contract/DialogUiState;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "base_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ShowDialog extends KDEvent {
        public static final int $stable;
        private final DialogUiState dialog;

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

        public static ShowDialog copy$default(ShowDialog kDEvent$ShowDialog0, DialogUiState dialogUiState0, int v, Object object0) {
            if((v & 1) != 0) {
                dialogUiState0 = kDEvent$ShowDialog0.dialog;
            }
            return kDEvent$ShowDialog0.copy(dialogUiState0);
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

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/base/contract/KDEvent$UpdateConfirm;", "Lcom/kakao/kandinsky/base/contract/KDEvent;", "photo", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "(Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;)V", "getPhoto", "()Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "base_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class UpdateConfirm extends KDEvent {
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

        public static UpdateConfirm copy$default(UpdateConfirm kDEvent$UpdateConfirm0, KDPhoto kDPhoto0, int v, Object object0) {
            if((v & 1) != 0) {
                kDPhoto0 = kDEvent$UpdateConfirm0.photo;
            }
            return kDEvent$UpdateConfirm0.copy(kDPhoto0);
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

    public static final int $stable;

    private KDEvent() {
        super();
    }

    public KDEvent(s s0) {
        this();
    }
}

