package net.daum.android.cafe.activity.write.article.draftlist;

import Ib.x;
import U7.l;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.recyclerview.widget.y0;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.write.article.data.Draft;
import net.daum.android.cafe.activity.write.article.data.dto.DraftEntry;
import net.daum.android.cafe.activity.write.article.data.dto.article.AddedFilesFromDraft;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class e implements l {
    public final int b;
    public final DraftListActivity c;

    public e(DraftListActivity draftListActivity0, int v) {
        this.b = v;
        this.c = draftListActivity0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        boolean z = false;
        x x0 = null;
        DraftListActivity draftListActivity0 = this.c;
        switch(this.b) {
            case 0: {
                DraftAdapter draftAdapter0 = draftListActivity0.r;
                if(draftAdapter0 == null) {
                    A.throwUninitializedPropertyAccessException("draftAdapter");
                    draftAdapter0 = null;
                }
                A.checkNotNull(((Mode)object0));
                draftAdapter0.setMode(((Mode)object0));
                x x1 = draftListActivity0.s;
                if(x1 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                    x1 = null;
                }
                int v = ((Mode)object0).isList() ? 0 : 8;
                x1.draftListNavBar.setVisibility(v);
                x x2 = draftListActivity0.s;
                if(x2 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                    x2 = null;
                }
                int v1 = ((Mode)object0).isList() ? 0 : 8;
                x2.draftListGuide.setVisibility(v1);
                x x3 = draftListActivity0.s;
                if(x3 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                }
                else {
                    x0 = x3;
                }
                boolean z1 = !((Mode)object0).isList();
                x0.draftListEditNavBar.setVisibility(0);
                return L.INSTANCE;
            }
            case 1: {
                Intent intent0 = new Intent();
                Bundle bundle0 = new Bundle();
                long v2 = ((Draft)object0).getId();
                bundle0.putLong(DraftListActivity.u, v2);
                String s = ((Draft)object0).getTitle();
                bundle0.putString(DraftListActivity.v, s);
                String s1 = ((Draft)object0).getCdm();
                bundle0.putString(DraftListActivity.w, s1);
                AddedFilesFromDraft addedFilesFromDraft0 = ((Draft)object0).getAddedFiles();
                bundle0.putSerializable(DraftListActivity.x, addedFilesFromDraft0);
                intent0.putExtras(bundle0);
                draftListActivity0.setResult(-1, intent0);
                draftListActivity0.finish();
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((DraftEntry)object0), "entry");
                draftListActivity0.h().requestContent(((DraftEntry)object0).getId(), ((DraftEntry)object0).getTitle());
                return L.INSTANCE;
            }
            case 3: {
                int v3 = (int)(((Integer)object0));
                if(v3 == 0) {
                    x x4 = draftListActivity0.s;
                    if(x4 == null) {
                        A.throwUninitializedPropertyAccessException("binding");
                        x4 = null;
                    }
                    x4.selectAll.setChecked(false);
                }
                else {
                    DraftAdapter draftAdapter1 = draftListActivity0.r;
                    if(draftAdapter1 == null) {
                        A.throwUninitializedPropertyAccessException("draftAdapter");
                        draftAdapter1 = null;
                    }
                    if(v3 == draftAdapter1.getItemCount()) {
                        x x5 = draftListActivity0.s;
                        if(x5 == null) {
                            A.throwUninitializedPropertyAccessException("binding");
                            x5 = null;
                        }
                        x5.selectAll.setChecked(true);
                    }
                }
                x x6 = draftListActivity0.s;
                if(x6 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                }
                else {
                    x0 = x6;
                }
                TextView textView0 = x0.btnDelete;
                if(v3 > 0) {
                    z = true;
                }
                textView0.setEnabled(z);
                return L.INSTANCE;
            }
            case 4: {
                if(((List)object0).isEmpty()) {
                    draftListActivity0.i(ErrorLayoutType.EMPTY_DRAFT_ARTICLE);
                    return L.INSTANCE;
                }
                x x7 = draftListActivity0.s;
                if(x7 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                    x7 = null;
                }
                x7.errorLayout.hide();
                x x8 = draftListActivity0.s;
                if(x8 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                    x8 = null;
                }
                x8.startEdit.setVisibility(0);
                DraftAdapter draftAdapter2 = draftListActivity0.r;
                if(draftAdapter2 == null) {
                    A.throwUninitializedPropertyAccessException("draftAdapter");
                    draftAdapter2 = null;
                }
                draftAdapter2.unselectAll();
                DraftAdapter draftAdapter3 = draftListActivity0.r;
                if(draftAdapter3 == null) {
                    A.throwUninitializedPropertyAccessException("draftAdapter");
                }
                else {
                    x0 = draftAdapter3;
                }
                ((y0)x0).submitList(((List)object0));
                return L.INSTANCE;
            }
            default: {
                Throwable throwable0 = (Throwable)object0;
                draftListActivity0.i(ErrorLayoutType.DRAFT_LIST_LOAD_ERROR);
                return L.INSTANCE;
            }
        }
    }
}

