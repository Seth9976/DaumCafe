package me.saket.telephoto.subsamplingimage.internal;

import U7.p;
import android.content.Context;
import java.io.InputStream;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.d;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;
import me.saket.telephoto.subsamplingimage.a;
import me.saket.telephoto.subsamplingimage.c;
import me.saket.telephoto.subsamplingimage.g;
import me.saket.telephoto.subsamplingimage.h;
import me.saket.telephoto.subsamplingimage.m;
import me.saket.telephoto.subsamplingimage.v;
import okio.N;
import okio.x;

public final class ExifMetadata.Companion {
    public ExifMetadata.Companion(s s0) {
        super();
    }

    public final Object read(Context context0, m m0, d d0) {
        return j.withContext(j0.getDefault(), new p(context0, null) {
            final Context $context;
            final m $source;
            int label;

            {
                this.$source = m0;
                this.$context = context0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new me.saket.telephoto.subsamplingimage.internal.ExifMetadata.Companion.read.2(this.$source, this.$context, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((me.saket.telephoto.subsamplingimage.internal.ExifMetadata.Companion.read.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                InputStream inputStream0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                m m0 = this.$source;
                if(m0 instanceof c) {
                    okio.V v0 = ((c)m0).getPath();
                    inputStream0 = N.buffer(x.SYSTEM.source(v0)).inputStream();
                }
                else {
                    if(m0 instanceof g) {
                        inputStream0 = ((g)m0).peek().inputStream();
                        goto label_18;
                    }
                    if(m0 instanceof a) {
                        inputStream0 = ((a)m0).peek(this.$context);
                        goto label_18;
                    }
                    if(m0 instanceof h) {
                        inputStream0 = ((h)m0).peek(this.$context);
                    }
                    else if(m0 instanceof v) {
                        inputStream0 = ((v)m0).peek(this.$context);
                    }
                    else {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            label_18:
                X0.h h0 = new X0.h(new o(inputStream0));
                switch(h0.getRotationDegrees()) {
                    case 0: {
                        return new me.saket.telephoto.subsamplingimage.internal.p(ExifMetadata.ImageOrientation.None);
                    }
                    case 90: {
                        return new me.saket.telephoto.subsamplingimage.internal.p(ExifMetadata.ImageOrientation.Orientation90);
                    }
                    case 180: {
                        return new me.saket.telephoto.subsamplingimage.internal.p(ExifMetadata.ImageOrientation.Orientation180);
                    }
                    case 270: {
                        return new me.saket.telephoto.subsamplingimage.internal.p(ExifMetadata.ImageOrientation.Orientation270);
                    }
                    default: {
                        throw new IllegalStateException(("Invalid image orientation at " + h0.getRotationDegrees() + "°").toString());
                    }
                }
            }
        }, d0);
    }
}

