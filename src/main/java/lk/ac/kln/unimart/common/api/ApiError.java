package lk.ac.kln.unimart.common.api;

import java.time.Instant;
import java.util.Map;

public record ApiError(
    int code,
    String message,
    String path,
    Instant timestamp,
    Map<String, String> fieldErrors
) {
}
