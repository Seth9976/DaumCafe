package Y5;

import com.google.firebase.encoders.proto.Protobuf.IntEncoding;

public @interface e {
    Protobuf.IntEncoding intEncoding() default Protobuf.IntEncoding.DEFAULT;

    int tag();
}

