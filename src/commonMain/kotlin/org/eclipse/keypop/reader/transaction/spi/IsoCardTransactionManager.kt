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

/**
 * [Normative definition -- Terminal Reader API 3.0, ISO Card Transaction
 * Manager](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_IsoCardTransactionManager)
 *
 * @since 3.0.0
 */
public interface IsoCardTransactionManager : CardTransactionManager {
  /**
   * [Normative definition -- Terminal Reader API 3.0, As Multichannel Card Transaction
   * Manager](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#op_IsoCardTransactionManager_asMultichannelCardTransactionManager)
   *
   * @since 3.0.0
   */
  public fun asMultichannelCardTransactionManager(): MultichannelCardTransactionManager
}
