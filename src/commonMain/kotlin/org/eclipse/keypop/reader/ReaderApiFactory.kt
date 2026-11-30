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
  /** @since 3.0.0 */
  public fun getCardReaderProvider(): CardReaderProvider

  /** @since 3.0.0 */
  public fun createSingleCardSelectionManager(): SingleCardSelectionManager

  /** @since 3.0.0 */
  public fun createSequentialCardSelectionManager(): SequentialCardSelectionManager

  /** @since 3.0.0 */
  public fun createMultichannelCardSelectionManager(): MultichannelCardSelectionManager
}
