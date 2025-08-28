package com.kakao.kandinsky.resize.contract;

import com.kakao.kandinsky.base.contract.Destination;
import com.kakao.kandinsky.base.contract.DialogUiState;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/resize/contract/ResizeEvent;", "", "()V", "BounceAnimation", "Go", "ShowDialog", "ShowToast", "Lcom/kakao/kandinsky/resize/contract/ResizeEvent$BounceAnimation;", "Lcom/kakao/kandinsky/resize/contract/ResizeEvent$Go;", "Lcom/kakao/kandinsky/resize/contract/ResizeEvent$ShowDialog;", "Lcom/kakao/kandinsky/resize/contract/ResizeEvent$ShowToast;", "resize_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public abstract class ResizeEvent {
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001A\u00020\u0003HÆ\u0003J\t\u0010\n\u001A\u00020\u0003HÆ\u0003J\u001D\u0010\u000B\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001A\u00020\r2\b\u0010\u000E\u001A\u0004\u0018\u00010\u000FHÖ\u0003J\t\u0010\u0010\u001A\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001A\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/kakao/kandinsky/resize/contract/ResizeEvent$BounceAnimation;", "Lcom/kakao/kandinsky/resize/contract/ResizeEvent;", "from", "", "to", "(II)V", "getFrom", "()I", "getTo", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "resize_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class BounceAnimation extends ResizeEvent {
        public static final int $stable;
        private final int from;
        private final int to;

        public BounceAnimation(int v, int v1) {
            super(null);
            this.from = v;
            this.to = v1;
        }

        public final int component1() {
            return this.from;
        }

        public final int component2() {
            return this.to;
        }

        public final BounceAnimation copy(int v, int v1) {
            return new BounceAnimation(v, v1);
        }

        public static BounceAnimation copy$default(BounceAnimation resizeEvent$BounceAnimation0, int v, int v1, int v2, Object object0) {
            if((v2 & 1) != 0) {
                v = resizeEvent$BounceAnimation0.from;
            }
            if((v2 & 2) != 0) {
                v1 = resizeEvent$BounceAnimation0.to;
            }
            return resizeEvent$BounceAnimation0.copy(v, v1);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof BounceAnimation)) {
                return false;
            }
            return this.from == ((BounceAnimation)object0).from ? this.to == ((BounceAnimation)object0).to : false;
        }

        public final int getFrom() {
            return this.from;
        }

        public final int getTo() {
            return this.to;
        }

        @Override
        public int hashCode() {
            return this.to + this.from * 0x1F;
        }

        @Override
        public String toString() {
            return "BounceAnimation(from=" + this.from + ", to=" + this.to + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/resize/contract/ResizeEvent$Go;", "Lcom/kakao/kandinsky/resize/contract/ResizeEvent;", "destination", "Lcom/kakao/kandinsky/base/contract/Destination;", "(Lcom/kakao/kandinsky/base/contract/Destination;)V", "getDestination", "()Lcom/kakao/kandinsky/base/contract/Destination;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "resize_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Go extends ResizeEvent {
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

        public static Go copy$default(Go resizeEvent$Go0, Destination destination0, int v, Object object0) {
            if((v & 1) != 0) {
                destination0 = resizeEvent$Go0.destination;
            }
            return resizeEvent$Go0.copy(destination0);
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

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/resize/contract/ResizeEvent$ShowDialog;", "Lcom/kakao/kandinsky/resize/contract/ResizeEvent;", "dialog", "Lcom/kakao/kandinsky/base/contract/DialogUiState;", "(Lcom/kakao/kandinsky/base/contract/DialogUiState;)V", "getDialog", "()Lcom/kakao/kandinsky/base/contract/DialogUiState;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "resize_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ShowDialog extends ResizeEvent {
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

        public static ShowDialog copy$default(ShowDialog resizeEvent$ShowDialog0, DialogUiState dialogUiState0, int v, Object object0) {
            if((v & 1) != 0) {
                dialogUiState0 = resizeEvent$ShowDialog0.dialog;
            }
            return resizeEvent$ShowDialog0.copy(dialogUiState0);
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

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u0003HÖ\u0001J\t\u0010\u000E\u001A\u00020\u000FHÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/kakao/kandinsky/resize/contract/ResizeEvent$ShowToast;", "Lcom/kakao/kandinsky/resize/contract/ResizeEvent;", "stringRes", "", "(I)V", "getStringRes", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "resize_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ShowToast extends ResizeEvent {
        public static final int $stable;
        private final int stringRes;

        public ShowToast(int v) {
            super(null);
            this.stringRes = v;
        }

        public final int component1() {
            return this.stringRes;
        }

        public final ShowToast copy(int v) {
            return new ShowToast(v);
        }

        public static ShowToast copy$default(ShowToast resizeEvent$ShowToast0, int v, int v1, Object object0) {
            if((v1 & 1) != 0) {
                v = resizeEvent$ShowToast0.stringRes;
            }
            return resizeEvent$ShowToast0.copy(v);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof ShowToast ? this.stringRes == ((ShowToast)object0).stringRes : false;
        }

        public final int getStringRes() {
            return this.stringRes;
        }

        @Override
        public int hashCode() {
            return this.stringRes;
        }

        @Override
        public String toString() {
            return "ShowToast(stringRes=" + this.stringRes + ")";
        }
    }

    public static final int $stable;

    private ResizeEvent() {
        super();
    }

    public ResizeEvent(s s0) {
        this();
    }
}

