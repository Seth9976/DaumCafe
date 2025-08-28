package net.daum.android.cafe.activity.myhome;

import A7.g;
import Kd.c;
import android.widget.Toast;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.model.FavoriteFolders;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import za.d;

public final class a implements g {
    public final int b;
    public final EditMyBoardActivity c;

    public a(EditMyBoardActivity editMyBoardActivity0, int v) {
        this.b = v;
        this.c = editMyBoardActivity0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        c c0 = null;
        EditMyBoardActivity editMyBoardActivity0 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((RequestResult)object0), "requestResult");
                c c2 = editMyBoardActivity0.s;
                if(c2 == null) {
                    A.throwUninitializedPropertyAccessException("progressDialog");
                }
                else {
                    c0 = c2;
                }
                c0.dismiss();
                if(((RequestResult)object0).isResultOk()) {
                    Toast.makeText(editMyBoardActivity0, Z0.favorite_board_edit_success_message, 0).show();
                    editMyBoardActivity0.setResult(-1);
                    editMyBoardActivity0.finish();
                    return;
                }
                Toast.makeText(editMyBoardActivity0, "실패", 1).show();
                return;
            }
            case 1: {
                Throwable throwable0 = (Throwable)object0;
                c c3 = editMyBoardActivity0.s;
                if(c3 == null) {
                    A.throwUninitializedPropertyAccessException("progressDialog");
                }
                else {
                    c0 = c3;
                }
                c0.dismiss();
                Toast.makeText(editMyBoardActivity0, "실패", 1).show();
                return;
            }
            case 2: {
                A.checkNotNullParameter(((FavoriteFolders)object0), "result");
                c c4 = editMyBoardActivity0.s;
                if(c4 == null) {
                    A.throwUninitializedPropertyAccessException("progressDialog");
                    c4 = null;
                }
                c4.dismiss();
                if(((FavoriteFolders)object0).getList() != null && ((FavoriteFolders)object0).getList().size() > 0) {
                    d d1 = editMyBoardActivity0.r;
                    if(d1 == null) {
                        A.throwUninitializedPropertyAccessException("view");
                    }
                    else {
                        c0 = d1;
                    }
                    ((d)c0).onUpdateData(((FavoriteFolders)object0));
                    return;
                }
                d d2 = editMyBoardActivity0.r;
                if(d2 == null) {
                    A.throwUninitializedPropertyAccessException("view");
                }
                else {
                    c0 = d2;
                }
                ((d)c0).showErrorLayout(ErrorLayoutType.FAVBOARD_NOT_EXIST);
                return;
            }
            default: {
                c c1 = editMyBoardActivity0.s;
                if(c1 == null) {
                    A.throwUninitializedPropertyAccessException("progressDialog");
                    c1 = null;
                }
                c1.dismiss();
                d d0 = editMyBoardActivity0.r;
                if(d0 == null) {
                    A.throwUninitializedPropertyAccessException("view");
                }
                else {
                    c0 = d0;
                }
                ((d)c0).showErrorLayout(ExceptionCode.getErrorLayoutType(((Throwable)object0)));
            }
        }
    }
}

