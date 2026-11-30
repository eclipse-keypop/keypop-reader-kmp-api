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
 * [Normative definition -- Terminal Reader API 3.0, Card
 * Reader](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_CardReader)
 *
 * @since 3.0.0
 */
public interface CardReader {
  /**
   * [Normative definition -- Terminal Reader API 3.0, Get
   * Name](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#op_CardReader_getName)
   *
   * @since 3.0.0
   */
  public fun getName(): String

  /**
   * [Normative definition -- Terminal Reader API 3.0, Is
   * Contactless](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#op_CardReader_isContactless)
   *
   * @since 3.0.0
   */
  public fun isContactless(): Boolean

  /**
   * [Normative definition -- Terminal Reader API 3.0, Is Card
   * Present](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#op_CardReader_isCardPresent)
   *
   * @throws ReaderCommunicationException
   * @since 3.0.0
   */
  @Throws(ReaderCommunicationException::class) public fun isCardPresent(): Boolean

  /**
   * [Normative definition -- Terminal Reader API 3.0, End Card
   * Processing](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#op_CardReader_endCardProcessing)
   *
   * @since 3.0.0
   */
  public fun endCardProcessing()
}
