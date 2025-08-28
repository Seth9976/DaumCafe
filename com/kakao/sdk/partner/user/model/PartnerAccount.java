package com.kakao.sdk.partner.user.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.ui.contentcapture.a;
import com.kakao.sdk.user.model.AgeRange;
import com.kakao.sdk.user.model.Gender;
import com.kakao.sdk.user.model.Profile;
import java.io.Serializable;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b@\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b)\b\u0087\b\u0018\u00002\u00020\u0001B\u00F9\u0002\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001A\u0004\u0018\u00010\t\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001A\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u0002\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\t\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001A\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001A\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001A\u0004\u0018\u00010\t\u0012\b\u0010\u0014\u001A\u0004\u0018\u00010\u0002\u0012\b\u0010\u0015\u001A\u0004\u0018\u00010\t\u0012\b\u0010\u0016\u001A\u0004\u0018\u00010\t\u0012\b\u0010\u0017\u001A\u0004\u0018\u00010\u0002\u0012\b\u0010\u0019\u001A\u0004\u0018\u00010\u0018\u0012\b\u0010\u001A\u001A\u0004\u0018\u00010\u0002\u0012\b\u0010\u001B\u001A\u0004\u0018\u00010\t\u0012\b\u0010\u001D\u001A\u0004\u0018\u00010\u001C\u0012\b\u0010\u001E\u001A\u0004\u0018\u00010\u0002\u0012\b\u0010\u001F\u001A\u0004\u0018\u00010\t\u0012\b\u0010 \u001A\u0004\u0018\u00010\u0002\u0012\b\u0010!\u001A\u0004\u0018\u00010\t\u0012\b\u0010\"\u001A\u0004\u0018\u00010\u0002\u0012\b\u0010#\u001A\u0004\u0018\u00010\u0018\u0012\b\u0010$\u001A\u0004\u0018\u00010\u0002\u0012\b\u0010%\u001A\u0004\u0018\u00010\t\u0012\b\u0010&\u001A\u0004\u0018\u00010\u0002\u0012\b\u0010\'\u001A\u0004\u0018\u00010\t\u0012\b\u0010(\u001A\u0004\u0018\u00010\u0002\u0012\b\u0010)\u001A\u0004\u0018\u00010\u0002\u0012\b\u0010*\u001A\u0004\u0018\u00010\u0002\u0012\b\u0010+\u001A\u0004\u0018\u00010\t\u0012\b\u0010,\u001A\u0004\u0018\u00010\u0002\u00A2\u0006\u0004\b-\u0010.J\u0012\u0010/\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b/\u00100J\u0012\u00101\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b1\u00100J\u0012\u00102\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b2\u00100J\u0012\u00103\u001A\u0004\u0018\u00010\u0006H\u00C6\u0003\u00A2\u0006\u0004\b3\u00104J\u0012\u00105\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b5\u00100J\u0012\u00106\u001A\u0004\u0018\u00010\tH\u00C6\u0003\u00A2\u0006\u0004\b6\u00107J\u0012\u00108\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b8\u00100J\u0012\u00109\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b9\u00100J\u0012\u0010:\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b:\u00100J\u0012\u0010;\u001A\u0004\u0018\u00010\tH\u00C6\u0003\u00A2\u0006\u0004\b;\u00107J\u0012\u0010<\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b<\u00100J\u0012\u0010=\u001A\u0004\u0018\u00010\u0010H\u00C6\u0003\u00A2\u0006\u0004\b=\u0010>J\u0012\u0010?\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b?\u00100J\u0012\u0010@\u001A\u0004\u0018\u00010\tH\u00C6\u0003\u00A2\u0006\u0004\b@\u00107J\u0012\u0010A\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\bA\u00100J\u0012\u0010B\u001A\u0004\u0018\u00010\tH\u00C6\u0003\u00A2\u0006\u0004\bB\u00107J\u0012\u0010C\u001A\u0004\u0018\u00010\tH\u00C6\u0003\u00A2\u0006\u0004\bC\u00107J\u0012\u0010D\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\bD\u00100J\u0012\u0010E\u001A\u0004\u0018\u00010\u0018H\u00C6\u0003\u00A2\u0006\u0004\bE\u0010FJ\u0012\u0010G\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\bG\u00100J\u0012\u0010H\u001A\u0004\u0018\u00010\tH\u00C6\u0003\u00A2\u0006\u0004\bH\u00107J\u0012\u0010I\u001A\u0004\u0018\u00010\u001CH\u00C6\u0003\u00A2\u0006\u0004\bI\u0010JJ\u0012\u0010K\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\bK\u00100J\u0012\u0010L\u001A\u0004\u0018\u00010\tH\u00C6\u0003\u00A2\u0006\u0004\bL\u00107J\u0012\u0010M\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\bM\u00100J\u0012\u0010N\u001A\u0004\u0018\u00010\tH\u00C6\u0003\u00A2\u0006\u0004\bN\u00107J\u0012\u0010O\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\bO\u00100J\u0012\u0010P\u001A\u0004\u0018\u00010\u0018H\u00C6\u0003\u00A2\u0006\u0004\bP\u0010FJ\u0012\u0010Q\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\bQ\u00100J\u0012\u0010R\u001A\u0004\u0018\u00010\tH\u00C6\u0003\u00A2\u0006\u0004\bR\u00107J\u0012\u0010S\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\bS\u00100J\u0012\u0010T\u001A\u0004\u0018\u00010\tH\u00C6\u0003\u00A2\u0006\u0004\bT\u00107J\u0012\u0010U\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\bU\u00100J\u0012\u0010V\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\bV\u00100J\u0012\u0010W\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\bW\u00100J\u0012\u0010X\u001A\u0004\u0018\u00010\tH\u00C6\u0003\u00A2\u0006\u0004\bX\u00107J\u0012\u0010Y\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\bY\u00100J\u00CC\u0003\u0010Z\u001A\u00020\u00002\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000E\u001A\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000F\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001A\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001A\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0014\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001A\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0016\u001A\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0017\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0019\u001A\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001A\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001B\u001A\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001D\u001A\u0004\u0018\u00010\u001C2\n\b\u0002\u0010\u001E\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001F\u001A\u0004\u0018\u00010\t2\n\b\u0002\u0010 \u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010!\u001A\u0004\u0018\u00010\t2\n\b\u0002\u0010\"\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010#\u001A\u0004\u0018\u00010\u00182\n\b\u0002\u0010$\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010%\u001A\u0004\u0018\u00010\t2\n\b\u0002\u0010&\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\'\u001A\u0004\u0018\u00010\t2\n\b\u0002\u0010(\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010)\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010*\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010+\u001A\u0004\u0018\u00010\t2\n\b\u0002\u0010,\u001A\u0004\u0018\u00010\u0002H\u00C6\u0001\u00A2\u0006\u0004\bZ\u0010[J\u0010\u0010\\\u001A\u00020\tH\u00D6\u0001\u00A2\u0006\u0004\b\\\u00107J\u0010\u0010^\u001A\u00020]H\u00D6\u0001\u00A2\u0006\u0004\b^\u0010_J\u001A\u0010b\u001A\u00020\u00022\b\u0010a\u001A\u0004\u0018\u00010`H\u00D6\u0003\u00A2\u0006\u0004\bb\u0010cJ\u0010\u0010d\u001A\u00020]H\u00D6\u0001\u00A2\u0006\u0004\bd\u0010_J \u0010i\u001A\u00020h2\u0006\u0010f\u001A\u00020e2\u0006\u0010g\u001A\u00020]H\u00D6\u0001\u00A2\u0006\u0004\bi\u0010jR\u0019\u0010\u0003\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u0010k\u001A\u0004\bl\u00100R\u0019\u0010\u0004\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0004\u0010k\u001A\u0004\bm\u00100R\u0019\u0010\u0005\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0005\u0010k\u001A\u0004\bn\u00100R\u0019\u0010\u0007\u001A\u0004\u0018\u00010\u00068\u0006\u00A2\u0006\f\n\u0004\b\u0007\u0010o\u001A\u0004\bp\u00104R\u0019\u0010\b\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\b\u0010k\u001A\u0004\bq\u00100R\u0019\u0010\n\u001A\u0004\u0018\u00010\t8\u0006\u00A2\u0006\f\n\u0004\b\n\u0010r\u001A\u0004\bs\u00107R\u0019\u0010\u000B\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u000B\u0010k\u001A\u0004\bt\u00100R\u0019\u0010\f\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\f\u0010k\u001A\u0004\b\f\u00100R\u0019\u0010\r\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\r\u0010k\u001A\u0004\b\r\u00100R\u0019\u0010\u000E\u001A\u0004\u0018\u00010\t8\u0006\u00A2\u0006\f\n\u0004\b\u000E\u0010r\u001A\u0004\bu\u00107R\u0019\u0010\u000F\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u000F\u0010k\u001A\u0004\bv\u00100R\u0019\u0010\u0011\u001A\u0004\u0018\u00010\u00108\u0006\u00A2\u0006\f\n\u0004\b\u0011\u0010w\u001A\u0004\bx\u0010>R\u0019\u0010\u0012\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0012\u0010k\u001A\u0004\by\u00100R\u0019\u0010\u0013\u001A\u0004\u0018\u00010\t8\u0006\u00A2\u0006\f\n\u0004\b\u0013\u0010r\u001A\u0004\bz\u00107R\u0019\u0010\u0014\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0014\u0010k\u001A\u0004\b{\u00100R\u0019\u0010\u0015\u001A\u0004\u0018\u00010\t8\u0006\u00A2\u0006\f\n\u0004\b\u0015\u0010r\u001A\u0004\b|\u00107R\u0019\u0010\u0016\u001A\u0004\u0018\u00010\t8\u0006\u00A2\u0006\f\n\u0004\b\u0016\u0010r\u001A\u0004\b}\u00107R\u0019\u0010\u0017\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0017\u0010k\u001A\u0004\b~\u00100R\u001A\u0010\u0019\u001A\u0004\u0018\u00010\u00188\u0006\u00A2\u0006\r\n\u0004\b\u0019\u0010\u007F\u001A\u0005\b\u0080\u0001\u0010FR\u001A\u0010\u001A\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\r\n\u0004\b\u001A\u0010k\u001A\u0005\b\u0081\u0001\u00100R\u001A\u0010\u001B\u001A\u0004\u0018\u00010\t8\u0006\u00A2\u0006\r\n\u0004\b\u001B\u0010r\u001A\u0005\b\u0082\u0001\u00107R\u001B\u0010\u001D\u001A\u0004\u0018\u00010\u001C8\u0006\u00A2\u0006\u000E\n\u0005\b\u001D\u0010\u0083\u0001\u001A\u0005\b\u0084\u0001\u0010JR\u001A\u0010\u001E\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\r\n\u0004\b\u001E\u0010k\u001A\u0005\b\u0085\u0001\u00100R\u001A\u0010\u001F\u001A\u0004\u0018\u00010\t8\u0006\u00A2\u0006\r\n\u0004\b\u001F\u0010r\u001A\u0005\b\u0086\u0001\u00107R\u001A\u0010 \u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\r\n\u0004\b \u0010k\u001A\u0005\b\u0087\u0001\u00100R\u001A\u0010!\u001A\u0004\u0018\u00010\t8\u0006\u00A2\u0006\r\n\u0004\b!\u0010r\u001A\u0005\b\u0088\u0001\u00107R\u001A\u0010\"\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\r\n\u0004\b\"\u0010k\u001A\u0005\b\u0089\u0001\u00100R\u001A\u0010#\u001A\u0004\u0018\u00010\u00188\u0006\u00A2\u0006\r\n\u0004\b#\u0010\u007F\u001A\u0005\b\u008A\u0001\u0010FR\u001A\u0010$\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\r\n\u0004\b$\u0010k\u001A\u0005\b\u008B\u0001\u00100R\u001A\u0010%\u001A\u0004\u0018\u00010\t8\u0006\u00A2\u0006\r\n\u0004\b%\u0010r\u001A\u0005\b\u008C\u0001\u00107R\u0019\u0010&\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b&\u0010k\u001A\u0004\b&\u00100R\u001A\u0010\'\u001A\u0004\u0018\u00010\t8\u0006\u00A2\u0006\r\n\u0004\b\'\u0010r\u001A\u0005\b\u008D\u0001\u00107R\u0019\u0010(\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b(\u0010k\u001A\u0004\b(\u00100R\u0019\u0010)\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b)\u0010k\u001A\u0004\b)\u00100R\u001A\u0010*\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\r\n\u0004\b*\u0010k\u001A\u0005\b\u008E\u0001\u00100R\u001A\u0010+\u001A\u0004\u0018\u00010\t8\u0006\u00A2\u0006\r\n\u0004\b+\u0010r\u001A\u0005\b\u008F\u0001\u00107R\u001A\u0010,\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\r\n\u0004\b,\u0010k\u001A\u0005\b\u0090\u0001\u00100\u00A8\u0006\u0091\u0001"}, d2 = {"Lcom/kakao/sdk/partner/user/model/PartnerAccount;", "Landroid/os/Parcelable;", "", "profileNeedsAgreement", "profileNicknameNeedsAgreement", "profileImageNeedsAgreement", "Lcom/kakao/sdk/user/model/Profile;", "profile", "nameNeedsAgreement", "", "name", "emailNeedsAgreement", "isEmailValid", "isEmailVerified", "email", "ageRangeNeedsAgreement", "Lcom/kakao/sdk/user/model/AgeRange;", "ageRange", "birthyearNeedsAgreement", "birthyear", "birthdayNeedsAgreement", "birthday", "birthdayType", "genderNeedsAgreement", "Lcom/kakao/sdk/user/model/Gender;", "gender", "ciNeedsAgreement", "ci", "Ljava/util/Date;", "ciAuthenticatedAt", "legalNameNeedsAgreement", "legalName", "legalBirthDateNeedsAgreement", "legalBirthDate", "legalGenderNeedsAgreement", "legalGender", "phoneNumberNeedsAgreement", "phoneNumber", "isKakaotalkUser", "displayId", "isKoreanNeedsAgreement", "isKorean", "accountCreationDateNeedsAgreement", "accountCreationDate", "unificationStatus", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/kakao/sdk/user/model/Profile;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Lcom/kakao/sdk/user/model/AgeRange;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/kakao/sdk/user/model/Gender;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/Date;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Lcom/kakao/sdk/user/model/Gender;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/Boolean;", "component2", "component3", "component4", "()Lcom/kakao/sdk/user/model/Profile;", "component5", "component6", "()Ljava/lang/String;", "component7", "component8", "component9", "component10", "component11", "component12", "()Lcom/kakao/sdk/user/model/AgeRange;", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "()Lcom/kakao/sdk/user/model/Gender;", "component20", "component21", "component22", "()Ljava/util/Date;", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/kakao/sdk/user/model/Profile;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Lcom/kakao/sdk/user/model/AgeRange;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/kakao/sdk/user/model/Gender;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/Date;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Lcom/kakao/sdk/user/model/Gender;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/kakao/sdk/partner/user/model/PartnerAccount;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/Boolean;", "getProfileNeedsAgreement", "getProfileNicknameNeedsAgreement", "getProfileImageNeedsAgreement", "Lcom/kakao/sdk/user/model/Profile;", "getProfile", "getNameNeedsAgreement", "Ljava/lang/String;", "getName", "getEmailNeedsAgreement", "getEmail", "getAgeRangeNeedsAgreement", "Lcom/kakao/sdk/user/model/AgeRange;", "getAgeRange", "getBirthyearNeedsAgreement", "getBirthyear", "getBirthdayNeedsAgreement", "getBirthday", "getBirthdayType", "getGenderNeedsAgreement", "Lcom/kakao/sdk/user/model/Gender;", "getGender", "getCiNeedsAgreement", "getCi", "Ljava/util/Date;", "getCiAuthenticatedAt", "getLegalNameNeedsAgreement", "getLegalName", "getLegalBirthDateNeedsAgreement", "getLegalBirthDate", "getLegalGenderNeedsAgreement", "getLegalGender", "getPhoneNumberNeedsAgreement", "getPhoneNumber", "getDisplayId", "getAccountCreationDateNeedsAgreement", "getAccountCreationDate", "getUnificationStatus", "partner-user_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class PartnerAccount implements Parcelable {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final PartnerAccount createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            boolean z = false;
            Boolean boolean0 = parcel0.readInt() == 0 ? null : Boolean.valueOf(parcel0.readInt() != 0);
            Boolean boolean1 = parcel0.readInt() == 0 ? null : Boolean.valueOf(parcel0.readInt() != 0);
            Boolean boolean2 = parcel0.readInt() == 0 ? null : Boolean.valueOf(parcel0.readInt() != 0);
            Parcelable parcelable0 = parcel0.readParcelable(PartnerAccount.class.getClassLoader());
            Boolean boolean3 = parcel0.readInt() == 0 ? null : Boolean.valueOf(parcel0.readInt() != 0);
            String s = parcel0.readString();
            Boolean boolean4 = parcel0.readInt() == 0 ? null : Boolean.valueOf(parcel0.readInt() != 0);
            Boolean boolean5 = parcel0.readInt() == 0 ? null : Boolean.valueOf(parcel0.readInt() != 0);
            Boolean boolean6 = parcel0.readInt() == 0 ? null : Boolean.valueOf(parcel0.readInt() != 0);
            String s1 = parcel0.readString();
            Boolean boolean7 = parcel0.readInt() == 0 ? null : Boolean.valueOf(parcel0.readInt() != 0);
            AgeRange ageRange0 = parcel0.readInt() == 0 ? null : AgeRange.valueOf(parcel0.readString());
            Boolean boolean8 = parcel0.readInt() == 0 ? null : Boolean.valueOf(parcel0.readInt() != 0);
            String s2 = parcel0.readString();
            Boolean boolean9 = parcel0.readInt() == 0 ? null : Boolean.valueOf(parcel0.readInt() != 0);
            String s3 = parcel0.readString();
            String s4 = parcel0.readString();
            Boolean boolean10 = parcel0.readInt() == 0 ? null : Boolean.valueOf(parcel0.readInt() != 0);
            Gender gender0 = parcel0.readInt() == 0 ? null : Gender.valueOf(parcel0.readString());
            Boolean boolean11 = parcel0.readInt() == 0 ? null : Boolean.valueOf(parcel0.readInt() != 0);
            String s5 = parcel0.readString();
            Serializable serializable0 = parcel0.readSerializable();
            Boolean boolean12 = parcel0.readInt() == 0 ? null : Boolean.valueOf(parcel0.readInt() != 0);
            String s6 = parcel0.readString();
            Boolean boolean13 = parcel0.readInt() == 0 ? null : Boolean.valueOf(parcel0.readInt() != 0);
            String s7 = parcel0.readString();
            Boolean boolean14 = parcel0.readInt() == 0 ? null : Boolean.valueOf(parcel0.readInt() != 0);
            Gender gender1 = parcel0.readInt() == 0 ? null : Gender.valueOf(parcel0.readString());
            Boolean boolean15 = parcel0.readInt() == 0 ? null : Boolean.valueOf(parcel0.readInt() != 0);
            String s8 = parcel0.readString();
            Boolean boolean16 = parcel0.readInt() == 0 ? null : Boolean.valueOf(parcel0.readInt() != 0);
            String s9 = parcel0.readString();
            Boolean boolean17 = parcel0.readInt() == 0 ? null : Boolean.valueOf(parcel0.readInt() != 0);
            Boolean boolean18 = parcel0.readInt() == 0 ? null : Boolean.valueOf(parcel0.readInt() != 0);
            Boolean boolean19 = parcel0.readInt() == 0 ? null : Boolean.valueOf(parcel0.readInt() != 0);
            String s10 = parcel0.readString();
            if(parcel0.readInt() == 0) {
                return new PartnerAccount(boolean0, boolean1, boolean2, ((Profile)parcelable0), boolean3, s, boolean4, boolean5, boolean6, s1, boolean7, ageRange0, boolean8, s2, boolean9, s3, s4, boolean10, gender0, boolean11, s5, ((Date)serializable0), boolean12, s6, boolean13, s7, boolean14, gender1, boolean15, s8, boolean16, s9, boolean17, boolean18, boolean19, s10, null);
            }
            if(parcel0.readInt() != 0) {
                z = true;
            }
            return new PartnerAccount(boolean0, boolean1, boolean2, ((Profile)parcelable0), boolean3, s, boolean4, boolean5, boolean6, s1, boolean7, ageRange0, boolean8, s2, boolean9, s3, s4, boolean10, gender0, boolean11, s5, ((Date)serializable0), boolean12, s6, boolean13, s7, boolean14, gender1, boolean15, s8, boolean16, s9, boolean17, boolean18, boolean19, s10, Boolean.valueOf(z));
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final PartnerAccount[] newArray(int v) {
            return new PartnerAccount[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    private final String accountCreationDate;
    private final Boolean accountCreationDateNeedsAgreement;
    private final AgeRange ageRange;
    private final Boolean ageRangeNeedsAgreement;
    private final String birthday;
    private final Boolean birthdayNeedsAgreement;
    private final String birthdayType;
    private final String birthyear;
    private final Boolean birthyearNeedsAgreement;
    private final String ci;
    private final Date ciAuthenticatedAt;
    private final Boolean ciNeedsAgreement;
    private final String displayId;
    private final String email;
    private final Boolean emailNeedsAgreement;
    private final Gender gender;
    private final Boolean genderNeedsAgreement;
    private final Boolean isEmailValid;
    private final Boolean isEmailVerified;
    private final Boolean isKakaotalkUser;
    private final Boolean isKorean;
    private final Boolean isKoreanNeedsAgreement;
    private final String legalBirthDate;
    private final Boolean legalBirthDateNeedsAgreement;
    private final Gender legalGender;
    private final Boolean legalGenderNeedsAgreement;
    private final String legalName;
    private final Boolean legalNameNeedsAgreement;
    private final String name;
    private final Boolean nameNeedsAgreement;
    private final String phoneNumber;
    private final Boolean phoneNumberNeedsAgreement;
    private final Profile profile;
    private final Boolean profileImageNeedsAgreement;
    private final Boolean profileNeedsAgreement;
    private final Boolean profileNicknameNeedsAgreement;
    private final Boolean unificationStatus;

    static {
        PartnerAccount.CREATOR = new Creator();
    }

    public PartnerAccount(Boolean boolean0, Boolean boolean1, Boolean boolean2, Profile profile0, Boolean boolean3, String s, Boolean boolean4, Boolean boolean5, Boolean boolean6, String s1, Boolean boolean7, AgeRange ageRange0, Boolean boolean8, String s2, Boolean boolean9, String s3, String s4, Boolean boolean10, Gender gender0, Boolean boolean11, String s5, Date date0, Boolean boolean12, String s6, Boolean boolean13, String s7, Boolean boolean14, Gender gender1, Boolean boolean15, String s8, Boolean boolean16, String s9, Boolean boolean17, Boolean boolean18, Boolean boolean19, String s10, Boolean boolean20) {
        super();
        this.profileNeedsAgreement = boolean0;
        this.profileNicknameNeedsAgreement = boolean1;
        this.profileImageNeedsAgreement = boolean2;
        this.profile = profile0;
        this.nameNeedsAgreement = boolean3;
        this.name = s;
        this.emailNeedsAgreement = boolean4;
        this.isEmailValid = boolean5;
        this.isEmailVerified = boolean6;
        this.email = s1;
        this.ageRangeNeedsAgreement = boolean7;
        this.ageRange = ageRange0;
        this.birthyearNeedsAgreement = boolean8;
        this.birthyear = s2;
        this.birthdayNeedsAgreement = boolean9;
        this.birthday = s3;
        this.birthdayType = s4;
        this.genderNeedsAgreement = boolean10;
        this.gender = gender0;
        this.ciNeedsAgreement = boolean11;
        this.ci = s5;
        this.ciAuthenticatedAt = date0;
        this.legalNameNeedsAgreement = boolean12;
        this.legalName = s6;
        this.legalBirthDateNeedsAgreement = boolean13;
        this.legalBirthDate = s7;
        this.legalGenderNeedsAgreement = boolean14;
        this.legalGender = gender1;
        this.phoneNumberNeedsAgreement = boolean15;
        this.phoneNumber = s8;
        this.isKakaotalkUser = boolean16;
        this.displayId = s9;
        this.isKoreanNeedsAgreement = boolean17;
        this.isKorean = boolean18;
        this.accountCreationDateNeedsAgreement = boolean19;
        this.accountCreationDate = s10;
        this.unificationStatus = boolean20;
    }

    public final Boolean component1() {
        return this.profileNeedsAgreement;
    }

    public final String component10() {
        return this.email;
    }

    public final Boolean component11() {
        return this.ageRangeNeedsAgreement;
    }

    public final AgeRange component12() {
        return this.ageRange;
    }

    public final Boolean component13() {
        return this.birthyearNeedsAgreement;
    }

    public final String component14() {
        return this.birthyear;
    }

    public final Boolean component15() {
        return this.birthdayNeedsAgreement;
    }

    public final String component16() {
        return this.birthday;
    }

    public final String component17() {
        return this.birthdayType;
    }

    public final Boolean component18() {
        return this.genderNeedsAgreement;
    }

    public final Gender component19() {
        return this.gender;
    }

    public final Boolean component2() {
        return this.profileNicknameNeedsAgreement;
    }

    public final Boolean component20() {
        return this.ciNeedsAgreement;
    }

    public final String component21() {
        return this.ci;
    }

    public final Date component22() {
        return this.ciAuthenticatedAt;
    }

    public final Boolean component23() {
        return this.legalNameNeedsAgreement;
    }

    public final String component24() {
        return this.legalName;
    }

    public final Boolean component25() {
        return this.legalBirthDateNeedsAgreement;
    }

    public final String component26() {
        return this.legalBirthDate;
    }

    public final Boolean component27() {
        return this.legalGenderNeedsAgreement;
    }

    public final Gender component28() {
        return this.legalGender;
    }

    public final Boolean component29() {
        return this.phoneNumberNeedsAgreement;
    }

    public final Boolean component3() {
        return this.profileImageNeedsAgreement;
    }

    public final String component30() {
        return this.phoneNumber;
    }

    public final Boolean component31() {
        return this.isKakaotalkUser;
    }

    public final String component32() {
        return this.displayId;
    }

    public final Boolean component33() {
        return this.isKoreanNeedsAgreement;
    }

    public final Boolean component34() {
        return this.isKorean;
    }

    public final Boolean component35() {
        return this.accountCreationDateNeedsAgreement;
    }

    public final String component36() {
        return this.accountCreationDate;
    }

    public final Boolean component37() {
        return this.unificationStatus;
    }

    public final Profile component4() {
        return this.profile;
    }

    public final Boolean component5() {
        return this.nameNeedsAgreement;
    }

    public final String component6() {
        return this.name;
    }

    public final Boolean component7() {
        return this.emailNeedsAgreement;
    }

    public final Boolean component8() {
        return this.isEmailValid;
    }

    public final Boolean component9() {
        return this.isEmailVerified;
    }

    public final PartnerAccount copy(Boolean boolean0, Boolean boolean1, Boolean boolean2, Profile profile0, Boolean boolean3, String s, Boolean boolean4, Boolean boolean5, Boolean boolean6, String s1, Boolean boolean7, AgeRange ageRange0, Boolean boolean8, String s2, Boolean boolean9, String s3, String s4, Boolean boolean10, Gender gender0, Boolean boolean11, String s5, Date date0, Boolean boolean12, String s6, Boolean boolean13, String s7, Boolean boolean14, Gender gender1, Boolean boolean15, String s8, Boolean boolean16, String s9, Boolean boolean17, Boolean boolean18, Boolean boolean19, String s10, Boolean boolean20) {
        return new PartnerAccount(boolean0, boolean1, boolean2, profile0, boolean3, s, boolean4, boolean5, boolean6, s1, boolean7, ageRange0, boolean8, s2, boolean9, s3, s4, boolean10, gender0, boolean11, s5, date0, boolean12, s6, boolean13, s7, boolean14, gender1, boolean15, s8, boolean16, s9, boolean17, boolean18, boolean19, s10, boolean20);
    }

    public static PartnerAccount copy$default(PartnerAccount partnerAccount0, Boolean boolean0, Boolean boolean1, Boolean boolean2, Profile profile0, Boolean boolean3, String s, Boolean boolean4, Boolean boolean5, Boolean boolean6, String s1, Boolean boolean7, AgeRange ageRange0, Boolean boolean8, String s2, Boolean boolean9, String s3, String s4, Boolean boolean10, Gender gender0, Boolean boolean11, String s5, Date date0, Boolean boolean12, String s6, Boolean boolean13, String s7, Boolean boolean14, Gender gender1, Boolean boolean15, String s8, Boolean boolean16, String s9, Boolean boolean17, Boolean boolean18, Boolean boolean19, String s10, Boolean boolean20, int v, int v1, Object object0) {
        Boolean boolean21 = (v & 1) == 0 ? boolean0 : partnerAccount0.profileNeedsAgreement;
        Boolean boolean22 = (v & 2) == 0 ? boolean1 : partnerAccount0.profileNicknameNeedsAgreement;
        Boolean boolean23 = (v & 4) == 0 ? boolean2 : partnerAccount0.profileImageNeedsAgreement;
        Profile profile1 = (v & 8) == 0 ? profile0 : partnerAccount0.profile;
        Boolean boolean24 = (v & 16) == 0 ? boolean3 : partnerAccount0.nameNeedsAgreement;
        String s11 = (v & 0x20) == 0 ? s : partnerAccount0.name;
        Boolean boolean25 = (v & 0x40) == 0 ? boolean4 : partnerAccount0.emailNeedsAgreement;
        Boolean boolean26 = (v & 0x80) == 0 ? boolean5 : partnerAccount0.isEmailValid;
        Boolean boolean27 = (v & 0x100) == 0 ? boolean6 : partnerAccount0.isEmailVerified;
        String s12 = (v & 0x200) == 0 ? s1 : partnerAccount0.email;
        Boolean boolean28 = (v & 0x400) == 0 ? boolean7 : partnerAccount0.ageRangeNeedsAgreement;
        AgeRange ageRange1 = (v & 0x800) == 0 ? ageRange0 : partnerAccount0.ageRange;
        Boolean boolean29 = (v & 0x1000) == 0 ? boolean8 : partnerAccount0.birthyearNeedsAgreement;
        String s13 = (v & 0x2000) == 0 ? s2 : partnerAccount0.birthyear;
        Boolean boolean30 = (v & 0x4000) == 0 ? boolean9 : partnerAccount0.birthdayNeedsAgreement;
        String s14 = (v & 0x8000) == 0 ? s3 : partnerAccount0.birthday;
        String s15 = (v & 0x10000) == 0 ? s4 : partnerAccount0.birthdayType;
        Boolean boolean31 = (v & 0x20000) == 0 ? boolean10 : partnerAccount0.genderNeedsAgreement;
        Gender gender2 = (v & 0x40000) == 0 ? gender0 : partnerAccount0.gender;
        Boolean boolean32 = (v & 0x80000) == 0 ? boolean11 : partnerAccount0.ciNeedsAgreement;
        String s16 = (v & 0x100000) == 0 ? s5 : partnerAccount0.ci;
        Date date1 = (v & 0x200000) == 0 ? date0 : partnerAccount0.ciAuthenticatedAt;
        Boolean boolean33 = (v & 0x400000) == 0 ? boolean12 : partnerAccount0.legalNameNeedsAgreement;
        String s17 = (v & 0x800000) == 0 ? s6 : partnerAccount0.legalName;
        Boolean boolean34 = (v & 0x1000000) == 0 ? boolean13 : partnerAccount0.legalBirthDateNeedsAgreement;
        String s18 = (v & 0x2000000) == 0 ? s7 : partnerAccount0.legalBirthDate;
        Boolean boolean35 = (v & 0x4000000) == 0 ? boolean14 : partnerAccount0.legalGenderNeedsAgreement;
        Gender gender3 = (v & 0x8000000) == 0 ? gender1 : partnerAccount0.legalGender;
        Boolean boolean36 = (v & 0x10000000) == 0 ? boolean15 : partnerAccount0.phoneNumberNeedsAgreement;
        String s19 = (v & 0x20000000) == 0 ? s8 : partnerAccount0.phoneNumber;
        Boolean boolean37 = (v & 0x40000000) == 0 ? boolean16 : partnerAccount0.isKakaotalkUser;
        String s20 = (v & 0x80000000) == 0 ? s9 : partnerAccount0.displayId;
        Boolean boolean38 = (v1 & 1) == 0 ? boolean17 : partnerAccount0.isKoreanNeedsAgreement;
        Boolean boolean39 = (v1 & 2) == 0 ? boolean18 : partnerAccount0.isKorean;
        Boolean boolean40 = (v1 & 4) == 0 ? boolean19 : partnerAccount0.accountCreationDateNeedsAgreement;
        String s21 = (v1 & 8) == 0 ? s10 : partnerAccount0.accountCreationDate;
        return (v1 & 16) == 0 ? partnerAccount0.copy(boolean21, boolean22, boolean23, profile1, boolean24, s11, boolean25, boolean26, boolean27, s12, boolean28, ageRange1, boolean29, s13, boolean30, s14, s15, boolean31, gender2, boolean32, s16, date1, boolean33, s17, boolean34, s18, boolean35, gender3, boolean36, s19, boolean37, s20, boolean38, boolean39, boolean40, s21, boolean20) : partnerAccount0.copy(boolean21, boolean22, boolean23, profile1, boolean24, s11, boolean25, boolean26, boolean27, s12, boolean28, ageRange1, boolean29, s13, boolean30, s14, s15, boolean31, gender2, boolean32, s16, date1, boolean33, s17, boolean34, s18, boolean35, gender3, boolean36, s19, boolean37, s20, boolean38, boolean39, boolean40, s21, partnerAccount0.unificationStatus);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof PartnerAccount)) {
            return false;
        }
        PartnerAccount partnerAccount0 = (PartnerAccount)object0;
        if(!A.areEqual(this.profileNeedsAgreement, partnerAccount0.profileNeedsAgreement)) {
            return false;
        }
        if(!A.areEqual(this.profileNicknameNeedsAgreement, partnerAccount0.profileNicknameNeedsAgreement)) {
            return false;
        }
        if(!A.areEqual(this.profileImageNeedsAgreement, partnerAccount0.profileImageNeedsAgreement)) {
            return false;
        }
        if(!A.areEqual(this.profile, partnerAccount0.profile)) {
            return false;
        }
        if(!A.areEqual(this.nameNeedsAgreement, partnerAccount0.nameNeedsAgreement)) {
            return false;
        }
        if(!A.areEqual(this.name, partnerAccount0.name)) {
            return false;
        }
        if(!A.areEqual(this.emailNeedsAgreement, partnerAccount0.emailNeedsAgreement)) {
            return false;
        }
        if(!A.areEqual(this.isEmailValid, partnerAccount0.isEmailValid)) {
            return false;
        }
        if(!A.areEqual(this.isEmailVerified, partnerAccount0.isEmailVerified)) {
            return false;
        }
        if(!A.areEqual(this.email, partnerAccount0.email)) {
            return false;
        }
        if(!A.areEqual(this.ageRangeNeedsAgreement, partnerAccount0.ageRangeNeedsAgreement)) {
            return false;
        }
        if(this.ageRange != partnerAccount0.ageRange) {
            return false;
        }
        if(!A.areEqual(this.birthyearNeedsAgreement, partnerAccount0.birthyearNeedsAgreement)) {
            return false;
        }
        if(!A.areEqual(this.birthyear, partnerAccount0.birthyear)) {
            return false;
        }
        if(!A.areEqual(this.birthdayNeedsAgreement, partnerAccount0.birthdayNeedsAgreement)) {
            return false;
        }
        if(!A.areEqual(this.birthday, partnerAccount0.birthday)) {
            return false;
        }
        if(!A.areEqual(this.birthdayType, partnerAccount0.birthdayType)) {
            return false;
        }
        if(!A.areEqual(this.genderNeedsAgreement, partnerAccount0.genderNeedsAgreement)) {
            return false;
        }
        if(this.gender != partnerAccount0.gender) {
            return false;
        }
        if(!A.areEqual(this.ciNeedsAgreement, partnerAccount0.ciNeedsAgreement)) {
            return false;
        }
        if(!A.areEqual(this.ci, partnerAccount0.ci)) {
            return false;
        }
        if(!A.areEqual(this.ciAuthenticatedAt, partnerAccount0.ciAuthenticatedAt)) {
            return false;
        }
        if(!A.areEqual(this.legalNameNeedsAgreement, partnerAccount0.legalNameNeedsAgreement)) {
            return false;
        }
        if(!A.areEqual(this.legalName, partnerAccount0.legalName)) {
            return false;
        }
        if(!A.areEqual(this.legalBirthDateNeedsAgreement, partnerAccount0.legalBirthDateNeedsAgreement)) {
            return false;
        }
        if(!A.areEqual(this.legalBirthDate, partnerAccount0.legalBirthDate)) {
            return false;
        }
        if(!A.areEqual(this.legalGenderNeedsAgreement, partnerAccount0.legalGenderNeedsAgreement)) {
            return false;
        }
        if(this.legalGender != partnerAccount0.legalGender) {
            return false;
        }
        if(!A.areEqual(this.phoneNumberNeedsAgreement, partnerAccount0.phoneNumberNeedsAgreement)) {
            return false;
        }
        if(!A.areEqual(this.phoneNumber, partnerAccount0.phoneNumber)) {
            return false;
        }
        if(!A.areEqual(this.isKakaotalkUser, partnerAccount0.isKakaotalkUser)) {
            return false;
        }
        if(!A.areEqual(this.displayId, partnerAccount0.displayId)) {
            return false;
        }
        if(!A.areEqual(this.isKoreanNeedsAgreement, partnerAccount0.isKoreanNeedsAgreement)) {
            return false;
        }
        if(!A.areEqual(this.isKorean, partnerAccount0.isKorean)) {
            return false;
        }
        if(!A.areEqual(this.accountCreationDateNeedsAgreement, partnerAccount0.accountCreationDateNeedsAgreement)) {
            return false;
        }
        return A.areEqual(this.accountCreationDate, partnerAccount0.accountCreationDate) ? A.areEqual(this.unificationStatus, partnerAccount0.unificationStatus) : false;
    }

    public final String getAccountCreationDate() {
        return this.accountCreationDate;
    }

    public final Boolean getAccountCreationDateNeedsAgreement() {
        return this.accountCreationDateNeedsAgreement;
    }

    public final AgeRange getAgeRange() {
        return this.ageRange;
    }

    public final Boolean getAgeRangeNeedsAgreement() {
        return this.ageRangeNeedsAgreement;
    }

    public final String getBirthday() {
        return this.birthday;
    }

    public final Boolean getBirthdayNeedsAgreement() {
        return this.birthdayNeedsAgreement;
    }

    public final String getBirthdayType() {
        return this.birthdayType;
    }

    public final String getBirthyear() {
        return this.birthyear;
    }

    public final Boolean getBirthyearNeedsAgreement() {
        return this.birthyearNeedsAgreement;
    }

    public final String getCi() {
        return this.ci;
    }

    public final Date getCiAuthenticatedAt() {
        return this.ciAuthenticatedAt;
    }

    public final Boolean getCiNeedsAgreement() {
        return this.ciNeedsAgreement;
    }

    public final String getDisplayId() {
        return this.displayId;
    }

    public final String getEmail() {
        return this.email;
    }

    public final Boolean getEmailNeedsAgreement() {
        return this.emailNeedsAgreement;
    }

    public final Gender getGender() {
        return this.gender;
    }

    public final Boolean getGenderNeedsAgreement() {
        return this.genderNeedsAgreement;
    }

    public final String getLegalBirthDate() {
        return this.legalBirthDate;
    }

    public final Boolean getLegalBirthDateNeedsAgreement() {
        return this.legalBirthDateNeedsAgreement;
    }

    public final Gender getLegalGender() {
        return this.legalGender;
    }

    public final Boolean getLegalGenderNeedsAgreement() {
        return this.legalGenderNeedsAgreement;
    }

    public final String getLegalName() {
        return this.legalName;
    }

    public final Boolean getLegalNameNeedsAgreement() {
        return this.legalNameNeedsAgreement;
    }

    public final String getName() {
        return this.name;
    }

    public final Boolean getNameNeedsAgreement() {
        return this.nameNeedsAgreement;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final Boolean getPhoneNumberNeedsAgreement() {
        return this.phoneNumberNeedsAgreement;
    }

    public final Profile getProfile() {
        return this.profile;
    }

    public final Boolean getProfileImageNeedsAgreement() {
        return this.profileImageNeedsAgreement;
    }

    public final Boolean getProfileNeedsAgreement() {
        return this.profileNeedsAgreement;
    }

    public final Boolean getProfileNicknameNeedsAgreement() {
        return this.profileNicknameNeedsAgreement;
    }

    public final Boolean getUnificationStatus() {
        return this.unificationStatus;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.profileNeedsAgreement == null ? 0 : this.profileNeedsAgreement.hashCode();
        int v2 = this.profileNicknameNeedsAgreement == null ? 0 : this.profileNicknameNeedsAgreement.hashCode();
        int v3 = this.profileImageNeedsAgreement == null ? 0 : this.profileImageNeedsAgreement.hashCode();
        int v4 = this.profile == null ? 0 : this.profile.hashCode();
        int v5 = this.nameNeedsAgreement == null ? 0 : this.nameNeedsAgreement.hashCode();
        int v6 = this.name == null ? 0 : this.name.hashCode();
        int v7 = this.emailNeedsAgreement == null ? 0 : this.emailNeedsAgreement.hashCode();
        int v8 = this.isEmailValid == null ? 0 : this.isEmailValid.hashCode();
        int v9 = this.isEmailVerified == null ? 0 : this.isEmailVerified.hashCode();
        int v10 = this.email == null ? 0 : this.email.hashCode();
        int v11 = this.ageRangeNeedsAgreement == null ? 0 : this.ageRangeNeedsAgreement.hashCode();
        int v12 = this.ageRange == null ? 0 : this.ageRange.hashCode();
        int v13 = this.birthyearNeedsAgreement == null ? 0 : this.birthyearNeedsAgreement.hashCode();
        int v14 = this.birthyear == null ? 0 : this.birthyear.hashCode();
        int v15 = this.birthdayNeedsAgreement == null ? 0 : this.birthdayNeedsAgreement.hashCode();
        int v16 = this.birthday == null ? 0 : this.birthday.hashCode();
        int v17 = this.birthdayType == null ? 0 : this.birthdayType.hashCode();
        int v18 = this.genderNeedsAgreement == null ? 0 : this.genderNeedsAgreement.hashCode();
        int v19 = this.gender == null ? 0 : this.gender.hashCode();
        int v20 = this.ciNeedsAgreement == null ? 0 : this.ciNeedsAgreement.hashCode();
        int v21 = this.ci == null ? 0 : this.ci.hashCode();
        int v22 = this.ciAuthenticatedAt == null ? 0 : this.ciAuthenticatedAt.hashCode();
        int v23 = this.legalNameNeedsAgreement == null ? 0 : this.legalNameNeedsAgreement.hashCode();
        int v24 = this.legalName == null ? 0 : this.legalName.hashCode();
        int v25 = this.legalBirthDateNeedsAgreement == null ? 0 : this.legalBirthDateNeedsAgreement.hashCode();
        int v26 = this.legalBirthDate == null ? 0 : this.legalBirthDate.hashCode();
        int v27 = this.legalGenderNeedsAgreement == null ? 0 : this.legalGenderNeedsAgreement.hashCode();
        int v28 = this.legalGender == null ? 0 : this.legalGender.hashCode();
        int v29 = this.phoneNumberNeedsAgreement == null ? 0 : this.phoneNumberNeedsAgreement.hashCode();
        int v30 = this.phoneNumber == null ? 0 : this.phoneNumber.hashCode();
        int v31 = this.isKakaotalkUser == null ? 0 : this.isKakaotalkUser.hashCode();
        int v32 = this.displayId == null ? 0 : this.displayId.hashCode();
        int v33 = this.isKoreanNeedsAgreement == null ? 0 : this.isKoreanNeedsAgreement.hashCode();
        int v34 = this.isKorean == null ? 0 : this.isKorean.hashCode();
        int v35 = this.accountCreationDateNeedsAgreement == null ? 0 : this.accountCreationDateNeedsAgreement.hashCode();
        int v36 = this.accountCreationDate == null ? 0 : this.accountCreationDate.hashCode();
        Boolean boolean0 = this.unificationStatus;
        if(boolean0 != null) {
            v = boolean0.hashCode();
        }
        return (((((((((((((((((((((((((((((((((((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v5) * 0x1F + v6) * 0x1F + v7) * 0x1F + v8) * 0x1F + v9) * 0x1F + v10) * 0x1F + v11) * 0x1F + v12) * 0x1F + v13) * 0x1F + v14) * 0x1F + v15) * 0x1F + v16) * 0x1F + v17) * 0x1F + v18) * 0x1F + v19) * 0x1F + v20) * 0x1F + v21) * 0x1F + v22) * 0x1F + v23) * 0x1F + v24) * 0x1F + v25) * 0x1F + v26) * 0x1F + v27) * 0x1F + v28) * 0x1F + v29) * 0x1F + v30) * 0x1F + v31) * 0x1F + v32) * 0x1F + v33) * 0x1F + v34) * 0x1F + v35) * 0x1F + v36) * 0x1F + v;
    }

    public final Boolean isEmailValid() {
        return this.isEmailValid;
    }

    public final Boolean isEmailVerified() {
        return this.isEmailVerified;
    }

    public final Boolean isKakaotalkUser() {
        return this.isKakaotalkUser;
    }

    public final Boolean isKorean() {
        return this.isKorean;
    }

    public final Boolean isKoreanNeedsAgreement() {
        return this.isKoreanNeedsAgreement;
    }

    @Override
    public String toString() {
        return "PartnerAccount(profileNeedsAgreement=" + this.profileNeedsAgreement + ", profileNicknameNeedsAgreement=" + this.profileNicknameNeedsAgreement + ", profileImageNeedsAgreement=" + this.profileImageNeedsAgreement + ", profile=" + this.profile + ", nameNeedsAgreement=" + this.nameNeedsAgreement + ", name=" + this.name + ", emailNeedsAgreement=" + this.emailNeedsAgreement + ", isEmailValid=" + this.isEmailValid + ", isEmailVerified=" + this.isEmailVerified + ", email=" + this.email + ", ageRangeNeedsAgreement=" + this.ageRangeNeedsAgreement + ", ageRange=" + this.ageRange + ", birthyearNeedsAgreement=" + this.birthyearNeedsAgreement + ", birthyear=" + this.birthyear + ", birthdayNeedsAgreement=" + this.birthdayNeedsAgreement + ", birthday=" + this.birthday + ", birthdayType=" + this.birthdayType + ", genderNeedsAgreement=" + this.genderNeedsAgreement + ", gender=" + this.gender + ", ciNeedsAgreement=" + this.ciNeedsAgreement + ", ci=" + this.ci + ", ciAuthenticatedAt=" + this.ciAuthenticatedAt + ", legalNameNeedsAgreement=" + this.legalNameNeedsAgreement + ", legalName=" + this.legalName + ", legalBirthDateNeedsAgreement=" + this.legalBirthDateNeedsAgreement + ", legalBirthDate=" + this.legalBirthDate + ", legalGenderNeedsAgreement=" + this.legalGenderNeedsAgreement + ", legalGender=" + this.legalGender + ", phoneNumberNeedsAgreement=" + this.phoneNumberNeedsAgreement + ", phoneNumber=" + this.phoneNumber + ", isKakaotalkUser=" + this.isKakaotalkUser + ", displayId=" + this.displayId + ", isKoreanNeedsAgreement=" + this.isKoreanNeedsAgreement + ", isKorean=" + this.isKorean + ", accountCreationDateNeedsAgreement=" + this.accountCreationDateNeedsAgreement + ", accountCreationDate=" + this.accountCreationDate + ", unificationStatus=" + this.unificationStatus + ')';
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "out");
        Boolean boolean0 = this.profileNeedsAgreement;
        if(boolean0 == null) {
            parcel0.writeInt(0);
        }
        else {
            a.B(parcel0, 1, boolean0);
        }
        Boolean boolean1 = this.profileNicknameNeedsAgreement;
        if(boolean1 == null) {
            parcel0.writeInt(0);
        }
        else {
            a.B(parcel0, 1, boolean1);
        }
        Boolean boolean2 = this.profileImageNeedsAgreement;
        if(boolean2 == null) {
            parcel0.writeInt(0);
        }
        else {
            a.B(parcel0, 1, boolean2);
        }
        parcel0.writeParcelable(this.profile, v);
        Boolean boolean3 = this.nameNeedsAgreement;
        if(boolean3 == null) {
            parcel0.writeInt(0);
        }
        else {
            a.B(parcel0, 1, boolean3);
        }
        parcel0.writeString(this.name);
        Boolean boolean4 = this.emailNeedsAgreement;
        if(boolean4 == null) {
            parcel0.writeInt(0);
        }
        else {
            a.B(parcel0, 1, boolean4);
        }
        Boolean boolean5 = this.isEmailValid;
        if(boolean5 == null) {
            parcel0.writeInt(0);
        }
        else {
            a.B(parcel0, 1, boolean5);
        }
        Boolean boolean6 = this.isEmailVerified;
        if(boolean6 == null) {
            parcel0.writeInt(0);
        }
        else {
            a.B(parcel0, 1, boolean6);
        }
        parcel0.writeString(this.email);
        Boolean boolean7 = this.ageRangeNeedsAgreement;
        if(boolean7 == null) {
            parcel0.writeInt(0);
        }
        else {
            a.B(parcel0, 1, boolean7);
        }
        AgeRange ageRange0 = this.ageRange;
        if(ageRange0 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            parcel0.writeString(ageRange0.name());
        }
        Boolean boolean8 = this.birthyearNeedsAgreement;
        if(boolean8 == null) {
            parcel0.writeInt(0);
        }
        else {
            a.B(parcel0, 1, boolean8);
        }
        parcel0.writeString(this.birthyear);
        Boolean boolean9 = this.birthdayNeedsAgreement;
        if(boolean9 == null) {
            parcel0.writeInt(0);
        }
        else {
            a.B(parcel0, 1, boolean9);
        }
        parcel0.writeString(this.birthday);
        parcel0.writeString(this.birthdayType);
        Boolean boolean10 = this.genderNeedsAgreement;
        if(boolean10 == null) {
            parcel0.writeInt(0);
        }
        else {
            a.B(parcel0, 1, boolean10);
        }
        Gender gender0 = this.gender;
        if(gender0 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            parcel0.writeString(gender0.name());
        }
        Boolean boolean11 = this.ciNeedsAgreement;
        if(boolean11 == null) {
            parcel0.writeInt(0);
        }
        else {
            a.B(parcel0, 1, boolean11);
        }
        parcel0.writeString(this.ci);
        parcel0.writeSerializable(this.ciAuthenticatedAt);
        Boolean boolean12 = this.legalNameNeedsAgreement;
        if(boolean12 == null) {
            parcel0.writeInt(0);
        }
        else {
            a.B(parcel0, 1, boolean12);
        }
        parcel0.writeString(this.legalName);
        Boolean boolean13 = this.legalBirthDateNeedsAgreement;
        if(boolean13 == null) {
            parcel0.writeInt(0);
        }
        else {
            a.B(parcel0, 1, boolean13);
        }
        parcel0.writeString(this.legalBirthDate);
        Boolean boolean14 = this.legalGenderNeedsAgreement;
        if(boolean14 == null) {
            parcel0.writeInt(0);
        }
        else {
            a.B(parcel0, 1, boolean14);
        }
        Gender gender1 = this.legalGender;
        if(gender1 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            parcel0.writeString(gender1.name());
        }
        Boolean boolean15 = this.phoneNumberNeedsAgreement;
        if(boolean15 == null) {
            parcel0.writeInt(0);
        }
        else {
            a.B(parcel0, 1, boolean15);
        }
        parcel0.writeString(this.phoneNumber);
        Boolean boolean16 = this.isKakaotalkUser;
        if(boolean16 == null) {
            parcel0.writeInt(0);
        }
        else {
            a.B(parcel0, 1, boolean16);
        }
        parcel0.writeString(this.displayId);
        Boolean boolean17 = this.isKoreanNeedsAgreement;
        if(boolean17 == null) {
            parcel0.writeInt(0);
        }
        else {
            a.B(parcel0, 1, boolean17);
        }
        Boolean boolean18 = this.isKorean;
        if(boolean18 == null) {
            parcel0.writeInt(0);
        }
        else {
            a.B(parcel0, 1, boolean18);
        }
        Boolean boolean19 = this.accountCreationDateNeedsAgreement;
        if(boolean19 == null) {
            parcel0.writeInt(0);
        }
        else {
            a.B(parcel0, 1, boolean19);
        }
        parcel0.writeString(this.accountCreationDate);
        Boolean boolean20 = this.unificationStatus;
        if(boolean20 == null) {
            parcel0.writeInt(0);
            return;
        }
        a.B(parcel0, 1, boolean20);
    }
}

