package Ab;

import android.os.Handler;
import net.daum.android.cafe.model.write.AttachableData;
import net.daum.android.cafe.model.write.AttachableImage;
import net.daum.android.cafe.uploader.UploadErrorCodes;
import net.daum.android.cafe.util.C0;
import net.daum.android.cafe.util.z0;
import pc.i;
import pc.j;
import pc.n;
import xd.c;

public final class m implements i {
    public final o a;

    public m(o o0) {
        super();
        this.a = o0;
    }

    @Override  // pc.i
    public void onError(int v) {
        o o0 = this.a;
        c c0 = o0.e;
        if(c0 != null) {
            c0.dismiss();
        }
        Handler handler0 = o0.b;
        if(v == UploadErrorCodes.UPLOAD_FAIL_IMAGE_IS_ILLEGAL.getCode()) {
            Ab.i i0 = new Ab.i(o0, v, 0);
            if(z0.isUIThread()) {
                i0.run();
            }
            else {
                handler0.post(new k(i0, 0));
            }
        }
        else {
            Ab.i i1 = new Ab.i(o0, v, 1);
            if(z0.isUIThread()) {
                i1.run();
            }
            else {
                handler0.post(new k(i1, 0));
            }
        }
        n n0 = o0.d;
        if(n0 != null) {
            n0.cancel();
            o0.d = null;
        }
    }

    @Override  // pc.i
    public void onProgressUpdate(int v) {
        o o0 = this.a;
        if(!C0.isFinishing(o0.a)) {
            o0.e.setText(String.format("%d%s", v, "%"));
        }
    }

    @Override  // pc.i
    public void onSuccess(j j0) {
        o o0 = this.a;
        AttachableData attachableData0 = (AttachableData)o0.i.get(o0.j);
        String s = attachableData0.getOriginalUri();
        int v = attachableData0.isImage() ? ((AttachableImage)attachableData0).getResizeType() : -1;
        String s1 = j0.url();
        for(int v1 = o0.j; v1 < o0.k; ++v1) {
            AttachableData attachableData1 = (AttachableData)o0.i.get(v1);
            if(s.equals(attachableData1.getOriginalUri())) {
                if(!attachableData1.isImage()) {
                    attachableData1.setUploadedUri(s1);
                }
                else if(v == ((AttachableImage)attachableData1).getResizeType()) {
                    attachableData1.setUploadedUri(s1);
                    attachableData1.setUploadedName(j0.fileName());
                    attachableData1.setUploadedSize(j0.fileSize());
                }
            }
        }
        ++o0.j;
        o0.a();
    }
}

