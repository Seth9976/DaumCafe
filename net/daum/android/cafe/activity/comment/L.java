package net.daum.android.cafe.activity.comment;

import R9.d;
import android.view.View.OnClickListener;
import android.view.View;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.O;
import net.daum.android.cafe.activity.comment.api.CommentsError.ActionType;

public final class l implements View.OnClickListener {
    public final d b;
    public final CommentsFragment c;

    public l(d d0, CommentsFragment commentsFragment0) {
        super();
        this.b = d0;
        this.c = commentsFragment0;
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        CommentsError.ActionType commentsError$ActionType0 = this.b.getActionType();
        CommentsFragment commentsFragment0 = this.c;
        switch((commentsError$ActionType0 == null ? -1 : x.$EnumSwitchMapping$1[commentsError$ActionType0.ordinal()])) {
            case 1: {
                commentsFragment0.p();
                O o0 = commentsFragment0.getActivity();
                if(o0 != null) {
                    OnBackPressedDispatcher onBackPressedDispatcher0 = o0.getOnBackPressedDispatcher();
                    if(onBackPressedDispatcher0 != null) {
                        onBackPressedDispatcher0.onBackPressed();
                    }
                }
                return;
            }
            case 2: {
                commentsFragment0.n().refreshAll();
                return;
            }
            case 3: {
                commentsFragment0.n().join();
            }
        }
    }
}

