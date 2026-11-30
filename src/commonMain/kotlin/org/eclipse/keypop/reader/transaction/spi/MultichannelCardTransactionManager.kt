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
 * [Normative definition -- Terminal Reader API 3.0, Multichannel Card Transaction
 * Manager](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_MultichannelCardTransactionManager)
 *
 * @since 3.0.0
 */
public interface MultichannelCardTransactionManager : CardTransactionManager {
  /**
   * [Normative definition -- Terminal Reader API 3.0, Close
   * Channel](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#op_MultichannelCardTransactionManager_closeChannel)
   *
   * @throws CardCommunicationException
   * @throws ReaderCommunicationException
   * @since 3.0.0
   */
  @Throws(CardCommunicationException::class, ReaderCommunicationException::class)
  public fun closeChannel()

  /**
   * [Normative definition -- Terminal Reader API 3.0, Process Commands And Close
   * Channel](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#op_MultichannelCardTransactionManager_processCommandsAndCloseChannel)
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
  public fun processCommandsAndCloseChannel()
}
