package com.kakao.keditor.plugin.pluginspec.poll.creator;

import androidx.lifecycle.D0;
import androidx.lifecycle.S;
import androidx.lifecycle.X;
import androidx.lifecycle.r0;
import com.kakao.keditor.plugin.itemspec.poll.PollItem;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001A\u00020\b2\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u001C\u0010\f\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001F\u0010\u000F\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000E8\u0006¢\u0006\f\n\u0004\b\u000F\u0010\u0010\u001A\u0004\b\u0011\u0010\u0012R\"\u0010\u0015\u001A\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u00130\u00130\u000B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\rR\u001D\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00130\u000E8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0010\u001A\u0004\b\u0016\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollCreatorViewModel;", "Landroidx/lifecycle/D0;", "Landroidx/lifecycle/r0;", "handle", "<init>", "(Landroidx/lifecycle/r0;)V", "Lcom/kakao/keditor/plugin/itemspec/poll/PollItem;", "item", "Lkotlin/L;", "setItem", "(Lcom/kakao/keditor/plugin/itemspec/poll/PollItem;)V", "Landroidx/lifecycle/X;", "_pollItem", "Landroidx/lifecycle/X;", "Landroidx/lifecycle/S;", "pollItem", "Landroidx/lifecycle/S;", "getPollItem", "()Landroidx/lifecycle/S;", "", "kotlin.jvm.PlatformType", "_isEditMode", "isEditMode", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class PollCreatorViewModel extends D0 {
    private final X _isEditMode;
    private final X _pollItem;
    private final S isEditMode;
    private final S pollItem;

    public PollCreatorViewModel(r0 r00) {
        A.checkNotNullParameter(r00, "handle");
        super();
        X x0 = r00.getLiveData("data", null);
        this._pollItem = x0;
        this.pollItem = x0;
        X x1 = new X(Boolean.valueOf(x0.getValue() != null));
        this._isEditMode = x1;
        this.isEditMode = x1;
    }

    public final S getPollItem() {
        return this.pollItem;
    }

    public final S isEditMode() {
        return this.isEditMode;
    }

    public final void setItem(PollItem pollItem0) {
        X x0 = this._pollItem;
        if(pollItem0 == null) {
            pollItem0 = new PollItem();
        }
        x0.setValue(pollItem0);
    }
}

