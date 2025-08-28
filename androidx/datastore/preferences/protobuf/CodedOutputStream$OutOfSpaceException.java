package androidx.datastore.preferences.protobuf;

import java.io.IOException;

public class CodedOutputStream.OutOfSpaceException extends IOException {
    private static final String MESSAGE = "CodedOutputStream was writing to a flat byte array and ran out of space.";
    private static final long serialVersionUID = 0x9F95917C52CE6E25L;

    public CodedOutputStream.OutOfSpaceException() {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.");
    }

    public CodedOutputStream.OutOfSpaceException(String s) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + s);
    }

    public CodedOutputStream.OutOfSpaceException(String s, Throwable throwable0) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + s, throwable0);
    }

    public CodedOutputStream.OutOfSpaceException(Throwable throwable0) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", throwable0);
    }
}

