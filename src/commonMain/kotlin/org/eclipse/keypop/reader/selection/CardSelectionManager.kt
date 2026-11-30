/* **************************************************************************************
 * Copyright (c) 2026 Calypso Networks Association https://calypsonet.org/
 *
 * See the NOTICE file(s) distributed with this work for additional information
 * regarding copyright ownership.
 *
 * This program and the accompanying materials are made available under the terms of the
 * MIT License which is available at https://opensource.org/licenses/MIT
 *
 * SPDX-License-Identifier: MIT
 ************************************************************************************** */
package org.eclipse.keypop.reader.selection

import org.eclipse.keypop.reader.selection.spi.IsoCardSelectionExtension

/**
 * [Normative definition -- Terminal Reader API 3.0, Card Selection
 * Manager](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_CardSelectionManager)
 *
 * @since 3.0.0
 */
public interface CardSelectionManager<T : CardSelectionManager<T>> {
  /** @since 3.0.0 */
  public fun prepareIsoSelectionCase(
      selectionCaseId: Int,
      cardSelector: IsoCardSelector,
      cardSelectionExtension: IsoCardSelectionExtension
  ): T

  /** @since 3.0.0 */
  public fun exportCardSelectionScenario(): String

  /** @since 3.0.0 */
  public fun importCardSelectionScenario(cardSelectionScenario: String): T

  /** @since 3.0.0 */
  public fun exportProcessedCardSelectionScenario(): String
}
