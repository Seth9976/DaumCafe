package Sb;

import java.lang.annotation.Annotation;
import jeb.synthetic.TWR;
import net.daum.android.cafe.exception.ApiResponseContentTypeException;
import net.daum.android.cafe.exception.ApiResponseJsonParseException;
import net.daum.android.cafe.external.retrofit.converter.ConvertException;
import okhttp3.H0;
import retrofit2.s;

public final class c implements s {
    public final d a;
    public final Annotation[] b;
    public final s c;

    public c(d d0, Annotation[] arr_annotation, s s0) {
        super();
        this.a = d0;
        this.b = arr_annotation;
        this.c = s0;
    }

    @Override  // retrofit2.s
    public final Object convert(Object object0) {
        Object object1;
        s s0 = this.c;
        H0 h00 = (H0)object0;
        this.a.getClass();
        try {
            boolean z = h00.contentType().subtype().toLowerCase().contains("json");
            Annotation[] arr_annotation = this.b;
            if(!z) {
                throw new ApiResponseContentTypeException(arr_annotation[0].toString(), h00.toString());
            }
            try {
                object1 = s0.convert(h00);
            }
            catch(ConvertException convertException0) {
                throw new ApiResponseJsonParseException(arr_annotation[0].toString(), convertException0.getRecordedResponseBody());
            }
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(h00, throwable0);
            throw throwable0;
        }
        h00.close();
        return object1;
    }
}

