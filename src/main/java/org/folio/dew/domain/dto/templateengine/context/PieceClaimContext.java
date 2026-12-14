package org.folio.dew.domain.dto.templateengine.context;

import lombok.Builder;
import lombok.Data;

/**
 * Claim state of a claimed piece, same path as the stored {@code piece.claim}.
 */
@Data
@Builder
public class PieceClaimContext {
  private PieceClaimSequenceContext sequence;
}
