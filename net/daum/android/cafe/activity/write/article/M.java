package net.daum.android.cafe.activity.write.article;

import Ab.w;
import Ib.z;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.content.Intent;
import com.kakao.keditor.KeditorView;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.profile.view.G;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.write.WritableDataInfo;
import net.daum.android.cafe.model.write.WriteArticleEntity;
import net.daum.android.cafe.util.x0;
import vb.a;

public final class m implements DialogInterface.OnClickListener {
    public final int b;
    public final CafeWriteArticleActivity c;
    public final Object d;

    public m(Object object0, CafeWriteArticleActivity cafeWriteArticleActivity0, int v) {
        this.b = v;
        this.d = object0;
        this.c = cafeWriteArticleActivity0;
        super();
    }

    public m(CafeWriteArticleActivity cafeWriteArticleActivity0, Object object0, int v) {
        this.b = v;
        this.c = cafeWriteArticleActivity0;
        this.d = object0;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        String s = "";
        z z0 = null;
        CafeWriteArticleActivity cafeWriteArticleActivity0 = this.c;
        Object object0 = this.d;
        switch(this.b) {
            case 0: {
                cafeWriteArticleActivity0.i(((Intent)object0));
                dialogInterface0.dismiss();
                return;
            }
            case 1: {
                Board board0 = (Board)((List)object0).get(v);
                if(net.daum.android.cafe.util.z.isNotEmpty(board0.getStatus())) {
                    x0.showToast(cafeWriteArticleActivity0, Z0.WriteFragment_toast_blind_board);
                    return;
                }
                if(board0.isMemoBoard()) {
                    dialogInterface0.dismiss();
                    String s3 = board0.getFldid();
                    A.checkNotNullExpressionValue(s3, "getFldid(...)");
                    if(cafeWriteArticleActivity0.k().isModified()) {
                        new xd.m(cafeWriteArticleActivity0, 0, 2, null).setTitle(Z0.WriteFragment_move_memo_board_message).setPositiveButton(Z0.ok, new m(cafeWriteArticleActivity0, s3, 3)).setNegativeButton(Z0.cancel, new G(9)).show();
                        return;
                    }
                    w.startWriteMemoActivity(cafeWriteArticleActivity0, cafeWriteArticleActivity0.l().getCafeInfo().getGrpcode(), s3, null, RequestCode.WRITE_ACTIVITY_MEMO.getCode());
                    cafeWriteArticleActivity0.finish();
                    return;
                }
                dialogInterface0.dismiss();
                cafeWriteArticleActivity0.l().requestSelected(board0, "");
                return;
            }
            case 2: {
                CafeWriteArticleViewModel cafeWriteArticleViewModel0 = cafeWriteArticleActivity0.l();
                if(v > 0) {
                    s = (String)((ArrayList)object0).get(v);
                }
                cafeWriteArticleViewModel0.setSelectedHead(s);
                dialogInterface0.dismiss();
                return;
            }
            case 3: {
                w.startWriteMemoActivity(cafeWriteArticleActivity0, cafeWriteArticleActivity0.l().getCafeInfo().getGrpcode(), ((String)object0), null, RequestCode.WRITE_ACTIVITY_MEMO.getCode());
                cafeWriteArticleActivity0.finish();
                dialogInterface0.dismiss();
                return;
            }
            default: {
                if(((WriteArticleEntity)object0) != null) {
                    List list0 = ((WriteArticleEntity)object0).getWritableDataInfoList();
                    if(list0 != null) {
                        cafeWriteArticleActivity0.l().setOldDraftAddedFiles(((WriteArticleEntity)object0));
                        a a0 = new a();
                        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                        for(Object object1: list0) {
                            arrayList0.add(((WritableDataInfo)object1).getWritableData());
                        }
                        String s1 = a0.convert(arrayList0);
                        KeditorView.load$default(cafeWriteArticleActivity0.k(), s1, null, 2, null);
                        z z1 = cafeWriteArticleActivity0.x;
                        if(z1 == null) {
                            A.throwUninitializedPropertyAccessException("binding");
                        }
                        else {
                            z0 = z1;
                        }
                        String s2 = ((WriteArticleEntity)object0).getSubject();
                        z0.subjectField.setText(s2);
                    }
                }
                dialogInterface0.dismiss();
            }
        }
    }
}

