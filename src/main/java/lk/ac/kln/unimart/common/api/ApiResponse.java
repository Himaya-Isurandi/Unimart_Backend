package lk.ac.kln.unimart.common.api;

import java.time.Instant;

public record ApiResponse(String service, String status, Instant time) {
}
