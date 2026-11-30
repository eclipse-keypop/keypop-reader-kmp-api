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

/**
 * [Normative definition -- Terminal Reader API 3.0, Card Reader
 * Provider](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_CardReaderProvider)
 *
 * @since 3.0.0
 */
public interface CardReaderProvider {
  /**
   * [Normative definition -- Terminal Reader API 3.0, Get Reader
   * Names](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#op_CardReaderProvider_getReaderNames)
   *
   * @since 3.0.0
   */
  public fun getReaderNames(): Set<String>

  /**
   * [Normative definition -- Terminal Reader API 3.0, Get
   * Readers](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#op_CardReaderProvider_getReaders)
   *
   * @since 3.0.0
   */
  public fun getReaders(): Set<CardReader>

  /**
   * [Normative definition -- Terminal Reader API 3.0, Get
   * Reader](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#op_CardReaderProvider_getReader)
   *
   * @since 3.0.0
   */
  public fun getReader(readerName: String): CardReader?

  /**
   * [Normative definition -- Terminal Reader API 3.0, Find
   * Reader](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#op_CardReaderProvider_findReader)
   *
   * @since 3.0.0
   */
  public fun findReader(readerNameRegex: String): CardReader?
}
