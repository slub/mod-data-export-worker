package org.folio.dew.domain.dto.templateengine.context;

import lombok.Builder;
import lombok.Data;

/**
 * Claim sequence position of a claimed piece, copied from the stored {@code piece.claim.sequence}.
 */
@Data
@Builder
public class PieceClaimSequenceContext {
  private String id;
  private Integer stage;
}
