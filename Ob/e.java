package ob;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.widget.ListAdapter;
import java.util.ArrayList;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Cafe;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.util.z;
import xd.q;

public final class e implements DialogInterface.OnClickListener {
    public final h b;

    public e(h h0) {
        this.b = h0;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public void onClick(DialogInterface dialogInterface0, int v) {
        A.checkNotNullParameter(dialogInterface0, "dialog");
        dialogInterface0.dismiss();
        r r0 = null;
        q q0 = dialogInterface0 instanceof q ? ((q)dialogInterface0) : null;
        ListAdapter listAdapter0 = q0 == null ? null : q0.getAdapter();
        h h0 = this.b;
        if(A.areEqual(dialogInterface0, h.access$getCafeListPopup$p(h0))) {
            Object object0 = listAdapter0 == null ? null : listAdapter0.getItem(v);
            Cafe cafe0 = object0 instanceof Cafe ? ((Cafe)object0) : null;
            if(cafe0 == null) {
                return;
            }
            if(v == 0) {
                h0.clearKeyword();
            }
            String s = cafe0.getEscapedGrpname().toString();
            String s1 = cafe0.getGrpid();
            A.checkNotNullExpressionValue(s1, "getGrpid(...)");
            h.access$onSelectedCafe(h0, s, s1);
            h.access$setBoardSelectButton(h0, "", h.access$getDefaultFldName$p(h0), false);
            ArrayList arrayList0 = z.createFilter(new String[]{cafe0.getGrpid()});
            A.checkNotNullExpressionValue(arrayList0, "createFilter(...)");
            r r1 = h.access$getListener$p(h0);
            if(r1 == null) {
                A.throwUninitializedPropertyAccessException("listener");
                r1 = null;
            }
            r1.onResultData("FILTER", arrayList0);
            if(cafe0.isChecking()) {
                x0.showToast(h0.getContext(), Z0.MCAFE_NOTICE_URGENCY_TITLE);
                return;
            }
            r r2 = h.access$getListener$p(h0);
            if(r2 == null) {
                A.throwUninitializedPropertyAccessException("listener");
            }
            else {
                r0 = r2;
            }
            r0.onRequestData("BOARDS", cafe0.getGrpcode());
            return;
        }
        if(A.areEqual(dialogInterface0, h.access$getBoardListPopup$p(h0))) {
            Object object1 = listAdapter0 == null ? null : listAdapter0.getItem(v);
            Board board0 = object1 instanceof Board ? ((Board)object1) : null;
            if(board0 == null) {
                return;
            }
            String s2 = board0.getFldid();
            A.checkNotNullExpressionValue(s2, "getFldid(...)");
            String s3 = board0.getName();
            A.checkNotNullExpressionValue(s3, "getName(...)");
            h.access$setBoardSelectButton(h0, s2, s3, true);
            ArrayList arrayList1 = z.createFilter(new String[]{h.access$getGrpIdFromButton(h0), board0.getFldid()});
            A.checkNotNullExpressionValue(arrayList1, "createFilter(...)");
            r r3 = h.access$getListener$p(h0);
            if(r3 == null) {
                A.throwUninitializedPropertyAccessException("listener");
            }
            else {
                r0 = r3;
            }
            r0.onResultData("FILTER", arrayList1);
        }
    }
}

