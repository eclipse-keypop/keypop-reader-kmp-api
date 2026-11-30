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
package org.eclipse.keypop.reader.transaction.spi

import org.eclipse.keypop.reader.CardCommunicationException
import org.eclipse.keypop.reader.InvalidCardResponseException
import org.eclipse.keypop.reader.ReaderCommunicationException

/**
 * [Normative definition -- Terminal Reader API 3.0, Card Transaction
 * Manager](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_CardTransactionManager)
 *
 * @since 3.0.0
 */
public interface CardTransactionManager {
  /**
   * [Normative definition -- Terminal Reader API 3.0, Process
   * Commands](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#op_CardTransactionManager_processCommands)
   *
   * @throws CardCommunicationException
   * @throws InvalidCardResponseException
   * @throws ReaderCommunicationException
   * @since 3.0.0
   */
  @Throws(
      CardCommunicationException::class,
      InvalidCardResponseException::class,
      ReaderCommunicationException::class)
  public fun processCommands()
}
