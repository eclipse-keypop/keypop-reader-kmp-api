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
package org.eclipse.keypop.reader

import org.eclipse.keypop.reader.selection.MultichannelCardSelectionManager
import org.eclipse.keypop.reader.selection.SequentialCardSelectionManager
import org.eclipse.keypop.reader.selection.SingleCardSelectionManager

/**
 * [Normative definition -- Terminal Reader API 3.0, Reader API
 * Factory](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_ReaderApiFactory)
 *
 * @since 3.0.0
 */
public interface ReaderApiFactory {
  /**
   * [Normative definition -- Terminal Reader API 3.0, Get Card Reader
   * Registry](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#op_ReaderApiFactory_getCardReaderRegistry)
   *
   * @since 3.0.0
   */
  public fun getCardReaderRegistry(): CardReaderRegistry

  /**
   * [Normative definition -- Terminal Reader API 3.0, Create Single Card Selection
   * Manager](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#op_ReaderApiFactory_createSingleCardSelectionManager)
   *
   * @since 3.0.0
   */
  public fun createSingleCardSelectionManager(): SingleCardSelectionManager

  /**
   * [Normative definition -- Terminal Reader API 3.0, Create Sequential Card Selection
   * Manager](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#op_ReaderApiFactory_createSequentialCardSelectionManager)
   *
   * @since 3.0.0
   */
  public fun createSequentialCardSelectionManager(): SequentialCardSelectionManager

  /**
   * [Normative definition -- Terminal Reader API 3.0, Create Multichannel Card Selection
   * Manager](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#op_ReaderApiFactory_createMultichannelCardSelectionManager)
   *
   * @since 3.0.0
   */
  public fun createMultichannelCardSelectionManager(): MultichannelCardSelectionManager
}
